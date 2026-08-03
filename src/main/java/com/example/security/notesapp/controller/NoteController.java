package com.example.security.notesapp.controller;

import com.example.security.notesapp.models.Note;
import com.example.security.notesapp.services.NoteService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @PostMapping
    public ResponseEntity<?> createNote(@RequestBody String content, @AuthenticationPrincipal UserDetails userDetails){
        String username = userDetails.getUsername();
        System.out.println("USER DETAILS:"+username);
        Note note = noteService.createNoteForUser(username,content);
        return ResponseEntity.ok(note);
    }

    @GetMapping
    public ResponseEntity<?> getUserNotes(@AuthenticationPrincipal UserDetails userDetails){
        String username = userDetails.getUsername();
        System.out.println("USER DETAILS:"+username);
        List<Note> notes = noteService.getNotesForUser(username);
        return ResponseEntity.ok(notes);
    }

    @PutMapping("/{noteId}")
    public ResponseEntity<?> updateNote(@PathVariable Long noteId,@RequestBody String content,
                                        @AuthenticationPrincipal UserDetails userDetails){
        String username = userDetails.getUsername();
        System.out.println("USER DETAILS:"+username);
        Note note = noteService.updateNoteForUser(noteId,username,content);
        return ResponseEntity.ok(note);
    }

    @DeleteMapping("/{noteId}")
    public void deleteNote(@PathVariable Long noteId,@AuthenticationPrincipal UserDetails userDetails){
        String username = userDetails.getUsername();
        noteService.deleteNoteForUser(noteId,username);
    }
}
