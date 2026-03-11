package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Project;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProjectService {
    private final Map<Long, Project> projects = new HashMap<>();

    private Long nextId = 1L;

    public ProjectService() {

        Project p1 = new Project();
        p1.setId(nextId++);
        p1.setName("Ironboard");
        p1.setDescription("A platform for students to share their projects");
        p1.setCreatedAt(LocalDateTime.now());
        projects.put(p1.getId(), p1);

        Project p2 = new Project();
        p2.setId(nextId++);
        p2.setName("IronLibrary");
        p2.setDescription("A library management project");
        p2.setCreatedAt(LocalDateTime.now());
        projects.put(p2.getId(), p2);
    }

    public List<Project> findAll() {
        return new ArrayList<>(projects.values());
    }

    public Project findById(Long id) {
        Project project = projects.get(id);
        if (project == null) {
            throw new ResourceNotFoundException("Project not found with id: " + id);
        }

        return project;
    }

    public Project create(String name, String description) {
        Project project = new Project();
        project.setId(nextId++);
        project.setName(name);
        project.setDescription(description);
        project.setCreatedAt(LocalDateTime.now());
        projects.put(project.getId(), project);
        return project;

    }
}
