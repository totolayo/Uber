package com.uber;

public class Calificacion {
    private int estrellas;
    private String motivo;
    private String comentario;
    private Viaje viaje;
    private UsrCuenta emisor;
    private UsrCuenta receptor;

    public Calificacion(int estrellas, String motivo, Viaje viaje, 
                        UsrCuenta emisor, UsrCuenta receptor) {
        if (estrellas < 1 || estrellas > 5) {
            throw new IllegalArgumentException("Estrellas deben ser entre 1 y 5");
        }
        this.estrellas = estrellas;
        this.motivo = (estrellas < 5) ? motivo : null;
        this.comentario = "";
        this.viaje = viaje;
        this.emisor = emisor;
        this.receptor = receptor;
        
        // Actualizar calificación del receptor
        receptor.setCalificacion(estrellas, motivo);
        System.out.println(emisor.getNombre() + " calificó a " + receptor.getNombre() + 
                         " con " + estrellas + " estrellas");
    }

    public int getEstrellas() { 
        return estrellas; 
    }
    
    public String getMotivo() { 
        return motivo; 
    }
    
    public String getComentario() { 
        return comentario; 
    }
    
    public void setComentario(String comentario) { 
        this.comentario = comentario; 
    }
}