package com.sms.enrollment.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sms.enrollment.feignclient.dto.CourseClientResponse;

@FeignClient(value = "course-service")
public interface CourseClient {

    @GetMapping("/courses/{id}")
    CourseClientResponse getCourseById(@PathVariable("id") Long id);
}
