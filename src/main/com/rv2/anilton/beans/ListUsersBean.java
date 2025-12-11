package com.rv2.anilton.beans;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;

import com.rv2.anilton.models.User;
import com.rv2.anilton.repositories.UsersRepository;

@ManagedBean
@SessionScoped
public class ListUsersBean {

	@ManagedProperty(value = "#{usersRepository}")
	private UsersRepository usersRepository;
	public void setUsersRepository(UsersRepository usersRepository) {
		this.usersRepository = usersRepository;
	}

	public List<User> getUsers() {
		return usersRepository.list();
	}

}
