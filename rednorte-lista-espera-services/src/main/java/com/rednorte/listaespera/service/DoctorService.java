package com.rednorte.listaespera.service;

import com.rednorte.listaespera.dto.EspecialidadResumenDTO;
import com.rednorte.listaespera.model.Doctor;
import com.rednorte.listaespera.repository.DoctorRepository;
import com.rednorte.listaespera.repository.SolicitudRepository;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final SolicitudRepository solicitudRepository;

    public DoctorService(DoctorRepository doctorRepository, SolicitudRepository solicitudRepository) {
        this.doctorRepository = doctorRepository;
        this.solicitudRepository = solicitudRepository;
    }

    public List<Doctor> listarDoctoresActivos() {
        return doctorRepository.findByActivoTrueOrderByEspecialidadAscApellidoAsc();
    }

    public List<Doctor> buscarPorEspecialidad(String especialidad) {
        return doctorRepository.findByEspecialidadIgnoreCaseAndActivoTrueOrderByProximaHoraDisponibleAsc(especialidad);
    }

    public List<EspecialidadResumenDTO> obtenerResumenEspecialidades() {
        List<String> especialidades = doctorRepository.listarEspecialidadesActivas();

        return especialidades.stream()
                .map(this::construirResumenEspecialidad)
                .toList();
    }

    private EspecialidadResumenDTO construirResumenEspecialidad(String especialidad) {
        List<Doctor> doctores = doctorRepository.findByEspecialidadIgnoreCaseAndActivoTrueOrderByProximaHoraDisponibleAsc(especialidad);

        List<String> centrosMedicos = doctores.stream()
                .map(Doctor::getCentroMedico)
                .distinct()
                .sorted()
                .toList();

        Long pacientesEnEspera = solicitudRepository.countByEspecialidadIgnoreCaseAndEstado(especialidad, "EN_ESPERA");

        LocalDateTime proximaHoraDisponible = doctores.stream()
                .map(Doctor::getProximaHoraDisponible)
                .filter(fecha -> fecha != null)
                .min(Comparator.naturalOrder())
                .orElse(null);

        String nivelDemanda = calcularNivelDemanda(pacientesEnEspera, doctores.size());

        return new EspecialidadResumenDTO(
                especialidad,
                (long) doctores.size(),
                centrosMedicos,
                pacientesEnEspera,
                proximaHoraDisponible,
                nivelDemanda
        );
    }

    private String calcularNivelDemanda(Long pacientesEnEspera, int medicosDisponibles) {
        if (medicosDisponibles <= 0) {
            return "Sin disponibilidad";
        }

        double cargaPorMedico = pacientesEnEspera.doubleValue() / medicosDisponibles;

        if (cargaPorMedico >= 4) {
            return "Alta demanda";
        }

        if (cargaPorMedico >= 2) {
            return "Demanda media";
        }

        return "Demanda normal";
    }
}