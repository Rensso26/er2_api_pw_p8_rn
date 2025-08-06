package uce.edu.ec.Service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.reposirtory.IEstudianteRepo;
import uce.edu.ec.reposirtory.model.Estudiante;

import java.util.List;

@ApplicationScoped
public class EstudianteServiceImpl implements IEstudianteService{

    @Inject
    private IEstudianteRepo estudianteRepo;

    @Override
    public Estudiante obtenerEstudiante(Double cedula) {
        return estudianteRepo.obtenerEstudiante(cedula);
    }

    @Override
    public List<Estudiante> obtenerTodosEstudiantes() {
        return this.estudianteRepo.obtenerTodosEstudiantes();
    }

    @Override
    public void guardarEstudiante(Estudiante estudiante) {
        this.estudianteRepo.guardarEstudiante(estudiante);
    }
}
