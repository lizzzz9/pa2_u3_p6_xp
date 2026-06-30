package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaRepositoryImpl implements CuentaBancariaRepository {

    @Inject
    EntityManager em;

    @Override
    public void crear(CuentaBancaria cuenta) {
        em.persist(cuenta);

    }

    @Override
    public CuentaBancaria buscarPorId(Integer id) {
        return em.find(CuentaBancaria.class, id);
    }

    @Override
    public void actualizar(CuentaBancaria cuenta) {
        em.merge(cuenta);
    }

}
