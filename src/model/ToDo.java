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

public class ToDo {
    private int idToDo;        // id_to_do (Primary Key)
    private int idUser;        // id_user (Foreign Key)
    private String tugas;      // tugas (VARCHAR)
    private Date deadline;     // deadline (DATE)
    private String status;     // status (VARCHAR)

    // Constructor
    public ToDo(int idToDo, int idUser, String tugas, Date deadline, String status) {
        this.idToDo = idToDo;
        this.idUser = idUser;
        this.tugas = tugas;
        this.deadline = deadline;
        this.status = status;
    }

    // Getter and Setter
    public int getIdToDo() {
        return idToDo;
    }

    public void setIdToDo(int idToDo) {
        this.idToDo = idToDo;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getTugas() {
        return tugas;
    }

    public void setTugas(String tugas) {
        this.tugas = tugas;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

