package com.company.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.library.entity.book;
import com.company.library.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	private BookRepository repo;
	
	public void save(book b) {
		repo.save(b);
	}
	
	public List<book> getAll(){
		return repo.findAll();
	}
	
	public book getById(int id) {
		return repo.findById(id).orElse(null);
	}
	
	public void delete(int id) {
		repo.deleteById(id);
	}
}
