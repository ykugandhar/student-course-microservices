package com.sms.student.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.sms.student.dto.StudentRequestDTO;
import com.sms.student.dto.StudentResponseDTO;
import com.sms.student.entity.Student;

@Component
public class StudentMapper {

    private final ModelMapper modelMapper;

    public StudentMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Student toEntity(StudentRequestDTO dto) {
        return modelMapper.map(dto, Student.class);
    }

    public StudentResponseDTO toResponseDTO(Student student) {
        return modelMapper.map(student, StudentResponseDTO.class);
    }
}