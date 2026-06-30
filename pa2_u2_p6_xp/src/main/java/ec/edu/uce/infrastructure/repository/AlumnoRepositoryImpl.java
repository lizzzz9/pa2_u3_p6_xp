package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped

public class AlumnoRepositoryImpl implements AlumnoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Alumno alumno) {
        this.em.merge(alumno);
    }

    @Override
    public Alumno buscarAlumnoConMaterias(Integer id) {
        if (id == null)
            return null;
        return this.em.find(Alumno.class, id);

    }

}
