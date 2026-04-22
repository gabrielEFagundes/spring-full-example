package com.relationships.mixed.library.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.relationships.mixed.library.dto.user.UserRequest;
import com.relationships.mixed.library.dto.user.UserResponse;
import com.relationships.mixed.library.model.Contact;
import com.relationships.mixed.library.model.User;

@Component
public class UserMapper {
    
    public User toEntity(UserRequest req, Contact c){
        return new User(req.name(), c);
    }

    public UserResponse toResponse(User u){
        return new UserResponse(u.getId(), u.getName(), u.getContact(), u.getLoanedBooks());
    }

    public List<UserResponse> toResponse(List<User> u){
        List<UserResponse> responsesThatWillBeReturnedLater = new ArrayList<>();
        
        u.forEach(user -> responsesThatWillBeReturnedLater.add(toResponse(user)));

        return responsesThatWillBeReturnedLater;
    }

}
