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

    public boolean validatorPassword(int contra) {
        return this.pass == contra;
    }

    public void cambioPassword(String nuevaPass) {
    try {
        this.pass = Integer.parseInt(nuevaPass);
    } catch (NumberFormatException e) {
        this.pass = 0;
    }
}

    public void delay(int mili) {
    try {
        Thread.sleep(mili);
    } catch (InterruptedException e) {
        System.out.println("Delay de " + mili + " milisegundos");
    }
}

    public boolean usuariosDiferentes(Usuario u2) {
        if (u2 == null) return true;
        return !this.user.equals(u2.user) || this.pass != u2.pass;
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

    /*void cambioPassword(String nuevaPass) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    int getPasswordAsInt() {
        throw new UnsupportedOperationException("Not supported yet.");
    }*/
    
    public int getPasswordAsInt() {
    return this.pass;
}

    
}