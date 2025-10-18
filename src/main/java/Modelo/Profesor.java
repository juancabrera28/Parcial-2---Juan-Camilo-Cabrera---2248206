/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanc
 */
import java.time.LocalDate;

public class Profesor extends Persona implements Comparable<Profesor> {
    private String cedula;
    private String area;
    private double salarioPorHora;
    private double horasTrabajadasMes;

    public Profesor(String nombre, String direccion, String telefono, LocalDate fechaNacimiento,
                    String cedula, String area, double salarioPorHora, double horasTrabajadasMes) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.cedula = cedula;
        this.area = area;
        this.salarioPorHora = salarioPorHora;
        this.horasTrabajadasMes = horasTrabajadasMes;
    }

    public double calcularPago() {
        double base = salarioPorHora * horasTrabajadasMes;
        double adicional = 0.20 * base;
        return base + adicional;
    }

    public double calcularPago(double horas) {
        double base = salarioPorHora * horas;
        double adicional = 0.20 * base;
        return base + adicional;
    }

    public double calcularPrestaciones() {
        return 0.17 * calcularPago();
    }

    @Override
    public String mostrarInfo() {
        return String.format("Profesor -> %s, Cedula: %s, Area: %s, PagoMes: %.2f, Prestaciones: %.2f",
                super.mostrarInfo(), cedula, area, calcularPago(), calcularPrestaciones());
    }

    public String getCedula() { return cedula; }
    public String getArea() { return area; }
    public double getSalarioPorHora() { return salarioPorHora; }
    public double getHorasTrabajadasMes() { return horasTrabajadasMes; }

    @Override
    public int compareTo(Profesor other) {
        return Double.compare(this.calcularPago(), other.calcularPago());
    }

    @Override
    public String toString() {
        return String.format("%s - Pago: %.2f - Prestaciones: %.2f", getNombre(), calcularPago(), calcularPrestaciones());
    }
}
