package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaService {
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;
    @Inject
    private ReporteService reporteService;
    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardar(Factura factura) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo FacturaService " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);

        Reporte r1 = new Reporte();
        r1.setTitulo("Reporte Factura");
        r1.setContenido("entregar reporte Factura");
        r1.setFechaGeneracion(LocalDate.of(2026, 06, 25));
        r1.setFormato("PDF");
        this.reporteService.guardar(r1);
        // medidor d tiempo y el interceptor en el guardar reporte

        Mail m1 = new Mail();
        m1.setAsunto("Factura");
        m1.setDestinatario("xlpulupa@uce.edu.ec");
        m1.setMensaje("dia de entrega del deber 26 de Junio del 2026 ");
        m1.setFechaEnvio(LocalDate.now());
        this.mailService.guardar(m1);

    }

    public Factura buscarPorId(Integer id) {
        return Factura.findById(id);
        // return this.facturaRepositoryImpl.findById(id);

    }
}