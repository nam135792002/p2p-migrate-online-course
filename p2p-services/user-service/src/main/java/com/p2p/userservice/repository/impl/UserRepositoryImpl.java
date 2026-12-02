package com.p2p.userservice.repository.impl;

import org.springframework.stereotype.Repository;

import com.p2p.userservice.model.dto.AddUserDto;
import com.p2p.userservice.model.dto.AddUserResponseDto;
import com.p2p.userservice.repository.UserRepository;
import com.p2p.userservice.repository.mapper.UserCustomMapper;

@Repository
public class UserRepositoryImpl implements UserRepository{
    private final UserCustomMapper userCustomMapper;

    public UserRepositoryImpl(UserCustomMapper userCustomMapper) {
        this.userCustomMapper = userCustomMapper;
    }

    @Override
    public boolean existUserByEmail(String email) {
        return userCustomMapper.existUserByEmail(email);
    }

    @Override
    public boolean existUserByPhoneNumber(String phoneNumber) {
        return userCustomMapper.existUserByPhoneNumber(phoneNumber);
    }

    @Override
    public boolean existUserByUsername(String username) {
        return userCustomMapper.existUserByUsername(username);
    }

    @Override
    public AddUserResponseDto createUser(AddUserDto addUserDto) {
        return userCustomMapper.createUser(addUserDto);
    }
}
