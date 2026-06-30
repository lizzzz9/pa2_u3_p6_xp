package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class AlumnoService {
    @Inject
    private AlumnoRepository alumnoRepository;

    @Transactional

    public void crear(Alumno alumno) {
        this.alumnoRepository.crear(alumno);
    }

    public Alumno[] seleccionarLista() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'seleccionarLista'");
    }

    public Alumno obtenerAlumnoPorId(int idBuscado) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerAlumnoPorId'");
    }

}
