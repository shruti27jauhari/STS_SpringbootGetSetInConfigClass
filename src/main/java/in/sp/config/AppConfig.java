package in.sp.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Student;

@Configuration
public class AppConfig {
	
	@Bean
	public CommandLineRunner commandLineRunner() {	
		return new CommandLineRunner() {
			@Override
			public void run(String... args) throws Exception {
				student().display();
			}
		};	
	}
	
	@Bean
	public Student student() {
		return new Student("Ravi", 101, 90);
	}
}
