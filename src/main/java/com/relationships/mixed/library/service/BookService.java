package com.relationships.mixed.library.service;

import org.springframework.stereotype.Service;

import com.relationships.mixed.library.dto.book.BookRequest;
import com.relationships.mixed.library.dto.book.BookResponse;
import com.relationships.mixed.library.mapper.BookMapper;
import com.relationships.mixed.library.repository.BookRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {
    
    private final BookRepository repository;
    private final BookMapper mapper;

    // create books, yeah only that fn
    public BookResponse create(BookRequest req){
        return mapper.toResponse(
            repository.save(
                mapper.toEntity(req)
            )
        );
    }
}
