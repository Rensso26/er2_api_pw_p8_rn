package uce.edu.ec.reposirtory;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import uce.edu.ec.reposirtory.model.Estudiante;

import java.util.List;

@ApplicationScoped
@Transactional
public class EstudianteRepoImpl implements IEstudianteRepo{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Estudiante obtenerEstudiante(Double cedula) {
        TypedQuery<Estudiante> myQuery = entityManager.createQuery("SELECT Estudiante e FROM Estudiante WHERE e.cedula =:cedula", Estudiante.class);
        myQuery.setParameter("cedula", cedula);
        System.out.println(cedula);
        return myQuery.getSingleResult();
    }

    @Override
    public List<Estudiante> obtenerTodosEstudiantes() {
        TypedQuery<Estudiante> myQuery = entityManager.createQuery("FROM Estudiante ", Estudiante.class);
        return myQuery.getResultList();
    }

    @Override
    public void guardarEstudiante(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }
}
