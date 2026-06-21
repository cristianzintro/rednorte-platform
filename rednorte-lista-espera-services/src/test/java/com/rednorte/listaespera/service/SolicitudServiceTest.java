package com.rednorte.listaespera.service;

import com.rednorte.listaespera.dto.SolicitudDTO;
import com.rednorte.listaespera.model.Solicitud;
import com.rednorte.listaespera.repository.SolicitudRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SolicitudServiceTest {

    @Mock
    private SolicitudRepository solicitudRepository;

    @InjectMocks
    private SolicitudService solicitudService;

    @Test
    void crearSolicitud_deberiaGuardarSolicitudConEstadoPendienteCuandoEstadoEsNull() {
        SolicitudDTO dto = new SolicitudDTO();
        dto.setRutPaciente("80111224-5");
        dto.setNombrePaciente("Paciente Prueba");
        dto.setEspecialidad("Cardiologia");
        dto.setMotivo("Solicitud creada desde prueba unitaria");
        dto.setPrioridad("ALTA");
        dto.setEstado(null);
        dto.setCentroMedico("Hospital RedNorte Central");

        when(solicitudRepository.save(any(Solicitud.class))).thenAnswer(invocation -> {
            Solicitud solicitud = invocation.getArgument(0);
            solicitud.setId(1L);
            return solicitud;
        });

        Solicitud resultado = solicitudService.crearSolicitud(dto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("80111224-5", resultado.getRutPaciente());
        assertEquals("Paciente Prueba", resultado.getNombrePaciente());
        assertEquals("Cardiologia", resultado.getEspecialidad());
        assertEquals("PENDIENTE", resultado.getEstado());
        assertNotNull(resultado.getFechaSolicitud());

        verify(solicitudRepository, times(1)).save(any(Solicitud.class));
    }

    @Test
    void listarSolicitudes_deberiaRetornarTodasLasSolicitudes() {
        Solicitud solicitud1 = new Solicitud();
        solicitud1.setId(1L);
        solicitud1.setRutPaciente("80111224-5");
        solicitud1.setNombrePaciente("Paciente Uno");
        solicitud1.setEspecialidad("Cardiologia");
        solicitud1.setEstado("EN_ESPERA");

        Solicitud solicitud2 = new Solicitud();
        solicitud2.setId(2L);
        solicitud2.setRutPaciente("90111224-5");
        solicitud2.setNombrePaciente("Paciente Dos");
        solicitud2.setEspecialidad("Traumatologia");
        solicitud2.setEstado("ATENDIDA");

        when(solicitudRepository.findAll()).thenReturn(List.of(solicitud1, solicitud2));

        List<Solicitud> resultado = solicitudService.listarSolicitudes();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Paciente Uno", resultado.get(0).getNombrePaciente());
        assertEquals("Paciente Dos", resultado.get(1).getNombrePaciente());

        verify(solicitudRepository, times(1)).findAll();
    }

    @Test
    void actualizarEstado_deberiaCambiarEstadoCuandoSolicitudExiste() {
        Solicitud solicitud = new Solicitud();
        solicitud.setId(1L);
        solicitud.setRutPaciente("80111224-5");
        solicitud.setNombrePaciente("Paciente Prueba");
        solicitud.setEspecialidad("Cardiologia");
        solicitud.setEstado("EN_ESPERA");

        when(solicitudRepository.findById(1L)).thenReturn(Optional.of(solicitud));

        when(solicitudRepository.save(any(Solicitud.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Solicitud resultado = solicitudService.actualizarEstado(1L, "ATENDIDA");

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("ATENDIDA", resultado.getEstado());

        verify(solicitudRepository, times(1)).findById(1L);
        verify(solicitudRepository, times(1)).save(solicitud);
    }
}