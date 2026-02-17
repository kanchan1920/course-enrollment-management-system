package com.courseenrollemntsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.courseenrollemntsystem.entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer>{

	//Get Enrollment By Student Id
	@Query("SELECT e FROM Enrollment e WHERE e.student.id =:studentId")
	List<Enrollment> findEnrollmentByStudentId(@Param("studentId") int studentId);

	//Get Enrollment By Course Id
	@Query("SELECT e FROM Enrollment e WHERE e.course.id =:courseId")
	List<Enrollment> findEnrollmentByCourseId(@Param("courseId") int courseId);


}
