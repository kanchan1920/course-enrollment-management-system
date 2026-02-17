package com.courseenrollemntsystem.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.courseenrollemntsystem.dao.StudentDao;
import com.courseenrollemntsystem.dto.ResponseStructure;
import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Student;
import com.courseenrollemntsystem.exception.CourseNotFoundException;
import com.courseenrollemntsystem.exception.IdNotFoundException;
import com.courseenrollemntsystem.exception.StudentIdNotFoundException;

@Service
public class StudentService {

	@Autowired
	private StudentDao studentdao;

	// Adding Student
	public ResponseEntity<ResponseStructure<Student>> addStudent(Student student) {
		Student addstudent = studentdao.addStudent(student);
		ResponseStructure<Student> s = new ResponseStructure<Student>();
		s.setStatusCode(HttpStatus.CREATED.value());
		s.setMessage("Student Added Successfully");
		s.setData(addstudent);
		return new ResponseEntity<ResponseStructure<Student>>(s, HttpStatus.CREATED);
	}

	// Getting All Student
	public ResponseEntity<ResponseStructure<List<Student>>> getAllStudent() {
		List<Student> students = studentdao.findAll();
		ResponseStructure<List<Student>> structure = new ResponseStructure<>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Students fetched successfully");
		structure.setData(students);
		return new ResponseEntity<ResponseStructure<List<Student>>>(structure, HttpStatus.OK);
	}

	// Getting Student By Id
	public ResponseEntity<ResponseStructure<Student>> getStudentById(int id) {
		Optional<Student> opt = studentdao.findById(id);
		ResponseStructure<Student> res = new ResponseStructure<>();
		if (opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Student found");
			res.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Student>>(res, HttpStatus.OK);
		} else {
			throw new IdNotFoundException();
		}
	}

	// Update Student
	public ResponseEntity<ResponseStructure<Student>> updateStudent(Student student) {
		ResponseStructure<Student> s = new ResponseStructure<Student>();
		Optional<Student> optStudent=studentdao.findById(student.getId());
		if(optStudent.isPresent()) {
			Student updatedstudent = studentdao.updateStudent(student);
			s.setStatusCode(HttpStatus.OK.value());
			s.setMessage("Updated");
			s.setData(updatedstudent);
			return new ResponseEntity<ResponseStructure<Student>>(s, HttpStatus.OK);
		}
		else {
			throw new StudentIdNotFoundException();
		}
	}

	// Delete Student
	public ResponseEntity<ResponseStructure<String>> deleteStudent(int id) {
		Optional<Student> opt = studentdao.findById(id);
		ResponseStructure<String> response = new ResponseStructure<>();
		if (opt.isPresent()) {
			Student exist = opt.get();
			studentdao.deleteById(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Success");
			response.setData("Record deleted");
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else {
			throw new StudentIdNotFoundException();
		}
	}

	// Get Course By Student Id
	public ResponseEntity<ResponseStructure<List<Course>>> getCoursesByStudentId(int studentId) {
		ResponseStructure<List<Course>> structure = new ResponseStructure<>();
		Optional<Student> optStudent = studentdao.findById(studentId);
		if (optStudent.isPresent()) {
			List<Course> courses = studentdao.getCoursesByStudentId(studentId);
			if (courses.isEmpty()) {
				throw new CourseNotFoundException();
			}
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Courses fetched successfully");
			structure.setData(courses);
			return new ResponseEntity<>(structure, HttpStatus.OK);
		} else {
			throw new StudentIdNotFoundException();
		}

	}

}
