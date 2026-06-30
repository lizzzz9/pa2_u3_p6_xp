package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Transferencia;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface TransferenciaRepository {
    public void registrar(Transferencia transferencia);

}
