package uce.edu.ec.reposirtory;

import uce.edu.ec.reposirtory.model.Estudiante;

import java.util.List;

public interface IEstudianteRepo {

    public Estudiante obtenerEstudiante(Double cedula);
    public List<Estudiante> obtenerTodosEstudiantes();
    public void guardarEstudiante(Estudiante estudiante);
}
