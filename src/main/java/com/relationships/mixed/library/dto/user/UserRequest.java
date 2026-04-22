package com.relationships.mixed.library.dto.user;

import com.relationships.mixed.library.model.Contact;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequest(
    @NotBlank(message = "Name must not be blank")
    String name,

    @NotNull(message = "Contact ID must not be null")
    Contact contact
) {}
