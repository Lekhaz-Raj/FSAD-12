package com.example.StudentCRUD;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudentCrudApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentCrudApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(StudentRepository repo) {
        return args -> {
            repo.save(new Student("Ravi Kumar", 
                        "ravi@gmail.com", "Java"));
            repo.save(new Student("Priya Sharma", 
                        "priya@gmail.com", "Spring Boot"));
            repo.save(new Student("Arjun Reddy", 
                        "arjun@gmail.com", "React"));
        };
    }
}