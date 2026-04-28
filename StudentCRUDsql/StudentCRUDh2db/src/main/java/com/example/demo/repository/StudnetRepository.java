package com.example.demo.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Student;

public interface StudnetRepository extends JpaRepository<Student, Long> {
	 List<Student> findByName(String name);

}
