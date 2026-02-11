package com.addressbook.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.addressbook.demo.repository.StudentRepository;
import com.addressbook.demo.studentApi.copy.Student_table;

@RestController
@RequestMapping("/addressbook")
public class StudentController {
	
	@Autowired
	StudentRepository repo;
	
	@GetMapping("/student")
	public List<Student_table> getallStudents(){
		List<Student_table> students = repo.findAll();
		return students;
	}

	@GetMapping("/student/{id}")
	public Student_table getStudentByID(@PathVariable int id) {
		Student_table stdID = repo.findById(id).get();
		return stdID;
	}
	
	@PostMapping("/student/add")
	public void addStudent(@RequestBody Student_table student) {
		repo.save(student);
	}
	
	@PutMapping("/student/update/{id}")
	public void updateStudent(@PathVariable int id) {
		Optional<Student_table> data = repo.findById(id);
		if(data.isPresent()) {
			
		}
	}
	
	@DeleteMapping("/student/delete/{id}")
	public void delStudent(@PathVariable int id) {
		repo.deleteById(id);
	}
	
}
