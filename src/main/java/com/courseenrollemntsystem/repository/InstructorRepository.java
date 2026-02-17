package com.courseenrollemntsystem.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Instructor;
import com.courseenrollemntsystem.entity.Student;

public interface InstructorRepository extends JpaRepository<Instructor, Integer> {
	
	//Get Courses By Instructor id
	@Query("SELECT c FROM Course c WHERE c.instructor.id =:instructorId")
	List<Course> findCoursesByInstructorId(@Param("instructorId") int instructorId);

	//Get Student By Instructor id
	@Query("SELECT DISTINCT s FROM Enrollment e JOIN e.student s WHERE e.course.instructor.id =:instructorId")
	List<Student> findStudentByInstructorId(@Param("instructorId") int instructorId);
}
