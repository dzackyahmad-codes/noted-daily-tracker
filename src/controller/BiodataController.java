/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author dzacky
 */
import dao.BiodataDAO;
import model.Biodata;
import dao.UserDAO;
import dao.PengeluaranDAO;
import dao.ToDoDAO;
import dao.NoteDAO;
import javax.swing.JOptionPane;


public class BiodataController {
    private BiodataDAO biodataDAO;
    private UserDAO userDAO;
    private PengeluaranDAO pengeluaranDAO;
    private ToDoDAO toDoDAO;
    private NoteDAO noteDAO;

    public BiodataController() {
        biodataDAO = new BiodataDAO();
        userDAO = new UserDAO();
        this.pengeluaranDAO = new PengeluaranDAO();
        this.toDoDAO = new ToDoDAO();
        this.noteDAO = new NoteDAO();
    }

    // Membuat biodata secara otomatis setelah user registrasi
    public boolean createBiodata(int userId, String username, String email) {
        return biodataDAO.createBiodata(userId, username, email);
    }

    // Mendapatkan biodata user berdasarkan userId
    public Biodata getBiodata(int userId) {
        return biodataDAO.getBiodataByUserId(userId);
    }

    // Mengupdate biodata
    public boolean updateBiodata(Biodata biodata) {
        return biodataDAO.updateBiodata(biodata);
    }
    
public boolean deleteAccount(int userId) {
    // Hapus data Noted, To-Do & Expense
    boolean relatedDataDeleted = deleteRelatedData(userId);

    if (!relatedDataDeleted) {
        JOptionPane.showMessageDialog(null, "No related data found for this account. Skipping related data deletion.");
    }

    // Hapus biodata setelah data berhasil dihapus
    boolean biodataDeleted = biodataDAO.deleteBiodataByUserId(userId);
    if (!biodataDeleted) {
        JOptionPane.showMessageDialog(null, "Failed to delete biodata.");
        return false;
    }

    // Hapus user setelah biodata berhasil dihapus
    boolean userDeleted = userDAO.deleteUserById(userId);
    if (!userDeleted) {
        JOptionPane.showMessageDialog(null, "Failed to delete user.");
        return false;
    }

    // Jika semua berhasil dihapus
    return true;
}

    
    // Menghapus semua data terkait dengan userId
    public boolean deleteRelatedData(int userId) {
        boolean pengeluaranDeleted = pengeluaranDAO.deletePengeluaranByUserId(userId);
        boolean toDoDeleted = toDoDAO.deleteToDoByUserId(userId);
        boolean noteDeleted = noteDAO.deleteNoteByUserId(userId);

        return pengeluaranDeleted && toDoDeleted && noteDeleted;
    }

}