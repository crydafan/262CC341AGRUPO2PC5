package isw.clinicabackend.repository;

import isw.clinicabackend.model.RegistroAtencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegistroAtencionRepository extends JpaRepository<RegistroAtencion, String> {
    Optional<RegistroAtencion> findByNumeroCita(String numeroCita);
}
