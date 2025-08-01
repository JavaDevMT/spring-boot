package com.myproject.jwt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myproject.jwt.entities.User;
import com.myproject.jwt.model.JwtImpl;
import com.myproject.jwt.model.UserLogin;
import com.myproject.jwt.services.UserService;


@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public List<User> getAllUsers(@RequestParam String token )
	{    
		boolean valid=false;
		JwtImpl jot = new JwtImpl();
		valid=jot.isValidToken(token);
		
		List<User> users= null;
		
		if(valid=true)
			users=userService.findAll();
		else
			users=null;
		return users;
	}
    
	@PostMapping("/")
	public User insertUser(@RequestBody User user)
	{
	   User user1	= userService.save(user);
	   return user1;
	}
	
	@PutMapping("/")
	public User updateUser(@RequestBody User user)
	{
		User user1 = userService.update(user);
		return user1;
	}
	
	@GetMapping("/{id}")
	public User getUser(@PathVariable ("id") long id)
	{
		User user = userService.findById(id);
		return user;
	}
	
	@DeleteMapping("/")
	public void deleteUser(@RequestBody User user)
	{
		userService.delete(user);
	}
	
	@DeleteMapping("/{id}")
	public void deleteUser1(@PathVariable("id") long id)
	{
		User user=userService.findById(id);
		userService.delete(user);
	}
	@PatchMapping("/{id}")
	public User updateUser2(@PathVariable("id") long id, @RequestBody User user)
	{
		User user1 = userService.findById(id);
		String uname = user.getUsername();
		String pwd = user.getPassword();
		
		if (uname!=null && uname.length()>0)
			user1.setUsername(user.getUsername());
		if(pwd!=null && pwd.length()>0)
			user1.setPassword(user.getPassword());
		return user;
	}
	
	 
		@PostMapping("/login")
		public String userLogin(@RequestBody UserLogin user)
		{
			JwtImpl jot = new JwtImpl();
			String token = " ";
			token=jot.generateToken(user);
		   return token;
		}
}

