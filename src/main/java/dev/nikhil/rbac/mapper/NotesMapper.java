package dev.nikhil.rbac.mapper;

import dev.nikhil.rbac.dto.NotesDto;
import dev.nikhil.rbac.model.Note;

import java.util.Objects;

public class NotesMapper {

    public static Note from(NotesDto dto){
        Note note = new Note();
        note.setDescription(dto.getDescription());
        note.setTitle(dto.getTitle());
        note.setPages(dto.getPages());
        return note;
    }

    public static NotesDto toDto(Note note) {
        Objects.requireNonNull(note, "note must not be null");
        NotesDto dto = new NotesDto();
        dto.setTitle(note.getTitle());
        dto.setDescription(note.getDescription());
        dto.setPages(note.getPages());
        dto.setId(note.getId());
        return dto;
    }
}
