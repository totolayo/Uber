package com.uber;

import java.util.ArrayList;
import java.util.List;

public abstract class UsrCuenta {
    private static int contador = 1;
    private int codCuenta;
    private String nombre;
    private String email;
    private String telefono;
    private String password;
    private double calificacionPromedio;
    private List<Integer> ultimasCalificaciones;

    public UsrCuenta(String nombre, String email, String telefono, String password) {
        this.codCuenta = contador++;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
        this.ultimasCalificaciones = new ArrayList<>();
        this.calificacionPromedio = 5.0;
    }

    public int getCodCuenta() {
        return codCuenta;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public double getCalificacionPromedio() {
        return calificacionPromedio;
    }

    public void setCalificacion(int estrellas, String motivo) {
        ultimasCalificaciones.add(estrellas);
        if (ultimasCalificaciones.size() > 500) {
            ultimasCalificaciones.remove(0);
        }
        recalcularPromedio();
    }

    private void recalcularPromedio() {
        if (ultimasCalificaciones.isEmpty()) {
            calificacionPromedio = 5.0;
            return;
        }
        double suma = 0;
        for (int est : ultimasCalificaciones) {
            suma += est;
        }
        calificacionPromedio = suma / ultimasCalificaciones.size();
    }

    // Método para testing (comparar contraseña numérica)
    public boolean validatorPassword(int contra) {
        try {
            int passInt = Integer.parseInt(password);
            return passInt == contra;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public void cambioPassword(String newPass) {
        this.password = newPass;
    }

    public int getPasswordAsInt() {
        return Integer.parseInt(password);
    }

    public void delay(int mili) throws InterruptedException {
        try {
            Thread.sleep(mili);
        } catch (InterruptedException e) {
            System.out.println("Delay de " + mili + " milisegundos");
            throw e;
        }
    }

    public boolean usuariosDiferentes(UsrCuenta u2) {
        return this.codCuenta != u2.codCuenta;
    }

    public void verCalificacionesYComentarios() {
        System.out.println("Calificaciones: " + ultimasCalificaciones);
        System.out.println("Promedio: " + calificacionPromedio);
    }
}