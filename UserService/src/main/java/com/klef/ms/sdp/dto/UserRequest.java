package com.klef.ms.sdp.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.Data;

@Data
public class UserRequest 
{
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid Email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @Pattern(
        regexp = "^[6-9]\\d{9}$",
        message = "Invalid Contact Number"
    )
    private String contact;

    @NotBlank(message = "Role is required")
    @Pattern(
        regexp = "ADMIN|VOTER",
        message = "Role must be ADMIN or VOTER"
    )
    @Schema(
        description = "User role",
        allowableValues = {"ADMIN", "VOTER"},
        example = "VOTER"
    )
    private String role;
}
