package org.mvcstructure.homework2.Service.Impl;

import org.mvcstructure.homework2.Model.Entity.Instructor;
import org.mvcstructure.homework2.Model.Request.InstructorRequest;
import org.mvcstructure.homework2.Repository.InstructorRepository;
import org.mvcstructure.homework2.Service.InstructorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepository instructorRepository;

    public InstructorServiceImpl(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Instructor> getAllInstructor(int page, int size) {
        if(page <= 0 || size <= 0){
            page = 1;
            size = 10;
        }
        int offset = (page - 1) * size;
        return instructorRepository.getAllInstructor(offset,size);
    }

    @Override
    public Optional<Instructor> getInstructorById(Long instructorId) {
        return instructorRepository.getInstructorById(instructorId);
    }

    @Override
    public Instructor addInstructor(InstructorRequest request) {
        return instructorRepository.addInstructor(request);
    }

    @Override
    public int deleteInstructorById(Long instructorId) {
        return instructorRepository.deleteInstructorById(instructorId);
    }

    @Override
    public Optional<Instructor> updateInstructor(Long instructorId, InstructorRequest request) {
        return instructorRepository.updateInstructor(instructorId,request);
    }
}
