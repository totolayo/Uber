package com.uber;

public class Coordenada {
    private double x;
    private double y;

    public Coordenada(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanciaA(Coordenada otra) {
        double dx = this.x - otra.x;
        double dy = this.y - otra.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double getX() { 
        return x; 
    }
    
    public double getY() { 
        return y; 
    }
    
    public void setX(double x) { 
        this.x = x; 
    }
    
    public void setY(double y) { 
        this.y = y; 
    }
}