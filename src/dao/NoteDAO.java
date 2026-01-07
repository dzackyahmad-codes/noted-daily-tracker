/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author dzacky
 */
import model.Note;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoteDAO {
    private Connection connection;

    public NoteDAO() {
        try {
            connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            // Anda bisa menambahkan penanganan kesalahan lebih lanjut di sini
        }
    }

    // Menambahkan note baru
    public boolean addNote(Note note) {
        String query = "INSERT INTO Note (id_user, judul, isi, tanggal_dibuat) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, note.getIdUser());
            stmt.setString(2, note.getJudul());
            stmt.setString(3, note.getIsi());
            stmt.setDate(4, new java.sql.Date(note.getTanggalDibuat().getTime()));

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Mendapatkan semua note milik user
    public List<Note> getNotesByUserId(int userId) {
        List<Note> notes = new ArrayList<>();
        String query = "SELECT * FROM Note WHERE id_user = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Note note = new Note(userId, rs.getString("judul"), rs.getString("isi"),  rs.getDate("tanggal_dibuat"));
                note.setIdNote(rs.getInt("id_note"));
                note.setTanggalDibuat(rs.getDate("tanggal_dibuat"));
                notes.add(note);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return notes;
    }
    
    // Mengambil note berdasarkan ID
    public Note getNoteById(int noteId) {
        String query = "SELECT * FROM Note WHERE id_note = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, noteId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                int id = resultSet.getInt("id_note");
                int userId = resultSet.getInt("id_user");
                String judul = resultSet.getString("judul");
                String isi = resultSet.getString("isi");
                Timestamp timestamp = resultSet.getTimestamp("tanggal_dibuat");
                System.out.println("Found Note: " + judul);  // Menambahkan log
                return new Note(id, userId, judul, isi, timestamp);
            } else {
            System.out.println("Note with ID " + noteId + " not found.");}  // Menambahkan log
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Menghapus note berdasarkan id
    public boolean deleteNote(int noteId) {
        String query = "DELETE FROM Note WHERE id_note = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, noteId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Mengupdate note
    public boolean updateNote(int noteId, String judul, String isi) {
        String query = "UPDATE Note SET judul = ?, isi = ? WHERE id_note = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, judul);
            stmt.setString(2, isi);
            stmt.setInt(3, noteId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Note> searchNote(int userId, Integer noteId, String judul, Date tanggalDibuat) {
    List<Note> notes = new ArrayList<>();
    StringBuilder query = new StringBuilder("SELECT * FROM Note WHERE id_user = ?");

    // Menambahkan kondisi dinamis ke query
    if (noteId != null) {
        query.append(" AND id_note = ?");
    }
    if (judul != null && !judul.trim().isEmpty()) {
        query.append(" AND judul LIKE ?");
    }
    if (tanggalDibuat != null) {
        query.append(" AND DATE(tanggal_dibuat) = ?");
    }

    try (PreparedStatement stmt = connection.prepareStatement(query.toString())) {
        int index = 1;

        // Set userId terlebih dahulu, pastikan userId disertakan dalam query
        stmt.setInt(index++, userId);

        // Menambahkan parameter ke PreparedStatement
        if (noteId != null) {
            stmt.setInt(index++, noteId);
        }
        if (judul != null && !judul.trim().isEmpty()) {
            stmt.setString(index++, "%" + judul + "%");
        }
        if (tanggalDibuat != null) {
            stmt.setDate(index, new java.sql.Date(tanggalDibuat.getTime()));
        }

        ResultSet rs = stmt.executeQuery();

        // Iterasi hasil query dan menambahkan ke daftar catatan
        while (rs.next()) {
            Note note = new Note(
                rs.getInt("id_note"),
                rs.getInt("id_user"),
                rs.getString("judul"),
                rs.getString("isi"),
                rs.getDate("tanggal_dibuat")
            );
            notes.add(note);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return notes;
}
        // Menghapus note berdasarkan id_user
    public boolean deleteNoteByUserId(int userId) {
        String query = "DELETE FROM Note WHERE id_user = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            int rowsDeleted = statement.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
