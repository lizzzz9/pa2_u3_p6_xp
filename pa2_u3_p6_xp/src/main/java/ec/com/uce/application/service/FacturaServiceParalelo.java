package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;
    @Inject
    private MailServiceTarea mailServiceTarea;

    @Inject
    private ReporteServiceTarea reporteServiceTarea;

    // aqui hacemos que se ejecute cada uno en hilos especificos
    @MedirTiempo
    public void guardar(Factura factura) throws InterruptedException, ExecutionException {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo FacturaService " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Reporte r1 = new Reporte();
        r1.setTitulo("Reporte Factura");
        r1.setContenido("entregar reporte Factura");
        r1.setFechaGeneracion(LocalDate.of(2026, 06, 25));
        r1.setFormato("PDF");
        // this.reporteServiceTarea.setReporte(r1);
        // Future<?> reporteFuture = executorService.submit(reporteServiceTarea);
        // medidor d tiempo y el interceptor en el guardar reporte
        reporteServiceTarea.setReporte(r1);
        Future<?> reporteFuture = executorService.submit(reporteServiceTarea);
        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("xlpulupa@uce.edu.ec");
        mail.setMensaje("dia de entrega del deber 26 de Junio del 2026 ");
        mail.setFechaEnvio(LocalDate.now());
        // this.mailServiceTarea.setMail(mail);
        // MailServiceTarea mailTarea = new MailServiceTarea(mail);
        Future<?> mailFuture = executorService.submit(mailServiceTarea);

        reporteFuture.get();
        mailFuture.get();
        

    }
    // cerrar el proceso de ejecucion indicando que no voy a enviarr ,mas hilos
    /*
     * executorService.shutdown();
     * try {
     * Thread.sleep(10000);
     * } catch (InterruptedException e) {
     * e.printStackTrace();
     * }
     */

}
