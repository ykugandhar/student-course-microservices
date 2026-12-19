package com.sms.enrollment.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sms.enrollment.dto.EnrollmentRequestDTO;
import com.sms.enrollment.dto.EnrollmentResponseDTO;
import com.sms.enrollment.entity.Enrollment;
import com.sms.enrollment.exception.CourseNotFoundException;
import com.sms.enrollment.exception.DuplicateEnrollmentException;
import com.sms.enrollment.exception.EnrollmentNotFoundException;
import com.sms.enrollment.exception.StudentNotFoundException;
import com.sms.enrollment.feignclient.dto.CourseClientResponse;
import com.sms.enrollment.feignclient.dto.StudentResponseDTO;
import com.sms.enrollment.mapper.EnrollmentMapper;
import com.sms.enrollment.repository.EnrollmentRepository;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService{

	private final EnrollmentRepository enrollmentRepository;

	private final EnrollmentMapper enrollmentMapper;
	
	private final StudentClientService studentClientService;
	private final  CourseClientService courseClientService;
	
	
	public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository, EnrollmentMapper enrollmentMapper, StudentClientService studentClientService, CourseClientService courseClientService) {
		this.enrollmentRepository = enrollmentRepository;
		this.enrollmentMapper = enrollmentMapper;
		this.studentClientService = studentClientService;
		this.courseClientService = courseClientService;
	}
	
	
	@Override
	public EnrollmentResponseDTO createEnrollment(EnrollmentRequestDTO dto) {
		
	    validateStudent(dto.getStudentId());
	    validateCourse(dto.getCourseId());
		
		boolean exists = enrollmentRepository.existsByStudentIdAndCourseId(
				dto.getStudentId(),dto.getCourseId());
		
		if(exists) {
			throw new DuplicateEnrollmentException("Student is already enrolled in this course");
		}
        Enrollment enrollment = enrollmentMapper.toEntity(dto);

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        return getEnrollmentResponse(savedEnrollment);
	}

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentResponseDTO> getAllEnrollments() {

    	return enrollmentRepository.findAll()
    	        .stream()
    	        .map(this::getEnrollmentResponse)
    	        .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public EnrollmentResponseDTO getEnrollmentById(Long id) {

        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(
                        "Enrollment not found with ID: " + id));

        return getEnrollmentResponse(enrollment);
    }

	@Override
	public EnrollmentResponseDTO updateEnrollment(Long id, EnrollmentRequestDTO dto) {
		
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(
                        "Enrollment not found with ID: " + id));
        validateStudent(dto.getStudentId());
		validateCourse(dto.getCourseId());
        
        boolean duplicate =
                enrollmentRepository.existsByStudentIdAndCourseIdAndIdNot(
                        dto.getStudentId(), dto.getCourseId(), id);

        if (duplicate) {
            throw new DuplicateEnrollmentException(
                    "Student is already enrolled in this course");
        }
        
        enrollment.setStudentId(dto.getStudentId());
        enrollment.setCourseId(dto.getCourseId());

        if (dto.getStatus() != null) {
            enrollment.setStatus(dto.getStatus());
        }

        Enrollment updatedEnrollment = enrollmentRepository.save(enrollment);

        return getEnrollmentResponse(updatedEnrollment);

	}

	@Override
	public void deleteEnrollment(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(
                        "Enrollment not found with ID: " + id));

        enrollmentRepository.delete(enrollment);
	}

	
	
	@Override
	@Transactional(readOnly = true)
	public List<EnrollmentResponseDTO> getEnrollmentsByStudentId(Long studentId) {
		 validateStudent(studentId);
		 return enrollmentRepository.findByStudentId(studentId)
			        .stream()
			        .map(this::getEnrollmentResponse)
			        .toList();
	}

	@Override
	@Transactional(readOnly = true)
	public List<EnrollmentResponseDTO> getEnrollmentsByCourseId(Long courseId) {
	   
	    validateCourse(courseId);
		
	    return enrollmentRepository.findByCourseId(courseId)
	            .stream()
	            .map(this::getEnrollmentResponse)
	            .toList();
	}

	
	
	
	
	
	
	private void validateStudent(Long studentId) {

		StudentResponseDTO student = studentClientService.getStudentById(studentId);

		if (student == null || student.getId() == null) {
			throw new StudentNotFoundException("Student not found with ID: " + studentId);
		}
	}

	private void validateCourse(Long courseId) {

	    CourseClientResponse course =
	            courseClientService.getCourseById(courseId);

	    if (course == null || course.getId() == null) {
	        throw new CourseNotFoundException(
	                "Course not found with ID: " + courseId);
	    }
	}
	

	
	private EnrollmentResponseDTO getEnrollmentResponse(Enrollment enrollment) {

	    EnrollmentResponseDTO response =
	            enrollmentMapper.toResponseDTO(enrollment);

	    StudentResponseDTO student =
	            studentClientService.getStudentById(enrollment.getStudentId());

	    CourseClientResponse course =
	            courseClientService.getCourseById(enrollment.getCourseId());

	    response.setStudent(student);
	    response.setCourse(course);

	    return response;
	}
}
