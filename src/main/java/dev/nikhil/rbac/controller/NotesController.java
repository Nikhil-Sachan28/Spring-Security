package dev.nikhil.rbac.controller;

import dev.nikhil.rbac.dto.NotesDto;
import dev.nikhil.rbac.model.Note;
import dev.nikhil.rbac.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/notes")
@RequiredArgsConstructor
public class NotesController {

    private final NoteService noteService;

    @GetMapping
    ResponseEntity<List<Note>> getAllStudents(){
        return new ResponseEntity<>(noteService.getAllNotes(), HttpStatus.OK);
    }

    @PostMapping
    ResponseEntity<NotesDto> createNotes(@RequestBody NotesDto dto){
        return new ResponseEntity<>(noteService.createNotes(dto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<NotesDto> deleteNote(@PathVariable long id){
        noteService.deleteNote(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
