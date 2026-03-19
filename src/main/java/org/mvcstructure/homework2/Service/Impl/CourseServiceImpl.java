package org.mvcstructure.homework2.Service.Impl;

import org.mvcstructure.homework2.Model.Entity.Course;
import org.mvcstructure.homework2.Model.Entity.Instructor;
import org.mvcstructure.homework2.Model.Request.CourseRequest;
import org.mvcstructure.homework2.Repository.CourseRepository;
import org.mvcstructure.homework2.Repository.InstructorRepository;
import org.mvcstructure.homework2.Service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseServiceImpl(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Course> getAllCourse(int page, int size) {
        if (page <= 0 || size <= 0) {
            page = 1;
            size = 10;
        }
        int offset = (page - 1) * size;
        return courseRepository.getAllCourse(offset, size);
    }

    @Override
    public Optional<Course> getCourseById(Long courseId) {
        return courseRepository.getCourseById(courseId);
    }

    @Override
    public int deleteCourseById(Long courseId) {
        return courseRepository.deleteCourseById(courseId);
    }

    @Override
    public Optional<Course> addCourse(CourseRequest request) {

        Optional<Instructor> instructor = instructorRepository.getInstructorById(request.getInstructorId());
        if (instructor.isPresent()) {
            return courseRepository.addCourse(request);
        }
        return Optional.empty();

    }

    @Override
    public Optional<Course> updateCourse(Long courseId, CourseRequest request) {
        Optional<Instructor> instructor = instructorRepository.getInstructorById(request.getInstructorId());
        Optional<Course> course = courseRepository.getCourseById(courseId);
        if (course.isEmpty()) {
            return null;
        }
        if (instructor.isPresent()) {
            return courseRepository.updateCourse(courseId, request);

        } else {
            return Optional.empty();
        }
    }
}
