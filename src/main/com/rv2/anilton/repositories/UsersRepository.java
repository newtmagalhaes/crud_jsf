package com.rv2.anilton.repositories;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.function.Predicate;

import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;

import com.rv2.anilton.models.User;

@ManagedBean(name = "usersRepository", eager = true)
@ApplicationScoped
public class UsersRepository {
	private Long lastId = 1L;
	private List<User> users = new ArrayList<User>();
	
	public UsersRepository() {
		System.out.println("UsersRepository criado");
		create("ze", "zezinho da silva", Date.from(Instant.now()));
	}

	public List<User> list() {
		return users;
	}

	public List<User> list(Predicate<User> p) {
		return Arrays.asList(users.stream().filter(p).toArray(User[]::new));
	}

	public User create(String username, String name, Date birthday) {
		validate(username);
		User user = new User(lastId, username, "123", name, birthday, Date.from(Instant.now()));
		users.add(user);
		lastId++;
		System.out.println("Usuário criado: " + user.toString());
		return user;
	}

	private void validate(String username) {
		checkAlreadyExists(username);
	}

	private void checkAlreadyExists(String username) {
		if (users.stream().anyMatch(user -> user.getUsername().equals(username))) {
			throw new RuntimeException(String.format("username '%s' inválido", username));
		}
	}
}
