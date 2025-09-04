package com.springboot.taskman.tasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public class TasksServiceImpl implements TasksService {

    private TaskRepository taskRepository;

    public TasksServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<TaskEntity> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public TaskEntity getTaskById(Long id) {
        return taskRepository.findById(id).get();
    }

    @Override
    public void addTask(TaskEntity task) {
        taskRepository.save(task);
    }

    @Override
    public void updateTask(Long id, TaskEntity task) {
        task.setId(id);
        taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
