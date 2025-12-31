package com.myproject.bookStore.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myproject.bookStore.Model.MyBookList;

@Repository
public interface MyBookListRepository extends JpaRepository<MyBookList, Long>{

}
