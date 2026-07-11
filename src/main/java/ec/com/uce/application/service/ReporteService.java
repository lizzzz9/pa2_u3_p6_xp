package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {
    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    @MedirTiempo
    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo ReporteService " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("Error al guardar el reporte: " + e.getMessage());
        }
        reporte.persist();
    }

    @Auditar
    public void guardarListaReportes(List<Reporte> reportes) {
        for (Reporte reporte : reportes) {
            guardar(reporte);
        }
    }

    public void guardarListaReportesParalelo(List<Reporte> listas) {
        for (Reporte reporte : listas) {
            guardar(reporte);
        }
        listas.parallelStream().forEach(reporte -> this.guardar(reporte));
    }

    public Reporte buscarPorId(Integer id) {
        return this.reporteRepositoryImpl.findById(id);
    }

}
