package com.courseenrollemntsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.courseenrollemntsystem.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

}
