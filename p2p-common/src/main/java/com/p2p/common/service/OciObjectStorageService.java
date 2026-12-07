package com.p2p.common.service;

import com.oracle.bmc.model.BmcException;
import com.oracle.bmc.objectstorage.ObjectStorage;
import com.oracle.bmc.objectstorage.requests.DeleteObjectRequest;
import com.oracle.bmc.objectstorage.requests.HeadObjectRequest;
import com.oracle.bmc.objectstorage.requests.PutObjectRequest;
import com.p2p.common.configs.OciStorageProperties;
import com.p2p.common.dtos.ObjectUploadResponse;
import com.p2p.common.errors.ErrorCode;
import com.p2p.common.errors.OciObjectStorageException;
import com.p2p.common.errors.ValidationException;
import com.p2p.common.utils.StringUtils;
import java.io.InputStream;
import java.text.MessageFormat;
import org.apache.logging.log4j.internal.annotation.SuppressFBWarnings;
import org.springframework.stereotype.Service;

/**
 * Provides upload, deletion, and existence-check operations for OCI Object Storage.
 *
 * <p>The service uses the injected OCI client and the namespace and bucket from {@link
 * OciStorageProperties}. Upload operations return the object key and an OCI object URL. OCI SDK
 * failures are exposed as {@link OciObjectStorageException}; missing objects are handled according
 * to each operation's contract.
 *
 * @author Ringuyen
 * @version 1.0.0
 * @since 2026-12-07
 */
@Service
public class OciObjectStorageService {

  /** HTTP status returned by OCI when the requested object does not exist. */
  private static final int OCI_NOT_FOUND_STATUS = 404;

  /** OCI client used to execute Object Storage requests. */
  private final ObjectStorage objectStorage;

  /** Namespace containing the configured Object Storage bucket. */
  private final String namespace;

  /** Bucket used for all Object Storage operations in this service. */
  private final String bucket;

  /**
   * Creates a service using the supplied OCI client and storage configuration.
   *
   * @param objectStorage OCI Object Storage client used for requests
   * @param properties configuration containing the namespace and bucket to use
   */
  @SuppressFBWarnings(
      value = "EI_EXPOSE_REP2",
      justification = "OCI ObjectStorage client is injected and shared by Spring")
  public OciObjectStorageService(ObjectStorage objectStorage, OciStorageProperties properties) {
    this.objectStorage = objectStorage;
    this.namespace = properties.namespace();
    this.bucket = properties.bucket();
  }

  /**
   * Uploads content to the configured OCI bucket and returns its object key and URL.
   *
   * <p>An existing object with the same key is overwritten. The returned URL is constructed from
   * the OCI client endpoint, namespace, bucket, and object key; this method does not create an
   * authenticated or pre-authenticated request.
   *
   * @param objectKey key under which the object is stored
   * @param inputStream stream containing the object content; its lifecycle is managed by the caller
   * @param contentLength number of bytes to upload; must be non-negative
   * @param contentType MIME type of the object; must not be blank
   * @return the uploaded object's key and constructed OCI URL
   * @throws ValidationException if the key or content type is blank, the stream is {@code null}, or
   *     the content length is negative
   * @throws OciObjectStorageException if the OCI SDK reports a failure during upload
   */
  public ObjectUploadResponse uploadObject(
      String objectKey, InputStream inputStream, long contentLength, String contentType) {

    requireText(objectKey, "objectKey");

    if (StringUtils.isNull(inputStream)) {
      throw new ValidationException("inputStream must not be null");
    }

    if (contentLength < 0) {
      throw new ValidationException("contentLength must be greater than or equal to zero");
    }

    requireText(contentType, "contentType");

    PutObjectRequest request =
        PutObjectRequest.builder()
            .namespaceName(namespace)
            .bucketName(bucket)
            .objectName(objectKey)
            .putObjectBody(inputStream)
            .contentLength(contentLength)
            .contentType(contentType)
            .build();

    try {
      objectStorage.putObject(request);

      String url =
          String.format(
              "%s/n/%s/b/%s/o/%s",
              objectStorage.getEndpoint().replaceAll("/+$", ""), namespace, bucket, objectKey);

      return new ObjectUploadResponse(objectKey, url);

    } catch (BmcException exception) {
      throw new OciObjectStorageException(
          ErrorCode.SERVICE_UNAVAILABLE,
          "Unable to upload object to OCI Object Storage",
          exception);
    }
  }

  /**
   * Deletes an object from the configured bucket.
   *
   * <p>A 404 response from OCI is treated as a successful deletion. Other OCI SDK failures are
   * wrapped as {@link OciObjectStorageException} with {@link ErrorCode#SERVICE_UNAVAILABLE}.
   *
   * @param objectKey key of the object to delete
   * @throws ValidationException if the object key is blank
   * @throws OciObjectStorageException if OCI reports a failure other than 404
   */
  public void deleteObject(String objectKey) {
    requireText(objectKey, "objectKey");
    try {
      objectStorage.deleteObject(
          DeleteObjectRequest.builder()
              .namespaceName(namespace)
              .bucketName(bucket)
              .objectName(objectKey)
              .build());
    } catch (BmcException exception) {
      if (exception.getStatusCode() != OCI_NOT_FOUND_STATUS) {
        throw new OciObjectStorageException(
            ErrorCode.SERVICE_UNAVAILABLE,
            "Unable to delete object from OCI Object Storage",
            exception);
      }
    }
  }

  /**
   * Checks whether an object exists in the configured bucket.
   *
   * <p>A 404 response from OCI returns {@code false}. Other OCI SDK failures are wrapped as {@link
   * OciObjectStorageException} with {@link ErrorCode#SERVICE_UNAVAILABLE}.
   *
   * @param objectKey key of the object to check
   * @return {@code true} if OCI confirms the object exists; {@code false} if OCI returns 404
   * @throws ValidationException if the object key is blank
   * @throws OciObjectStorageException if OCI reports a failure other than 404
   */
  public boolean objectExists(String objectKey) {
    requireText(objectKey, "objectKey");
    try {
      objectStorage.headObject(
          HeadObjectRequest.builder()
              .namespaceName(namespace)
              .bucketName(bucket)
              .objectName(objectKey)
              .build());
      return true;
    } catch (BmcException exception) {
      if (exception.getStatusCode() == OCI_NOT_FOUND_STATUS) {
        return false;
      }
      throw new OciObjectStorageException(
          ErrorCode.SERVICE_UNAVAILABLE,
          "Unable to check object existence in OCI Object Storage",
          exception);
    }
  }

  private static String requireText(String value, String fieldName) {
    if (StringUtils.isBlank(value)) {
      throw new ValidationException(MessageFormat.format("{0} must not be blank", fieldName));
    }
    return value;
  }
}
