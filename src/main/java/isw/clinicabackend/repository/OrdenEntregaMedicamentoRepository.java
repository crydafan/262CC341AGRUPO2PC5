package isw.clinicabackend.repository;

import isw.clinicabackend.model.OrdenEntregaMedicamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenEntregaMedicamentoRepository extends JpaRepository<OrdenEntregaMedicamento, String> {
}
