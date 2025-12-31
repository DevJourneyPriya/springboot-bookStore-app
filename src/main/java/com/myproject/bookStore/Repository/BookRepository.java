package com.myproject.bookStore.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myproject.bookStore.Model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>{

}
