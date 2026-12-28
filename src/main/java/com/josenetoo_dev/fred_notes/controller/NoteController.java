package com.josenetoo_dev.fred_notes.controller;

import com.josenetoo_dev.fred_notes.model.Note;
import jakarta.persistence.EntityManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/note")
public class NoteController {

    private final EntityManager entityManager;

    public NoteController(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @PostMapping
    @Transactional
    public Note post(@RequestBody Note note) {
        entityManager.persist(note);

        return note;
    }

}
