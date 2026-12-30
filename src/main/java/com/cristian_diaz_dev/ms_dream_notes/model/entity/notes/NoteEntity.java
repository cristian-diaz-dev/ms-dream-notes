package com.cristian_diaz_dev.ms_dream_notes.model.entity.notes;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "notes")
public class NoteEntity {

    @Id
    private int id;
    private String title;
    private LocalDateTime eventDate;
    private LocalDateTime createdNoteDate;
    private String note;
}
