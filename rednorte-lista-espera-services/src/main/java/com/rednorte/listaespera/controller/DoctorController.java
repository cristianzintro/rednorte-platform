package com.rednorte.listaespera.controller;

import com.rednorte.listaespera.dto.EspecialidadResumenDTO;
import com.rednorte.listaespera.model.Doctor;
import com.rednorte.listaespera.service.DoctorService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/doctores")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> listarDoctores() {
        return ResponseEntity.ok(doctorService.listarDoctoresActivos());
    }

    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<Doctor>> buscarPorEspecialidad(@PathVariable String especialidad) {
        return ResponseEntity.ok(doctorService.buscarPorEspecialidad(especialidad));
    }

    @GetMapping("/resumen-especialidades")
    public ResponseEntity<List<EspecialidadResumenDTO>> obtenerResumenEspecialidades() {
        return ResponseEntity.ok(doctorService.obtenerResumenEspecialidades());
    }
}