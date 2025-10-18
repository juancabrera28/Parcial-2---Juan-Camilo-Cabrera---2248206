/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanc
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Colegio {
    private List<Profesor> profesores;
    private List<Estudiante> estudiantes;

    public Colegio() {
        this.profesores = new ArrayList<>();
        this.estudiantes = new ArrayList<>();
    }

    public void agregarProfesor(Profesor p) { profesores.add(p); }
    public void agregarEstudiante(Estudiante e) { estudiantes.add(e); }

    public List<Estudiante> listarEstudiantes() {
        return new ArrayList<>(estudiantes);
    }

    public List<Profesor> listarProfesoresOrdenadosPorSalarioAsc() {
        List<Profesor> copia = new ArrayList<>(profesores);
        Collections.sort(copia);
        return copia;
    }

    public double totalPrestacionesProfesores() {
        return profesores.stream().mapToDouble(Profesor::calcularPrestaciones).sum();
    }

    public String reporteEstudiantes() {
    StringBuilder sb = new StringBuilder();
    sb.append("--- Lista de Estudiantes ---\n");
    for (Estudiante e : estudiantes) {
        sb.append(e.toString()).append("\n");
    }
    return sb.toString();
}

    public String reporteProfesoresPorSalario() {
    StringBuilder sb = new StringBuilder();
    sb.append("--- Profesores (Pago ascendente) ---\n");
    for (Profesor p : listarProfesoresOrdenadosPorSalarioAsc()) {
        sb.append(p.toString()).append("\n");
    }
    sb.append(String.format("Total Prestaciones (todos): %.2f\n", totalPrestacionesProfesores()));
    return sb.toString();
    }
}
