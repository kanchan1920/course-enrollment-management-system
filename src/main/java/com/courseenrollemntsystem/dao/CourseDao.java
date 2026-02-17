package com.courseenrollemntsystem.dao;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.repository.CourseRepository;

@Repository
public class CourseDao {

	@Autowired
	private CourseRepository courserepo;
	
	//Adding Course
	public Course addCourse(Course course) {
		return courserepo.save(course);
	}

	//Get all course
	public List<Course> findAll() {
		return courserepo.findAll();
	}

	//Find Course By Id
	public Optional<Course> findById(int id) {
		return courserepo.findById(id);
	}

	//Update Course
	public Course updateCourse(Course course) {
		return courserepo.save(course);
	}

	//Delete Course
	public Course deleteById(int id) {
		Optional<Course> opt = courserepo.findById(id);
	    if (opt.isPresent()) {
	        Course course = opt.get();
	        courserepo.delete(course); 
	        return course;
	    } else {
	        return null;
	    }
	}
}
