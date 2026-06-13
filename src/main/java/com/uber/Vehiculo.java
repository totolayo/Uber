package com.uber;

public class Vehiculo {
    private String patente;
    private String marca;
    private String modelo;
    private String color;

    public Vehiculo(String patente, String marca, String modelo, String color) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
    }

    public String getPatente() { 
        return patente; 
    }
    
    public String getMarca() { 
        return marca; 
    }
    
    public String getModelo() { 
        return modelo; 
    }
    
    public String getColor() { 
        return color; 
    }
    
    public void setPatente(String patente) { 
        this.patente = patente; 
    }
    
    public void setMarca(String marca) { 
        this.marca = marca; 
    }
    
    public void setModelo(String modelo) { 
        this.modelo = modelo; 
    }
    
    public void setColor(String color) { 
        this.color = color; 
    }
}