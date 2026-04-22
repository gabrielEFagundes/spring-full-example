package com.relationships.mixed.library.mapper;

import org.springframework.stereotype.Component;

import com.relationships.mixed.library.dto.book.BookRequest;
import com.relationships.mixed.library.dto.book.BookResponse;
import com.relationships.mixed.library.model.Book;

@Component
public class BookMapper {
    
    public Book toEntity(BookRequest req){
        return new Book(req.title(), req.author());
    }

    public BookResponse toResponse(Book b){
        return new BookResponse(b.getId(), b.getTitle(), b.getAuthor());
    }

}
