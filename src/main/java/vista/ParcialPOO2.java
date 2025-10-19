/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vista;

/**
 *
 * @author luisb
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import modelo.Profesor;
import modelo.Estudiante;

public class ParcialPOO2 {
    public static void main(String[] args) {

        ArrayList<Profesor> profesores = new ArrayList<>();
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        // Crear profesores
        profesores.add(new Profesor("Carlos Perez", "Calle 10", "312456789", "1980-05-10",
                "12345", "Matematicas", 40000, 80));
        profesores.add(new Profesor("Ana Gomez", "Av. 5", "300987654", "1975-08-20",
                "67890", "Fisica", 50000, 60));
        profesores.add(new Profesor("Luis Torres", "Calle 7", "310123456", "1982-03-15",
                "11223", "Quimica", 45000, 70));

        // Crear estudiantes
        estudiantes.add(new Estudiante("Maria Lopez", "Cra 9", "321999888", "2004-10-05",
                "E001", "Ingenieria"));
        estudiantes.add(new Estudiante("Juan Diaz", "Calle 12", "300123987", "2003-02-25",
                "E002", "Arquitectura"));
        estudiantes.add(new Estudiante("Sofia Herrera", "Av. 6", "310555111", "2005-07-14",
                "E003", "Medicina"));

        // Reporte estudiantes
        System.out.println("LISTA DE ESTUDIANTES");
        for (Estudiante e : estudiantes) {
            e.mostrarInfo();
            System.out.println();
        }

        // Ordenar profesores por salario total (de menor a mayor)
        Collections.sort(profesores, Comparator.comparingDouble(Profesor::calcularPagoMensual));

        // Reporte profesores
        System.out.println("LISTA DE PROFESORES");
        for (Profesor p : profesores) {
            p.mostrarInfo();
            System.out.println();
        }

        // Total prestaciones
        double totalPrestaciones = 0;
        for (Profesor p : profesores) {
            totalPrestaciones += p.calcularPrestaciones();
        }

        System.out.println("TOTAL PRESTACIONES SOCIALES: " + totalPrestaciones);
    }
}
