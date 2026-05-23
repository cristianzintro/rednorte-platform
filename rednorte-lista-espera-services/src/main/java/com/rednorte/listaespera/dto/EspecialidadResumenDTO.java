package com.rednorte.listaespera.dto;

import java.time.LocalDateTime;
import java.util.List;

public class EspecialidadResumenDTO {

    private String especialidad;
    private Long medicosDisponibles;
    private List<String> centrosMedicos;
    private Long pacientesEnEspera;
    private LocalDateTime proximaHoraDisponible;
    private String nivelDemanda;

    public EspecialidadResumenDTO() {
    }

    public EspecialidadResumenDTO(
            String especialidad,
            Long medicosDisponibles,
            List<String> centrosMedicos,
            Long pacientesEnEspera,
            LocalDateTime proximaHoraDisponible,
            String nivelDemanda
    ) {
        this.especialidad = especialidad;
        this.medicosDisponibles = medicosDisponibles;
        this.centrosMedicos = centrosMedicos;
        this.pacientesEnEspera = pacientesEnEspera;
        this.proximaHoraDisponible = proximaHoraDisponible;
        this.nivelDemanda = nivelDemanda;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public Long getMedicosDisponibles() {
        return medicosDisponibles;
    }

    public List<String> getCentrosMedicos() {
        return centrosMedicos;
    }

    public Long getPacientesEnEspera() {
        return pacientesEnEspera;
    }

    public LocalDateTime getProximaHoraDisponible() {
        return proximaHoraDisponible;
    }

    public String getNivelDemanda() {
        return nivelDemanda;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setMedicosDisponibles(Long medicosDisponibles) {
        this.medicosDisponibles = medicosDisponibles;
    }

    public void setCentrosMedicos(List<String> centrosMedicos) {
        this.centrosMedicos = centrosMedicos;
    }

    public void setPacientesEnEspera(Long pacientesEnEspera) {
        this.pacientesEnEspera = pacientesEnEspera;
    }

    public void setProximaHoraDisponible(LocalDateTime proximaHoraDisponible) {
        this.proximaHoraDisponible = proximaHoraDisponible;
    }

    public void setNivelDemanda(String nivelDemanda) {
        this.nivelDemanda = nivelDemanda;
    }
}