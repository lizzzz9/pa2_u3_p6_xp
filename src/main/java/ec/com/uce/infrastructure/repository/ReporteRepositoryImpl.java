package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Reporte;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReporteRepositoryImpl implements PanacheRepositoryBase<Reporte, Integer> {
    public Reporte buscarPorId(Integer id) {
        return null;
    }
    

}
