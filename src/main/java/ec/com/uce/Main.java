package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... arg) {

        Quarkus.run(App.class, arg);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private FacturaServiceCompletableFuture facturaServiceCompletableFuture;

        @Inject
        EstudianteService service;

        @Override
        public int run(String... args) throws Exception {

            // 1. Crear
            Estudiante est = new Estudiante();
            est.setNombre("Juan Perez");
            service.crear(est);


            // 2. Actualizar
            est.setNombre("");
            service.actualizar(est);

            // 3. Eliminar
            service.eliminar(est.getId());
            Auditoria auditoria = new Auditoria();
            auditoria.setFechaHora(LocalDateTime.now());
            auditoria.setNombreMetodo("Main");
            auditoria.setArgumento("N/A");
            auditoria.setTiempoEjecucionMs(0L);     
            


            System.out.println("Ejecución finalizada. Revisar tabla 'auditoria' en DB.");
            return 0;
        }

    }

}
