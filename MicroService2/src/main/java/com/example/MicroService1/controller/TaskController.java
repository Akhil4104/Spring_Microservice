package com.example.MicroService1.controller;

import com.example.MicroService1.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@EnableDiscoveryClient
public class TaskController {
    @Autowired
    private TaskService service;

    @GetMapping("/course-details")
    public ResponseEntity<String>getCourseInfo(){
//        String info="Microservices 2";
        String info=service.getCourseInfo();
        return new ResponseEntity<String>(info, HttpStatus.OK);
    }
}
