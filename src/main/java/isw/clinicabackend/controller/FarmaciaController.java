package isw.clinicabackend.controller;

import isw.clinicabackend.dto.EntregaMedicamentoRequestDTO;
import isw.clinicabackend.dto.MedicamentoResponseDTO;
import isw.clinicabackend.dto.OrdenEntregaResponseDTO;
import isw.clinicabackend.service.FarmaciaService;
import isw.clinicabackend.util.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/farmacia")
public class FarmaciaController {

    private static final Logger logger = LoggerFactory.getLogger(FarmaciaController.class);

    private final FarmaciaService farmaciaService;

    public FarmaciaController(FarmaciaService farmaciaService) {
        this.farmaciaService = farmaciaService;
    }

    @GetMapping("/medicamentos")
    public ResponseEntity<?> listarMedicamentos() {
        try {
            List<MedicamentoResponseDTO> lista = farmaciaService.listarMedicamentos();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No existen medicamentos registrados").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar medicamentos: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/medicamentos/{codigo}")
    public ResponseEntity<?> obtenerMedicamento(@PathVariable String codigo) {
        try {
            return ResponseEntity.ok(farmaciaService.obtenerMedicamento(codigo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al obtener medicamento {}: {}", codigo, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/ordenes-entrega")
    public ResponseEntity<?> listarOrdenesEntrega() {
        try {
            List<OrdenEntregaResponseDTO> lista = farmaciaService.listarOrdenesEntrega();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No existen órdenes de entrega").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar órdenes de entrega: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping("/ordenes-entrega")
    public ResponseEntity<?> registrarEntrega(@RequestBody EntregaMedicamentoRequestDTO request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(farmaciaService.registrarEntregaMedicamento(request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al registrar entrega de medicamento: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @DeleteMapping("/ordenes-entrega/{numero}")
    public ResponseEntity<?> eliminarOrdenEntrega(@PathVariable String numero) {
        try {
            return ResponseEntity.ok(farmaciaService.eliminarOrdenEntrega(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al eliminar orden de entrega {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }
}
