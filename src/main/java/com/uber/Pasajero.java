package com.uber;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pasajero extends UsrCuenta {
    private List<TarjetaCredito> tarjetasCredito;

    public Pasajero(String nombre, String email, String telefono, String password) {
        super(nombre, email, telefono, password);
        this.tarjetasCredito = new ArrayList<>();
    }

    Pasajero(String juanjo, String juanjomailcom, String string, String string0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void agregarTarjeta(TarjetaCredito tarjeta) {
        if (tarjeta.esVigente()) {
            tarjetasCredito.add(tarjeta);
        } else {
            System.out.println("La tarjeta no es vigente");
        }
    }

    public void eliminarTarjeta(TarjetaCredito tarjeta) {
        tarjetasCredito.remove(tarjeta);
    }

    public TarjetaCredito seleccionarMetodoPago(int indice) {
        if (indice >= 0 && indice < tarjetasCredito.size()) {
            return tarjetasCredito.get(indice);
        }
        return null;
    }

    public List<TarjetaCredito> getTarjetasCredito() {
        return tarjetasCredito;
    }

    public Viaje solicitarViaje(Coordenada origen, Coordenada destino, 
                                 LocalDateTime fechaHoraPartida, 
                                 String nombreAcompanante,
                                 TarjetaCredito metodoPago) {
        Viaje viaje = new Viaje(this, origen, destino, fechaHoraPartida, metodoPago);
        System.out.println("Viaje solicitado por: " + getNombre());
        return viaje;
    }
}