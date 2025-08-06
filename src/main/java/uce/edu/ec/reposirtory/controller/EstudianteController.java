package uce.edu.ec.reposirtory.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import uce.edu.ec.Service.EstudianteServiceImpl;
import uce.edu.ec.Service.mapper.EstudianteMapper;
import uce.edu.ec.Service.to.EstudianteTo;
import uce.edu.ec.reposirtory.model.Estudiante;

import java.util.List;
import java.util.stream.Collectors;

@Path("/estudiantes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class EstudianteController {

    @Inject
    private EstudianteServiceImpl estudianteService;

    @GET
    @Path("")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response obtenerTodos(){
        List<EstudianteTo> Estudiantesto = estudianteService.obtenerTodosEstudiantes().stream().map(EstudianteMapper::toTo).collect(Collectors.toList());
        return Response.status(Response.Status.ACCEPTED).entity(Estudiantesto).build();
    }

    @GET
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response obtenerPorCedula(@PathParam("id")Double cedula){
        EstudianteTo estudianteTo = EstudianteMapper.toTo(estudianteService.obtenerEstudiante(cedula));
        return Response.status(Response.Status.ACCEPTED).entity(estudianteTo).build();
    }

    @POST
    @Path("")
    public Response guardar(@RequestBody EstudianteTo estudianteTo){
        Estudiante estudiante = EstudianteMapper.toEntity(estudianteTo);
        estudianteService.guardarEstudiante(estudiante);
        return Response.status(Response.Status.ACCEPTED).entity(estudiante).build();
    }
}
