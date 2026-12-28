package com.josenetoo_dev.fred_notes.repository;

import com.josenetoo_dev.fred_notes.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteRepository extends JpaRepository<Long, Note> {
}
