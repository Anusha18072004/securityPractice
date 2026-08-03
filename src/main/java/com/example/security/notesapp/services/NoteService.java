package com.example.security.notesapp.services;

import com.example.security.notesapp.models.Note;

import java.util.List;

public interface NoteService {
    Note createNoteForUser(String username, String content);
    Note updateNoteForUser(Long noteId,String username, String content);
    void deleteNoteForUser(Long noteId,String username);
    List<Note> getNotesForUser(String username);
}
