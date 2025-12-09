package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.UserService;
import com.example.demo.entity.User;

@RestController
public class UserController {
	@Autowired
	UserService userService;

	@PostMapping("User/{bId}")
	ResponseEntity<String> addUser(@RequestBody User u, @PathVariable int bId) {
		userService.addUser(u, bId);
		return new ResponseEntity<>("User added", HttpStatus.CREATED);

	}
}
