package com.sms.student.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sms.student.dto.StudentRequestDTO;
import com.sms.student.dto.StudentResponseDTO;
import com.sms.student.entity.Student;
import com.sms.student.exception.DuplicateEmailException;
import com.sms.student.exception.StudentNotFoundException;
import com.sms.student.mapper.StudentMapper;
import com.sms.student.repository.StudentRepository;

@Service
@Transactional
public class StudentServiceImpl implements StudentService{

	private final StudentRepository studentRepository;
	private final StudentMapper studentMapper;


	public StudentServiceImpl(StudentRepository studentRepository, StudentMapper studentMapper) {
		this.studentRepository = studentRepository;
		this.studentMapper = studentMapper;
	}
	
	
	@Override
	public StudentResponseDTO createStudent(StudentRequestDTO requestDTO) {
		
		
		if(studentRepository.existsByEmail(requestDTO.getEmail())) {
			throw new  DuplicateEmailException(
                    "Student already exists with email: " + requestDTO.getEmail());
		}
        Student student = studentMapper.toEntity(requestDTO);

        Student savedStudent = studentRepository.save(student);

        return studentMapper.toResponseDTO(savedStudent);
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentResponseDTO> getAllStudents() {
		List<Student> students = studentRepository.findAll();
		return students.stream().map(studentMapper::toResponseDTO).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with id: " + id));

        return studentMapper.toResponseDTO(student);
	}

	@Override
	public StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO) {
        Student existingStudent = studentRepository.findById(id).orElseThrow(
        		() -> new StudentNotFoundException("Student not found with id: " + id));
        if(studentRepository.existsByEmail(requestDTO.getEmail()) && 
        		!existingStudent.getEmail().equalsIgnoreCase(requestDTO.getEmail())) {
            throw new DuplicateEmailException(
                    "Email already belongs to another student: " + requestDTO.getEmail());
        }

        existingStudent.setName(requestDTO.getName());
        existingStudent.setEmail(requestDTO.getEmail());
        existingStudent.setPhoneNo(requestDTO.getPhoneNo());
        existingStudent.setDepartment(requestDTO.getDepartment());

        Student updatedStudent  = studentRepository.save(existingStudent);
		return studentMapper.toResponseDTO(updatedStudent );
	}

	@Override
	public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with id: " + id));

        studentRepository.delete(student);
		
	}

}
