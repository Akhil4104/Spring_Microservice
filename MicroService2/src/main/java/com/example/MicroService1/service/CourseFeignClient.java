package com.example.MicroService1.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "MicroService1", url = "http://localhost:8583")
public interface CourseFeignClient {

    @GetMapping("/course-info")
    ResponseEntity<String> getCourseInfo();
}