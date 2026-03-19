package org.mvcstructure.homework2.Controller;

import org.mvcstructure.homework2.Model.Entity.Course;
import org.mvcstructure.homework2.Model.Request.CourseRequest;
import org.mvcstructure.homework2.Model.Response.ApiResponse;
import org.mvcstructure.homework2.Service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size) {
        List<Course> courses = courseService.getAllCourse(page, size);
        ApiResponse<List<Course>> response = ApiResponse.<List<Course>>builder().success(true).httpStatus(HttpStatus.OK).message("Courses fetched successfully").payload(courses).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Optional<Course>>> getCourseById(@PathVariable("course-id") Long courseId) {
        Optional<Course> course = courseService.getCourseById(courseId);
        if (course.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Course>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No courses found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        ApiResponse<Optional<Course>> response = ApiResponse.<Optional<Course>>builder().success(true).httpStatus(HttpStatus.OK).message("Course fetched successfully").payload(course).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourseById(@PathVariable("course-id") Long courseId) {
        int course = courseService.deleteCourseById(courseId);
        if (course <= 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Course>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No courses found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.<Course>builder().success(true).httpStatus(HttpStatus.OK).message("Course deleted successfully").payload(null).timestamp(LocalDateTime.now().toString()).build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Optional<Course>>> addCourse(@RequestBody CourseRequest request) {
        Optional<Course> course = courseService.addCourse(request);
        if (course.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Course>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No instructor found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        ApiResponse<Optional<Course>> response = ApiResponse.<Optional<Course>>builder().success(true).httpStatus(HttpStatus.CREATED).message("Course created successfully").payload(course).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);

    }


    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Optional<Course>>> updateCourse(@PathVariable("course-id") Long courseId , @RequestBody CourseRequest request) {
        Optional<Course> course = courseService.updateCourse(courseId,request);
        if(course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Course>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No Course found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        else if (course.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Course>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No instructor found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }

        ApiResponse<Optional<Course>> response = ApiResponse.<Optional<Course>>builder().success(true).httpStatus(HttpStatus.OK).message("Course updated successfully").payload(course).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);

    }

}


