package com.uber;

import java.time.LocalDateTime;

public class Viaje {
    private static int contador = 1;
    private int codViaje;
    private EstadoViaje estado;
    private Coordenada puntoAOrigen;
    private Coordenada puntoBDestino;
    private LocalDateTime fechaHoraPartida;
    private LocalDateTime fechaHoraLlegadaEstimada;
    private int duracionEstimada;
    private double distanciaKm;
    private double monto;
    private double tarifaBase = 50.0;
    private double tarifaPorKm = 25.0;
    private double tarifaPorMinuto = 5.0;
    private Pasajero pasajero;
    private Conductor conductor;
    private TarjetaCredito metodoPago;
    private String nombreAcompanante;

    public Viaje(Pasajero pasajero, Coordenada origen, Coordenada destino,
             LocalDateTime fechaHoraPartida, String nombreAcompanante, TarjetaCredito metodoPago) {
        this.codViaje = contador++;
        this.estado = EstadoViaje.PENDIENTE;
        this.puntoAOrigen = origen;
        this.puntoBDestino = destino;
        this.fechaHoraPartida = fechaHoraPartida;
        this.pasajero = pasajero;
        this.nombreAcompanante = nombreAcompanante;
        this.metodoPago = metodoPago;
        this.distanciaKm = origen.distanciaA(destino);
        this.duracionEstimada = (int)(distanciaKm * 2); // 2 min por km aprox
        this.fechaHoraLlegadaEstimada = fechaHoraPartida.plusMinutes(duracionEstimada);
        calcularMonto();
    }

    public double calcularMonto() {
        double cargoDemanda = calcularCargoDemanda(fechaHoraPartida.getHour());
        this.monto = tarifaBase + (tarifaPorKm * distanciaKm) + 
                     (tarifaPorMinuto * duracionEstimada) + cargoDemanda;
        return this.monto;
    }

    private double calcularCargoDemanda(int hora) {
        if (hora >= 7 && hora < 13) return 900;
        if (hora >= 13 && hora < 19) return 1300;
        if (hora >= 19 || hora < 1) return 700;
        if (hora >= 1 && hora < 7) return 1250;
        return 0;
    }

    public void asignarConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    public void confirmarViaje() {
        if (estado == EstadoViaje.PENDIENTE && conductor != null) {
            this.estado = EstadoViaje.CONFIRMADO;
            System.out.println("Viaje #" + codViaje + " confirmado");
        }
    }

    public void finalizarViaje() {
        if (estado == EstadoViaje.CONFIRMADO) {
            this.estado = EstadoViaje.CONCLUIDO;
            
            // Verificar bono por horario nocturno (4am - 8am)
            int hora = fechaHoraPartida.getHour();
            if (hora >= 4 && hora < 8) {
                conductor.sumarBono(8000);
                System.out.println("Bono horario madrugada aplicado (+$8000)");
            }
            
            conductor.recibirPago(monto);
            conductor.incrementarViajesCompletados();
            System.out.println("Viaje #" + codViaje + " concluido. Monto: $" + monto);
        }
    }

    public boolean cancelarViaje(int minutosAntes) {
        if (minutosAntes >= 60) {
            this.estado = EstadoViaje.CANCELADO;
            System.out.println("Viaje cancelado sin costo");
            return true;
        } else if (minutosAntes < 60 && minutosAntes >= 0) {
            this.estado = EstadoViaje.CANCELADO;
            System.out.println("Viaje cancelado con cargo por cancelación");
            return false;
        }
        return false;
    }

    public EstadoViaje getEstado() { 
        return estado; 
    }
    
    public Conductor getConductor() { 
        return conductor; 
    }
    
    public double getMonto() { 
        return monto; 
    }
    
    public Pasajero getPasajero() { 
        return pasajero; 
    }
    
    public String getNombreAcompanante() {
    return nombreAcompanante;
}
    
    public int getCodViaje() { 
        return codViaje; 
    }
    
    public Coordenada getPuntoAOrigen() { 
        return puntoAOrigen; 
    }
    
    public Coordenada getPuntoBDestino() { 
        return puntoBDestino; 
    }
}