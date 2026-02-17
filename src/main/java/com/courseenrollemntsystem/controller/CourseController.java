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
import com.courseenrollemntsystem.repository.CourseRepository;
import com.courseenrollemntsystem.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {

	@Autowired
	private CourseService courseservice;
	
	@Autowired
	private CourseRepository courserepo;
	
	//Adding Course
	@PostMapping("/{instructorId}")
	public ResponseEntity<ResponseStructure<Course>> addCourse(@RequestBody Course course,@PathVariable int instructorId){
		return courseservice.addCourse(course,instructorId);
	}
	
	//Get All the course
	@GetMapping
	public  ResponseEntity<ResponseStructure<List<Course>>> getAllCourse() {
		return courseservice.getAllCourse();
	}
	
	//Get Course By Id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Course>> getCourseById(@PathVariable int id) {
		return courseservice.getCourseById(id);
	}
	
	//Update Course
	@PutMapping("/{instructorId}")
	public ResponseEntity<ResponseStructure<Course>> updateCourse(@RequestBody Course course,@PathVariable int instructorId) {
		return courseservice.updateCourse(course,instructorId);
	}
	
	//Delete Course
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteCourse(@PathVariable int id) {
		return courseservice.deleteCourse(id);
	}
	
	//GetCourse By instructor id
	@GetMapping("/instructor/{instructorId}")
	public ResponseEntity<ResponseStructure<List<Course>>> getCoursesByInstructorId(@PathVariable int instructorId) {
	    return courseservice.getCoursesByInstructorId(instructorId);
	}
}
