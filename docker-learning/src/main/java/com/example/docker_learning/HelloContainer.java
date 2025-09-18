package com.example.docker_learning;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloContainer {

    @RequestMapping("/")
    public String  Greet()
    {
        return "Shree Radha";

    }
}
