package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Factura;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class FacturaRepositoryImpl implements PanacheRepositoryBase<Factura,Integer>{
    public Factura buscarPorId(Integer id){
        return null;
    }


}
