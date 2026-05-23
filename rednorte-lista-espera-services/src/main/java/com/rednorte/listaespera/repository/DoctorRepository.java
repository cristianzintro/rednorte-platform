package com.rednorte.listaespera.repository;

import com.rednorte.listaespera.model.Doctor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByActivoTrueOrderByEspecialidadAscApellidoAsc();

    List<Doctor> findByEspecialidadIgnoreCaseAndActivoTrueOrderByProximaHoraDisponibleAsc(String especialidad);

    @Query("SELECT DISTINCT d.especialidad FROM Doctor d WHERE d.activo = true ORDER BY d.especialidad ASC")
    List<String> listarEspecialidadesActivas();
}