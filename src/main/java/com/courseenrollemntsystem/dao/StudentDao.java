package com.courseenrollemntsystem.dao;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Student;
import com.courseenrollemntsystem.repository.StudentRepository;

@Repository
public class StudentDao {

	@Autowired
	private StudentRepository studentrepo;
	
	//Add Student
	public Student addStudent(Student student) {
		return studentrepo.save(student);
	}

	//Get All Student
	public List<Student> findAll() {
		return studentrepo.findAll();
	}

	//Get Student By Id
	public Optional<Student> findById(int id) {
		return studentrepo.findById(id);
	}

	//Update Student
	public Student updateStudent(Student student) {
		return studentrepo.save(student);
	}

	//Delete Student
	public Student deleteById(int id) {
		Optional<Student> opt = studentrepo.findById(id);
	    if (opt.isPresent()) {
	        Student student = opt.get();
	        studentrepo.delete(student); 
	        return student;
	    } else {
	        return null;
	    }
	}

	//Get Course By Student Id
	 public List<Course> getCoursesByStudentId(int studentId) {
	        return studentrepo.findCourseByStudentId(studentId);
	    }
}
