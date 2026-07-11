package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Producto;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductoRepositoryImpl implements PanacheRepositoryBase<Producto, Integer> {
    public Producto buscarPorId(Integer id) {
        return null;
    }

}
