/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class ProfesorTest {

    @Test
    public void testCalculoPagoYPrestaciones() {
        Profesor profesor = new Profesor("Laura", "Calle 2", "3105550000",
                LocalDate.of(1985, 3, 15), "12345", "Matemáticas", 20000, 40);

        assertEquals(960000, profesor.calcularPago(), 0.001);
        assertEquals(0.17 * 960000, profesor.calcularPrestaciones(), 0.001);
    }

    @Test
    public void testCalculoPagoSobrecarga() {
        Profesor profesor = new Profesor("Laura", "Calle 2", "3105550000",
                LocalDate.of(1985, 3, 15), "12345", "Matemáticas", 10000, 10);

        double pagoConHoras = profesor.calcularPago(5); // 10000 * 5 * 1.2 = 60000
        assertEquals(60000, pagoConHoras, 0.001);
    }

    @Test
    public void testMostrarInfoIncluyeDatos() {
        Profesor profesor = new Profesor("Pedro", "Calle 3", "3201112222",
                LocalDate.of(1980, 6, 10), "9876", "Física", 15000, 50);

        String info = profesor.mostrarInfo();
        assertTrue(info.contains("Profesor ->"));
        assertTrue(info.contains("9876"));
        assertTrue(info.contains("Física"));
    }

    @Test
    public void testCompareToOrdenaPorPago() {
        Profesor p1 = new Profesor("A", "Dir", "T", LocalDate.of(1980, 1, 1),
                "1", "Area", 10000, 10); // 120000
        Profesor p2 = new Profesor("B", "Dir", "T", LocalDate.of(1980, 1, 1),
                "2", "Area", 10000, 20); // 240000

        assertTrue(p1.compareTo(p2) < 0);
        assertTrue(p2.compareTo(p1) > 0);
    }
}
