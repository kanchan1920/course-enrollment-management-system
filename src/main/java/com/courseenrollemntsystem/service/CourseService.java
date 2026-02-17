package com.courseenrollemntsystem.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.courseenrollemntsystem.dao.CourseDao;
import com.courseenrollemntsystem.dao.InstructorDao;
import com.courseenrollemntsystem.dto.ResponseStructure;
import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Instructor;
import com.courseenrollemntsystem.entity.Student;
import com.courseenrollemntsystem.exception.CourseNotFoundException;
import com.courseenrollemntsystem.exception.IdNotFoundException;
import com.courseenrollemntsystem.exception.InstructorIdNotFoundException;

@Service
public class CourseService {

	@Autowired
	private CourseDao coursedao;
	
	@Autowired
	private InstructorDao instructordao;
	
	//Adding Course
	public ResponseEntity<ResponseStructure<Course>> addCourse(Course course,int instructorId) {
		ResponseStructure<Course> s= new ResponseStructure<Course>();
		Optional<Instructor> optInstructor= instructordao.findById(instructorId);
		if(optInstructor.isPresent()) {
			course.setInstructor(optInstructor.get());
			Course addcourse= coursedao.addCourse(course);
			s.setStatusCode(HttpStatus.CREATED.value());
			s.setMessage("Course Added Successfully");
			s.setData(addcourse);
			 return new ResponseEntity<ResponseStructure<Course>>(s,HttpStatus.CREATED);
		}
		else {
			throw new InstructorIdNotFoundException();
		}
	}

	//Get All Course
	public ResponseEntity<ResponseStructure<List<Course>>> getAllCourse() {
		List<Course> courses = coursedao.findAll();
	    ResponseStructure<List<Course>> structure = new ResponseStructure<>();
	    structure.setStatusCode(HttpStatus.OK.value());
	    structure.setMessage("All Courses fetched successfully");
	    structure.setData(courses);
	    return new ResponseEntity<ResponseStructure<List<Course>>>(structure, HttpStatus.OK);
	}

	//Get Course By id
	public ResponseEntity<ResponseStructure<Course>> getCourseById(int id) {
		 Optional<Course> opt = coursedao.findById(id);
		 ResponseStructure<Course> res = new ResponseStructure<>();
		    if (opt.isPresent()) {
		        res.setStatusCode(HttpStatus.OK.value());
		        res.setMessage("Course found");
		        res.setData(opt.get());
		        return new ResponseEntity<ResponseStructure<Course>>(res,HttpStatus.OK);
		    } else {
		    	throw new CourseNotFoundException();
		    }
	}

	//Update Course
	public ResponseEntity<ResponseStructure<Course>> updateCourse(Course course,int instructorId) {
		 ResponseStructure<Course> s= new ResponseStructure<Course>();
		 Optional<Course> optCourse=coursedao.findById(course.getId());
		 if(optCourse.isPresent()) {
			 Optional<Instructor> optInstructor = instructordao.findById(instructorId);
		        if (optInstructor.isPresent()) {
		            // Set new instructor
		            course.setInstructor(optInstructor.get());
			 Course updatedcourse= coursedao.updateCourse(course);
			 s.setStatusCode(HttpStatus.OK.value());
			 s.setMessage("Updated");
			 s.setData(updatedcourse);
			 return new ResponseEntity<ResponseStructure<Course>>(s,HttpStatus.OK);
		 }
		        else {
		        	throw new InstructorIdNotFoundException();
		        }
		 }
		 else {
			 throw new CourseNotFoundException();
		 }
	}

	//Delete Course
	public ResponseEntity<ResponseStructure<String>> deleteCourse(int id) {
		 Optional<Course> opt = coursedao.findById(id);
		    ResponseStructure<String> response = new ResponseStructure<>();
		    if (opt.isPresent()) {
		        Course exist = opt.get();
		        coursedao.deleteById(id);  
		        response.setStatusCode(HttpStatus.OK.value());
		        response.setMessage("Success");
		        response.setData("Record deleted");  
		        return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		    } else {
		    	throw new CourseNotFoundException();
		    }
	}

	//Get Course By Instructor Id
	public ResponseEntity<ResponseStructure<List<Course>>> getCoursesByInstructorId(int instructorId) {
		ResponseStructure<List<Course>> structure = new ResponseStructure<>();
		Optional<Instructor> optInstructor = instructordao.findById(instructorId);
		if (optInstructor.isPresent()) {
			List<Course> courses = instructordao.getCoursesByInstructorId(instructorId);
			if (courses.isEmpty()) {
				throw new CourseNotFoundException();
			}
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Courses fetched successfully");
			structure.setData(courses);
			return new ResponseEntity<>(structure, HttpStatus.OK);
			}
		else {
			throw new InstructorIdNotFoundException();
		}
	}

}
