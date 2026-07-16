package ec.edu.uce.pa2.application.service;

import java.util.List;

import ec.edu.uce.pa2.domain.model.Reporte;
import ec.edu.uce.pa2.domain.repository.MedirTiempo;
import ec.edu.uce.pa2.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {
    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    public List<Reporte> buscarTodos() {
        return this.reporteRepositoryImpl.findAll().list();
    }

    public Reporte buscarPorId(Integer id) {
        return this.reporteRepositoryImpl.findById(id);
    }

    public void guardar(Reporte reporte) {
        this.reporteRepositoryImpl.getEntityManager().merge(reporte);

    }

    public void eliminar(Integer id) {
        this.reporteRepositoryImpl.delete(this.buscarPorId(id));

    }

    public void actualizar(Reporte reporteActualizado, Integer id) {
        Reporte reporteBase = this.buscarPorId(id);
        reporteBase.setNumero(reporteActualizado.getNumero());
        reporteBase.setTitulo(reporteActualizado.getTitulo());
        reporteBase.setAutor(reporteActualizado.getAutor());
        reporteBase.setTipo(reporteActualizado.getTipo());
        // this.reporteRepositoryImpl.getEntityManager().merge(reporte);
        // no hace falta relaizar explicitamente un update, ya que al ser una entidad
        // administrada por el entity manager,
        // cualquier cambio que se haga en ella se reflejara en la base de datos al
        // momento de hacer un commit de la transaccion, en este caso al finalizar el
        // metodo, ya que el metodo es transaccional
    }

    public void actualizar2(Reporte reporte, Integer id) {
        Reporte reporteBase = this.buscarPorId(reporte.getId());
    }
    // cuando sale se actualiza en la base de datos

}
