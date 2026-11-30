package isw.clinicabackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import isw.clinicabackend.dto.OrdenAtencionRequestDTO;
import isw.clinicabackend.dto.OrdenAtencionResponseDTO;
import isw.clinicabackend.service.EmergenciaService;
import isw.clinicabackend.util.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/emergencia")
@Tag(name = "Emergencia", description = "Órdenes de Atención de Emergencia y Gastos")
public class EmergenciaController {

    private static final Logger logger = LoggerFactory.getLogger(EmergenciaController.class);

    private final EmergenciaService emergenciaService;

    public EmergenciaController(EmergenciaService emergenciaService) {
        this.emergenciaService = emergenciaService;
    }

    @GetMapping("/ordenes")
    @Operation(summary = "Listar órdenes de atención de emergencia")
    public ResponseEntity<?> listarOrdenes() {
        try {
            List<OrdenAtencionResponseDTO> lista = emergenciaService.listarOrdenes();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No existen órdenes de emergencia").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar órdenes de emergencia: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/ordenes/{numero}")
    @Operation(summary = "Obtener orden de emergencia por número")
    public ResponseEntity<?> obtenerOrden(@PathVariable String numero) {
        try {
            return ResponseEntity.ok(emergenciaService.obtenerOrden(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al obtener orden {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/ordenes/paciente/{dni}")
    @Operation(summary = "Listar órdenes de emergencia por DNI de paciente")
    public ResponseEntity<?> listarPorPaciente(@PathVariable String dni) {
        try {
            List<OrdenAtencionResponseDTO> lista = emergenciaService.listarPorPaciente(dni);
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No se encontraron órdenes para el paciente").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar órdenes del paciente {}: {}", dni, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping("/ordenes")
    @Operation(summary = "Registrar orden de atención de emergencia")
    public ResponseEntity<?> registrarOrden(@RequestBody OrdenAtencionRequestDTO request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(emergenciaService.registrarOrden(request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al registrar orden de emergencia: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PutMapping("/ordenes/{numero}")
    @Operation(summary = "Actualizar estado de orden de emergencia")
    public ResponseEntity<?> actualizarEstado(@PathVariable String numero, @RequestParam String estado) {
        try {
            return ResponseEntity.ok(emergenciaService.actualizarEstadoOrden(numero, estado));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al actualizar orden {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping("/ordenes/{numero}/deuda")
    @Operation(summary = "Generar deuda por gastos de emergencia")
    public ResponseEntity<?> generarDeuda(@PathVariable String numero, @RequestParam BigDecimal monto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(emergenciaService.generarDeudaEmergencia(numero, monto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al generar deuda de emergencia {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @DeleteMapping("/ordenes/{numero}")
    @Operation(summary = "Eliminar orden de atención de emergencia por número")
    public ResponseEntity<?> eliminarOrden(@PathVariable String numero) {
        try {
            return ResponseEntity.ok(emergenciaService.eliminarOrden(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al eliminar orden {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }
}
