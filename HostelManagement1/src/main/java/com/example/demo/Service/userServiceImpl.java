package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.BedRepo;
import com.example.demo.Repository.UserRepo;
import com.example.demo.entity.Bed;
import com.example.demo.entity.User;

@Service
public class userServiceImpl implements UserService {
	@Autowired
	UserRepo userRepo;
	@Autowired
	BedRepo bedRepo;

	@Override
	public void addUser(User user, int bId) {
		// TODO Auto-generated method stub
		Bed bed = bedRepo.findById(bId).get();
		user.setBed(bed);
		userRepo.save(user);
	}

	@Override
	public User getUser() {
		// TODO Auto-generated method stub
		return null;
	}

}
