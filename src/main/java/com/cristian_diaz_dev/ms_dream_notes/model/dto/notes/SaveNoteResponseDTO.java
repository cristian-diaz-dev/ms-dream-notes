package com.cristian_diaz_dev.ms_dream_notes.model.dto.notes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
@AllArgsConstructor
public class SaveNoteResponseDTO {

    private String result;
    private String resultCode;

}
