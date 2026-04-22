package com.relationships.mixed.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relationships.mixed.library.dto.user.UserRequest;
import com.relationships.mixed.library.dto.user.UserResponse;
import com.relationships.mixed.library.mapper.ContactMapper;
import com.relationships.mixed.library.mapper.UserMapper;
import com.relationships.mixed.library.model.Book;
import com.relationships.mixed.library.model.Contact;
import com.relationships.mixed.library.model.User;
import com.relationships.mixed.library.repository.BookRepository;
import com.relationships.mixed.library.repository.ContactRepository;
import com.relationships.mixed.library.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
// gulp
public class UserService {
    
    private final UserRepository repository;
    private final BookRepository bookRepository;
    private final ContactService contactService;
    private final UserMapper mapper;
    private final ContactMapper contactMapper;

    // create a new user with his contact and also list all users
    public UserResponse create(UserRequest req){
        Contact contact = contactService.create(contactMapper.toRequest(req.contact()));

        return mapper.toResponse(
            repository.save(
                mapper.toEntity(req, contact)
            )
        );
    }

    public List<UserResponse> listAll(){
        return mapper.toResponse(repository.findAll());
    }

    @Transactional
    public void addBookToUser(Long userId, Long bookId){
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));
        User user = repository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        user.getLoanedBooks().add(book);
    }
}
