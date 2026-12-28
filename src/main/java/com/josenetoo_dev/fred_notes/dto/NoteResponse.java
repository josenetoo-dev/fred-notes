package com.josenetoo_dev.fred_notes.dto;

import com.josenetoo_dev.fred_notes.model.Note;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class NoteResponse {
    private final Long id;
    private final String title;
    private final String content;
    private final LocalDateTime createdAt;

    public NoteResponse(Note note) {
        this.id = note.getId();
        this.title = note.getTitle();
        this.content = note.getContent();
        this.createdAt = note.getCreatedAt();
    }
}