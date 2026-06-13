package com.uber;

import java.time.LocalDate;

public class TarjetaCredito {
    private String numero;
    private String titular;
    private LocalDate fechaVencimiento;
    private String cvv;

    public TarjetaCredito(String numero, String titular, LocalDate fechaVencimiento, String cvv) {
        this.numero = numero;
        this.titular = titular;
        this.fechaVencimiento = fechaVencimiento;
        this.cvv = cvv;
    }

    public boolean esVigente() {
        return fechaVencimiento.isAfter(LocalDate.now());
    }

    public String getNumero() { 
        return numero; 
    }
    
    public String getTitular() { 
        return titular; 
    }
    
    public LocalDate getFechaVencimiento() { 
        return fechaVencimiento; 
    }
    
    public String getCvv() { 
        return cvv; 
    }
    
    public void setNumero(String numero) { 
        this.numero = numero; 
    }
    
    public void setTitular(String titular) { 
        this.titular = titular; 
    }
    
    public void setFechaVencimiento(LocalDate fechaVencimiento) { 
        this.fechaVencimiento = fechaVencimiento; 
    }
    
    public void setCvv(String cvv) { 
        this.cvv = cvv; 
    }
}