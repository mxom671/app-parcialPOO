/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author luisb
 */
public class Estudiante extends Persona {
    String codigoEstudiante;
    String carrera;

    public Estudiante(String nombre, String direccion, String telefono, String fechaNacimiento,
                      String codigoEstudiante, String carrera) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.codigoEstudiante = codigoEstudiante;
        this.carrera = carrera;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Estudiante");
        super.mostrarInfo();
        System.out.println("Codigo estudiante: " + codigoEstudiante);
        System.out.println("Carrera: " + carrera);
    }
}