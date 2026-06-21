package com.rednorte.listaespera.service;

import com.rednorte.listaespera.dto.EspecialidadResumenDTO;
import com.rednorte.listaespera.model.Doctor;
import com.rednorte.listaespera.repository.DoctorRepository;
import com.rednorte.listaespera.repository.SolicitudRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private SolicitudRepository solicitudRepository;

    @InjectMocks
    private DoctorService doctorService;

    @Test
    void listarDoctoresActivos_deberiaRetornarDoctoresActivosOrdenados() {
        Doctor doctor = crearDoctor(
                1L,
                "Ana",
                "Medina",
                "Cardiologia",
                "Hospital RedNorte Central",
                LocalDateTime.now().plusDays(1)
        );

        when(doctorRepository.findByActivoTrueOrderByEspecialidadAscApellidoAsc())
                .thenReturn(List.of(doctor));

        List<Doctor> resultado = doctorService.listarDoctoresActivos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Ana", resultado.get(0).getNombre());
        assertEquals("Cardiologia", resultado.get(0).getEspecialidad());

        verify(doctorRepository, times(1)).findByActivoTrueOrderByEspecialidadAscApellidoAsc();
    }

    @Test
    void buscarPorEspecialidad_deberiaRetornarDoctoresDeLaEspecialidadIndicada() {
        Doctor doctor = crearDoctor(
                1L,
                "Carlos",
                "Rojas",
                "Traumatologia",
                "Hospital RedNorte Norte",
                LocalDateTime.now().plusDays(2)
        );

        when(doctorRepository.findByEspecialidadIgnoreCaseAndActivoTrueOrderByProximaHoraDisponibleAsc("Traumatologia"))
                .thenReturn(List.of(doctor));

        List<Doctor> resultado = doctorService.buscarPorEspecialidad("Traumatologia");

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Traumatologia", resultado.get(0).getEspecialidad());

        verify(doctorRepository, times(1))
                .findByEspecialidadIgnoreCaseAndActivoTrueOrderByProximaHoraDisponibleAsc("Traumatologia");
    }

    @Test
    void obtenerResumenEspecialidades_deberiaCalcularAltaDemanda() {
        Doctor doctor1 = crearDoctor(
                1L,
                "Ana",
                "Medina",
                "Cardiologia",
                "Hospital RedNorte Central",
                LocalDateTime.now().plusDays(1)
        );

        Doctor doctor2 = crearDoctor(
                2L,
                "Luis",
                "Perez",
                "Cardiologia",
                "Clinica RedNorte",
                LocalDateTime.now().plusDays(3)
        );

        when(doctorRepository.listarEspecialidadesActivas())
                .thenReturn(List.of("Cardiologia"));

        when(doctorRepository.findByEspecialidadIgnoreCaseAndActivoTrueOrderByProximaHoraDisponibleAsc("Cardiologia"))
                .thenReturn(List.of(doctor1, doctor2));

        when(solicitudRepository.countByEspecialidadIgnoreCaseAndEstado("Cardiologia", "EN_ESPERA"))
                .thenReturn(8L);

        List<EspecialidadResumenDTO> resultado = doctorService.obtenerResumenEspecialidades();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Cardiologia", resultado.get(0).getEspecialidad());
        assertEquals(2L, resultado.get(0).getMedicosDisponibles());
        assertEquals(8L, resultado.get(0).getPacientesEnEspera());
        assertEquals("Alta demanda", resultado.get(0).getNivelDemanda());
        assertNotNull(resultado.get(0).getProximaHoraDisponible());

        verify(doctorRepository, times(1)).listarEspecialidadesActivas();
        verify(solicitudRepository, times(1))
                .countByEspecialidadIgnoreCaseAndEstado("Cardiologia", "EN_ESPERA");
    }

    @Test
    void obtenerResumenEspecialidades_deberiaRetornarSinDisponibilidadCuandoNoHayMedicos() {
        when(doctorRepository.listarEspecialidadesActivas())
                .thenReturn(List.of("Neurologia"));

        when(doctorRepository.findByEspecialidadIgnoreCaseAndActivoTrueOrderByProximaHoraDisponibleAsc("Neurologia"))
                .thenReturn(List.of());

        when(solicitudRepository.countByEspecialidadIgnoreCaseAndEstado("Neurologia", "EN_ESPERA"))
                .thenReturn(3L);

        List<EspecialidadResumenDTO> resultado = doctorService.obtenerResumenEspecialidades();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Neurologia", resultado.get(0).getEspecialidad());
        assertEquals(0L, resultado.get(0).getMedicosDisponibles());
        assertEquals("Sin disponibilidad", resultado.get(0).getNivelDemanda());
        assertNull(resultado.get(0).getProximaHoraDisponible());

        verify(doctorRepository, times(1)).listarEspecialidadesActivas();
        verify(solicitudRepository, times(1))
                .countByEspecialidadIgnoreCaseAndEstado("Neurologia", "EN_ESPERA");
    }

    private Doctor crearDoctor(
            Long id,
            String nombre,
            String apellido,
            String especialidad,
            String centroMedico,
            LocalDateTime proximaHoraDisponible
    ) {
        Doctor doctor = new Doctor();
        doctor.setId(id);
        doctor.setNombre(nombre);
        doctor.setApellido(apellido);
        doctor.setEspecialidad(especialidad);
        doctor.setCentroMedico(centroMedico);
        doctor.setRegistroMedico("REG-" + id);
        doctor.setDisponibilidad("Lunes a Viernes");
        doctor.setProximaHoraDisponible(proximaHoraDisponible);
        doctor.setActivo(true);
        return doctor;
    }
}