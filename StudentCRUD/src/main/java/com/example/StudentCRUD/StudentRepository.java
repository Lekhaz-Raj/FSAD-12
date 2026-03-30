package com.example.StudentCRUD;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository 
                extends JpaRepository<Student, Integer> {
}