package com.almacenfinal.modelo;

public class Usuario {

    private int idUser;
    private String userName;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private String passwordHash;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor con todos los datos
    public Usuario(String userName, String nombre,
                   String apellido, String telefono,
                   String email, String passwordHash) {

        this.userName = userName;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    // Getters y Setters

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
}
