package com.example.spring_boot_docker_with_database;

import com.example.spring_boot_docker_with_database.Model.Students;
import com.example.spring_boot_docker_with_database.Repo.SRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    SRepo repo;

    @GetMapping("/")
    public List<Students> studentsList()
    {
        return repo.findAll();
    }
}
