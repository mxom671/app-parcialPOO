/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonaTest {

    @Test
    public void testCrearPersona() {
        Persona p = new Persona("Laura", "Calle 8", "310999000", "1990-03-15");
        assertEquals("Laura", p.nombre);
        assertEquals("Calle 8", p.direccion);
        assertEquals("310999000", p.telefono);
        assertEquals("1990-03-15", p.fechaNacimiento);
    }

    @Test
    public void testMostrarInfoNoNulo() {
        Persona p = new Persona("Laura", "Calle 8", "310999000", "1990-03-15");
        assertNotNull(p.nombre);
        assertNotNull(p.telefono);
    }
}
