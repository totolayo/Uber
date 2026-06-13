package com.uber;

public class Usuario {

    private String user;
    private int pass;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor con parámetros
    public Usuario(String user, int pass) {
        this.user = user;
        this.pass = pass;
    }

    public boolean validatorUsr(int contra) {
        return this.pass == contra;
    }

    public void cambioPass(int passNueva) {
        this.pass = passNueva;
    }

    public void delay(int mili) throws InterruptedException {
        Thread.sleep(mili);
    }

    public boolean usuarioDiferente(Usuario u2) {
        return this != u2;
    }

    public String getUser() {
        return user;
    }

    public int getPass() {
        return pass;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setPass(int pass) {
        this.pass = pass;
    }

    void cambioPassword(String nuevaPass) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    int getPasswordAsInt() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean validatorPassword(int contra) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}