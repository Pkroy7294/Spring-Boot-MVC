package com.nit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	List<User> findByNameContainingIgnoreCase(String name);
}
