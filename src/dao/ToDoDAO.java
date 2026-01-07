/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author dzacky
 */
import model.ToDo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import utils.DatabaseConnection;

public class ToDoDAO {

    private Connection connection;

    // Constructor untuk inisialisasi koneksi
    public ToDoDAO() {
        try {
            connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            // Anda bisa menambahkan penanganan kesalahan lebih lanjut di sini
        }
    }

 // Mendapatkan daftar ToDo berdasarkan userId
    public List<ToDo> getAllToDos(int userId) {
        List<ToDo> toDoList = new ArrayList<>();
        String query = "SELECT * FROM to_do WHERE id_user = ? ORDER BY deadline DESC";  // Mengurutkan berdasarkan deadline

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);  // Menetapkan id_user pada query
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                ToDo toDo = new ToDo(
                        resultSet.getInt("id_to_do"),      // Ambil id_to_do
                        resultSet.getInt("id_user"),       // Ambil id_user
                        resultSet.getString("tugas"),      // Ambil tugas
                        resultSet.getDate("deadline"),     // Ambil deadline
                        resultSet.getString("status")      // Ambil status
                );
                toDoList.add(toDo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return toDoList;
    }

    // Mendapatkan ToDo berdasarkan id_to_do
    public ToDo getToDoById(int idToDo) {
        ToDo toDo = null;
        String query = "SELECT * FROM to_do WHERE id_to_do = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idToDo);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                toDo = new ToDo(
                        resultSet.getInt("id_to_do"),    // Ambil id_to_do
                        resultSet.getInt("id_user"),     // Ambil id_user
                        resultSet.getString("tugas"),    // Ambil tugas
                        resultSet.getDate("deadline"),   // Ambil deadline
                        resultSet.getString("status")    // Ambil status
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return toDo;
    }

    // Menambahkan ToDo baru
    public boolean addToDo(ToDo toDo) {
        String query = "INSERT INTO to_do (id_user, tugas, deadline, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, toDo.getIdUser());
            statement.setString(2, toDo.getTugas());
            statement.setDate(3, new java.sql.Date(toDo.getDeadline().getTime()));
            statement.setString(4, toDo.getStatus());

            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Mengupdate ToDo
    public boolean updateToDo(ToDo toDo) {
        String query = "UPDATE to_do SET tugas = ?, deadline = ?, status = ? WHERE id_to_do = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, toDo.getTugas());
            statement.setDate(2, new java.sql.Date(toDo.getDeadline().getTime()));
            statement.setString(3, toDo.getStatus());
            statement.setInt(4, toDo.getIdToDo());

            int rowsUpdated = statement.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Menghapus ToDo
    public boolean deleteToDo(int idToDo) {
        String query = "DELETE FROM to_do WHERE id_to_do = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idToDo);

            int rowsDeleted = statement.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Menghapus todo berdasarkan id_user
    public boolean deleteToDoByUserId(int userId) {
        String query = "DELETE FROM to_do WHERE id_user = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            int rowsDeleted = statement.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Search To Do
    public List<ToDo> searchToDos(int userId, String tugas,int idToDo, Date deadline, String status) {
        List<ToDo> toDoList = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM to_do WHERE id_user = ?");
    
        // Menambahkan kondisi dinamis ke query
        if (idToDo != 0) {
            query.append(" AND id_to_do = ?");
        }
        if (tugas != null && !tugas.trim().isEmpty()) {
            query.append(" AND tugas LIKE ?");
        }
        if (deadline != null) {
            query.append(" AND DATE(deadline) = ?");
        }
        if (status != null && !status.trim().isEmpty()) {
            query.append(" AND status = ?");
        }

        try (PreparedStatement statement = connection.prepareStatement(query.toString())) {
            int index = 1;
        
            // Menetapkan id_user terlebih dahulu, pastikan id_user disertakan
            statement.setInt(index++, userId);
            
            if (idToDo != 0) {
                statement.setInt(index++, idToDo);
            }
        
            // Menambahkan parameter untuk tugas, jika ada
            if (tugas != null && !tugas.trim().isEmpty()) {
                statement.setString(index++, "%" + tugas + "%");  // LIKE untuk pencarian tugas
            }
        
            // Menambahkan parameter untuk deadline, jika ada
            if (deadline != null) {
                statement.setDate(index++, new java.sql.Date(deadline.getTime()));
            }
        
            // Menambahkan parameter untuk status, jika ada
            if (status != null && !status.trim().isEmpty()) {
                statement.setString(index++, status);
            }
        
            // Menjalankan query dan mengambil hasil
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                ToDo toDo = new ToDo(
                    resultSet.getInt("id_to_do"),      // Ambil id_to_do
                    resultSet.getInt("id_user"),       // Ambil id_user
                    resultSet.getString("tugas"),      // Ambil tugas
                    resultSet.getDate("deadline"),     // Ambil deadline
                    resultSet.getString("status")      // Ambil status
                );
                toDoList.add(toDo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return toDoList;
    }
}
