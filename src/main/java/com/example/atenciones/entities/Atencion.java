package com.example.atenciones.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "atencion")
public class Atencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100, name = "nombre_paciente")
    private String nombrePaciente;

    @Column(nullable = false, length = 100, name = "apellido_paciente")
    private String apellidoPaciente;

    @Column(nullable = false, length = 100, name = "nombre_medico")
    private String nombreMedico;

    @Column(nullable = false, length = 100, name = "apellido_medico")
    private String apellidoMedico;

    @Column(nullable = false, name = "fecha_atencion")
    private LocalDate fechaAtencion;

    @Column(length = 255)
    private String referencia;

    public Atencion() {
    }

    public Atencion(String nombrePaciente, String apellidoPaciente, 
                   String nombreMedico, String apellidoMedico, 
                   LocalDate fechaAtencion) {
        this.nombrePaciente = nombrePaciente;
        this.apellidoPaciente = apellidoPaciente;
        this.nombreMedico = nombreMedico;
        this.apellidoMedico = apellidoMedico;
        this.fechaAtencion = fechaAtencion;
    }

    public Atencion(String nombrePaciente, String apellidoPaciente, 
                   String nombreMedico, String apellidoMedico, 
                   LocalDate fechaAtencion, String referencia) {
        this(nombrePaciente, apellidoPaciente, nombreMedico, apellidoMedico, fechaAtencion);
        this.referencia = referencia;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getApellidoPaciente() {
        return apellidoPaciente;
    }

    public void setApellidoPaciente(String apellidoPaciente) {
        this.apellidoPaciente = apellidoPaciente;
    }

    public String getNombreMedico() {
        return nombreMedico;
    }

    public void setNombreMedico(String nombreMedico) {
        this.nombreMedico = nombreMedico;
    }

    public String getApellidoMedico() {
        return apellidoMedico;
    }

    public void setApellidoMedico(String apellidoMedico) {
        this.apellidoMedico = apellidoMedico;
    }

    public LocalDate getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(LocalDate fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    @Override
    public String toString() {
        return "Atencion{" +
                "id=" + id +
                ", nombrePaciente='" + nombrePaciente + '\'' +
                ", apellidoPaciente='" + apellidoPaciente + '\'' +
                ", nombreMedico='" + nombreMedico + '\'' +
                ", apellidoMedico='" + apellidoMedico + '\'' +
                ", fechaAtencion=" + fechaAtencion +
                ", referencia='" + referencia + '\'' +
                '}';
    }
}
