package com.rednorte.listaespera.repository;

import com.rednorte.listaespera.model.Solicitud;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {

    List<Solicitud> findByRutPaciente(String rutPaciente);

    Long countByEspecialidadIgnoreCaseAndEstado(String especialidad, String estado);
}