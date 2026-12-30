package com.cristian_diaz_dev.ms_dream_notes.model.dto.notes;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class SaveNoteRequestDTO {

    private String title;
    private LocalDateTime eventDate;
    private LocalDateTime createdNoteDate;
    private String note;

}
