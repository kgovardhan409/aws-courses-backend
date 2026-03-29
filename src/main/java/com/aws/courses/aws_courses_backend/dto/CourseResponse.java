package com.aws.courses.aws_courses_backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourseResponse {
    private String name;
    private Long id;
    private Long fee;
    private String description;
}
