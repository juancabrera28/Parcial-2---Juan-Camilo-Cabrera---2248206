/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class EstudianteTest {

    @Test
    public void testConstructorYGetters() {
        LocalDate fecha = LocalDate.of(2010, 4, 20);
        Estudiante estudiante = new Estudiante("Juan", "Cra 1", "3112223333", fecha, "E001", "5A");

        assertEquals("Juan", estudiante.getNombre());
        assertEquals("Cra 1", estudiante.getDireccion());
        assertEquals("3112223333", estudiante.getTelefono());
        assertEquals("E001", estudiante.getCodigoEstudiante());
        assertEquals("5A", estudiante.getGrado());
    }

    @Test
    public void testMostrarInfoIncluyeDatos() {
        Estudiante estudiante = new Estudiante("Maria", "Calle 4", "3104445555",
                LocalDate.of(2011, 8, 12), "E002", "6B");

        String info = estudiante.mostrarInfo();
        assertTrue(info.contains("Estudiante ->"));
        assertTrue(info.contains("E002"));
        assertTrue(info.contains("6B"));
    }
}
