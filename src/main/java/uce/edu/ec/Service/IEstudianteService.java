package uce.edu.ec.Service;

import uce.edu.ec.reposirtory.model.Estudiante;

import java.util.List;

public interface IEstudianteService {

    public Estudiante obtenerEstudiante(Double cedula);
    public List<Estudiante> obtenerTodosEstudiantes();
    public void guardarEstudiante(Estudiante estudiante);
}