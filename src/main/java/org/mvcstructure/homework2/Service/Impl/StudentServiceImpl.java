package org.mvcstructure.homework2.Service.Impl;

import org.mvcstructure.homework2.Model.Entity.Course;
import org.mvcstructure.homework2.Model.Entity.Student;
import org.mvcstructure.homework2.Model.Request.StudentRequest;
import org.mvcstructure.homework2.Repository.CourseRepository;
import org.mvcstructure.homework2.Repository.StudentRepository;
import org.mvcstructure.homework2.Service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Student> getAllStudent(int page, int size) {
        if (page <= 0 || size <= 0) {
            page = 1;
            size = 10;
        }

        int offset = (page - 1) * size;
        return studentRepository.getAllStudent(offset, size);
    }

    @Override
    public Optional<Student> getStudentById(Long studentId) {
        return studentRepository.getStudentById(studentId);
    }

    @Override
    public Optional<Student> addSave(StudentRequest request) {

        boolean isStop = false;
        for (Long courseId : request.getCourseId()) {
            Optional<Course> course = courseRepository.getCourseById(courseId);
            if (course.isEmpty()) {
                isStop = true;
            }
        }
        if (isStop) {
            return Optional.empty();
        } else {
            Optional<Student> student = studentRepository.addStudent(request);

            for (Long courseId : request.getCourseId()
            ) {

                studentRepository.addStudentCourse(student.get().getStudentId(), courseId);
            }
            Optional<Student> studentReturn = studentRepository.getStudentById(student.get().getStudentId());
            return studentReturn;
        }

    }

    @Override
    public Optional<Student> updateStudent(Long studentId, StudentRequest request) {
        boolean isCourseExist = true;
        if (studentRepository.getStudentById(studentId).isEmpty()) {
            return null;
        }

        for (Long courseId : request.getCourseId()
        ) {
            if (courseRepository.getCourseById(courseId).isEmpty()) {
                isCourseExist = false;
            }

        }

        if (isCourseExist) {
            studentRepository.refreshStudentCourse(studentId);
            for (Long courseId : request.getCourseId()
            ) {
                studentRepository.addStudentCourse(studentId, courseId);
            }
            studentRepository.updateStudent(studentId, request);
            return studentRepository.getStudentById(studentId);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public int deleteStudentById(Long studentId) {
        return studentRepository.deleteStudentById(studentId);
    }
}
