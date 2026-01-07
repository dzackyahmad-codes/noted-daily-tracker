/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author dzacky
 */
import model.User;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
    private Connection connection;

    public UserDAO() {
        try {
            connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            // Anda bisa menambahkan penanganan kesalahan lebih lanjut di sini
        }
    }

    // Menyimpan user baru ke database
    public boolean registerUser(User user) {
        String query = "INSERT INTO User (username, password, email) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, user.getPassword()); // password sudah di-hash
            preparedStatement.setString(3, user.getEmail());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Mengecek apakah username sudah terdaftar
    public boolean isUsernameExists(String username) {
        String query = "SELECT * FROM User WHERE username = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next(); // Jika username ditemukan
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Mengecek apakah email sudah terdaftar
    public boolean isEmailExists(String email) {
        String query = "SELECT * FROM User WHERE email = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, email);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next(); // Jika email ditemukan
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Mengecek login user
    public boolean loginUser(String username, String password) {
        String query = "SELECT * FROM User WHERE username = ? AND password = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password); // password sudah di-hash
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next(); // Jika user ditemukan
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Mengambil ID user berdasarkan username
    public int getUserIdByUsername(String username) {
        String sql = "SELECT id_user FROM User WHERE username = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_user");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // Jika user tidak ditemukan
    }
    
    // Menghapus user berdasarkan id_user
    public boolean deleteUserById(int userId) {
        String query = "DELETE FROM User WHERE id_user = ?";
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

