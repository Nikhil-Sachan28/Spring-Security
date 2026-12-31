package dev.nikhil.rbac.repository;

import dev.nikhil.rbac.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

    public interface NotesRepo extends JpaRepository<Note, Long> {
}
