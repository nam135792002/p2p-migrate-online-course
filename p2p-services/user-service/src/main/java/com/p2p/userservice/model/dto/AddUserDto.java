package com.p2p.userservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AddUserDto {
    private String fullName;

    private String username;

    private String email;

    private String phoneNumber;

    private String password;

    private String photo;

    private Short roleId;

}
