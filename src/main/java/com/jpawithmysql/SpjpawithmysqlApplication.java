package com.jpawithmysql;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.jpawithmysql.entity.User;
import com.jpawithmysql.entity.dao.UserRepo;

@SpringBootApplication
public class SpjpawithmysqlApplication {

    private final UserRepo userRepo;

    SpjpawithmysqlApplication(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

	public static void main(String[] args) {
		
		ApplicationContext context = SpringApplication.run(SpjpawithmysqlApplication.class, args);
	
		UserRepo repo = context.getBean(UserRepo.class);
		
		
		/*
		 * CRUD OPERATIONS
		 * 
		 * C - CREATE R - READ U - UPDATE D - DELETE
		 */
	
		
		//CREATING THE DATA
		/*
		 * User user1 = new User();
		 * 
		 * user1.setName("Muneer Uddin"); user1.setCity("Qater");
		 * user1.setStatus("Civil Engineer");
		 * 
		 * User user2 = new User();
		 * 
		 * user2.setName("Mehraj"); user2.setCity("Hara"); user2.setStatus("DevOps");
		 * 
		 * List<User> listofvalue = List.of(user1,user2);
		 * 
		 * Iterable<User> result = repo.saveAll(listofvalue);
		 * 
		 * System.out.println("Data insert in database is: "+result);
		 * 
		 * System.out.println("Done");
		 */
		
		
		/*
		 * READING THE DATA
		 * 
		 * Iterable<User> allusers = repo.findAll();
		 * 
		 * allusers.forEach(user -> System.out.println(user));
		 * System.out.println("Done");
		 */
		
		/*
		 * UPDATING THE DATA
		 * 
		 * Optional<User> findbyId = repo.findById(53);
		 * 
		 * User valueToUpdate = findbyId.get();
		 * 
		 * valueToUpdate.setName("Mohammed Mehraj");
		 * 
		 * User result = repo.save(valueToUpdate);
		 * 
		 * System.out.println(result); System.out.println("Done");
		 */
		
		/*
		 * DELETING THE DATA
		 * 
		 * Iterable<User> allusers = repo.findAll();
		 * 
		 * allusers.forEach(user -> System.out.println(user));
		 * 
		 * repo.deleteById(53); System.out.println("Done");
		 */
		
		/*
		 * creating and using the drived query method
		 * 
		 * List<User> returnTheValue = repo.findByName("Mohammed Adnan");
		 * 
		 * returnTheValue.forEach(e->System.out.println(e));
		 */	
		
		
		List<User> byNameAndCity = repo.findByNameAndCity("Muneer Uddin", "Qater");
		
		byNameAndCity.forEach(a->System.out.println(a));
		
	}

}
