package ec.edu.uce.application.service;

import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CuentaBancariaService {
    @Inject
    private CuentaBancariaRepository cuentaBancariaRepository;

}
