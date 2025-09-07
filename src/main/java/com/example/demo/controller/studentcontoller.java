package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repository.studentrepository;

@RestController
public class studentcontoller {
	
	@Autowired
	studentrepository repo;
	
	@Autowired
	Student stu;
	
	@GetMapping("students")
	public List<Student>getAllStudents(){
		List<Student>students=repo.findAll();
		return students;
	}
	
	@GetMapping("students/{id}")
	public Student studentid(@PathVariable int id) {
		Student st=repo.findById(id).get();
		return st;
	}
	
	@PostMapping("createstudent")
	public void createStudent(@RequestBody Student stu) {
		//stu.setName("king");
		//stu.setBranch("ecm");
		//stu.setPercentage(95);
		repo.save(stu);
	}
	@PutMapping("update/{id}")
	public Student updatestudents(@PathVariable int id) {
		Student student= repo.findById(id).get();
		student.setName("queen");
		student.setPercentage(97);
		student.setBranch("CSE");
		repo.save(student);
		return student;
	}
	@DeleteMapping("delete/{id}")
	public void deletestudents(@PathVariable int id) {
		//Student stu=repo.findById(id).get();
		//repo.delete(stu);
		repo.deleteById(id);
	}
	
	
	
}
