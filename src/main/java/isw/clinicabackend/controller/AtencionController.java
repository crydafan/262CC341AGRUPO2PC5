package isw.clinicabackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import isw.clinicabackend.dto.RecetaRequestDTO;
import isw.clinicabackend.dto.RegistroAtencionRequestDTO;
import isw.clinicabackend.dto.RegistroAtencionResponseDTO;
import isw.clinicabackend.service.AtencionMedicaService;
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
@RequestMapping("/api/v1/atenciones")
@Tag(name = "Atención Médica y Recetas", description = "Registro de resultado de cita en Historia Clínica y emisión de Receta")
public class AtencionController {

    private static final Logger logger = LoggerFactory.getLogger(AtencionController.class);

    private final AtencionMedicaService atencionMedicaService;

    public AtencionController(AtencionMedicaService atencionMedicaService) {
        this.atencionMedicaService = atencionMedicaService;
    }

    @GetMapping("/registros")
    @Operation(summary = "Listar registros de atención")
    public ResponseEntity<?> listarRegistros() {
        try {
            List<RegistroAtencionResponseDTO> lista = atencionMedicaService.listarRegistros();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No existen registros de atención").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar registros de atención: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/registros/{numero}")
    @Operation(summary = "Obtener registro de atención por número")
    public ResponseEntity<?> obtenerRegistro(@PathVariable String numero) {
        try {
            return ResponseEntity.ok(atencionMedicaService.obtenerRegistro(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al obtener registro {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping("/registros")
    @Operation(summary = "Registrar resultado de cita en la historia clínica")
    public ResponseEntity<?> registrarAtencion(@RequestBody RegistroAtencionRequestDTO request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(atencionMedicaService.registrarAtencion(request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al registrar atención médica: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping("/recetas")
    @Operation(summary = "Emitir receta médica con su detalle de medicamentos")
    public ResponseEntity<?> emitirReceta(@RequestBody RecetaRequestDTO request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(atencionMedicaService.emitirReceta(request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al emitir receta: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/recetas/cita/{numeroCita}")
    @Operation(summary = "Obtener receta asociada a una cita")
    public ResponseEntity<?> obtenerReceta(@PathVariable String numeroCita) {
        try {
            return ResponseEntity.ok(atencionMedicaService.obtenerRecetaPorCita(numeroCita));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al consultar receta de cita {}: {}", numeroCita, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @DeleteMapping("/registros/{numero}")
    @Operation(summary = "Eliminar registro de atención por número")
    public ResponseEntity<?> eliminarRegistro(@PathVariable String numero) {
        try {
            return ResponseEntity.ok(atencionMedicaService.eliminarRegistro(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al eliminar registro {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @DeleteMapping("/recetas/{numero}")
    @Operation(summary = "Eliminar receta médica y su detalle por número")
    public ResponseEntity<?> eliminarReceta(@PathVariable String numero) {
        try {
            return ResponseEntity.ok(atencionMedicaService.eliminarReceta(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al eliminar receta {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }
}
