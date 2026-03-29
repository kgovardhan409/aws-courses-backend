package com.aws.courses.aws_courses_backend.service;

import com.aws.courses.aws_courses_backend.dto.CourseRequest;
import com.aws.courses.aws_courses_backend.dto.CourseResponse;
import com.aws.courses.aws_courses_backend.model.Course;
import com.aws.courses.aws_courses_backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService{

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public CourseResponse addCourse(CourseRequest courseRequest) {
        Course course = Course.builder()
                .name(courseRequest.getName())
                .description(courseRequest.getDescription())
                .fee(courseRequest.getFee())
                .build();
        Course resp = courseRepository.save(course);
        System.out.println(resp);
        return CourseResponse.builder()
                .name(resp.getName())
                .description(resp.getDescription())
                .fee(resp.getFee())
                .id(resp.getId())
                .build();

    }
}
