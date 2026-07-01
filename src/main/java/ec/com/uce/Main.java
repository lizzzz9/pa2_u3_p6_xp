package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.HistorialService;
import ec.com.uce.application.service.MultaService;
import ec.com.uce.application.service.NotificacionService;
import ec.com.uce.application.service.PrestamoService;
import ec.com.uce.domain.model.Prestamo;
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
        private PrestamoService prestamoService;

        @Inject
        private MultaService multaService;

        @Inject
        private NotificacionService notificacionService;

        @Inject
        private HistorialService historialService;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre del hilo Main: " + nombreHilo);
            System.out.println("ID:" + Thread.currentThread().threadId());

            long tiempoInicio = System.currentTimeMillis();
            System.out.println("Iniciando Main");

            Prestamo p1 = new Prestamo();
            p1.setFecha(LocalDate.of(2026, 06, 12));
            p1.setCodigoLibro("LIB-003-22");
            p1.setCedulaEstudiante("1754541313");

            this.prestamoService.guardar(p1);

            long tiempoFinal = System.currentTimeMillis();
            long tiempo = tiempoFinal - tiempoInicio;
            System.out.println("Tiempo final de ejecucion: tiempo en Main" + tiempo + "ms");

            return 0;
        }

    }

}
