package com.uber;

import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import org.junit.Test;
import java.util.Arrays;
import java.util.Collection;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

@RunWith(Parameterized.class)
public class ParameterMailTest {
    
    private String email;
    private boolean esperado;

    public ParameterMailTest(String email, boolean esperado) {
        this.email = email;
        this.esperado = esperado;
    }

    @Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
            {"usuario@dominio.com", true},      // Válido - Debe pasar
            {"invalido@dominio", false},        // Inválido - Debe fallar
            {"sinArroba.com", false}            // Inválido - Debe fallar
        });
    }

     public static boolean validarMail(String email) {
        if (email == null) return false;
        
        if (email.length() >= 20) return false;
           
        if (!email.contains("@") || !email.contains(".")) return false;
        
        Pattern pattern = Pattern.compile(
            "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
        );
        Matcher matcher = pattern.matcher(email);
        return matcher.find();
    }


    @Test
    public void testValidarEmail() {
        boolean resultado = validarMail(email);
        
        if (esperado) {
            assertTrue(resultado);
            System.out.println("   ✓ ÉXITO: " + email + " es válido");
        } else {
            assertFalse(resultado);
            System.out.println("   ✓ FALLO CORRECTO: " + email + " es inválido");
        }
    }
}