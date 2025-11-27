/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pck_Model;

/**
 *
 * @author ecarm
 */
public class UsuarioModel {
    
    public class Usuario {
    private int id_Usuario;
    private String nomeUsuario;
    private String loginUsuario;
    private String senhaUsuario;
    private String cargoUsuario;

    // Getters e Setters
    public int getId_Usuario() {
        return id_Usuario;
    }
    public void setId_Usuario(int id_Usuario) {
        this.id_Usuario = id_Usuario;
    }

    public String getNome() {
        return nomeUsuario;
    }
    public void setNome(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getLogin() {
        return loginUsuario;
    }
    public void setLogin(String loginUsuario) {
        this.loginUsuario = loginUsuario;
    }

    public String getSenha() {
        return senhaUsuario;
    }
    public void setSenha(String senhaUsuario) {
        this.senhaUsuario = senhaUsuario;
    }

    public String getCargo() {
        return cargoUsuario;
    }
    public void setCargo(String cargoUsuario) {
        this.cargoUsuario = cargoUsuario;
    }
}
}
