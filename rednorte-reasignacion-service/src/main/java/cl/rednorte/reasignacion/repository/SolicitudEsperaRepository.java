package cl.rednorte.reasignacion.repository;

import cl.rednorte.reasignacion.model.EstadoSolicitud;
import cl.rednorte.reasignacion.model.SolicitudEspera;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitudEsperaRepository extends JpaRepository<SolicitudEspera, Long> {

    List<SolicitudEspera> findByEspecialidadIgnoreCaseAndEstadoOrderByPrioridadDescFechaSolicitudAsc(
            String especialidad,
            EstadoSolicitud estado
    );
}
