/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProfesorTest {

    @Test
    public void testCrearProfesor() {
        Profesor prof = new Profesor("Carlos", "Calle 10", "312456789", "1980-05-10",
                "12345", "Matematicas", 40000, 80);

        assertEquals("Carlos", prof.nombre);
        assertEquals("12345", prof.cedula);
        assertEquals("Matematicas", prof.area);
        assertEquals(40000, prof.salarioHora);
        assertEquals(80, prof.horasDictadas);
    }

    @Test
    public void testCalcularPagoMensual() {
        Profesor prof = new Profesor("Carlos", "Calle 10", "312456789", "1980-05-10",
                "12345", "Matematicas", 40000, 80);

        double pago = prof.calcularPagoMensual();
        // Salario base = 40000 * 80 = 3,200,000 + 20% adicional = 3,840,000
        assertEquals(3840000, pago, 0.001);
    }

    @Test
    public void testCalcularPrestaciones() {
        Profesor prof = new Profesor("Carlos", "Calle 10", "312456789", "1980-05-10",
                "12345", "Matematicas", 40000, 80);

        double prestaciones = prof.calcularPrestaciones();
        // 17% de 3,840,000 = 652,800
        assertEquals(652800, prestaciones, 0.001);
    }
}
