package cl.rednorte.reasignacion.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reasignaciones")
public class Reasignacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cita_id")
    private Long citaId;

    @Column(name = "paciente_anterior_id")
    private Long pacienteAnteriorId;

    @Column(name = "paciente_nuevo_id")
    private Long pacienteNuevoId;

    private String especialidad;

    @Column(name = "fecha_hora_cita")
    private LocalDateTime fechaHoraCita;

    @Column(name = "fecha_reasignacion")
    private LocalDateTime fechaReasignacion;

    private String motivo;

    public Reasignacion() {
    }

    public Reasignacion(Long citaId, Long pacienteAnteriorId, Long pacienteNuevoId, String especialidad,
                        LocalDateTime fechaHoraCita, LocalDateTime fechaReasignacion, String motivo) {
        this.citaId = citaId;
        this.pacienteAnteriorId = pacienteAnteriorId;
        this.pacienteNuevoId = pacienteNuevoId;
        this.especialidad = especialidad;
        this.fechaHoraCita = fechaHoraCita;
        this.fechaReasignacion = fechaReasignacion;
        this.motivo = motivo;
    }

    public Long getId() {
        return id;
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

    public LocalDateTime getFechaReasignacion() {
        return fechaReasignacion;
    }

    public String getMotivo() {
        return motivo;
    }
}
