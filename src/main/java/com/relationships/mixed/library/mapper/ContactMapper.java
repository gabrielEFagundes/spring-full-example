package com.relationships.mixed.library.mapper;

import org.springframework.stereotype.Component;

import com.relationships.mixed.library.dto.contact.ContactRequest;
import com.relationships.mixed.library.dto.contact.ContactResponse;
import com.relationships.mixed.library.model.Contact;

@Component
public class ContactMapper {
    
    public Contact toEntity(ContactRequest req){
        return new Contact(req.email(), req.phoneNumber());
    }

    public ContactRequest toRequest(Contact c){
        return new ContactRequest(c.getEmail(), c.getPhoneNumber());
    }

    public ContactResponse toResponse(Contact c){
        return new ContactResponse(c.getId(), c.getEmail(), c.getPhoneNumber());
    }

}
