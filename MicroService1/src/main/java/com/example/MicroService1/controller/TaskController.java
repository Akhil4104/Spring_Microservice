package com.example.MicroService1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@EnableDiscoveryClient
public class TaskController {

    @Autowired
    private Environment env;
    @GetMapping("/course-info")
    public ResponseEntity<String>getCourseInfo(){
         String portno=env.getProperty("server.port");
         String info="Microservices 1: "+portno;
         return new ResponseEntity<String>(info, HttpStatus.OK);
    }
}
