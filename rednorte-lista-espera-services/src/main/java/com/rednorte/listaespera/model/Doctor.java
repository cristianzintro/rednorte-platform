package com.rednorte.listaespera.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "doctores")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = false)
    private String especialidad;

    @Column(nullable = false)
    private String centroMedico;

    @Column(nullable = false, unique = true)
    private String registroMedico;

    @Column(nullable = false)
    private String disponibilidad;

    private LocalDateTime proximaHoraDisponible;

    @Column(nullable = false)
    private Boolean activo = true;

    public Doctor() {
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getCentroMedico() {
        return centroMedico;
    }

    public String getRegistroMedico() {
        return registroMedico;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public LocalDateTime getProximaHoraDisponible() {
        return proximaHoraDisponible;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setCentroMedico(String centroMedico) {
        this.centroMedico = centroMedico;
    }

    public void setRegistroMedico(String registroMedico) {
        this.registroMedico = registroMedico;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public void setProximaHoraDisponible(LocalDateTime proximaHoraDisponible) {
        this.proximaHoraDisponible = proximaHoraDisponible;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}