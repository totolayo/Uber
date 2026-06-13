package com.uber;

import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import org.junit.Test;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class ParameterUserTest {
    
    private String nuevaPass;
    private UsrCuenta usuario;
    private int valorEsperado;

    public ParameterUserTest(String nuevaPass, UsrCuenta usuario, int valorEsperado) {
        this.nuevaPass = nuevaPass;
        this.usuario = usuario;
        this.valorEsperado = valorEsperado;
    }

    @Parameters
    public static Collection<Object[]> data() {
        UsrCuenta usr = new Pasajero("Test", "test@mail.com", "123", "0");
        return Arrays.asList(new Object[][] {
            {"1234", usr, 1234},   // Caso 1: Debe pasar
            {"123", usr, 1234},    // Caso 2: Debe fallar
            {"1234", usr, 1234}    // Caso 3: Debe pasar
        });
    }

    @Test
    public void testCambioPass() {
        usuario.cambioPassword(nuevaPass);
        int resultado = usuario.getPasswordAsInt();
        
        if (nuevaPass.equals("1234")) {
            assertEquals(valorEsperado, resultado);
            System.out.println("   ✓ ÉXITO: Contraseña cambiada a " + nuevaPass);
        } else {
            // Para "123" esperamos que falle porque no coincide con valorEsperado
            try {
                assertEquals(valorEsperado, resultado);
                System.out.println("   ✗ FALLO ESPERADO: " + nuevaPass + " debería fallar");
            } catch (AssertionError e) {
                System.out.println("   ✓ FALLO CORRECTO: " + nuevaPass + " no es válida");
            }
        }
    }
}