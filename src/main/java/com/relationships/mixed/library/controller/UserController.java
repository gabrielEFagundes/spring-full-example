package com.relationships.mixed.library.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.relationships.mixed.library.dto.user.UserRequest;
import com.relationships.mixed.library.dto.user.UserResponse;
import com.relationships.mixed.library.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    
    private final UserService service;

    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody UserRequest req){
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.create(req));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> list(){
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.listAll());
    }

    @PatchMapping("/{id}/book/{bookId}")
    public ResponseEntity<Void> addBookToUser(@PathVariable("id") Long userId, @PathVariable("bookId") Long bookId){
        service.addBookToUser(userId, bookId);
        return ResponseEntity.status(HttpStatus.OK)
            .build();
    }

}
