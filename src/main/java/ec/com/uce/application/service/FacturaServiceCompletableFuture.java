package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceCompletableFuture {
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;
    @Inject
    private MailService mailService;

    @Inject
    private ReporteService reporteService;

    // aqui hacemos que se ejecute cada uno en hilos especificos
    @MedirTiempo
    public void guardar(Factura factura) throws ExecutionException {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo FacturaService " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);

        Reporte r1 = new Reporte();
        r1.setTitulo("Reporte Factura");
        r1.setContenido("entregar reporte Factura");
        r1.setFechaGeneracion(LocalDate.of(2026, 06, 25));
        r1.setFormato("PDF");

        CompletableFuture<Void> completableReporte = CompletableFuture.runAsync(() -> this.reporteService.guardar(r1));

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("xlpulupa@uce.edu.ec");
        mail.setMensaje("dia de entrega del deber 26 de Junio del 2026 ");
        mail.setFechaEnvio(LocalDate.now());

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() -> this.mailService.guardar(mail));

        CompletableFuture.allOf(completableReporte, completableMail).join();
    }

}
