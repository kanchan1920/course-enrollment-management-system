package com.courseenrollemntsystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Instructor;
import com.courseenrollemntsystem.entity.Student;
import com.courseenrollemntsystem.repository.InstructorRepository;

@Repository
public class InstructorDao {
	
	@Autowired
	private InstructorRepository instructorrepo;

	//Add Instructor
	public Instructor addInstructor(Instructor instructor) {
		return instructorrepo.save(instructor);
	}

	//Get All Instructor
	public List<Instructor> findAll() {
		return instructorrepo.findAll();
	}
	
	//Get Instructor By Id
	public Optional<Instructor> findById(int id) {
		return instructorrepo.findById(id);
	}

	//Update Instructor
	public Instructor updateInstructor(Instructor instructor) {
		return instructorrepo.save(instructor);
	}

	//Delete Instructor
	public Instructor deleteById(int id) {
		Optional<Instructor> opt = instructorrepo.findById(id);
	    if (opt.isPresent()) {
	        Instructor instructor = opt.get();
	        instructorrepo.delete(instructor); 
	        return instructor;
	    } else {
	        return null;
	    }
	}

	//Get Courses By Instructor Id
	public List<Course> getCoursesByInstructorId(int instructorId) {
		return instructorrepo.findCoursesByInstructorId(instructorId);
	}

	//Get Student By Instructor Id
	public List<Student> getStudentByInstructorId(int instructorId) {
	        return instructorrepo.findStudentByInstructorId(instructorId);
	}

}
