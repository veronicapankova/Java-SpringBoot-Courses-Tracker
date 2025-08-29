package com.coursestracker.controllers;

import com.coursestracker.beans.Course;
import com.coursestracker.database.DatabaseAccess;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CourseController {

    @Autowired
    private DatabaseAccess da;

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("courseList", da.getCourses());
        return "secure/index";
    }

    @GetMapping("/secure/deleteCourses")
    public String deleteCourse(Model model){
        model.addAttribute("course", new Course());
        model.addAttribute("courseList", da.getCourses());
        return "/secure/admin/delete";
    }

    @PostMapping("/secure/deleteCourses")
    public String deleteCourse(Model model, @ModelAttribute Course course){
        da.deleteCourse(course.getCourseId());
        return "redirect:/";
    }

    @GetMapping("/updateCourses")
    public String updateCourse(Model model){
        model.addAttribute("courseList", da.getCourses());
        model.addAttribute("course", new Course());
        return "secure/update";
    }

    @PostMapping("/updateCourse")
    public String updateCourse(Model model, @RequestParam Long courseId,
                               @RequestParam Double price){
        da.updateCourse(courseId, price);
        return "redirect:/";
    }

    @GetMapping("/insertCourse")
    public String insertCourse(Model model){
        model.addAttribute("course", new Course());
        model.addAttribute("categories", da.getCourseCategories());
        return "secure/insert";
    }

    @PostMapping("/insertCourse")
    public String insertCourse(Model model, @ModelAttribute Course course){
        da.insertCourse(course);
        return "redirect:/";
    }

    @GetMapping("/permission-denied")
    public String permissionDenied() {
        return "/error/permission-denied";
    }
}
