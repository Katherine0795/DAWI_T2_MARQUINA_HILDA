package com.example.atenciones.controllers;

import com.example.atenciones.dtos.AtencionDTO;
import com.example.atenciones.entities.Atencion;
import com.example.atenciones.repositories.AtencionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/atenciones")
public class AtencionController {

    @Autowired
    private AtencionRepository atencionRepository;

    @GetMapping
    public ResponseEntity<List<AtencionDTO>> listarTodasLasAtenciones() {
        List<Atencion> atenciones = atencionRepository.findAll();
        List<AtencionDTO> atencionesDtos = atenciones.stream()
                .map(AtencionDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(atencionesDtos);
    }

    @PostMapping
    public ResponseEntity<AtencionDTO> crearAtencion(@RequestBody AtencionDTO atencionDTO) {
        // Validar que los campos obligatorios estén presentes
        if (atencionDTO.getNombrePaciente() == null || atencionDTO.getNombrePaciente().trim().isEmpty() ||
            atencionDTO.getApellidoPaciente() == null || atencionDTO.getApellidoPaciente().trim().isEmpty() ||
            atencionDTO.getNombreMedico() == null || atencionDTO.getNombreMedico().trim().isEmpty() ||
            atencionDTO.getApellidoMedico() == null || atencionDTO.getApellidoMedico().trim().isEmpty() ||
            atencionDTO.getFechaAtencion() == null) {
            return ResponseEntity.badRequest().build();
        }

        // Crear la entidad a partir del DTO
        Atencion atencion = new Atencion(
                atencionDTO.getNombrePaciente(),
                atencionDTO.getApellidoPaciente(),
                atencionDTO.getNombreMedico(),
                atencionDTO.getApellidoMedico(),
                atencionDTO.getFechaAtencion(),
                atencionDTO.getReferencia()
        );

        // Guardar en la base de datos
        Atencion atencionGuardada = atencionRepository.save(atencion);
        AtencionDTO atencionGuardadaDTO = AtencionDTO.fromEntity(atencionGuardada);

        return ResponseEntity.status(HttpStatus.CREATED).body(atencionGuardadaDTO);
    }

    @GetMapping("/historial")
    public ResponseEntity<List<AtencionDTO>> obtenerHistorialPaciente(
            @RequestParam(required = true) String nombrePaciente,
            @RequestParam(required = true) String apellidoPaciente) {

        // Validar parámetros
        if (nombrePaciente == null || nombrePaciente.trim().isEmpty() ||
            apellidoPaciente == null || apellidoPaciente.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        // Buscar el historial
        List<Atencion> historial = atencionRepository.obtenerHistorialPaciente(
                nombrePaciente, apellidoPaciente);

        // Si no hay registros, retornar 404
        if (historial.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Convertir a DTOs
        List<AtencionDTO> historialDtos = historial.stream()
                .map(AtencionDTO::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(historialDtos);
    }

    @GetMapping("/rango")
    public ResponseEntity<List<AtencionDTO>> obtenerPorRangoFechas(
            @RequestParam(required = true) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam(required = true) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {

        // Validar parámetros
        if (fechaInicio == null || fechaFin == null) {
            return ResponseEntity.badRequest().build();
        }

        // Buscar atenciones en el rango
        List<Atencion> atenciones = atencionRepository.obtenerPorRangoFechas(
                fechaInicio, fechaFin);

        // Si no hay registros, retornar 404
        if (atenciones.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Convertir a DTOs
        List<AtencionDTO> atencionesDtos = atenciones.stream()
                .map(AtencionDTO::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(atencionesDtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AtencionDTO> actualizarAtencion(
            @PathVariable Integer id,
            @RequestBody AtencionDTO atencionDTO) {

        // Validar que los campos obligatorios estén presentes
        if (atencionDTO.getNombrePaciente() == null || atencionDTO.getNombrePaciente().trim().isEmpty() ||
            atencionDTO.getApellidoPaciente() == null || atencionDTO.getApellidoPaciente().trim().isEmpty() ||
            atencionDTO.getNombreMedico() == null || atencionDTO.getNombreMedico().trim().isEmpty() ||
            atencionDTO.getApellidoMedico() == null || atencionDTO.getApellidoMedico().trim().isEmpty() ||
            atencionDTO.getFechaAtencion() == null) {
            return ResponseEntity.badRequest().build();
        }

        // Buscar la atención existente
        Optional<Atencion> atencionExistente = atencionRepository.findById(id);

        if (!atencionExistente.isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        // Actualizar los datos
        Atencion atencion = atencionExistente.get();
        atencion.setNombrePaciente(atencionDTO.getNombrePaciente());
        atencion.setApellidoPaciente(atencionDTO.getApellidoPaciente());
        atencion.setNombreMedico(atencionDTO.getNombreMedico());
        atencion.setApellidoMedico(atencionDTO.getApellidoMedico());
        atencion.setFechaAtencion(atencionDTO.getFechaAtencion());
        atencion.setReferencia(atencionDTO.getReferencia());

        // Guardar los cambios
        Atencion atencionActualizada = atencionRepository.save(atencion);
        AtencionDTO atencionActualizadaDTO = AtencionDTO.fromEntity(atencionActualizada);

        return ResponseEntity.status(HttpStatus.CREATED).body(atencionActualizadaDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAtencion(@PathVariable Integer id) {
        // Buscar la atención
        Optional<Atencion> atencion = atencionRepository.findById(id);

        if (!atencion.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        // Eliminar la atención
        atencionRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
