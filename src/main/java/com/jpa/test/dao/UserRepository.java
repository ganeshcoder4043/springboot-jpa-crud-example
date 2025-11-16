package com.jpa.test.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpa.test.entities.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	// Customs Finder Method of jpa
	// -> Yeh Maine Own Method Make According to Jpa, You too many method create 
	public List<User> findByNameAndCity(String name, String city);
	
//	List<User> findByCity(String city);

//    List<User> findByNameStartingWith(String prefix);
	
	
//  findByName
//	findByCity
//	findByCityAndName
//	findByAgeGreaterThan
}
