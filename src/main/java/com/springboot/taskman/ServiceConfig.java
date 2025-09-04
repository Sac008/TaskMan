package com.springboot.taskman;

import com.springboot.taskman.notes.NoteRepository;
import com.springboot.taskman.notes.NotesService;
import com.springboot.taskman.notes.NotesServiceImpl;
import com.springboot.taskman.tasks.TaskRepository;
import com.springboot.taskman.tasks.TasksService;
import com.springboot.taskman.tasks.TasksServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {

    private TaskRepository taskRepository;

    private NoteRepository noteRepository;

    public ServiceConfig(TaskRepository taskRepository, NoteRepository noteRepository) {
        this.taskRepository = taskRepository;
        this.noteRepository = noteRepository;
    }

    @Bean
    public TasksService tasksService() {
        return new TasksServiceImpl(taskRepository);
    }

    @Bean
    public NotesService notesService() {
        return new NotesServiceImpl(noteRepository);
    }
}
