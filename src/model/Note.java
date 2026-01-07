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

public class Note {
    private int id_note;
    private int id_user;
    private String judul;
    private String isi;
    private Date tanggal_dibuat;

    // Konstruktor untuk menambahkan atau mengupdate note
    public Note(int userId, String judul, String isi, Date tanggal_dibuat) {
        this.id_user = userId;
        this.judul = judul;
        this.isi = isi;
        this.tanggal_dibuat = tanggal_dibuat;
    }

    // Konstruktor untuk membaca note berdasarkan ID (termasuk ID, userId, judul, isi, dan tanggalDibuat)
    public Note(int id, int id_user, String judul, String isi, Date tanggal_dibuat) {
        this.id_note = id;
        this.id_user = id_user;
        this.judul = judul;
        this.isi = isi;
        this.tanggal_dibuat = tanggal_dibuat;
    }

    public int getIdNote() {
        return id_note;
    }

    public void setIdNote(int id_note) {
        this.id_note = id_note;
    }

    public int getIdUser() {
        return id_user;
    }

    public void setIdUser(int id_user) {
        this.id_user = id_user;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getIsi() {
        return isi;
    }

    public void setIsi(String isi) {
        this.isi = isi;
    }

    public Date getTanggalDibuat() {
        return tanggal_dibuat;
    }

    public void setTanggalDibuat(Date tanggal_dibuat) {
        this.tanggal_dibuat = tanggal_dibuat;
    }
}
