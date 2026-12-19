package com.sms.course.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.sms.course.dto.CourseRequestDTO;
import com.sms.course.dto.CourseResponseDTO;
import com.sms.course.entity.Course;

@Component
public class CourseMapper {

	private final ModelMapper modelMapper;

	public CourseMapper(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}
	
	
	public Course toEntity(CourseRequestDTO dto) {
		return modelMapper.map(dto, Course.class);
	}
	
    public CourseResponseDTO toResponseDTO(Course course) {
        return modelMapper.map(course, CourseResponseDTO.class);
    }
}
