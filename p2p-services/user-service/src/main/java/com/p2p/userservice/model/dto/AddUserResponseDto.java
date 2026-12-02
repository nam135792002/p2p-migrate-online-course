package com.p2p.userservice.model.dto;

import java.time.OffsetDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter 
@Getter 
@AllArgsConstructor 
@NoArgsConstructor 
public class AddUserResponseDto {
    private String uuid;

    private String fullName;

    private String username;

    private String email;

    private String phoneNumber;

    private String photo;

    private OffsetDateTime createdTime;
}
