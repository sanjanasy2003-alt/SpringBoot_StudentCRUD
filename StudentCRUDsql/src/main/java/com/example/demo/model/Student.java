package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity

public class Student {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	private double marks;
	
	public Student() {}
    
	public Student(Long id,String name,double marks) {
		this.id=id;
		this.name=name;
		this.marks=marks;
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	
}
