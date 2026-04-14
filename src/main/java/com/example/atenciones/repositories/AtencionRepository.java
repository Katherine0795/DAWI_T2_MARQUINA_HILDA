package com.example.atenciones.repositories;

import com.example.atenciones.entities.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface AtencionRepository extends JpaRepository<Atencion, Integer> {

    @Query("SELECT a FROM Atencion a " +
           "WHERE a.nombrePaciente = :nombrePaciente AND a.apellidoPaciente = :apellidoPaciente " +
           "ORDER BY a.fechaAtencion DESC")
    List<Atencion> obtenerHistorialPaciente(
            @Param("nombrePaciente") String nombrePaciente,
            @Param("apellidoPaciente") String apellidoPaciente
    );

    @Query("SELECT a FROM Atencion a " +
           "WHERE a.fechaAtencion >= :fechaInicio AND a.fechaAtencion <= :fechaFin " +
           "ORDER BY a.fechaAtencion DESC")
    List<Atencion> obtenerPorRangoFechas(
            @Param("fechaInicio") LocalDate fechaInicio,
            @Param("fechaFin") LocalDate fechaFin
    );
}
