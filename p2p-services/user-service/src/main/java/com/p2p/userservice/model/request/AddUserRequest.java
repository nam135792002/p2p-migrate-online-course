package com.p2p.userservice.model.request;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Placeholder request type for creating a user.
 *
 * <p>No request fields are defined yet, so this type does not currently map to
 * the columns in the {@code users} table.
 *
 * @author Ringuyen
 * @version 1.0.0
 * @since 2026-12-01
 */

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AddUserRequest {

    @NotEmpty(message = "Full name can not be empty")
    @Length(min = 4, max = 254, message = "Full name must have 4 - 254 characters")
    private String fullName;

    @NotBlank(message = "Username can not be empty")
    @Length(min = 4, max = 45, message = "Username must have 4 - 45 characters")
    private String username;

    @Email(message = "Email is invalid")
    @NotBlank(message = "Email can not be empty")
    @Length(min = 15, max = 254, message = "Email must have 15 - 254 characters")
    private String email;

    @NotBlank(message = "Phone number can not be empty")
    @Length(min = 10, max = 11, message = "Phone number must have 10 - 11 numbers")
    private String phoneNumber;

    @NotBlank(message = "Password can not be empty")
    @Size(min = 8, max = 255, message = "Password must be between 8 and 72 characters")
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9\\s])\\S+$",
        message = "Password must contain uppercase, lowercase, digit, special character and no whitespace"
    )
    private String password;

    @NotBlank(message = "Role ID must not be blank")
    @Pattern(
        regexp = "^(001|002|003)$",
        message = "Role ID must be 00A (ADMIN), 00I (INSTRUCTOR) or 00U (USER)"
    )
    private String roleId;
}
