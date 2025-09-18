package com.example.spring_boot_docker_with_database.Repo;

import com.example.spring_boot_docker_with_database.Model.Students;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SRepo extends JpaRepository<Students,Integer> {
}
