package com.example._1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example._1.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    
}


