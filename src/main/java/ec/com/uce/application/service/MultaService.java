package ec.com.uce.application.service;

import ec.com.uce.domain.model.Multa;
import ec.com.uce.domain.respository.MedirTiempo;
import ec.com.uce.infraestructure.repository.MultaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class MultaService {

    @Inject
    private MultaRepositoryImpl multaRepositoryImpl;

    @MedirTiempo
    public void guardar(Multa multa) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Multa: " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.multaRepositoryImpl.persist(multa);
    }

    public Multa buscarPorId(Integer id) {
        return this.multaRepositoryImpl.findById(id);
    }

}
