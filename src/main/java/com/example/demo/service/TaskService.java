package com.example.demo.service;

//import com.example.demo.model.Project;
import com.example.demo.model.Task;
import com.example.demo.model.TaskStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {
    private final Map<Long, Task> tasks = new HashMap<>();

    private Long nextId = 1L;

    private final ProjectService projectService;

    public TaskService(ProjectService projectService) {
        this.projectService = projectService;

        Task t1 = new Task();
        t1.setId(nextId++);
        t1.setTitle("Title");
        t1.setDescription("Desc");
        t1.setStatus(TaskStatus.DONE);
        t1.setType("Feat");
        t1.setProjectId(1L);
        tasks.put(t1.getId(), t1);
    }

    public Task findById(Long id) {
        Task task = tasks.get(id);
        if(task == null) {
            throw new RuntimeException("Not found with id: " + id);
        }
        return task;
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Task create(String title, String description, Long projectId, String type) {
        projectService.findById(projectId);

        Task task = new Task();

        task.setId(nextId++);
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(TaskStatus.TODO);
        task.setType(type);
        task.setProjectId(projectId);
        tasks.put(task.getId(), task);
        return task;

    }

    public Task patch(Long id, String title, String description, TaskStatus status, String type) {
        Task task = findById(id);

        if (title != null) {
            task.setTitle(title);
        }
        if (description != null) {
            task.setDescription(description);
        }
        if (status != null) {
            task.setStatus(status);
        }
        if (type != null) {
            task.setType(type);
        }

        return task;
    }
}
