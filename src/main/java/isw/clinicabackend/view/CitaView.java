package isw.clinicabackend.view;

import isw.clinicabackend.dto.CitaResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class CitaView {

    public ResponseEntity<Map<String, Object>> renderRegistro(CitaResponseDTO dto) {
        return ResponseEntity.status(201).body(Map.of(
                "mensaje", "Cita registrada y deuda generada correctamente",
                "data", dto
        ));
    }

    public ResponseEntity<List<CitaResponseDTO>> renderLista(List<CitaResponseDTO> lista) {
        return ResponseEntity.ok(lista);
    }

    public ResponseEntity<CitaResponseDTO> renderDetalle(CitaResponseDTO dto) {
        return ResponseEntity.ok(dto);
    }
}
