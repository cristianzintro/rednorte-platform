package com.rednorte.listaespera.controller;

import com.rednorte.listaespera.dto.SolicitudDTO;
import com.rednorte.listaespera.model.Solicitud;
import com.rednorte.listaespera.service.SolicitudService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @PostMapping
    public ResponseEntity<Solicitud> crearSolicitud(@Valid @RequestBody SolicitudDTO solicitudDTO) {
        Solicitud solicitud = solicitudService.crearSolicitud(solicitudDTO);
        return new ResponseEntity<>(solicitud, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Solicitud>> listarSolicitudes() {
        List<Solicitud> solicitudes = solicitudService.listarSolicitudes();
        return ResponseEntity.ok(solicitudes);
    }

    @GetMapping("/paciente/{rut}")
    public ResponseEntity<List<Solicitud>> buscarPorRut(@PathVariable String rut) {
        List<Solicitud> solicitudes = solicitudService.buscarPorRut(rut);
        return ResponseEntity.ok(solicitudes);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Solicitud> actualizarEstado(@PathVariable Long id, @RequestParam String estado) {
        Solicitud solicitud = solicitudService.actualizarEstado(id, estado);
        return ResponseEntity.ok(solicitud);
    }
}
