/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dzacky
 */
public class Biodata {
    private int idBiodata;
    private int idUser;
    private String noTelp;
    private String alamat;
    private String nama;
    private String jenisKelamin;
    private String username;
    private String email;

// Konstruktor untuk mengambil data biodata + username dan email
    public Biodata(int idBiodata, int idUser, String nama, String jenisKelamin, String alamat, String noTelp, String username, String email) {
        this.idBiodata = idBiodata;
        this.idUser = idUser;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.alamat = alamat;
        this.noTelp = noTelp;
        this.username = username;
        this.email = email;
    }

    // Konstruktor untuk update dan insert biodata
    public Biodata(int idBiodata, int idUser, String nama, String jenisKelamin, String alamat, String noTelp) {
        this.idBiodata = idBiodata;
        this.idUser = idUser;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.alamat = alamat;
        this.noTelp = noTelp;
    }

    // Getter dan Setter
    public int getIdBiodata() { return idBiodata; }
    public void setIdBiodata(int idBiodata) { this.idBiodata = idBiodata; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getNoTelp() { return noTelp; }
    public void setNoTelp(String noTelp) { this.noTelp = noTelp; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getJenisKelamin() { return jenisKelamin; }
    public void setJenisKelamin(String jenisKelamin) { this.jenisKelamin = jenisKelamin; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
