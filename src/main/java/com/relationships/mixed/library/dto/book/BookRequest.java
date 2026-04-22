package com.relationships.mixed.library.dto.book;

import jakarta.validation.constraints.NotBlank;

public record BookRequest(
    @NotBlank(message = "Title must not be blank")
    String title,

    @NotBlank(message = "Author must not be blank")
    String author
) {}
