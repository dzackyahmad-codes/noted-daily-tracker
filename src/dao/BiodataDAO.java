/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author dzacky
 */
import model.Biodata;
import java.sql.*;
import utils.DatabaseConnection;

public class BiodataDAO {
    private Connection connection;

    public BiodataDAO() {
                try {
            connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            // Anda bisa menambahkan penanganan kesalahan lebih lanjut di sini
        }
    }

// Membuat biodata secara otomatis saat pendaftaran
    public boolean createBiodata(int userId, String username, String email) {
        String query = "INSERT INTO Biodata (id_user, nama, jenis_kelamin, alamat, no_telp) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            statement.setString(2, "");         // untuk nama
            statement.setString(3, "");        // default jenis_kelamin
            statement.setString(4, "");        // default alamat
            statement.setString(5, "");        // default no_telp
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Mendapatkan biodata berdasarkan id_user
    public Biodata getBiodataByUserId(int userId) {
        String query = "SELECT b.id_biodata, b.id_user, b.nama, b.jenis_kelamin, b.alamat, b.no_telp, u.username, u.email " +
                       "FROM Biodata b JOIN User u ON b.id_user = u.id_user WHERE b.id_user = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Biodata(
                        resultSet.getInt("id_biodata"),
                        resultSet.getInt("id_user"),
                        resultSet.getString("nama"),
                        resultSet.getString("jenis_kelamin"),
                        resultSet.getString("alamat"),
                        resultSet.getString("no_telp"),
                        resultSet.getString("username"),
                        resultSet.getString("email")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Update biodata
    public boolean updateBiodata(Biodata biodata) {
        String query = "UPDATE Biodata SET no_telp = ?, alamat = ?, nama = ?, jenis_kelamin = ? WHERE id_biodata = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, biodata.getNoTelp());
            statement.setString(2, biodata.getAlamat());
            statement.setString(3, biodata.getNama());
            statement.setString(4, biodata.getJenisKelamin());
            statement.setInt(5, biodata.getIdBiodata());
            int rowsUpdated = statement.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Menghapus biodata berdasarkan id_user
    public boolean deleteBiodataByUserId(int userId) {
        String query = "DELETE FROM Biodata WHERE id_user = ?";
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
