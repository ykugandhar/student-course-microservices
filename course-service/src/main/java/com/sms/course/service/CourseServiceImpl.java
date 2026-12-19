package com.sms.course.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sms.course.dto.CourseRequestDTO;
import com.sms.course.dto.CourseResponseDTO;
import com.sms.course.entity.Course;
import com.sms.course.exception.CourseNotFoundException;
import com.sms.course.exception.DuplicateCourseCodeException;
import com.sms.course.mapper.CourseMapper;
import com.sms.course.repository.CourseRepository;


@Service
public class CourseServiceImpl implements CourseService{

	private final CourseRepository courseRepository;
	private final CourseMapper courseMapper;

	public CourseServiceImpl(CourseRepository courseRepository, CourseMapper courseMapper) {
		this.courseRepository = courseRepository;
		this.courseMapper = courseMapper;
	}
	
	@Override
	public CourseResponseDTO createCourse(CourseRequestDTO requestDTO) {
		
		if(courseRepository.existsByCourseCodeIgnoreCase(requestDTO.getCourseCode())) {
            throw new DuplicateCourseCodeException(
                    "Course already exists with code: "
                    + requestDTO.getCourseCode());
		}
        Course course = courseMapper.toEntity(requestDTO);

        Course savedCourse = courseRepository.save(course);

        return courseMapper.toResponseDTO(savedCourse);
	}

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getAllCourses() {

        return courseRepository.findAll()
                .stream()
                .map(courseMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponseDTO getCourseById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(
                        "Course not found with id: " + id));

        return courseMapper.toResponseDTO(course);
    }

	@Override
	public CourseResponseDTO updateCourse(Long id, CourseRequestDTO requestDTO) {
        Course existingCourse  = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(
                        "Course not found with id: " + id));
        
        if(courseRepository.existsByCourseCodeIgnoreCase(requestDTO.getCourseCode()) && 
        		!existingCourse.getCourseCode().equalsIgnoreCase(requestDTO.getCourseCode())) {
            throw new DuplicateCourseCodeException(
                    "Course code already belongs to another course: "
                    + requestDTO.getCourseCode());
        }
        existingCourse.setCourseName(requestDTO.getCourseName());
        existingCourse.setCourseCode(requestDTO.getCourseCode());
        existingCourse.setDescription(requestDTO.getDescription());
        existingCourse.setDuration(requestDTO.getDuration());
        existingCourse.setFees(requestDTO.getFees());
        
        Course updatedCourse = courseRepository.save(existingCourse);
        
		return courseMapper.toResponseDTO(updatedCourse);
	}

	@Override
	public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(
                        "Course not found with id: " + id));

        courseRepository.delete(course);
		
	}

}
