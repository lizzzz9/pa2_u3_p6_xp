package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.domain.model.Historial;
import ec.com.uce.domain.model.Multa;
import ec.com.uce.domain.model.Notificacion;
import ec.com.uce.domain.model.Prestamo;
import ec.com.uce.domain.respository.MedirTiempo;
import ec.com.uce.infraestructure.repository.PrestamoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class PrestamoService {

    @Inject
    private PrestamoRepositoryImpl prestamoRepositoryImpl;

    @Inject
    private MultaService multaService;

    @Inject
    private NotificacionService notificacionService;

    @Inject
    private HistorialService historialService;

    @MedirTiempo
    public void guardar(Prestamo prestamo) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Prestamo: " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.prestamoRepositoryImpl.persist(prestamo);

        Multa multa = new Multa();
        multa.setValor(0.0);
        multa.setMotivo("Sin multa - entrega a tiempo");
        multa.setFecha(LocalDate.now());
        this.multaService.guardar(multa);

        Notificacion notificacion = new Notificacion();
        notificacion.setDestinatario(prestamo.getCedulaEstudiante());
        notificacion.setMensaje("Su prestamo del libro " + prestamo.getCodigoLibro() + " fue registrado");
        notificacion.setFecha(LocalDate.now());
        this.notificacionService.guardar(notificacion);

        Historial historial = new Historial();
        historial.setAccion("PRESTAMO_REGISTRADO");
        historial.setDetalle("Prestamo de libro " + prestamo.getCodigoLibro());
        historial.setFecha(LocalDate.now());
        this.historialService.guardar(historial);
    }

    public Prestamo buscarPorId(Integer id) {
        return this.prestamoRepositoryImpl.findById(id);
    }

}
