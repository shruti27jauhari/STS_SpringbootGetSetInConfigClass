package in.sp;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sp.JdbcConfig.JdbcConfig;
import in.sp.user.User;

@SpringBootApplication
public class SpringBootGetSetInConfigClassApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootGetSetInConfigClassApplication.class, args);
	}
	
	@Autowired
	private JdbcConfig jdbcConfig;
	
	@Override
	public void run(String... args) throws Exception {
		User user1 = new User(1, "John", 85);
		boolean status= jdbcConfig.insertData(user1);
		if(status) {
			System.out.println("Data inserted successfully");
		}
		else {
			System.out.println("Data insertion failed");
		}
	}
	
	

}
