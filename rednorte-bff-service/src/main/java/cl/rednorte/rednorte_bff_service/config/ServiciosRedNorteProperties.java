package cl.rednorte.rednorte_bff_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ServiciosRedNorteProperties {

    @Value("${rednorte.services.auth-url}")
    private String authUrl;

    @Value("${rednorte.services.lista-espera-url}")
    private String listaEsperaUrl;

    @Value("${rednorte.services.reasignacion-url}")
    private String reasignacionUrl;

    public String getAuthUrl() {
        return authUrl;
    }

    public String getListaEsperaUrl() {
        return listaEsperaUrl;
    }

    public String getReasignacionUrl() {
        return reasignacionUrl;
    }
}
