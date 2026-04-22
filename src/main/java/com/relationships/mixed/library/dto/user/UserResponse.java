package com.relationships.mixed.library.dto.user;

import java.util.Set;

import com.relationships.mixed.library.model.Book;
import com.relationships.mixed.library.model.Contact;

public record UserResponse(
    Long id,
    String name,
    Contact contact,
    Set<Book> loanedBooks
) {}
