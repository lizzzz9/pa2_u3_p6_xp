package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Producto;
import ec.com.uce.infrastructure.repository.ProductoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ProductoService {

    @Inject
    private ProductoRepositoryImpl productoRepositoryImpl;

    // guarda un solo producto, se usa dentro de los metodos de lista
    public void guardar(Producto producto) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo ProductoService " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.productoRepositoryImpl.persist(producto);
    }

    // version secuencial, recorre la lista uno por uno en el mismo hilo
    @MedirTiempo
    public void guardarListaProductos(List<Producto> productos) {
        for (Producto producto : productos) {
            guardar(producto);
        }
    }

    // version con Parallel Stream (Fork-Join): java reparte los 500000
    // elementos entre los hilos del common ForkJoinPool para guardarlos
    // de forma concurrente. UN SOLO camino de ejecucion, no se repite el for.
    @MedirTiempo
    public void guardarListaProductosParalelo(List<Producto> productos) {
        productos.parallelStream().forEach(this::guardar);
    }

    public Producto buscarPorId(Integer id) {
        return this.productoRepositoryImpl.findById(id);
    }
}