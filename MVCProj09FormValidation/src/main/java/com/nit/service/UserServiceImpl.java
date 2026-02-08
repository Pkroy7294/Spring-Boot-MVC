package com.nit.service;

import java.util.List;
import java.util.Optional;

import com.nit.entity.User;
import com.nit.repository.UserRepository;

public class UserServiceImpl implements IUserService{
	public final UserRepository repo;
	
	public UserServiceImpl(UserRepository repo) {
		this.repo = repo;
	}

	@Override
	public User addUser(User e) {
		return repo.save(e);
	}

	@Override
	public List<User> getAllUser() {
	
		return repo.findAll();
	}

	@Override
	public Optional<User> getById(Long id) {
		return repo.findById(id);
	}

	@Override
	public User UpdateById(User e) {
		return repo.save(e);
	}

	@Override
	public Optional<User> deleteById(Long id) {
		Optional<User> optUser = repo.findById(id);
		if(optUser.isPresent()) {
			repo.deleteById(id);
		}
		return optUser;
	}


	@Override
	public List<User> serchByName1(String name) {
		return repo.findByNameContainingIgnoreCase(name);
	}

}
