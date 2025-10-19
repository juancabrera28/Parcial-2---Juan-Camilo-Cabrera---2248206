/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal;

/**
 *
 * @author juanc
 */
import Modelo.*;
import javax.swing.JOptionPane;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Colegio colegio = new Colegio();
        boolean continuar = true;

        while (continuar) {
            String menu = "Seleccione una opción:\\n" + "1. Agregar Profesor\\n" + "2. Agregar Estudiante\\n" + "3. Ver Reporte de Estudiantes\\n" + "4. Ver Reporte de Profesores (por salario)\\n" + "5. Salir";

            String opcion = JOptionPane.showInputDialog(menu);
            if (opcion == null) break;

            switch (opcion) {
                case "1":
                    agregarProfesor(colegio);
                    break;
                case "2":
                    agregarEstudiante(colegio);
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, colegio.reporteEstudiantes());
                    break;
                case "4":
                    JOptionPane.showMessageDialog(null, colegio.reporteProfesoresPorSalario());
                    break;
                case "5":
                    continuar = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        }

        JOptionPane.showMessageDialog(null, "Programa finalizado.");
    }

    private static void agregarProfesor(Colegio colegio) {
        String nombre = JOptionPane.showInputDialog("Nombre del profesor:");
        String direccion = JOptionPane.showInputDialog("Dirección:");
        String telefono = JOptionPane.showInputDialog("Teléfono:");
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Año de nacimiento:"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Mes de nacimiento:"));
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Día de nacimiento:"));
        LocalDate fecha = LocalDate.of(anio, mes, dia);
        String cedula = JOptionPane.showInputDialog("Cédula:");
        String area = JOptionPane.showInputDialog("Área de trabajo:");
        double salarioHora = Double.parseDouble(JOptionPane.showInputDialog("Salario por hora:"));
        double horas = Double.parseDouble(JOptionPane.showInputDialog("Horas trabajadas en el mes:"));

        Profesor profesor = new Profesor(nombre, direccion, telefono, fecha, cedula, area, salarioHora, horas);
        colegio.agregarProfesor(profesor);

        JOptionPane.showMessageDialog(null, "Profesor agregado correctamente.\\n" + profesor.mostrarInfo());
    }

    private static void agregarEstudiante(Colegio colegio) {
        String nombre = JOptionPane.showInputDialog("Nombre del estudiante:");
        String direccion = JOptionPane.showInputDialog("Dirección:");
        String telefono = JOptionPane.showInputDialog("Teléfono:");
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Año de nacimiento:"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Mes de nacimiento:"));
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Día de nacimiento:"));
        LocalDate fecha = LocalDate.of(anio, mes, dia);
        String codigo = JOptionPane.showInputDialog("Código del estudiante:");
        String grado = JOptionPane.showInputDialog("Grado:");

        Estudiante estudiante = new Estudiante(nombre, direccion, telefono, fecha, codigo, grado);
        colegio.agregarEstudiante(estudiante);

        JOptionPane.showMessageDialog(null, "Estudiante agregado correctamente.\\n" + estudiante.mostrarInfo());
    }
}
