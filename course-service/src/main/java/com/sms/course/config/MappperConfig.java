package com.sms.course.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MappperConfig {

	
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}
}
