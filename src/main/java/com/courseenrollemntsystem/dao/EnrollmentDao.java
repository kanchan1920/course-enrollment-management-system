package com.courseenrollemntsystem.dao;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.courseenrollemntsystem.entity.Enrollment;
import com.courseenrollemntsystem.repository.EnrollmentRepository;

@Repository
public class EnrollmentDao {

	@Autowired
	private EnrollmentRepository enrollmentrepo;

	//Add Enrollment
	public Enrollment addEnrollment(Enrollment enrollment) {
		return enrollmentrepo.save(enrollment);
	}

	//Get All Enrollment
	public List<Enrollment> findAll() {
		return enrollmentrepo.findAll();
	}

	//Get Enrollment By Id
	public Optional<Enrollment> findById(int id) {
		return enrollmentrepo.findById(id);
	}

	//Update EnrollmentDate
	public Enrollment updateEnrollmentDate(Enrollment enrollment) {
		return enrollmentrepo.save(enrollment);
	}

	//Delete Enrollment
	public Enrollment deleteById(int id) {
		Optional<Enrollment> opt = enrollmentrepo.findById(id);
	    if (opt.isPresent()) {
	        Enrollment enrollment = opt.get();
	        enrollmentrepo.delete(enrollment); 
	        return enrollment;
	    } else {
	        return null;
	    }
		
	}

	//Get Enrollment By Student Id
	public List<Enrollment> getEnrollmentByStudentId(int studentId) {
		return enrollmentrepo.findEnrollmentByStudentId(studentId);
	}

	//Get Enrollment By Course Id
	public List<Enrollment> getEnrollmentByCourseId(int courseId) {
		return enrollmentrepo.findEnrollmentByCourseId(courseId);
	}
}
