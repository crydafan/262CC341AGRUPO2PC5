package isw.clinicabackend.repository;

import isw.clinicabackend.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, String> {
    List<Cita> findByDniPaciente(String dniPaciente);
}
