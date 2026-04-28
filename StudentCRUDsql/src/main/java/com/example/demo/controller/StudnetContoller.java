package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudnetContoller {
	
	@Autowired
	
	StudentService ss;
	
	@PostMapping("/student")
	public Student addStud(@RequestBody Student s) {
		return ss.saveStud(s);
	}
	
	@GetMapping("/getstudent")
	public List <Student> getStud(){
		return ss.getAllStud();
	}
	
	@GetMapping("/updatestudent")
	public Student updateStudnet(@RequestBody Student s) {
		return ss.updateStud(s);
	}
	
	@GetMapping("/deleteStudent/{id}")
	public String delStud(@PathVariable Long id) {
		ss.deleteStud(id);
		return "Studnet Deleted Successfully";
	}

}
