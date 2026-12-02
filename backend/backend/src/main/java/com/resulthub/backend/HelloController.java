package com.resulthub.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "ResultHub is Alive";
    }

    @GetMapping("/results")
    public List<ResultDto> results(){
        return List.of(
                new ResultDto("SSC CGL Tier 1 Result", "exam"),
                new ResultDto("IPL Final Score", "Sports")
        );
    }

}
