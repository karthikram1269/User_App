package com.example.demo.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.demo.entities.User;

public interface UserService {

	User save(User user);

	User getUserById(Long id);

	Page<User> findAllUserPage(Pageable pageable);

	String deleteUserById(Long id);

	User updateUserById(Long id, User user);

	User patchUpdateUserById(Long id, User user);

	List<User> getAllUsers();

	List<User> getusersByName(String name);

}
