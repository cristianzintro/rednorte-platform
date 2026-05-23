package cl.rednorte.reasignacion.service;

import cl.rednorte.reasignacion.dto.CrearCitaRequest;
import cl.rednorte.reasignacion.dto.CrearSolicitudEsperaRequest;
import cl.rednorte.reasignacion.dto.ReasignacionResponse;
import cl.rednorte.reasignacion.model.*;
import cl.rednorte.reasignacion.repository.CitaRepository;
import cl.rednorte.reasignacion.repository.ReasignacionRepository;
import cl.rednorte.reasignacion.repository.SolicitudEsperaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReasignacionService {

    private final CitaRepository citaRepository;
    private final SolicitudEsperaRepository solicitudEsperaRepository;
    private final ReasignacionRepository reasignacionRepository;

    public ReasignacionService(CitaRepository citaRepository,
                               SolicitudEsperaRepository solicitudEsperaRepository,
                               ReasignacionRepository reasignacionRepository) {
        this.citaRepository = citaRepository;
        this.solicitudEsperaRepository = solicitudEsperaRepository;
        this.reasignacionRepository = reasignacionRepository;
    }

    public Cita crearCita(CrearCitaRequest request) {
        Cita cita = new Cita(
                request.getPacienteId(),
                request.getEspecialidad(),
                request.getFechaHora(),
                EstadoCita.AGENDADA
        );

        return citaRepository.save(cita);
    }

    public SolicitudEspera crearSolicitudEspera(CrearSolicitudEsperaRequest request) {
        SolicitudEspera solicitud = new SolicitudEspera(
                request.getPacienteId(),
                request.getEspecialidad(),
                request.getPrioridad(),
                LocalDateTime.now(),
                EstadoSolicitud.EN_ESPERA
        );

        return solicitudEsperaRepository.save(solicitud);
    }

    public List<Cita> listarCitas() {
        return citaRepository.findAll();
    }

    public List<SolicitudEspera> listarSolicitudesEspera() {
        return solicitudEsperaRepository.findAll();
    }

    public List<Reasignacion> listarReasignaciones() {
        return reasignacionRepository.findAll();
    }

    @Transactional
    public ReasignacionResponse registrarNoShowYReasignar(Long citaId) {
        Cita cita = citaRepository.findById(citaId)
                .orElseThrow(() -> new IllegalArgumentException("No existe una cita con id: " + citaId));

        Long pacienteAnteriorId = cita.getPacienteId();
        cita.setEstado(EstadoCita.NO_SHOW);

        List<SolicitudEspera> candidatos = solicitudEsperaRepository
                .findByEspecialidadIgnoreCaseAndEstadoOrderByPrioridadDescFechaSolicitudAsc(
                        cita.getEspecialidad(),
                        EstadoSolicitud.EN_ESPERA
                );

        if (candidatos.isEmpty()) {
            cita.setEstado(EstadoCita.DISPONIBLE);
            citaRepository.save(cita);

            return new ReasignacionResponse(
                    cita.getId(),
                    pacienteAnteriorId,
                    null,
                    cita.getEspecialidad(),
                    cita.getFechaHora(),
                    "No hay pacientes disponibles para reasignar. La cita queda disponible."
            );
        }

        SolicitudEspera candidato = candidatos.get(0);
        candidato.setEstado(EstadoSolicitud.ASIGNADA);

        cita.setPacienteId(candidato.getPacienteId());
        cita.setEstado(EstadoCita.REASIGNADA);

        solicitudEsperaRepository.save(candidato);
        citaRepository.save(cita);

        Reasignacion reasignacion = new Reasignacion(
                cita.getId(),
                pacienteAnteriorId,
                candidato.getPacienteId(),
                cita.getEspecialidad(),
                cita.getFechaHora(),
                LocalDateTime.now(),
                "Reasignación automática por No-Show"
        );

        reasignacionRepository.save(reasignacion);

        return new ReasignacionResponse(
                cita.getId(),
                pacienteAnteriorId,
                candidato.getPacienteId(),
                cita.getEspecialidad(),
                cita.getFechaHora(),
                "Cita reasignada correctamente al paciente con mayor prioridad."
        );
    }
}
