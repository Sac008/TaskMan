package com.springboot.taskman.notes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks/{id}/notes")
public class NotesController {

    @Autowired
    private NotesService notesService;





}
