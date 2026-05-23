package cl.rednorte.reasignacion.controller;

import cl.rednorte.reasignacion.dto.CrearCitaRequest;
import cl.rednorte.reasignacion.dto.CrearSolicitudEsperaRequest;
import cl.rednorte.reasignacion.dto.ReasignacionResponse;
import cl.rednorte.reasignacion.model.Cita;
import cl.rednorte.reasignacion.model.Reasignacion;
import cl.rednorte.reasignacion.model.SolicitudEspera;
import cl.rednorte.reasignacion.service.ReasignacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reasignaciones")
@CrossOrigin(origins = "*")
public class ReasignacionController {

    private final ReasignacionService reasignacionService;

    public ReasignacionController(ReasignacionService reasignacionService) {
        this.reasignacionService = reasignacionService;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Microservicio de reasignación activo");
    }

    @PostMapping("/citas")
    public ResponseEntity<Cita> crearCita(@Valid @RequestBody CrearCitaRequest request) {
        return ResponseEntity.ok(reasignacionService.crearCita(request));
    }

    @GetMapping("/citas")
    public ResponseEntity<List<Cita>> listarCitas() {
        return ResponseEntity.ok(reasignacionService.listarCitas());
    }

    @PostMapping("/solicitudes-espera")
    public ResponseEntity<SolicitudEspera> crearSolicitudEspera(@Valid @RequestBody CrearSolicitudEsperaRequest request) {
        return ResponseEntity.ok(reasignacionService.crearSolicitudEspera(request));
    }

    @GetMapping("/solicitudes-espera")
    public ResponseEntity<List<SolicitudEspera>> listarSolicitudesEspera() {
        return ResponseEntity.ok(reasignacionService.listarSolicitudesEspera());
    }

    @PostMapping("/no-show/{citaId}")
    public ResponseEntity<ReasignacionResponse> registrarNoShow(@PathVariable Long citaId) {
        return ResponseEntity.ok(reasignacionService.registrarNoShowYReasignar(citaId));
    }

    @GetMapping
    public ResponseEntity<List<Reasignacion>> listarReasignaciones() {
        return ResponseEntity.ok(reasignacionService.listarReasignaciones());
    }
}
