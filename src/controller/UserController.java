/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author dzacky
 */
import dao.UserDAO;
import model.User;
import dao.BiodataDAO;
import utils.PasswordUtils;

public class UserController {

    private UserDAO userDAO;
    private BiodataDAO biodataDAO;

    public UserController() {
        this.userDAO = new UserDAO();
        this.biodataDAO = new BiodataDAO();
    }

    // Proses Register
    public boolean register(String username, String email, String password, String confirmPassword) {
        // Validasi apakah password dan confirm password cocok
        if (!password.equals(confirmPassword)) {
            return false; // Password tidak sama dengan confirm password
        }

        // Cek apakah username sudah terdaftar
        if (userDAO.isUsernameExists(username)) {
            return false; // Username sudah terdaftar
        }

        // Cek apakah email sudah terdaftar (jika Anda ingin menambahkan pengecekan email)
        if (userDAO.isEmailExists(email)) {
            return false; // Email sudah terdaftar
        }

        // Hash password
        String hashedPassword = PasswordUtils.hashPassword(password);

        // Membuat objek User
        User user = new User(username, hashedPassword, email);

        // Menyimpan user ke database
        boolean userCreated = userDAO.registerUser(user);

        if (userCreated) {
            // Setelah user berhasil dibuat, buat biodata kosong untuk user
            int userId = userDAO.getUserIdByUsername(username); // Ambil id_user berdasarkan username
            return biodataDAO.createBiodata(userId, username, email); // Membuat biodata otomatis
        }

        return false;
    }
}


