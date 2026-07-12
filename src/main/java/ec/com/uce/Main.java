package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ProductoService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Producto;
import ec.com.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ReporteService reporteService;

        @Inject
        private ProductoService productoService;

        @Override
        public int run(String... args) throws Exception {

            int cantidad = 500000;
            List<Producto> productos = generarProductos(cantidad);

            // Se guardan los productos usando el servicio
            //this.productoService.guardarListaProductos(productos);        // secuencial
            this.productoService.guardarListaProductosParalelo(productos); // paralelo (Fork-Join)

            return 0; 
        }

     
        private List<Producto> generarProductos(int cantidad) {
            String[] categorias = { "Electronica", "Hogar", "Ropa", "Deportes", "Alimentos" };
            List<Producto> productos = new ArrayList<>();
            for (int i = 1; i <= cantidad; i++) {
                Producto producto = new Producto();
                producto.setNombre("Producto " + i);
                producto.setPrecio(10.0 + (i % 100));
                producto.setCategoria(categorias[i % categorias.length]);
                producto.setStock(i % 50);
                producto.setFechaRegistro(LocalDate.now());
                productos.add(producto);
            }
            return productos;
        }
    }
}