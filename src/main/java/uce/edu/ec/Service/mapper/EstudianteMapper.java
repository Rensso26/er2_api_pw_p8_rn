package uce.edu.ec.Service.mapper;

import uce.edu.ec.Service.to.EstudianteTo;
import uce.edu.ec.reposirtory.model.Estudiante;

public class EstudianteMapper {

    public static EstudianteTo toTo(Estudiante estudiante){
        EstudianteTo eTo = new EstudianteTo();
        eTo.setId(estudiante.getId());
        eTo.setNombre(estudiante.getNombre());
        eTo.setApellido(estudiante.getApellido());
        eTo.setCedula(estudiante.getCedula());
        eTo.setFechaNacimiento(estudiante.getFechaNacimiento());
        eTo.setGenero(estudiante.getGenero());
        return eTo;
    }

    public static Estudiante toEntity(EstudianteTo eTo){
        Estudiante e = new Estudiante();
        e.setId(eTo.getId());
        e.setNombre(eTo.getNombre());
        e.setApellido(eTo.getApellido());
        e.setCedula(eTo.getCedula());
        e.setFechaNacimiento(eTo.getFechaNacimiento());
        e.setGenero(eTo.getGenero());
        return e;
    }
}
