/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author dzacky
 */
import model.Pengeluaran;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import utils.DatabaseConnection;

public class PengeluaranDAO {
    private Connection connection;

    public PengeluaranDAO() {
        try {
            connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            // Anda bisa menambahkan penanganan kesalahan lebih lanjut di sini
        }
    }

    // Menambahkan pengeluaran
    public boolean addPengeluaran(Pengeluaran pengeluaran) {
        String query = "INSERT INTO Pengeluaran (id_user, tanggal_pengeluaran, kategori, nama_pengeluaran, jumlah_pengeluaran, harga_satuan) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, pengeluaran.getIdUser());
            statement.setDate(2, new java.sql.Date(pengeluaran.getTanggalPengeluaran().getTime()));
            statement.setString(3, pengeluaran.getKategori());
            statement.setString(4, pengeluaran.getNamaPengeluaran());
            statement.setInt(5, pengeluaran.getJumlahPengeluaran());
            statement.setDouble(6, pengeluaran.getHargaSatuan());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Mengambil daftar pengeluaran berdasarkan ID user
    public List<Pengeluaran> getPengeluaranByUser(int idUser) {
        List<Pengeluaran> pengeluaranList = new ArrayList<>();
        String query = "SELECT * FROM Pengeluaran WHERE id_user = ? ORDER BY tanggal_pengeluaran DESC";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idUser);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Pengeluaran pengeluaran = new Pengeluaran(
                        resultSet.getInt("id_pengeluaran"),
                        resultSet.getInt("id_user"),
                        resultSet.getDate("tanggal_pengeluaran"),
                        resultSet.getString("kategori"),
                        resultSet.getString("nama_pengeluaran"),
                        resultSet.getInt("jumlah_pengeluaran"),
                        resultSet.getDouble("harga_satuan")
                );
                pengeluaranList.add(pengeluaran);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pengeluaranList;
    }

    // Menghitung total pengeluaran
    public double getTotalPengeluaran(int idUser) {
        String query = "SELECT SUM(jumlah_pengeluaran * harga_satuan) AS total FROM Pengeluaran WHERE id_user = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idUser);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getDouble("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
        // Mengupdate pengeluaran
    public boolean updatePengeluaran(Pengeluaran pengeluaran) {
        String query = "UPDATE Pengeluaran SET tanggal_pengeluaran = ?, kategori = ?, nama_pengeluaran = ?, " +
                "jumlah_pengeluaran = ?, harga_satuan = ? WHERE id_pengeluaran = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setDate(1, new java.sql.Date(pengeluaran.getTanggalPengeluaran().getTime()));
            statement.setString(2, pengeluaran.getKategori());
            statement.setString(3, pengeluaran.getNamaPengeluaran());
            statement.setInt(4, pengeluaran.getJumlahPengeluaran());
            statement.setDouble(5, pengeluaran.getHargaSatuan());
            statement.setInt(6, pengeluaran.getIdPengeluaran());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Menghapus pengeluaran berdasarkan ID
    public boolean deletePengeluaran(int idPengeluaran) {
        String query = "DELETE FROM Pengeluaran WHERE id_pengeluaran = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idPengeluaran);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
        // Mendapatkan pengeluaran berdasarkan ID
    public Pengeluaran getPengeluaranById(int idPengeluaran) {
        String query = "SELECT * FROM Pengeluaran WHERE id_pengeluaran = ?";
        Pengeluaran pengeluaran = null;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idPengeluaran);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                pengeluaran = new Pengeluaran(
                        resultSet.getInt("id_pengeluaran"),
                        resultSet.getInt("id_user"),
                        resultSet.getDate("tanggal_pengeluaran"),
                        resultSet.getString("kategori"),
                        resultSet.getString("nama_pengeluaran"),
                        resultSet.getInt("jumlah_pengeluaran"),
                        resultSet.getDouble("harga_satuan")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pengeluaran;
    }
    
    public List<Pengeluaran> searchPengeluaran(int userId,Integer idPengeluaran, String kategori, String namaPengeluaran, Date tanggalPengeluaran) {
        List<Pengeluaran> pengeluaranList = new ArrayList<>();
    StringBuilder query = new StringBuilder("SELECT * FROM Pengeluaran WHERE id_user = ?");
    
    if (idPengeluaran != null) {
        query.append(" AND id_pengeluaran = ?");
    }
    if (kategori != null && !kategori.isEmpty()) {
        query.append(" AND kategori LIKE ?");
    }
    if (namaPengeluaran != null && !namaPengeluaran.isEmpty()) {
        query.append(" AND nama_pengeluaran LIKE ?");
    }
    
    if (tanggalPengeluaran != null) {
        query.append(" AND tanggal_pengeluaran LIKE ?");
    }
    
    

    try (PreparedStatement statement = connection.prepareStatement(query.toString())) {
        int paramIndex = 1;
        statement.setInt(paramIndex++, userId);

        if (idPengeluaran != null) {
            statement.setInt(paramIndex++, idPengeluaran);
        }
        if (kategori != null && !kategori.isEmpty()) {
            statement.setString(paramIndex++, "%" + kategori + "%");
        }
        if (namaPengeluaran != null && !namaPengeluaran.isEmpty()) {
            statement.setString(paramIndex++, "%" + namaPengeluaran + "%");
        }
        
        if (tanggalPengeluaran != null) {
            statement.setString(paramIndex++, "%" + tanggalPengeluaran + "%");
        }

        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
            Pengeluaran pengeluaran = new Pengeluaran(
                resultSet.getInt("id_pengeluaran"),
                resultSet.getInt("id_user"),
                resultSet.getDate("tanggal_pengeluaran"),
                resultSet.getString("kategori"),
                resultSet.getString("nama_pengeluaran"),
                resultSet.getInt("jumlah_pengeluaran"),
                resultSet.getDouble("harga_satuan")
            );
            pengeluaranList.add(pengeluaran);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return pengeluaranList;
    }
    
    
    public List<String> getAllCategories() {
        List<String> categories = new ArrayList<>();
        String query = "SELECT DISTINCT kategori FROM Pengeluaran";
        try (PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                categories.add(resultSet.getString("kategori"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }
    
    // Menghapus pengeluaran berdasarkan id_user
    public boolean deletePengeluaranByUserId(int userId) {
        String query = "DELETE FROM Pengeluaran WHERE id_user = ?";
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
