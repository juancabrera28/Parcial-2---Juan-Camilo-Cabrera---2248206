/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class PersonaTest {

    @Test
    public void testConstructorYGetters() {
        LocalDate fecha = LocalDate.of(2000, 1, 1);
        Persona persona = new Persona("Ana", "Calle 1", "3001234567", fecha);

        assertEquals("Ana", persona.getNombre());
        assertEquals("Calle 1", persona.getDireccion());
        assertEquals("3001234567", persona.getTelefono());
        assertEquals(fecha, persona.getFechaNacimiento());
    }

    @Test
    public void testMostrarInfo() {
        Persona persona = new Persona("Carlos", "Av 9", "3119990000", LocalDate.of(1995, 5, 10));
        String info = persona.mostrarInfo();

        assertTrue(info.contains("Carlos"));
        assertTrue(info.contains("Av 9"));
        assertTrue(info.contains("3119990000"));
    }
}
