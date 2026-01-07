/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dzacky
 */
import java.util.Date;

public class Pengeluaran {
    private int idPengeluaran;
    private int idUser;
    private Date tanggalPengeluaran;
    private String kategori;
    private String namaPengeluaran;
    private int jumlahPengeluaran;
    private double hargaSatuan;

    public Pengeluaran(int idPengeluaran, int idUser, Date tanggalPengeluaran, String kategori, String namaPengeluaran, int jumlahPengeluaran, double hargaSatuan) {
        this.idPengeluaran = idPengeluaran;
        this.idUser = idUser;
        this.tanggalPengeluaran = tanggalPengeluaran;
        this.kategori = kategori;
        this.namaPengeluaran = namaPengeluaran;
        this.jumlahPengeluaran = jumlahPengeluaran;
        this.hargaSatuan = hargaSatuan;
    }

    // Getter dan Setter
    public int getIdPengeluaran() {
        return idPengeluaran;
    }

    public void setIdPengeluaran(int idPengeluaran) {
        this.idPengeluaran = idPengeluaran;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public Date getTanggalPengeluaran() {
        return tanggalPengeluaran;
    }

    public void setTanggalPengeluaran(Date tanggalPengeluaran) {
        this.tanggalPengeluaran = tanggalPengeluaran;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getNamaPengeluaran() {
        return namaPengeluaran;
    }

    public void setNamaPengeluaran(String namaPengeluaran) {
        this.namaPengeluaran = namaPengeluaran;
    }

    public int getJumlahPengeluaran() {
        return jumlahPengeluaran;
    }

    public void setJumlahPengeluaran(int jumlahPengeluaran) {
        this.jumlahPengeluaran = jumlahPengeluaran;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }

    // Menghitung harga total per item (jumlah * harga satuan)
    public double getHargaTotal() {
        return jumlahPengeluaran * hargaSatuan;
    }
}

