package ec.edu.uce.pa2.web.resource;

import ec.edu.uce.pa2.application.service.ReporteService;
import ec.edu.uce.pa2.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
@Path("/reportes")
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    public Reporte buscarPorId(Integer id) {
        return this.reporteService.buscarPorId(id);
    }

    //como es una app web debo tener una ruta para acceder a los reportes @ path("/reporte/{id}")
}
