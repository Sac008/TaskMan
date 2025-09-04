package com.springboot.taskman.tasks;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TasksService {

    List<TaskEntity> getAllTasks();
    TaskEntity getTaskById(Long id);
    void addTask(TaskEntity task);
    void updateTask(Long id , TaskEntity task);
    void deleteTask(Long id);
}
