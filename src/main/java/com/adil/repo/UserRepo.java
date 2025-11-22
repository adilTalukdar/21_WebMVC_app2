package com.adil.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adil.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{
	

}
