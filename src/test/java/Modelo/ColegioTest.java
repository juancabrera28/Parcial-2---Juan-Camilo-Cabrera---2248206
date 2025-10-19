/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ColegioTest {

    @Test
    public void testAgregarYListarEstudiantes() {
        Colegio colegio = new Colegio();
        Estudiante e1 = new Estudiante("Ana", "Calle 1", "3001112222",
                LocalDate.of(2010, 2, 1), "E001", "5A");
        colegio.agregarEstudiante(e1);

        List<Estudiante> lista = colegio.listarEstudiantes();
        assertEquals(1, lista.size());
        assertEquals("Ana", lista.get(0).getNombre());
    }

    @Test
    public void testAgregarYListarProfesoresOrdenados() {
        Colegio colegio = new Colegio();
        Profesor p1 = new Profesor("A", "Dir", "T", LocalDate.of(1980, 1, 1),
                "1", "Area", 10000, 10);
        Profesor p2 = new Profesor("B", "Dir", "T", LocalDate.of(1980, 1, 1),
                "2", "Area", 10000, 20);
        colegio.agregarProfesor(p1);
        colegio.agregarProfesor(p2);

        List<Profesor> ordenados = colegio.listarProfesoresOrdenadosPorSalarioAsc();
        assertEquals(2, ordenados.size());
        assertTrue(ordenados.get(0).calcularPago() <= ordenados.get(1).calcularPago());
    }

    @Test
    public void testTotalPrestacionesProfesores() {
        Colegio colegio = new Colegio();
        Profesor p1 = new Profesor("A", "Dir", "T", LocalDate.of(1980, 1, 1),
                "1", "Area", 10000, 10);
        Profesor p2 = new Profesor("B", "Dir", "T", LocalDate.of(1980, 1, 1),
                "2", "Area", 10000, 20);
        colegio.agregarProfesor(p1);
        colegio.agregarProfesor(p2);

        double totalEsperado = p1.calcularPrestaciones() + p2.calcularPrestaciones();
        assertEquals(totalEsperado, colegio.totalPrestacionesProfesores(), 0.001);
    }

    @Test
    public void testReportesGeneranTexto() {
        Colegio colegio = new Colegio();
        Profesor p = new Profesor("A", "Dir", "T", LocalDate.of(1980, 1, 1),
                "1", "Area", 10000, 10);
        Estudiante e = new Estudiante("B", "Dir", "T", LocalDate.of(2010, 1, 1),
                "E1", "5A");
        colegio.agregarProfesor(p);
        colegio.agregarEstudiante(e);

        String reporteE = colegio.reporteEstudiantes();
        String reporteP = colegio.reporteProfesoresPorSalario();

        assertTrue(reporteE.contains("Estudiantes"));
        assertTrue(reporteP.contains("Profesores"));
        assertTrue(reporteP.contains("Total Prestaciones"));
    }
}
