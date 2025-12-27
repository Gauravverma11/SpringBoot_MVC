package com.company.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.library.entity.book;

public interface BookRepository extends JpaRepository<book, Integer>{

}
