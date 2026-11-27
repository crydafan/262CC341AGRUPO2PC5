package isw.clinicabackend.repository;

import isw.clinicabackend.model.DetalleReceta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleRecetaRepository extends JpaRepository<DetalleReceta, Integer> {
    List<DetalleReceta> findByNumeroReceta(String numeroReceta);
}
