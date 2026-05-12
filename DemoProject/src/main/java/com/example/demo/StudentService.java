package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	@Autowired
	StudentRepo repo;
	Student fetchDataById(int id) {
		return repo.findById(id).orElse(null);
	}
	List<Student>fetchAllData(){
		return repo.findAll();
	}
	
	//add newData
	
	public String addNew(Student student) {
		repo.save(student);
		return "Student Added!!!!";
				
	}
}
