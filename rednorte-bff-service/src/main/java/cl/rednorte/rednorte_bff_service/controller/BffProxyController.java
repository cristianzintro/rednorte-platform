package cl.rednorte.rednorte_bff_service.controller;

import cl.rednorte.rednorte_bff_service.config.ServiciosRedNorteProperties;
import jakarta.servlet.http.HttpServletRequest;
import java.net.URI;
import java.util.Collections;
import java.util.Enumeration;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class BffProxyController {

    private final RestTemplate restTemplate;
    private final ServiciosRedNorteProperties servicios;

    public BffProxyController(ServiciosRedNorteProperties servicios) {
        this.restTemplate = new RestTemplate();
        this.servicios = servicios;
    }

    @RequestMapping({"/auth/**", "/usuarios/**"})
    public ResponseEntity<byte[]> redirigirAuth(
            HttpServletRequest request,
            @RequestBody(required = false) byte[] cuerpo
    ) {
        return redirigir(request, cuerpo, servicios.getAuthUrl());
    }

    @RequestMapping({"/solicitudes/**", "/doctores/**"})
    public ResponseEntity<byte[]> redirigirListaEspera(
            HttpServletRequest request,
            @RequestBody(required = false) byte[] cuerpo
    ) {
        return redirigir(request, cuerpo, servicios.getListaEsperaUrl());
    }

    @RequestMapping("/reasignaciones/**")
    public ResponseEntity<byte[]> redirigirReasignacion(
            HttpServletRequest request,
            @RequestBody(required = false) byte[] cuerpo
    ) {
        return redirigir(request, cuerpo, servicios.getReasignacionUrl());
    }

    private ResponseEntity<byte[]> redirigir(
            HttpServletRequest request,
            byte[] cuerpo,
            String urlBaseMicroservicio
    ) {
        String ruta = request.getRequestURI();
        String query = request.getQueryString();
        String urlDestino = urlBaseMicroservicio + ruta + (query == null ? "" : "?" + query);

        HttpHeaders headers = copiarHeaders(request);
        HttpMethod metodo = HttpMethod.valueOf(request.getMethod());
        HttpEntity<byte[]> entidad = new HttpEntity<>(cuerpo, headers);

        try {
            return restTemplate.exchange(
                    URI.create(urlDestino),
                    metodo,
                    entidad,
                    byte[].class
            );
        } catch (HttpStatusCodeException ex) {
            HttpHeaders headersRespuesta = new HttpHeaders();
            headersRespuesta.putAll(ex.getResponseHeaders() == null ? new HttpHeaders() : ex.getResponseHeaders());

            return ResponseEntity
                    .status(ex.getStatusCode())
                    .headers(headersRespuesta)
                    .body(ex.getResponseBodyAsByteArray());
        }
    }

    private HttpHeaders copiarHeaders(HttpServletRequest request) {
        HttpHeaders headers = new HttpHeaders();
        Enumeration<String> nombresHeaders = request.getHeaderNames();

        while (nombresHeaders.hasMoreElements()) {
            String nombre = nombresHeaders.nextElement();

            if (debeOmitirHeader(nombre)) {
                continue;
            }

            Enumeration<String> valores = request.getHeaders(nombre);
            headers.put(nombre, Collections.list(valores));
        }

        return headers;
    }

    private boolean debeOmitirHeader(String nombreHeader) {
        String nombre = nombreHeader.toLowerCase();

        return nombre.equals("host")
                || nombre.equals("content-length")
                || nombre.equals("connection")
                || nombre.equals("origin")
                || nombre.equals("referer");
    }
}
