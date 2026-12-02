package com.p2p.userservice.repository;

import com.p2p.userservice.model.dto.AddUserDto;
import com.p2p.userservice.model.dto.AddUserResponseDto;

public interface UserRepository {
    boolean existUserByEmail(String email);
    boolean existUserByPhoneNumber(String phoneNumber);
    boolean existUserByUsername(String username);
    AddUserResponseDto createUser(AddUserDto addUserDto);
}
