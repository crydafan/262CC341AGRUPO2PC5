package isw.clinicabackend.repository;

import isw.clinicabackend.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RecetaRepository extends JpaRepository<Receta, String> {
    Optional<Receta> findByNumeroCita(String numeroCita);
}
