/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package main;

/**
 *
 * @author dzacky
 */
import view.LoginView; // Import tampilan Login atau halaman utama
import javax.swing.SwingUtilities;

public class DailyTrackerApplication {

    public static void main(String[] args) {
        // Pastikan aplikasi berjalan di Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Menampilkan LoginView atau tampilan utama aplikasi
                new LoginView().show();
            }
        });
    }
}

