package ec.com.uce.application.service;

import ec.com.uce.domain.model.Historial;
import ec.com.uce.domain.respository.MedirTiempo;
import ec.com.uce.infraestructure.repository.HistorialRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class HistorialService {

    @Inject
    private HistorialRepositoryImpl historialRepositoryImpl;

    @MedirTiempo
    public void guardar(Historial historial) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Historial: " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.historialRepositoryImpl.persist(historial);
    }

    public Historial buscarPorId(Integer id) {
        return this.historialRepositoryImpl.findById(id);
    }

}
