package cl.rednorte.reasignacion.dto;

import java.time.LocalDateTime;

public class ReasignacionResponse {

    private Long citaId;
    private Long pacienteAnteriorId;
    private Long pacienteNuevoId;
    private String especialidad;
    private LocalDateTime fechaHoraCita;
    private String mensaje;

    public ReasignacionResponse(Long citaId, Long pacienteAnteriorId, Long pacienteNuevoId,
                                String especialidad, LocalDateTime fechaHoraCita, String mensaje) {
        this.citaId = citaId;
        this.pacienteAnteriorId = pacienteAnteriorId;
        this.pacienteNuevoId = pacienteNuevoId;
        this.especialidad = especialidad;
        this.fechaHoraCita = fechaHoraCita;
        this.mensaje = mensaje;
    }

    public Long getCitaId() {
        return citaId;
    }

    public Long getPacienteAnteriorId() {
        return pacienteAnteriorId;
    }

    public Long getPacienteNuevoId() {
        return pacienteNuevoId;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public LocalDateTime getFechaHoraCita() {
        return fechaHoraCita;
    }

    public String getMensaje() {
        return mensaje;
    }
}
