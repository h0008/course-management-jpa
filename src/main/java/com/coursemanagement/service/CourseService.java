package com.coursemanagement.service;

import com.coursemanagement.dto.CourseResponseDTO;
import com.coursemanagement.dto.request.CourseCreateRequest;
import com.coursemanagement.entity.Course;
import com.coursemanagement.entity.Instructor;
import com.coursemanagement.exception.ResourceNotFoundException;
import com.coursemanagement.repository.CourseRepository;
import com.coursemanagement.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    public CourseResponseDTO findCourseById(Long id) {
        Course course = courseRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        return mapToResponseDTO(course);
    }

    public List<CourseResponseDTO> findAllCourses() {
        return courseRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }

    public CourseResponseDTO createCourse(CourseCreateRequest request) {
        Instructor instructor = instructorRepository.findById(request.getInstructorId())
            .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + request.getInstructorId()));
        
        Course course = new Course(request.getTitle(), request.getStatus(), instructor);
        Course savedCourse = courseRepository.save(course);
        return mapToResponseDTO(savedCourse);
    }

    public CourseResponseDTO updateCourse(Long id, CourseCreateRequest request) {
        Course course = courseRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        
        Instructor instructor = instructorRepository.findById(request.getInstructorId())
            .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + request.getInstructorId()));
        
        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);
        Course updatedCourse = courseRepository.save(course);
        return mapToResponseDTO(updatedCourse);
    }

    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        courseRepository.delete(course);
    }

    private CourseResponseDTO mapToResponseDTO(Course course) {
        return new CourseResponseDTO(course.getId(), course.getTitle(), course.getStatus(), course.getInstructor().getId());
    }
}
