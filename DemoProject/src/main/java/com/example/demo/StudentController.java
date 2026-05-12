package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
//@RequestMapping("/Student")
public class StudentController {
 @Autowired
 StudentService service;
 @GetMapping("/getdata/{id}/{name}")
 Student getStudentDataById(@PathVariable Integer id,@PathVariable String  name ) {
	 return service.fetchDataById(id);
	 
 } 

@GetMapping("/getalldata")
	List <Student>getAll(){
		 return service.fetchAllData();
 }



@PostMapping("/addnewstudent")
public String addNewData(@RequestBody Student s) {
    return service.addNew(s);
}
}
