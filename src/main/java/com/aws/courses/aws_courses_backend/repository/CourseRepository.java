package com.aws.courses.aws_courses_backend.repository;

import com.aws.courses.aws_courses_backend.dto.CourseRequest;
import com.aws.courses.aws_courses_backend.dto.CourseResponse;
import com.aws.courses.aws_courses_backend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

}
