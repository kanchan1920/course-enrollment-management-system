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
import com.courseenrollemntsystem.entity.Instructor;
import com.courseenrollemntsystem.entity.Student;
import com.courseenrollemntsystem.repository.InstructorRepository;
import com.courseenrollemntsystem.service.InstructorService;

@RestController
@RequestMapping("/instructor")
public class InstructorController {

	@Autowired
	private InstructorService instructorservice;
	
	@Autowired
	private InstructorRepository instructorrepo;
	
	//Adding Instructor
	@PostMapping
	public ResponseEntity<ResponseStructure<Instructor>> addInstructor(@RequestBody Instructor instructor){
		return instructorservice.addInstructor(instructor);
	}
	
	//Get All the Instructor
	@GetMapping
	public  ResponseEntity<ResponseStructure<List<Instructor>>> getAllInstructor() {
		return instructorservice.getAllInstructor();
	}
	
	//Get Instructor By Id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Instructor>> getInstructorById(@PathVariable int id) {
		return instructorservice.getInstructorById(id);
	}
	
	//Update Instructor
	@PutMapping
	public ResponseEntity<ResponseStructure<Instructor>> updateInstructor(@RequestBody Instructor instructor) {
		return instructorservice.updateInstructor(instructor);
	}
	
	//Delete Instructor
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteInstructor(@PathVariable int id) {
		return instructorservice.deleteInstructor(id);
	}
	
	//Get Student By Instructor Id
	@GetMapping("/student/{instructorId}")
	public ResponseEntity<ResponseStructure<List<Student>>> getStudentByInstructorId(@PathVariable int instructorId) {
	    return instructorservice.getStudentByInstructorId(instructorId);
	}
}
