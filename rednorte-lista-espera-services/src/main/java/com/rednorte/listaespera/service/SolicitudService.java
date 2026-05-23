package com.rednorte.listaespera.service;

import com.rednorte.listaespera.dto.SolicitudDTO;
import com.rednorte.listaespera.model.Solicitud;
import com.rednorte.listaespera.repository.SolicitudRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;

    public SolicitudService(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    public Solicitud crearSolicitud(SolicitudDTO solicitudDTO) {
        Solicitud solicitud = new Solicitud();
        solicitud.setRutPaciente(solicitudDTO.getRutPaciente());
        solicitud.setNombrePaciente(solicitudDTO.getNombrePaciente());
        solicitud.setEspecialidad(solicitudDTO.getEspecialidad());
        solicitud.setMotivo(solicitudDTO.getMotivo());
        solicitud.setPrioridad(solicitudDTO.getPrioridad());
        solicitud.setEstado(solicitudDTO.getEstado() != null ? solicitudDTO.getEstado() : "PENDIENTE");
        solicitud.setCentroMedico(solicitudDTO.getCentroMedico());
        solicitud.setFechaSolicitud(LocalDateTime.now());
        return solicitudRepository.save(solicitud);
    }

    public List<Solicitud> listarSolicitudes() {
        return solicitudRepository.findAll();
    }

    public List<Solicitud> buscarPorRut(String rutPaciente) {
        return solicitudRepository.findByRutPaciente(rutPaciente);
    }

    public Solicitud actualizarEstado(Long id, String nuevoEstado) {
        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada con id: " + id));
        solicitud.setEstado(nuevoEstado);
        return solicitudRepository.save(solicitud);
    }
}
