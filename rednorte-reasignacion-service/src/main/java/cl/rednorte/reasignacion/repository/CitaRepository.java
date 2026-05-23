package cl.rednorte.reasignacion.repository;

import cl.rednorte.reasignacion.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaRepository extends JpaRepository<Cita, Long> {
}
