/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author dzacky
 */
import dao.PengeluaranDAO;
import model.Pengeluaran;
import java.util.Date;
import java.util.List;

public class PengeluaranController {
    private PengeluaranDAO pengeluaranDAO;

    public PengeluaranController() {
        pengeluaranDAO = new PengeluaranDAO();
    }

    // Menambahkan pengeluaran
    public boolean addPengeluaran(Pengeluaran pengeluaran) {
        return pengeluaranDAO.addPengeluaran(pengeluaran);
    }

    // Mengambil pengeluaran berdasarkan user
    public List<Pengeluaran> getPengeluaranByUser(int userId) {
        return pengeluaranDAO.getPengeluaranByUser(userId);
    }

    // Mengambil total pengeluaran untuk user
    public double getTotalPengeluaran(int userId) {
        return pengeluaranDAO.getTotalPengeluaran(userId);
    }
    
    // Mengupdate pengeluaran
    public boolean updatePengeluaran(Pengeluaran pengeluaran) {
        return pengeluaranDAO.updatePengeluaran(pengeluaran);
    }

    // Menghapus pengeluaran
    public boolean deletePengeluaran(int idPengeluaran) {
        return pengeluaranDAO.deletePengeluaran(idPengeluaran);
    }
    // Menambahkan fungsi untuk mengambil Pengeluaran berdasarkan ID
    public Pengeluaran getPengeluaranById(int idPengeluaran) {
        return pengeluaranDAO.getPengeluaranById(idPengeluaran);
    }
    // Menambahkan Searching
    public List<Pengeluaran> searchPengeluaran(int userId, Integer idPengeluaran, String kategori, String namaPengeluaran, Date tanggalPengeluaran) {
        return pengeluaranDAO.searchPengeluaran(userId, idPengeluaran, kategori, namaPengeluaran, (java.sql.Date) tanggalPengeluaran);
    }
    // Mengambil Kategori untuk Searching
    public List<String> getAllCategories() {
        return pengeluaranDAO.getAllCategories();
    }
}