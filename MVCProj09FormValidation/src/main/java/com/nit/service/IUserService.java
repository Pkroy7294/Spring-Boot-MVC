package com.nit.service;

import java.util.List;
import java.util.Optional;

import com.nit.entity.User;

public interface IUserService {
	User addUser(User e);
	List<User>getAllUser();
	Optional<User> getById(Long id);
	User UpdateById(User e);
	Optional<User> deleteById(Long id);
	List<User> serchByName1(String name);
}
