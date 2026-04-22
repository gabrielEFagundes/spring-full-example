package com.relationships.mixed.library.dto.contact;

import jakarta.validation.constraints.NotBlank;

public record ContactRequest(
    @NotBlank(message = "Email must not be blank")
    String email,

    @NotBlank(message = "Phone number must not be blank")
    String phoneNumber
) {}
