package com.uber;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UsuarioTest {
    
    private static Usuario usr;
    private static int testCounter = 1;

    @BeforeAll
    static void antesDeTodo() {
    usr = new Usuario("Juanjo", 1212);
    System.out.println("TEST de usuario");
    }

    @AfterAll
    static void despuesDeTodo() {
        LocalDate ayer = LocalDate.now().minusDays(1);
        System.out.println(ayer + " - Fin de las pruebas ");
    }

    @BeforeEach
    void setUp() {
        System.out.println("Test número: " + testCounter++);
    }

    @AfterEach
    void tearDown() {
        System.out.println("-----------------------");
    }

    @Test
    @Order(1)
    void testValidatorUsr() {
        int contra = 2222;
        boolean resultado = usr.validatorPassword(contra);
        assertFalse(resultado, "Debería fallar porque la contraseña es 1212");
        System.out.println("   ✓ testValidatorUsr: FALLA como se esperaba");
    }

    @Test
    @Order(2)
    void testValidatorEmail() {
        String email = "test@example.com";
        boolean tieneArroba = email.contains("@");
        boolean tienePunto = email.contains(".");
        boolean menosDe20 = email.length() < 20;
        
        assertTrue(tieneArroba && tienePunto && menosDe20,
                   "El email debe tener @, . y menos de 20 caracteres");
        System.out.println("   ✓ testValidatorEmail: EXITOSO");
    }

    @Test
    @Order(3)
    void testCambioPass() {
        String newPass = "1234";
        usr.cambioPassword(newPass);
        assertEquals(1234, usr.getPasswordAsInt(), "La contraseña debería ser 1234");
        System.out.println("   ✓ testCambioPass: EXITOSO - Contraseña cambiada a " + newPass);
    }

    @Test
    @Order(4)
    @Timeout(30)
    void testDelay() throws InterruptedException {
    usr.delay(50);
    System.out.println("   ✗ testDelay: TIMEOUT - Esto no se ejecutará");
    }

    @Test
    @Order(5)
    void testUsuariosDiferentes() {
        Usuario u1 = new Usuario("Ana", 1111);
        Usuario u2 = new Usuario("Luis", 2222);
        assertNotSame(u1, u2);
        assertTrue(u1.usuariosDiferentes(u2));
        System.out.println("   ✓ testUsuariosDiferentes: EXITOSO");
    }
}