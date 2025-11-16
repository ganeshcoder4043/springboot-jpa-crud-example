package com.jpa.test;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.jpa.test.dao.UserRepository;
import com.jpa.test.entities.User;

@SpringBootApplication
public class BootjpaexampleApplication {

    private final UserRepository userRepository;

    BootjpaexampleApplication(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

	public static void main(String[] args) {
		ApplicationContext context =   SpringApplication.run(BootjpaexampleApplication.class, args);
		
		UserRepository userRepository = context.getBean(UserRepository.class);
		
		// It Is For Single user save-> 
		User user = new User();
		user.setName("Aditya");
		user.setCity("Up");
		user.setStatus("Medical");
		User save = userRepository.save(user);
		System.out.println(save);
		
		
		//it is for multiple user save 
//		User user1 = new User();
//		user1.setName("Bala");
//		user1.setCity("Up");
//		user1.setStatus("Medical Shop");
//		
//		User user2 = new User();
//		user2.setName("Neha");
//		user2.setCity("Jharkand");
//		user2.setStatus("MBBS");
//		
//		User user3 = new User();
//		user3.setName("sakshi");
//		user3.setCity("Bihar");
//		user3.setStatus("Blood line");
//		
//		List<User> listUser = List.of(user1,user2,user3);
//		List<User> saveAll = userRepository.saveAll(listUser);
//		
//		saveAll.forEach(user->{System.out.println(user);});
		
		
		
		// it is for update user
//		Optional<User> optional = userRepository.findById(102);
//		User user = optional.get();
//		user.setCity("muhchaaparpur");
//		User save = userRepository.save(user);
//		System.out.println(save);
		
		
		// it is for find by user by id 
		
//		Optional<User> byId = userRepository.findById(102);
//		System.out.println(byId);
		
		
		// it is for getting for all data from user->
//		List<User> all = userRepository.findAll();
//		all.forEach(user->{System.out.println(user);});
		
		
		
		
		
		//it is for delete user data by id
//		userRepository.deleteById(152);
		
		
		//it is for delete all user data from table
//		List<User> all = userRepository.findAll();
//		all.forEach(user->{System.out.println(user);});
//		userRepository.deleteAll(all);
		
		
		
		// Customs Finder Method of jpa
		
		List<User> byNameAndCity = userRepository.findByNameAndCity("ganesh", "bihar");
		byNameAndCity.forEach(get->{System.out.println(get);});
		
	
	}

}
