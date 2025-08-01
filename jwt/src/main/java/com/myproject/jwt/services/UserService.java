package com.myproject.jwt.services;

import java.util.List;

import com.myproject.jwt.entities.User;


public interface UserService 
{
	 public User save(User user);
		
		public User update(User user);
		
		public void delete(User user);
		
		public User findById(long id);
		
		public List<User> findAll();
		
		public User findByUsername(String username);
}
