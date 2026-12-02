package com.p2p.userservice.service;

import org.springframework.web.multipart.MultipartFile;

import com.p2p.userservice.model.dto.AddUserDto;
import com.p2p.userservice.model.response.AddUserResponse;

public interface IUserService {
    AddUserResponse createUser(AddUserDto addUserDto, MultipartFile imgFile);
}
