package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {
            List<Reporte> reportes = new ArrayList<>();
            for (int i = 1; i < 100; i++) {
                Reporte reporte = new Reporte();
                reporte.setTitulo("Reporte " + i);
                reporte.setContenido("Contenido del reporte " + i);
                reporte.setFechaGeneracion(LocalDate.now());
                reporte.setFormato("PDF");
                reportes.add(reporte);
            }
            this.reporteService.guardarListaReportes(reportes);

            return 0;

        }
    }
}