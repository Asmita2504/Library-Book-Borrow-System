package com.example.demo.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.UserModel;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;

@Service
public class UserServiceimpl implements UserService{
	
	@Autowired
	UserRepository userRepository;

	@Override
	public UserModel createUser(UserModel userModel) {
		Optional<UserModel> existingUser = userRepository.findByName(userModel.getName());

	    if (existingUser.isPresent()) {
	        throw new RuntimeException("User already exists");
	    }

	    return userRepository.save(userModel);
	}


}
