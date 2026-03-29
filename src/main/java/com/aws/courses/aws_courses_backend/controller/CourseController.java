package com.aws.courses.aws_courses_backend.controller;

import com.aws.courses.aws_courses_backend.dto.CourseRequest;
import com.aws.courses.aws_courses_backend.dto.CourseResponse;
import com.aws.courses.aws_courses_backend.model.Course;
import com.aws.courses.aws_courses_backend.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

@RestController
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/course")
    public CourseResponse addCourse(@RequestBody CourseRequest courseRequest){
        System.out.println(courseRequest);
        return courseService.addCourse(courseRequest);
    }

    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to AWS Courses!";
    }

}
