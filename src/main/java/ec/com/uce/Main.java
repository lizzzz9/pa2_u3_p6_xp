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

            List<Reporte> reportes = new ArrayList<>();
            for (int i = 1; i < 100000; i++) {
                Reporte reporte = new Reporte();
                reporte.setTitulo("Reporte " + i);
                reporte.setContenido("Contenido del reporte " + i);
                reporte.setFechaGeneracion(LocalDate.now());
                reporte.setFormato("PDF");
                reportes.add(reporte);
            }
            //this.reporteService.guardar(reportes.get(0));
            this.reporteService.guardarListaReportesParalelo(reportes);

            /*
             * 
             * String[] categorias = { "Electronica", "Hogar", "Ropa", "Deportes",
             * "Alimentos" };
             * List<Producto> productos = new ArrayList<>();
             * for (int i = 1; i <= 500; i++) {
             * Producto producto = new Producto();
             * producto.setNombre("Producto " + i);
             * producto.setPrecio(10.0 + (i % 100));
             * producto.setCategoria(categorias[i % categorias.length]);
             * producto.setStock(i % 50);
             * producto.setFechaRegistro(LocalDate.now());
             * productos.add(producto);
             * }
             * this.productoService.guardarListaProductosParalelo(productos);
             */
            return 0;


        }
    }
}