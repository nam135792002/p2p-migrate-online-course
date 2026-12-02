package com.p2p.userservice.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

import com.p2p.common.errors.ValidationException;

@Getter 
@RequiredArgsConstructor
public enum UserRole {

    ADMIN("00A", (short) 1),
    INSTRUCTOR("00I", (short) 2),
    USER("00U", (short) 3);

    private final String roleCode;
    private final short roleId;

    public static UserRole fromCode(String roleCode) {
        return Arrays.stream(values())
                .filter(role -> role.roleCode.equals(roleCode))
                .findFirst()
                .orElseThrow(() ->
                        new ValidationException(
                                "Invalid role code: " + roleCode
                        )
                );
    }
}
