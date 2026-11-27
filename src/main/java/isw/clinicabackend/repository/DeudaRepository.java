package isw.clinicabackend.repository;

import isw.clinicabackend.model.DeudaPorPagar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeudaRepository extends JpaRepository<DeudaPorPagar, String> {
    List<DeudaPorPagar> findByDniPaciente(String dniPaciente);
    List<DeudaPorPagar> findByDniPacienteAndEstado(String dniPaciente, String estado);
}
