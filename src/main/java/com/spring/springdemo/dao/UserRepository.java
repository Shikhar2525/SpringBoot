package com.spring.springdemo.dao;

import org.springframework.data.repository.CrudRepository;

import com.spring.springdemo.entities.User;

public interface UserRepository extends CrudRepository<User, String> {

}
 