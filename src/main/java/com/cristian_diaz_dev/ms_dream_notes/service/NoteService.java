package com.cristian_diaz_dev.ms_dream_notes.service;

import com.cristian_diaz_dev.ms_dream_notes.model.dto.notes.SaveNoteRequestDTO;
import com.cristian_diaz_dev.ms_dream_notes.model.dto.notes.SaveNoteResponseDTO;

public interface NoteService {

    SaveNoteResponseDTO saveNote(SaveNoteRequestDTO request);
}
