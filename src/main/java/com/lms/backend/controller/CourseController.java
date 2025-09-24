package com.lms.backend.controller;

import com.lms.backend.entity.Course;
import com.lms.backend.entity.User;
import com.lms.backend.service.CourseService;
import com.lms.backend.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;
    private final UserService userService; // 🔹 To fetch instructor details

    public CourseController(CourseService courseService, UserService userService) {
        this.courseService = courseService;
        this.userService = userService;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @PostMapping
    public Course createCourse(@RequestBody Course course, Authentication authentication) {
        // 🔹 Get the logged-in user’s email from Authentication object
        String email = authentication.getName();

        // 🔹 Fetch user from DB
        User instructor = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔹 Auto-set the instructor
        course.setInstructor(instructor);

        return courseService.createCourse(course);
    }
}
