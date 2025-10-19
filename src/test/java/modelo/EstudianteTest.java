/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstudianteTest {

    @Test
    public void testCrearEstudiante() {
        Estudiante e = new Estudiante("Maria", "Cra 9", "321999888", "2004-10-05", "E001", "Ingenieria");

        assertEquals("Maria", e.nombre);
        assertEquals("Cra 9", e.direccion);
        assertEquals("E001", e.codigoEstudiante);
        assertEquals("Ingenieria", e.carrera);
    }

    @Test
    public void testMostrarInfoNoNulo() {
        Estudiante e = new Estudiante("Maria", "Cra 9", "321999888", "2004-10-05", "E001", "Ingenieria");

        assertNotNull(e.nombre);
        assertNotNull(e.carrera);
    }
}