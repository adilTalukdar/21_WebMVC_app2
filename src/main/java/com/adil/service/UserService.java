package com.adil.service;

import java.util.List;
import com.adil.entity.User;


public interface UserService {

	public boolean saveUser(User user);

	public List<User> getAllUsers();
	
	public User getUserById(Integer uid);
	
	public boolean deleteUserById(Integer uid);
}
