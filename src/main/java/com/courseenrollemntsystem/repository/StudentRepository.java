package com.courseenrollemntsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

	//Get Course By Student Id
	@Query("SELECT e.course FROM Enrollment e WHERE e.student.id =:studentId")
	List<Course> findCourseByStudentId(@Param("studentId") int studentId);

	
}
