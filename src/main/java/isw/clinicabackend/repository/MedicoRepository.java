package isw.clinicabackend.repository;

import isw.clinicabackend.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, String> {
    List<Medico> findByCodigoEspecialidad(String codigoEspecialidad);
}
