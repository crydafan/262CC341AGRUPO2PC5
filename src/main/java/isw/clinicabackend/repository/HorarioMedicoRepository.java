package isw.clinicabackend.repository;

import isw.clinicabackend.model.HorarioMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HorarioMedicoRepository extends JpaRepository<HorarioMedico, Integer> {
    List<HorarioMedico> findByCodigoMedico(String codigoMedico);
}
