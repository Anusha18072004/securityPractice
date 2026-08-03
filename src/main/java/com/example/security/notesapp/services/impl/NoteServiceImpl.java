package com.example.security.notesapp.services.impl;

import com.example.security.notesapp.models.Note;
import com.example.security.notesapp.repositories.NoteRepository;
import com.example.security.notesapp.services.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {


    private final NoteRepository noteRepository;

    @Override
    public Note createNoteForUser(String username,String content){
        Note  note = Note.builder()
                .ownerUsername(username)
                .content(content)
                .build();
        return noteRepository.save(note);
    }

    @Override
    public Note updateNoteForUser(Long noteId,String username, String content){
        Note note = noteRepository.findById(noteId).orElseThrow(() -> new RuntimeException("Note not Found"));

        if(!note.getOwnerUsername().equals(username)){
            throw new RuntimeException("You are not authorized user to update this note");
        }

        note.setContent(content);
        return noteRepository.save(note);
    }

    public void deleteNoteForUser(Long noteId,String username){
        noteRepository.deleteById(noteId);
    }

    public List<Note> getNotesForUser(String username){
        List<Note>  personalNotes = noteRepository.findByOwnerUsername(username);
        return personalNotes;
    }



}
