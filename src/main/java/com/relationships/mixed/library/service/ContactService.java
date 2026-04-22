package com.relationships.mixed.library.service;

import org.springframework.stereotype.Service;

import com.relationships.mixed.library.dto.contact.ContactRequest;
import com.relationships.mixed.library.mapper.ContactMapper;
import com.relationships.mixed.library.model.Contact;
import com.relationships.mixed.library.repository.ContactRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContactService {
    
    private final ContactRepository repository;
    private final ContactMapper mapper;

    // I'll just include a method to create a new Contact and use it when a new user is created
    public Contact create(ContactRequest req){
        return repository.save(
            mapper.toEntity(req)
        );
    }

}
