package com.p2p.userservice.repository.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.p2p.userservice.model.dto.AddUserDto;
import com.p2p.userservice.model.dto.AddUserResponseDto;

@Mapper
public interface UserCustomMapper {
    boolean existUserByEmail(@Param("email") String email);
    boolean existUserByPhoneNumber(@Param("phoneNumber") String phoneNumber);
    boolean existUserByUsername(@Param("username") String username);
    AddUserResponseDto createUser(@Param("addUserDto") AddUserDto addUserDto);
}
