package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped

public class EmpleadoService {
    @Inject
    private EmpleadoRepository empleadoRepository;
    @Inject
    private CiudadanoService ciudadanoService;

    @Transactional
    public void insertar(Empleado empleado) {
        /*
         * Ciudadano ciudadano = new Ciudadano();
         * ciudadano.setNombre("Juan Perez");
         * ciudadano.setFechaNacimiento(java.time.LocalDateTime.of(2000, 6, 10, 0, 0));
         * this.ciudadanoService.insertar(ciudadano);
         * empleado.setCiudadano(ciudadano);
         */
        this.empleadoRepository.insertar(empleado);
    }

}
