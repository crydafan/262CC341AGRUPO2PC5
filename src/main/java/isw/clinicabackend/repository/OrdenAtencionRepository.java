package isw.clinicabackend.repository;

import isw.clinicabackend.model.OrdenAtencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenAtencionRepository extends JpaRepository<OrdenAtencion, String> {
    List<OrdenAtencion> findByDniPaciente(String dniPaciente);
}
