package com.cristian_diaz_dev.ms_dream_notes.controller;

import com.cristian_diaz_dev.ms_dream_notes.controller.base.NotesControllerBase;
import com.cristian_diaz_dev.ms_dream_notes.model.dto.notes.SaveNoteRequestDTO;
import com.cristian_diaz_dev.ms_dream_notes.model.dto.notes.SaveNoteResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotesController extends NotesControllerBase {

    @PostMapping(SAVE_URL)
    public ResponseEntity<SaveNoteResponseDTO> saveNote(@RequestBody SaveNoteRequestDTO saveNoteRequestDTO) {

    }
}
