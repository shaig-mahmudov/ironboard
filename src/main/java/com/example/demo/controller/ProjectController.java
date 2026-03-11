package com.example.demo.controller;


import com.example.demo.model.Project;
import com.example.demo.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public List<Project> getProjects() {
        return projectService.findAll();
    }

    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return projectService.findById(id);
    }

//    @GetMapping
//    public List<Project> getProjects(@RequestParam(required = false) String name) {
//        List<Project> projects = projectService.findAll();
//        if(name != null && !name.isBlank()) {
//            List<Project> filtered = new ArrayList<>();
//            String lowerName = name.toLowerCase();
//            for (Project p: projects) {
//                if (p.getName().toLowerCase().contains(lowerName)) {
//                    filtered.add(p);
//                }
//            }
//            projects = filtered;
//        }
//        return projects;
//    }

    @PostMapping
    public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) {
        Project created = projectService.create(project.getName(), project.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

}
