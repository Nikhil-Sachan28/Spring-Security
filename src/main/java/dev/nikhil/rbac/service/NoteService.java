package dev.nikhil.rbac.service;

import dev.nikhil.rbac.dto.NotesDto;
import dev.nikhil.rbac.mapper.NotesMapper;
import dev.nikhil.rbac.model.Note;
import dev.nikhil.rbac.repository.NotesRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NotesRepo notesRepo;

    public List<Note> getAllNotes(){
        return notesRepo.findAll();
    }

    public NotesDto createNotes(NotesDto dto) {
        Note note = NotesMapper.from(dto);
        System.out.println(note);
        return NotesMapper.toDto(notesRepo.save(note));
    }

    public void deleteNote(long id) {
        Note note = notesRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Note not found with id: " + id));
        notesRepo.delete(note);
    }
}
