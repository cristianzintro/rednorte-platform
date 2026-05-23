package cl.rednorte.rednorte_bff_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BffHealthController {

    @GetMapping("/api/bff/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("BFF RedNorte activo en puerto 8080");
    }
}
