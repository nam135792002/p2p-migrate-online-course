package com.p2p.common.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Contains the object key and URL returned after an OCI Object Storage upload.
 *
 * @author Ringuyen
 * @version 1.0.0
 * @since 2026-12-07
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ObjectUploadResponse {
  /** Key under which the uploaded object is stored. */
  private String objectKey;

  /** OCI object URL constructed by the storage service. */
  private String url;
}
