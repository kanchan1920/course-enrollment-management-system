package com.courseenrollemntsystem.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.courseenrollemntsystem.dao.CourseDao;
import com.courseenrollemntsystem.dao.EnrollmentDao;
import com.courseenrollemntsystem.dao.StudentDao;
import com.courseenrollemntsystem.dto.ResponseStructure;
import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Enrollment;
import com.courseenrollemntsystem.entity.Student;
import com.courseenrollemntsystem.exception.CourseNotFoundException;
import com.courseenrollemntsystem.exception.EnrollmentNotFoundException;
import com.courseenrollemntsystem.exception.IdNotFoundException;
import com.courseenrollemntsystem.exception.StudentIdNotFoundException;

@Service
public class EnrollmentService {

	@Autowired
	private EnrollmentDao enrollmentdao;
	
	@Autowired
	private StudentDao studentdao;
	
	@Autowired
	private CourseDao coursedao;

	//Add Enrollment
	public ResponseEntity<ResponseStructure<Enrollment>> addEnrollment(Enrollment enrollment,int studentId,int courseId) {
		ResponseStructure<Enrollment> s= new ResponseStructure<>();
		Optional<Student> optStudent= studentdao.findById(studentId); 
		Optional<Course> optCourse= coursedao.findById(courseId);    
		if(optCourse.isPresent() && optStudent.isPresent()) {
			enrollment.setCourse(optCourse.get()); 
			enrollment.setStudent(optStudent.get()); 
			//add Enrollment 
			Enrollment addenrollment= enrollmentdao.addEnrollment(enrollment);
			 s.setStatusCode(HttpStatus.CREATED.value());
			 s.setMessage("Enrollment Added Successfully");
			 s.setData(addenrollment);
			 return new ResponseEntity<ResponseStructure<Enrollment>>(s,HttpStatus.CREATED);
		}
		else {
			throw new IdNotFoundException();
		}
	}

	//Get All Enrollments
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getAllEnrollment() {
		List<Enrollment> enrollment = enrollmentdao.findAll();
	    ResponseStructure<List<Enrollment>> structure = new ResponseStructure<>();
	    structure.setStatusCode(HttpStatus.OK.value());
	    structure.setMessage("All Enrollment fetched successfully");
	    structure.setData(enrollment);
	    return new ResponseEntity<ResponseStructure<List<Enrollment>>>(structure, HttpStatus.OK);
	}

	//Get Enrollment By Id
	public ResponseEntity<ResponseStructure<Enrollment>> getEnrollmentById(int id) {
		Optional<Enrollment> opt = enrollmentdao.findById(id);
	    if (opt.isPresent()) {
	        ResponseStructure<Enrollment> res = new ResponseStructure<>();
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Enrollment found");
	        res.setData(opt.get());
	        return new ResponseEntity<ResponseStructure<Enrollment>>(res,HttpStatus.OK);
	    } else {
	        throw new EnrollmentNotFoundException();
	    }
	}

	//Update enrollment Date
	public ResponseEntity<ResponseStructure<Enrollment>> updateEnrollmentDate(Enrollment enrollment,int studentId,int courseId) {
		 ResponseStructure<Enrollment> s= new ResponseStructure<Enrollment>();
		 Optional<Enrollment> opt=enrollmentdao.findById(enrollment.getId());
		    Optional<Student> optStudent = studentdao.findById(studentId);
		    Optional<Course> optCourse = coursedao.findById(courseId);

		 if(opt.isPresent() && optStudent.isPresent() && optCourse.isPresent()) {
			 Enrollment existEnrollment = opt.get();
			 existEnrollment.setEnrolledDate(enrollment.getEnrolledDate());
		     existEnrollment.setStudent(optStudent.get());
		     existEnrollment.setCourse(optCourse.get());
			 Enrollment updatedenrollment= enrollmentdao.updateEnrollmentDate(existEnrollment);
			 s.setStatusCode(HttpStatus.OK.value());
			 s.setMessage("Updated");
			 s.setData(updatedenrollment);
			 return new ResponseEntity<ResponseStructure<Enrollment>>(s,HttpStatus.OK);
			 }
		 else {
			 throw new EnrollmentNotFoundException();
		 }
	}		 

	//Delete Enrollment
	public ResponseEntity<ResponseStructure<String>> deleteEnrollment(int id) {
		Optional<Enrollment> opt = enrollmentdao.findById(id);
		 ResponseStructure<String> response = new ResponseStructure<>();
		 if (opt.isPresent()) {
			 Enrollment exist = opt.get();
			 enrollmentdao.deleteById(id);  
		 	 response.setStatusCode(HttpStatus.OK.value());
		 	 response.setMessage("Success");
		 	 response.setData("Record deleted");  
		 	 return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		 } 
		 else {
			throw new EnrollmentNotFoundException();
		 	}
	}

	//Get Enrollment By Student Id
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentsByStudentId(int studentId) {
		ResponseStructure<List<Enrollment>> structure = new ResponseStructure<>();
		Optional<Student> optStudent = studentdao.findById(studentId);
		if (optStudent.isPresent()) {
			List<Enrollment> enrollments = enrollmentdao.getEnrollmentByStudentId(studentId);
			if (enrollments.isEmpty()) {
				throw new EnrollmentNotFoundException();
			}
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Enrollments fetched successfully");
			structure.setData(enrollments);
			return new ResponseEntity<>(structure, HttpStatus.OK);
		} else {
			throw new StudentIdNotFoundException();
		}
	}

	//Get Enrollment By Course Id
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentsByCourseId(int courseId) {
		ResponseStructure<List<Enrollment>> structure = new ResponseStructure<>();
		Optional<Course> optCourse = coursedao.findById(courseId);
		if (optCourse.isPresent()) {
			List<Enrollment> enrollments = enrollmentdao.getEnrollmentByCourseId(courseId);
			if (enrollments.isEmpty()) {
				throw new EnrollmentNotFoundException();
			}
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Enrollments fetched successfully");
			structure.setData(enrollments);
			return new ResponseEntity<>(structure, HttpStatus.OK);
		} else {
			throw new CourseNotFoundException();
		}
	}
}
