package uce.edu.ec.reposirtory.model;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "estudiante")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estudiante")
    public Integer id;

    @Column(name = "nombre_estudiante")
    public String nombre;

    @Column(name = "apellido_estudiante")
    public String apellido;

    @Column(name = "cedula_estudiante")
    public Double cedula;
    @Column(name = "fecha_estudiante")
    public Date fechaNacimiento;

    @Column(name = "genero_estudiante")
    public String genero;

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Double getCedula() {
        return cedula;
    }

    public void setCedula(Double cedula) {
        this.cedula = cedula;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}
