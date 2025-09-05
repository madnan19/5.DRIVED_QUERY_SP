package com.jpawithmysql.entity.dao;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.jpawithmysql.entity.User;

public interface UserRepo  extends CrudRepository<User, Integer>{

	public List<User> findByName(String name);
	public List<User> findByNameAndCity(String name, String city);

}
