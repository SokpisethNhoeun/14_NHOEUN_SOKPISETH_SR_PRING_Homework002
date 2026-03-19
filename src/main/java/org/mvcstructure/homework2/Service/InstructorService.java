package org.mvcstructure.homework2.Service;

import org.mvcstructure.homework2.Model.Entity.Instructor;
import org.mvcstructure.homework2.Model.Request.InstructorRequest;

import java.util.List;
import java.util.Optional;

public interface InstructorService {
    List<Instructor> getAllInstructor(int page, int size);

    Optional<Instructor> getInstructorById(Long instructorId);

    Instructor addInstructor(InstructorRequest request);
    int deleteInstructorById(Long instructorId);

    Optional<Instructor> updateInstructor(Long instructorId, InstructorRequest request);
}
