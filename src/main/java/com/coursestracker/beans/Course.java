package com.coursestracker.beans;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Course {

    private Long courseId;
    private String courseTitle;
    private String courseCategory;
    private String instructor;
    private Double price;
    private Double hours;
    private String platform;
    private String description;
}
