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
import utils.PasswordUtils;

public class AuthController {
    // Menyimpan ID user yang sedang login
    public static int currentUserId = -1; // -1 berarti tidak ada pengguna yang login

    private UserDAO userDAO;

    public AuthController() {
        this.userDAO = new UserDAO();
    }

    // Proses login
    public boolean login(String username, String password) {
        // Hash password yang dimasukkan untuk verifikasi
        String hashedPassword = PasswordUtils.hashPassword(password);

        // Cek apakah username dan password cocok di database
        boolean loginSuccess = userDAO.loginUser(username, hashedPassword);
        if (loginSuccess) {
            // Jika login berhasil, simpan ID user yang sedang login ke session (variabel statis)
            currentUserId = userDAO.getUserIdByUsername(username);
        }
        return loginSuccess;
    }

    // Proses logout
    public void logout() {
        // Hapus informasi session (ID user yang sedang login)
        currentUserId = -1;
    }

    // Cek apakah ada user yang sedang login
    public static boolean isUserLoggedIn() {
        return currentUserId != -1;
    }

    // Ambil ID user yang sedang login
    public static int getCurrentUserId() {
        return currentUserId;
    }
}


