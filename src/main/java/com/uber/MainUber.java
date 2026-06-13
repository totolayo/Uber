package com.uber;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class MainUber {
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║        SISTEMA UBER              ║");
        System.out.println("╚══════════════════════════════════╝\n");
        
        // ========== 1. CREAR PASAJERO ==========
        System.out.println("📌 PASO 1: Crear Pasajero");
        Pasajero pasajero = new Pasajero("Juan Pérez", "juan@mail.com", "123456789", "1212");
        System.out.println("   ✓ Pasajero: " + pasajero.getNombre());
        System.out.println("   ✓ Email: " + pasajero.getEmail());
        System.out.println("   ✓ Código cuenta: " + pasajero.getCodCuenta());
        
        // ========== 2. AGREGAR TARJETA DE CRÉDITO ==========
        System.out.println("\n📌 PASO 2: Agregar Tarjeta de Crédito");
        TarjetaCredito tarjeta = new TarjetaCredito(
            "4111111111111111", 
            "JUAN PEREZ", 
            LocalDate.of(2028, 12, 31), 
            "123"
        );
        pasajero.agregarTarjeta(tarjeta);
        System.out.println("   ✓ Tarjeta: " + tarjeta.getNumero());
        System.out.println("   ✓ Vigente: " + (tarjeta.esVigente() ? "Sí" : "No"));
        
        // ========== 3. CREAR VEHÍCULO Y CONDUCTOR ==========
        System.out.println("\n📌 PASO 3: Crear Vehículo y Conductor");
        Vehiculo vehiculo = new Vehiculo("ABC123", "Toyota", "Corolla", "Blanco");
        Conductor conductor = new Conductor(
            "Carlos López", "carlos@mail.com", "987654321", "4321", 
            "LIC12345", vehiculo
        );
        System.out.println("   ✓ Conductor: " + conductor.getNombre());
        System.out.println("   ✓ Vehículo: " + vehiculo.getMarca() + " " + vehiculo.getModelo() + " " + vehiculo.getColor());
        System.out.println("   ✓ Patente: " + vehiculo.getPatente());
        
        // ========== 4. SOLICITAR VIAJE ==========
        System.out.println("\n📌 PASO 4: Solicitar Viaje");
        Coordenada origen = new Coordenada(-34.6037, -58.3816);  // Buenos Aires
        Coordenada destino = new Coordenada(-34.6158, -58.5034); // Zona Oeste
        
        Viaje viaje = pasajero.solicitarViaje(
            origen, destino, 
            LocalDateTime.now().plusHours(1), 
            null, 
            tarjeta
        );
        System.out.println("   ✓ Origen: (" + origen.getX() + ", " + origen.getY() + ")");
        System.out.println("   ✓ Destino: (" + destino.getX() + ", " + destino.getY() + ")");
        System.out.println("   ✓ Estado: " + viaje.getEstado());
        System.out.println("   ✓ Distancia: " + viaje.getMonto() / 25 + " km aprox");
        System.out.println("   ✓ Monto estimado: $" + viaje.getMonto());
        
        // ========== 5. CONDUCTOR ACEPTA VIAJE ==========
        System.out.println("\n📌 PASO 5: Conductor acepta el viaje");
        conductor.aceptarViaje(viaje);
        System.out.println("   ✓ Estado: " + viaje.getEstado());
        
        // ========== 6. FINALIZAR VIAJE ==========
        System.out.println("\n📌 PASO 6: Finalizar Viaje");
        viaje.finalizarViaje();
        System.out.println("   ✓ Estado: " + viaje.getEstado());
        System.out.println("   ✓ Wallet del conductor: $" + conductor.getWallet());
        System.out.println("   ✓ Viajes completados: " + conductor.getViajesCompletados());
        
        // ========== 7. CALIFICACIONES ==========
        System.out.println("\n📌 PASO 7: Calificaciones mutuas");
        Calificacion califPasajero = new Calificacion(5, null, viaje, pasajero, conductor);
        Calificacion califConductor = new Calificacion(4, "Tráfico lento", viaje, conductor, pasajero);
        System.out.println("   ✓ Calificación promedio conductor: " + conductor.getCalificacionPromedio() + " ★");
        System.out.println("   ✓ Calificación promedio pasajero: " + pasajero.getCalificacionPromedio() + " ★");
        
        // ========== 8. SISTEMA DE BONOS ==========
        System.out.println("\n📌 PASO 8: Sistema de Bonos");
        System.out.println("   ✓ Viajes para próximo bono (8 viajes): " + (8 - conductor.getViajesCompletados()) + " viajes");
        
        // ========== 9. SIMULAR MÁS VIAJES PARA BONOS ==========
        System.out.println("\n📌 PASO 9: Simulando bonos por viajes");
        System.out.println("   Simulando 7 viajes más...");
        for (int i = 0; i < 7; i++) {
            conductor.incrementarViajesCompletados();
        }
        System.out.println("   ✓ Viajes completados totales: " + conductor.getViajesCompletados());
        System.out.println("   ✓ Wallet total: $" + conductor.getWallet());
        
        // ========== RESUMEN FINAL ==========
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║       RESUMEN DEL SISTEMA        ║");
        System.out.println("╚══════════════════════════════════╝");
        System.out.println("   Pasajero: " + pasajero.getNombre());
        System.out.println("   Conductor: " + conductor.getNombre());
        System.out.println("   Viajes realizados: " + conductor.getViajesCompletados());
        System.out.println("   Ganancias conductor: $" + conductor.getWallet());
        System.out.println("   Calificación conductor: " + conductor.getCalificacionPromedio() + " ★");
        System.out.println("   Calificación pasajero: " + pasajero.getCalificacionPromedio() + " ★");
        System.out.println("\n   🎉 SISTEMA FUNCIONANDO CORRECTAMENTE 🎉");
    }
}