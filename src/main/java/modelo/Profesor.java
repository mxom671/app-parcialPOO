/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author luisb
 */
public class Profesor extends Persona {
    String cedula;
    String area;
    double salarioHora;
    int horasDictadas;

    public Profesor(String nombre, String direccion, String telefono, String fechaNacimiento,
                    String cedula, String area, double salarioHora, int horasDictadas) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.cedula = cedula;
        this.area = area;
        this.salarioHora = salarioHora;
        this.horasDictadas = horasDictadas;
    }

    public double calcularPagoMensual() {
        double pago = salarioHora * horasDictadas;
        double adicional = pago * 0.20;
        return pago + adicional;
    }

    public double calcularPrestaciones() {
        double totalPago = calcularPagoMensual();
        return totalPago * 0.17;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Profesor");
        super.mostrarInfo();
        System.out.println("Cedula: " + cedula);
        System.out.println("Area: " + area);
        System.out.println("Salario por hora: " + salarioHora);
        System.out.println("Horas dictadas: " + horasDictadas);
        System.out.println("Pago mensual total: " + calcularPagoMensual());
        System.out.println("Prestaciones sociales: " + calcularPrestaciones());
    }
}