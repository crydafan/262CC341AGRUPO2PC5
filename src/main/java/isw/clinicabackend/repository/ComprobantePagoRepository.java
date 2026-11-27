package isw.clinicabackend.repository;

import isw.clinicabackend.model.ComprobantePago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComprobantePagoRepository extends JpaRepository<ComprobantePago, Integer> {
    List<ComprobantePago> findByNumeroDeuda(String numeroDeuda);
}
