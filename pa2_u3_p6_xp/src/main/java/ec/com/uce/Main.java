package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.FacturaServiceParalelo;
import ec.com.uce.domain.model.Factura;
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
        private FacturaServiceCompletableFuture facturaServiceParalelo;

        @Override
        public int run(String... args) throws Exception {
            
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre del hilo Main: " + nombreHilo);
            System.out.println("ID: "+Thread.currentThread().threadId());

            System.out.println("Inicio Sistema");
            Factura factura = new Factura();
            factura.setFecha(LocalDate.of(2026, 06, 24));

            factura.setNumero("001-003");
            factura.setRuc("ABC123");

            this.facturaServiceParalelo.guardar(factura);
            return 0;

        }
    }
}