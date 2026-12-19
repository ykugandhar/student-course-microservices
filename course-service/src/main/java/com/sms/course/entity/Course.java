package com.sms.course.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "courses")
@Entity
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String courseName;
	
    @Column(nullable = false, unique = true)
	private String courseCode;
	
	@Column(nullable = false)
	private String description;
	
    @Column(nullable = false)
    private Integer duration;

	
    @Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal  fees;
	
    @Column(updatable = false)
	private LocalDateTime createAt;
	
	
	@PrePersist
	public void onCreate() {
		this.createAt = LocalDateTime.now();
	}
	
	
	
}
