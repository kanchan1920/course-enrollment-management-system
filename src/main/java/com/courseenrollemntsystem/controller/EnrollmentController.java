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
import com.courseenrollemntsystem.entity.Enrollment;
import com.courseenrollemntsystem.repository.EnrollmentRepository;
import com.courseenrollemntsystem.service.EnrollmentService;

@RestController
@RequestMapping("/enrollment")
public class EnrollmentController {

	@Autowired
	private EnrollmentService enrollmentservice;
	
	@Autowired
	private EnrollmentRepository enrollmentrepo;
	
	//Adding Enrollment
	@PostMapping("/{studentId}/{courseId}")
	public ResponseEntity<ResponseStructure<Enrollment>> addEnrollment(@RequestBody Enrollment enrollment,@PathVariable int studentId,@PathVariable int courseId){
		return enrollmentservice.addEnrollment(enrollment,studentId,courseId);
	}
	
	//Get All Enrollment
	@GetMapping
	public  ResponseEntity<ResponseStructure<List<Enrollment>>> getAllEnrollment() {
		return enrollmentservice.getAllEnrollment();
	}
	
	//Get Enrollment By Id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Enrollment>> getEnrollmentById(@PathVariable int id) {
		return enrollmentservice.getEnrollmentById(id);
	}
	
	//Update EnrollmentDate
	@PutMapping("/{studentId}/{courseId}")
	public ResponseEntity<ResponseStructure<Enrollment>> updateEnrollmentDate(@RequestBody Enrollment enrollment,@PathVariable int studentId,@PathVariable int courseId) {
		return enrollmentservice.updateEnrollmentDate(enrollment,studentId,courseId);
	}
	
	//Delete Enrollment
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteEnrollment(@PathVariable int id) {
		return enrollmentservice.deleteEnrollment(id);
	}
	
	//Get Enrollment By Student Id
	@GetMapping("/enrollments/{studentId}")
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentsByStudentId(@PathVariable int studentId) {
	    return enrollmentservice.getEnrollmentsByStudentId(studentId);
	}
	
	//Get Enrollment By Course Id
	@GetMapping("/enrollments/course/{courseId}")
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentsByCourseId(@PathVariable int courseId) {
	    return enrollmentservice.getEnrollmentsByCourseId(courseId);
	}
}
