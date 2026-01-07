/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author dzacky
 */
import dao.ToDoDAO;
import java.util.Date;
import model.ToDo;
import java.util.List;

public class ToDoController {

    private ToDoDAO toDoDAO;

    public ToDoController() {
        toDoDAO = new ToDoDAO();
    }

    // Mendapatkan semua ToDo berdasarkan userId
    public List<ToDo> getAllToDos(int userId) {
        return toDoDAO.getAllToDos(userId);
    }

    // Mendapatkan ToDo berdasarkan id
    public ToDo getToDoById(int idToDo) {
        return toDoDAO.getToDoById(idToDo);
    }

// Menambahkan ToDo baru
    public boolean addToDo(ToDo toDo) {
        return toDoDAO.addToDo(toDo);
    }

    // Mengupdate ToDo
    public boolean updateToDo(ToDo toDo) {
        return toDoDAO.updateToDo(toDo);
    }

    // Menghapus ToDo
    public boolean deleteToDo(int idToDo) {
        return toDoDAO.deleteToDo(idToDo);
    }
    
    //Searching To Do
    public List<ToDo> searchToDos(int userId, int id_todo,String tugas, Date deadline, String status) {
        return toDoDAO.searchToDos(userId,tugas,id_todo, (java.sql.Date) deadline,status);
    }
}
