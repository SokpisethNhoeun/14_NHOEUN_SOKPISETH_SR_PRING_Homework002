package org.mvcstructure.homework2.Service;

import org.mvcstructure.homework2.Model.Entity.Course;
import org.mvcstructure.homework2.Model.Request.CourseRequest;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    List<Course> getAllCourse(int page, int size);

    Optional<Course> getCourseById(Long courseId);

    int deleteCourseById(Long courseId);

    Optional<Course> addCourse(CourseRequest request);

    Optional<Course> updateCourse(Long courseId, CourseRequest request);
}
