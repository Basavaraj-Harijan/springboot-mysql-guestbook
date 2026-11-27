package com.basu.firstapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class HelloController {

    @Autowired
    private NoteRepository noteRepo;

    @GetMapping("/greet")
    public String greetFromJava(@RequestParam String name) {
        return "ನಮಸ್ಕಾರ " + name + "! ಈ ಮೆಸೇಜ್ Java Spring Boot ಸರ್ವರ್‌ನಿಂದ ಬಂದಿದೆ!";
    }

    @PostMapping("/save-note")
    public Note saveNote(@RequestBody Note note) {
        return noteRepo.save(note);
    }

    @GetMapping("/all-notes")
    public List<Note> getAllNotes() {
        return noteRepo.findAll();
    }
    @DeleteMapping("/delete-note/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteRepo.deleteById(id);
    }
    @PutMapping("/update-note/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody Note updatedNote) {
        Note existing = noteRepo.findById(id).orElseThrow();
        existing.setMessage(updatedNote.getMessage());
        return noteRepo.save(existing);
    }
    @GetMapping("/search-notes")
    public List<Note> searchNotes(@RequestParam String name) {
        return noteRepo.findByNameContainingIgnoreCase(name);
    }
}