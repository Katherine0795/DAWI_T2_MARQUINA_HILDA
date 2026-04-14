package com.example.atenciones.dtos;

import java.time.LocalDate;

public class AtencionDTO {

    private Integer id;
    private String nombrePaciente;
    private String apellidoPaciente;
    private String nombreMedico;
    private String apellidoMedico;
    private LocalDate fechaAtencion;
    private String referencia;

    public AtencionDTO() {
    }

    public AtencionDTO(String nombrePaciente, String apellidoPaciente,
                       String nombreMedico, String apellidoMedico,
                       LocalDate fechaAtencion) {
        this.nombrePaciente = nombrePaciente;
        this.apellidoPaciente = apellidoPaciente;
        this.nombreMedico = nombreMedico;
        this.apellidoMedico = apellidoMedico;
        this.fechaAtencion = fechaAtencion;
    }

    public AtencionDTO(Integer id, String nombrePaciente, String apellidoPaciente,
                       String nombreMedico, String apellidoMedico,
                       LocalDate fechaAtencion, String referencia) {
        this.id = id;
        this.nombrePaciente = nombrePaciente;
        this.apellidoPaciente = apellidoPaciente;
        this.nombreMedico = nombreMedico;
        this.apellidoMedico = apellidoMedico;
        this.fechaAtencion = fechaAtencion;
        this.referencia = referencia;
    }

    public static AtencionDTO fromEntity(com.example.atenciones.entities.Atencion atencion) {
        return new AtencionDTO(
                atencion.getId(),
                atencion.getNombrePaciente(),
                atencion.getApellidoPaciente(),
                atencion.getNombreMedico(),
                atencion.getApellidoMedico(),
                atencion.getFechaAtencion(),
                atencion.getReferencia()
        );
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
        return "AtencionDTO{" +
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
