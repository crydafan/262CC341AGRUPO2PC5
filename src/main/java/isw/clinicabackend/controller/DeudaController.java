package isw.clinicabackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import isw.clinicabackend.dto.DeudaResponseDTO;
import isw.clinicabackend.service.DeudaService;
import isw.clinicabackend.util.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/deudas")
@Tag(name = "Deudas", description = "Consulta y actualización de DeudaPorPagar")
public class DeudaController {

    private static final Logger logger = LoggerFactory.getLogger(DeudaController.class);

    private final DeudaService deudaService;

    public DeudaController(DeudaService deudaService) {
        this.deudaService = deudaService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las deudas registradas")
    public ResponseEntity<?> listarDeudas() {
        try {
            List<DeudaResponseDTO> lista = deudaService.listarDeudas();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("La lista de deudas está vacía").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar deudas: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/{numero}")
    @Operation(summary = "Obtener detalle de una deuda por número")
    public ResponseEntity<?> obtenerDeuda(@PathVariable String numero) {
        try {
            return ResponseEntity.ok(deudaService.obtenerDeuda(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al obtener deuda {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/paciente/{dni}")
    @Operation(summary = "Listar deudas por DNI de paciente")
    public ResponseEntity<?> listarPorPaciente(@PathVariable String dni) {
        try {
            List<DeudaResponseDTO> lista = deudaService.listarDeudasPorPaciente(dni);
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No se encontraron deudas para el paciente").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar deudas del paciente {}: {}", dni, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PutMapping("/{numero}/estado")
    @Operation(summary = "Actualizar estado de una deuda")
    public ResponseEntity<?> actualizarEstado(@PathVariable String numero, @RequestParam String estado) {
        try {
            return ResponseEntity.ok(deudaService.actualizarEstadoDeuda(numero, estado));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al actualizar deuda {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @DeleteMapping("/{numero}")
    @Operation(summary = "Eliminar una deuda por número")
    public ResponseEntity<?> eliminarDeuda(@PathVariable String numero) {
        try {
            return ResponseEntity.ok(deudaService.eliminarDeuda(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al eliminar deuda {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }
}
