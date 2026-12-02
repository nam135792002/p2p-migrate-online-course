package com.p2p.userservice.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.p2p.common.errors.DuplicateResourceException;
import com.p2p.common.service.OciObjectStorageService;
import com.p2p.common.utils.StringUtils;
import com.p2p.userservice.model.dto.AddUserDto;
import com.p2p.userservice.model.response.AddUserResponse;
import com.p2p.userservice.repository.UserRepository;
import com.p2p.userservice.service.IUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements IUserService{
    private final UserRepository userRepository;
    private final OciObjectStorageService ociObjectStorageService;

    @Override
    public AddUserResponse createUser(AddUserDto addUserDto, MultipartFile imgFile) {
        if (userRepository.existUserByEmail(addUserDto.getEmail())) {
            throw new DuplicateResourceException(
                    String.format(
                            "Email %s has been registered before",
                            addUserDto.getEmail()
                    )
            );
        }

        if (userRepository.existUserByPhoneNumber(addUserDto.getPhoneNumber())) {
            throw new DuplicateResourceException(
                    String.format(
                            "Phone number %s has been registered before",
                            addUserDto.getPhoneNumber()
                    )
            );
        }

        if (userRepository.existUserByUsername(addUserDto.getUsername())) {
            throw new DuplicateResourceException(
                    String.format(
                            "Email %s has been registered before",
                            addUserDto.getUsername()
                    )
            );
        }
        
        if(!StringUtils.isNull(imgFile)) {
            // String photo = ociObjectStorageService.uploadObject(null, null, 0, null);
        }

        return null;
    }
    
}
