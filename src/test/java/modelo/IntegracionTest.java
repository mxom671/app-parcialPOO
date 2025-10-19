/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class IntegracionTest {

    ArrayList<Profesor> profesores;
    ArrayList<Estudiante> estudiantes;

    @BeforeEach
    public void setUp() {
        profesores = new ArrayList<>();
        estudiantes = new ArrayList<>();

        profesores.add(new Profesor("Carlos Perez", "Calle 10", "312456789", "1980-05-10",
                "12345", "Matematicas", 40000, 80));
        profesores.add(new Profesor("Ana Gomez", "Av. 5", "300987654", "1975-08-20",
                "67890", "Fisica", 50000, 60));
        profesores.add(new Profesor("Luis Torres", "Calle 7", "310123456", "1982-03-15",
                "11223", "Quimica", 45000, 70));

        estudiantes.add(new Estudiante("Maria Lopez", "Cra 9", "321999888", "2004-10-05",
                "E001", "Ingenieria"));
        estudiantes.add(new Estudiante("Juan Diaz", "Calle 12", "300123987", "2003-02-25",
                "E002", "Arquitectura"));
    }

    @Test
    public void testIntegracionProfesoresYEstudiantes() {
        // Ordenar profesores por pago mensual
        Collections.sort(profesores, Comparator.comparingDouble(Profesor::calcularPagoMensual));

        // Verificar que el orden sea correcto (de menor a mayor)
        assertTrue(profesores.get(0).calcularPagoMensual() <= profesores.get(1).calcularPagoMensual());
        assertTrue(profesores.get(1).calcularPagoMensual() <= profesores.get(2).calcularPagoMensual());

        // Calcular total de prestaciones
        double totalPrestaciones = 0;
        for (Profesor p : profesores) {
            totalPrestaciones += p.calcularPrestaciones();
        }

        // Verificar que se haya calculado algo
        assertTrue(totalPrestaciones > 0);

        // Verificar que la lista de estudiantes se haya creado correctamente
        assertEquals(2, estudiantes.size());
        assertEquals("E001", estudiantes.get(0).codigoEstudiante);
    }

    @Test
    public void testIntegracionConDatosValidos() {
        Profesor prof = profesores.get(0);
        Estudiante est = estudiantes.get(0);

        // Validar interacción básica entre objetos distintos
        assertNotNull(prof.nombre);
        assertNotNull(est.nombre);
        assertNotEquals(prof.nombre, est.nombre);

        // Validar que ambos imprimen información sin errores
        prof.mostrarInfo();
        est.mostrarInfo();
    }
}
