package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;
import com.example.demo.repository.StudnetRepository;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	private final StudnetRepository repository;
	
	public StudentController(StudnetRepository repository) 
	{
		this.repository=repository;
	}
	
	@PostMapping
	public Student createStudent(@RequestBody Student s) {
		return repository.save(s);
	}
	@GetMapping
	public List<Student> getAllStudent(){
		return repository.findAll();
	}
	
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable Long id) {
		return repository.findById(id).orElse(null);
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Student> updateStudnet(@PathVariable Long id, @RequestBody Student newStudent){
		return repository.findById(id).map(existingStudent ->{
			existingStudent.setName(newStudent.getName());
			existingStudent.setCourse(newStudent.getCourse());
			Student updated=repository.save(existingStudent);
			return ResponseEntity.ok(updated);
		})
				.orElse(ResponseEntity.notFound().build());
	}
	
	@DeleteMapping("/{id}")
	public void deleteStudent(@PathVariable Long id) {
		 repository.deleteById(id);
		
	}
	
	// Search students by name
    @GetMapping("/search")
    public List<Student> getStudentsByName(@RequestParam String name) {
        return repository.findByName(name);
    }
	
	

}
