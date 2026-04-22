package com.relationships.mixed.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.relationships.mixed.library.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
}
