package com.cristian_diaz_dev.dream_notes.repository;

import com.cristian_diaz_dev.dream_notes.model.entity.notes.NoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotesRepository extends JpaRepository<NoteEntity, String> {
}
