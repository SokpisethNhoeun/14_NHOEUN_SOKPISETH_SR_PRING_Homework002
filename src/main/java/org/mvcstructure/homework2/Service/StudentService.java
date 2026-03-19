package org.mvcstructure.homework2.Service;

import org.mvcstructure.homework2.Model.Entity.Student;
import org.mvcstructure.homework2.Model.Request.StudentRequest;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<Student> getAllStudent(int page, int size);

    Optional<Student> getStudentById(Long studentId);

    Optional<Student> addSave(StudentRequest request);

    Optional<Student> updateStudent(Long studentId, StudentRequest request);

    int deleteStudentById(Long studentId);
}
