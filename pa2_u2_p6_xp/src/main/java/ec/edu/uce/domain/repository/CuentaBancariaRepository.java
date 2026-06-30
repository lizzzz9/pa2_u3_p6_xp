package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.CuentaBancaria;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface CuentaBancariaRepository {
    public void crear(CuentaBancaria cuenta);

    public CuentaBancaria buscarPorId(Integer id);

    public void actualizar(CuentaBancaria cuenta);

}
