/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Principal;

import Modelo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class Maintest {

    private Colegio colegio;

    @BeforeEach
    public void setUp() {
        colegio = new Colegio();
    }

    @Test
    public void Maintest() {
        Profesor prof1 = new Profesor(
                "Ana Pérez", "Calle 1", "3001112222",
                LocalDate.of(1980, 5, 10), "123456", "Matemáticas", 20000, 80
        );

        Profesor prof2 = new Profesor(
                "Carlos Ruiz", "Calle 2", "3003334444",
                LocalDate.of(1975, 3, 20), "654321", "Física", 25000, 60
        );

        Estudiante est1 = new Estudiante(
                "Juanito", "Carrera 1", "3101112222",
                LocalDate.of(2010, 2, 1), "E001", "5A"
        );

        Estudiante est2 = new Estudiante(
                "Mariana", "Carrera 2", "3103334444",
                LocalDate.of(2009, 7, 12), "E002", "6B"
        );

        colegio.agregarProfesor(prof1);
        colegio.agregarProfesor(prof2);
        colegio.agregarEstudiante(est1);
        colegio.agregarEstudiante(est2);

        assertEquals(2, colegio.listarProfesoresOrdenadosPorSalarioAsc().size(), "Debe haber 2 profesores");
        assertEquals(2, colegio.listarEstudiantes().size(), "Debe haber 2 estudiantes");

        double pago1 = prof1.calcularPago();
        double pago2 = prof2.calcularPago();
        assertTrue(pago1 <= pago2, "Los profesores deben estar ordenados por salario ascendente");

        double totalPrest = colegio.totalPrestacionesProfesores();
        double esperado = prof1.calcularPrestaciones() + prof2.calcularPrestaciones();
        assertEquals(esperado, totalPrest, 0.001, "El total de prestaciones debe coincidir");

        String reporteEstudiantes = colegio.reporteEstudiantes();
        assertTrue(reporteEstudiantes.contains("Juanito"));
        assertTrue(reporteEstudiantes.contains("Mariana"));

        String reporteProfesores = colegio.reporteProfesoresPorSalario();
        assertTrue(reporteProfesores.contains("Matemáticas"));
        assertTrue(reporteProfesores.contains("Física"));
        assertTrue(reporteProfesores.contains("Total Prestaciones"));
    }

    @Test
    public void Maintest() {
        Profesor prof = new Profesor(
                "Luis Gómez", "Calle 5", "3015557777",
                LocalDate.of(1985, 8, 15), "998877", "Química", 15000, 100
        );

        Persona persona = prof;
        String info = persona.mostrarInfo();

        assertTrue(info.contains("Profesor ->"), "El método mostrarInfo debe usar polimorfismo");
        assertTrue(info.contains("Química"), "Debe incluir el área de trabajo");

        double pagoOriginal = prof.calcularPago();
        double pagoReducido = prof.calcularPago(50); 

        assertNotEquals(pagoOriginal, pagoReducido, "Los resultados deben variar según el parámetro");
        assertTrue(pagoReducido < pagoOriginal, "El pago con menos horas debe ser menor");
    }
}
