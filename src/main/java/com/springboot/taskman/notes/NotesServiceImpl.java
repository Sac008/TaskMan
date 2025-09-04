package com.springboot.taskman.notes;

import com.springboot.taskman.tasks.TaskEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public class NotesServiceImpl implements NotesService {

    private NoteRepository noteRepository;

    public NotesServiceImpl(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Override
    public List<NoteEntity> getNotesForTask(TaskEntity task) {
        return noteRepository.findAllByTaskId(task.getId());
    }

    @Override
    public void addNoteToTask(TaskEntity task, NoteEntity note) {
        note.setTask(task);
        noteRepository.save(note);
    }

    @Override
    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }
}
