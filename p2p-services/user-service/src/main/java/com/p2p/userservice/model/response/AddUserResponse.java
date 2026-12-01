package com.p2p.userservice.model.response;

import java.time.OffsetDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class AddUserResponse {
    private String uuid;

    private String fullName;

    private String username;

    private String email;

    private String phoneNumber;

    private String photo;

    private OffsetDateTime createdTime;

    private boolean enabled;

    private String roleName;
}
