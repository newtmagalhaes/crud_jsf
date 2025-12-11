package com.rv2.anilton.beans;

import java.util.Date;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;

import com.rv2.anilton.repositories.UsersRepository;

@ManagedBean
@SessionScoped
public class CreateUserBean {
	@ManagedProperty(value = "#{usersRepository}")
	private UsersRepository usersRepository;
	public void setUsersRepository(UsersRepository usersRepository) {
		this.usersRepository = usersRepository;
	}
	
	private String username;
	private String name;
	private Date birthday;
	
	public String postUser() {
		usersRepository.create(username, name, birthday);
		return "base";
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Date getBirthday() {
		return birthday;
	}

	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}

}
