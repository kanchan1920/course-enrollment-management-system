package com.courseenrollemntsystem.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.courseenrollemntsystem.dto.ResponseStructure;
import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Student;
import com.courseenrollemntsystem.repository.StudentRepository;
import com.courseenrollemntsystem.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentService studentservice;
	
	@Autowired
	private StudentRepository studentrepo;
	
	//Adding Student
	@PostMapping
	public ResponseEntity<ResponseStructure<Student>> addStudent(@RequestBody Student student){
		return studentservice.addStudent(student);
	}
	
	//Get All the Student
	@GetMapping
	public  ResponseEntity<ResponseStructure<List<Student>>> getAllStudent() {
		return studentservice.getAllStudent();
	}
	
	//Get Student By Id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Student>> getStudentById(@PathVariable int id) {
		return studentservice.getStudentById(id);
	}
	
	//Update Student
	@PutMapping
	public ResponseEntity<ResponseStructure<Student>> updateStudent(@RequestBody Student student) {
		return studentservice.updateStudent(student);
	}
	
	//Delete Student
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteStudent(@PathVariable int id) {
		return studentservice.deleteStudent(id);
	}
	
	//Get Course By Student Id
	@GetMapping("/courses/{studentId}")
	public ResponseEntity<ResponseStructure<List<Course>>> getCoursesByStudentId(@PathVariable int studentId) {
	    return studentservice.getCoursesByStudentId(studentId);
	}
}
