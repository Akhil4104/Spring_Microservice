package com.example.MicroService1.service;

import com.netflix.discovery.converters.Auto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class  TaskService {

    @Autowired
    private CourseFeignClient feignClient;
    public String getCourseInfo(){
//        RestTemplate restTemplate=new RestTemplate();
//        ResponseEntity<String> response=restTemplate.getForEntity("""
//                http://localhost:8481/course-info""",String.class);
//        return response.getBody()+" comming for another api";

        ResponseEntity<String> response = feignClient.getCourseInfo();
        return response.getBody()+"Comming from a rest api";
    }
}
