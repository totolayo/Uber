package com.uber;

public class Conductor extends UsrCuenta {
    private String nroLicencia;
    private double wallet;
    private Vehiculo vehiculo;
    private int viajesCompletados;

    public Conductor(String nombre, String email, String telefono, 
                     String password, String nroLicencia, Vehiculo vehiculo) {
        super(nombre, email, telefono, password);
        this.nroLicencia = nroLicencia;
        this.vehiculo = vehiculo;
        this.wallet = 0.0;
        this.viajesCompletados = 0;
    }

    public boolean aceptarViaje(Viaje viaje) {
        if (viaje.getEstado() == EstadoViaje.PENDIENTE) {
            viaje.asignarConductor(this);
            viaje.confirmarViaje();
            System.out.println(getNombre() + " ha aceptado el viaje");
            return true;
        }
        return false;
    }

    public void cancelarViaje(Viaje viaje) {
        if (viaje.getConductor() == this) {
            viaje.cancelarViaje(0);
            System.out.println(getNombre() + " ha cancelado el viaje");
        }
    }

    public void recibirPago(double monto) {
        this.wallet += monto;
        System.out.println("Pago de $" + monto + " recibido. Wallet actual: $" + wallet);
    }

    public void sumarBono(double monto) {
        this.wallet += monto;
        System.out.println("¡BONO! +$" + monto + " añadido a la wallet. Total: $" + wallet);
    }

    public void incrementarViajesCompletados() {
        this.viajesCompletados++;
        verificarBonosPorViajes();
    }

    private void verificarBonosPorViajes() {
        if (viajesCompletados == 8) {
            sumarBono(8000);
        } else if (viajesCompletados == 17) {
            sumarBono(20000);
        } else if (viajesCompletados == 28) {
            sumarBono(40000);
        }
    }

    public double getWallet() {
        return wallet;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public int getViajesCompletados() {
        return viajesCompletados;
    }
    
    public String getNroLicencia() {
        return nroLicencia;
    }
}