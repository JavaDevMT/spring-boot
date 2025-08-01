package com.myproject.jwt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myproject.jwt.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
	public User findByUsername(String username);
}
