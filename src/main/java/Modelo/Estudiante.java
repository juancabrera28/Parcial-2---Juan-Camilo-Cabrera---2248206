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

public class Estudiante extends Persona {
    private String codigoEstudiante;
    private String grado;

    public Estudiante(String nombre, String direccion, String telefono, LocalDate fechaNacimiento,
                      String codigoEstudiante, String grado) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.codigoEstudiante = codigoEstudiante;
        this.grado = grado;
    }

    @Override
    public String mostrarInfo() {
        return String.format("Estudiante -> %s, Codigo: %s, Grado: %s",
                super.mostrarInfo(), codigoEstudiante, grado);
    }

    public String getCodigoEstudiante() { return codigoEstudiante; }
    public String getGrado() { return grado; }

    @Override
    public String toString() {
        return String.format("%s - Codigo: %s - Grado: %s", getNombre(), codigoEstudiante, grado);
    }
}
