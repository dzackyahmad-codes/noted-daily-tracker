/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author dzacky
 */
import dao.NoteDAO;
import model.Note;

import java.util.List;
import java.util.Date;

public class NoteController {
    private NoteDAO noteDAO;

    public NoteController() {
        this.noteDAO = new NoteDAO();
    }

    // Menambahkan note baru
    public boolean addNote(int userId, String judul, String isi, Date tanggalDibuat) {
        Note note = new Note(userId, judul, isi, tanggalDibuat);
        return noteDAO.addNote(note);
    }

    // Membaca semua note milik user
    public List<Note> getNotes(int userId) {
        return noteDAO.getNotesByUserId(userId);
    }
    
    // Mengambil note berdasarkan ID
    public Note getNoteById(int noteId) {
        Note note = noteDAO.getNoteById(noteId);  // Mengambil Note berdasarkan ID
        return note;
    }

    // Menghapus note
    public boolean deleteNote(int noteId) {
        return noteDAO.deleteNote(noteId);
    }

    // Mengupdate note
    public boolean updateNote(int noteId, String judul, String isi) {
        return noteDAO.updateNote(noteId, judul, isi);
    }
    
    public List<Note> searchNotes(int userId, Integer noteId, String title, Date tanggalDibuat) {
        return noteDAO.searchNote(userId,noteId, title, (java.sql.Date) tanggalDibuat);
    }
}
