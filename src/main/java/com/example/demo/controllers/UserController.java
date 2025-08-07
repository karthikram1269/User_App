package com.example.demo.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.User;
import com.example.demo.services.UserService;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@RestController
@Slf4j
public class UserController {

	private final UserService userService;

	@Hidden
	@PostMapping("/addNewUser")
	public User addUser(@Valid @RequestBody User user) {
		User ExistedUser = userService.save(user);

		return ExistedUser;
	}

	@GetMapping("/getUserById/{id}")
	private User getUserById(@PathVariable Long id) {

		return userService.getUserById(id);
	}

	@GetMapping("/getAllUsers")
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	@GetMapping("/getAllUsersPage")
	public Page<User> getAllUserPage(Pageable pageable) {
		return userService.findAllUserPage(pageable);
	}

	@DeleteMapping("/deleterUserById/{id}")
	public String deleteUserById(@PathVariable Long id) {
		userService.deleteUserById(id);
		System.out.println("i am delteting so ans so user" + id);
		return "deleted successfully";
	}

	@PutMapping("/updateUserById/{id}")
	public User updateUser(@PathVariable Long id, @RequestBody User user) {
		return userService.updateUserById(id, user);
	}

	@PatchMapping("/patchUserById/{id}")
	public User patchUpdateUser(@PathVariable Long id, @RequestBody User user) {
		return userService.patchUpdateUserById(id, user);
	}

	@GetMapping("/getUsersByName/{name}")
	public List<User> getUserByName(@PathVariable String name) {
		return userService.getusersByName(name);
	}

}
