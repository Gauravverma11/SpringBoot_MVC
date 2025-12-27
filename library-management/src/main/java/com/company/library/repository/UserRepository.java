package com.company.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.library.entity.user;

public interface UserRepository extends JpaRepository<user, Integer>{
	user findByUsernameAndPassword(String username, String password);

}
