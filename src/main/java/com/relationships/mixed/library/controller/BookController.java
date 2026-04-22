package com.relationships.mixed.library.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.relationships.mixed.library.dto.book.BookRequest;
import com.relationships.mixed.library.dto.book.BookResponse;
import com.relationships.mixed.library.service.BookService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {
    
    private final BookService service;

    @PostMapping
    public ResponseEntity<BookResponse> create(@RequestBody BookRequest req){
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.create(req));
    }

}
