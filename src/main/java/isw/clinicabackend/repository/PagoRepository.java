package isw.clinicabackend.repository;

import isw.clinicabackend.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, String> {
    List<Pago> findByNumeroDeuda(String numeroDeuda);
}
