package com.aws.courses.aws_courses_backend.service;

import com.aws.courses.aws_courses_backend.dto.CourseRequest;
import com.aws.courses.aws_courses_backend.dto.CourseResponse;
import com.aws.courses.aws_courses_backend.model.Course;
import org.springframework.stereotype.Service;

public interface CourseService {
    public CourseResponse addCourse(CourseRequest courseRequest);
}
