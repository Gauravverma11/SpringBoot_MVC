package com.company.library.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.library.entity.user;
import com.company.library.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository repo;
	
	public void register(user u) {
		repo.save(u);
	}
	
	public user login(String username, String password) {
		return repo.findByUsernameAndPassword(username, password);
	}
	
}

