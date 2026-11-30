package isw.clinicabackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import isw.clinicabackend.dto.CajeroResponseDTO;
import isw.clinicabackend.dto.SerieRequestDTO;
import isw.clinicabackend.dto.SerieResponseDTO;
import isw.clinicabackend.service.AdministracionService;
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

import java.util.List;

@RestController
@RequestMapping("/api/v1/administracion")
@Tag(name = "Administración", description = "Series de Comprobantes, Cajeros y Anulación de Comprobantes")
public class AdministracionController {

    private static final Logger logger = LoggerFactory.getLogger(AdministracionController.class);

    private final AdministracionService administracionService;

    public AdministracionController(AdministracionService administracionService) {
        this.administracionService = administracionService;
    }

    @GetMapping("/series")
    @Operation(summary = "Listar series de comprobantes")
    public ResponseEntity<?> listarSeries() {
        try {
            List<SerieResponseDTO> lista = administracionService.listarSeries();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No existen series registradas").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar series: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/series/{codigo}")
    @Operation(summary = "Obtener serie por código")
    public ResponseEntity<?> obtenerSerie(@PathVariable String codigo) {
        try {
            return ResponseEntity.ok(administracionService.obtenerSerie(codigo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al obtener serie {}: {}", codigo, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping("/series")
    @Operation(summary = "Registrar nueva serie de comprobante")
    public ResponseEntity<?> crearSerie(@RequestBody SerieRequestDTO request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(administracionService.crearSerie(request));
        } catch (Exception e) {
            logger.error("Error al crear serie: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PutMapping("/series/{codigo}")
    @Operation(summary = "Actualizar estado de una serie")
    public ResponseEntity<?> actualizarSerie(@PathVariable String codigo, @RequestParam String estado) {
        try {
            return ResponseEntity.ok(administracionService.actualizarEstadoSerie(codigo, estado));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al actualizar serie {}: {}", codigo, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/cajeros")
    @Operation(summary = "Listar cajeros registrados")
    public ResponseEntity<?> listarCajeros() {
        try {
            List<CajeroResponseDTO> lista = administracionService.listarCajeros();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No existen cajeros registrados").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar cajeros: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PutMapping("/comprobantes/{id}/anular")
    @Operation(summary = "Anular comprobante de pago")
    public ResponseEntity<?> anularComprobante(@PathVariable Integer id, @RequestParam String motivo) {
        try {
            return ResponseEntity.ok(administracionService.anularComprobante(id, motivo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al anular comprobante {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @DeleteMapping("/series/{codigo}")
    @Operation(summary = "Eliminar serie de comprobante por código")
    public ResponseEntity<?> eliminarSerie(@PathVariable String codigo) {
        try {
            return ResponseEntity.ok(administracionService.eliminarSerie(codigo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al eliminar serie {}: {}", codigo, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }
}
