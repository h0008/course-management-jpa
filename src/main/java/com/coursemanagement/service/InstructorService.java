package com.coursemanagement.service;

import com.coursemanagement.dto.InstructorResponseDTO;
import com.coursemanagement.dto.request.InstructorCreateRequest;
import com.coursemanagement.entity.Instructor;
import com.coursemanagement.exception.ResourceNotFoundException;
import com.coursemanagement.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InstructorService {
    @Autowired
    private InstructorRepository instructorRepository;

    public InstructorResponseDTO findInstructorById(Long id) {
        Instructor instructor = instructorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        return mapToResponseDTO(instructor);
    }

    public List<InstructorResponseDTO> findAllInstructors() {
        return instructorRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }

    public InstructorResponseDTO createInstructor(InstructorCreateRequest request) {
        Instructor instructor = new Instructor(request.getName(), request.getEmail());
        Instructor savedInstructor = instructorRepository.save(instructor);
        return mapToResponseDTO(savedInstructor);
    }

    public InstructorResponseDTO updateInstructor(Long id, InstructorCreateRequest request) {
        Instructor instructor = instructorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        instructor.setName(request.getName());
        instructor.setEmail(request.getEmail());
        Instructor updatedInstructor = instructorRepository.save(instructor);
        return mapToResponseDTO(updatedInstructor);
    }

    public void deleteInstructor(Long id) {
        Instructor instructor = instructorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        instructorRepository.delete(instructor);
    }

    private InstructorResponseDTO mapToResponseDTO(Instructor instructor) {
        return new InstructorResponseDTO(instructor.getId(), instructor.getName(), instructor.getEmail());
    }
}
