package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentInterface;

@Service
public class StudentService {
 @Autowired

  StudentInterface st;
 
  public Student saveStud(Student s) {
	return st.save(s);  
  }
  
  public List <Student> getAllStud(){
	  return st.findAll();
  }
  
  public Student updateStud(Student s) {
	  return st.save(s);
  }
  
  public void deleteStud(Long id) {
	  st.deleteById(id);
  }
}
