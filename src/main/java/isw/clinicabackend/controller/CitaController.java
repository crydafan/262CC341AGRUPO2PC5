package isw.clinicabackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import isw.clinicabackend.dto.CitaRequestDTO;
import isw.clinicabackend.dto.CitaResponseDTO;
import isw.clinicabackend.dto.CitaUpdateDTO;
import isw.clinicabackend.service.CitaConsultaService;
import isw.clinicabackend.service.CitaGestionService;
import isw.clinicabackend.util.ErrorResponse;
import isw.clinicabackend.view.CitaView;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/citas")
@Tag(name = "Citas", description = "Registro de Cita y Generación de Deuda")
public class CitaController {

    private static final Logger logger = LoggerFactory.getLogger(CitaController.class);

    private final CitaConsultaService citaConsultaService;
    private final CitaGestionService citaGestionService;
    private final CitaView citaView;

    public CitaController(CitaConsultaService citaConsultaService,
                          CitaGestionService citaGestionService,
                          CitaView citaView) {
        this.citaConsultaService = citaConsultaService;
        this.citaGestionService = citaGestionService;
        this.citaView = citaView;
    }

    @GetMapping
    @Operation(summary = "Listar todas las citas registradas")
    public ResponseEntity<?> listarCitas() {
        try {
            List<CitaResponseDTO> lista = citaConsultaService.listarCitas();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("La lista de citas está vacía").build());
            }
            return citaView.renderLista(lista);
        } catch (Exception e) {
            logger.error("Error al listar citas: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/{numero}")
    @Operation(summary = "Obtener detalle de una cita por número")
    public ResponseEntity<?> obtenerCita(@PathVariable String numero) {
        try {
            return citaView.renderDetalle(citaConsultaService.obtenerCita(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al obtener cita {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/paciente/{dni}")
    @Operation(summary = "Listar citas por DNI de paciente")
    public ResponseEntity<?> listarPorPaciente(@PathVariable String dni) {
        try {
            List<CitaResponseDTO> lista = citaConsultaService.listarCitasPorPaciente(dni);
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No se encontraron citas para el paciente").build());
            }
            return citaView.renderLista(lista);
        } catch (Exception e) {
            logger.error("Error al listar citas del paciente {}: {}", dni, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping
    @Operation(summary = "Registrar una nueva cita y generar su deuda por pagar")
    public ResponseEntity<?> registrarCita(@RequestBody CitaRequestDTO request) {
        try {
            return citaView.renderRegistro(citaGestionService.registrarCita(request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al registrar cita: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PutMapping("/{numero}")
    @Operation(summary = "Actualizar estado o fecha de una cita existente")
    public ResponseEntity<?> actualizarCita(@PathVariable String numero, @RequestBody CitaUpdateDTO update) {
        try {
            return citaView.renderDetalle(citaGestionService.actualizarCita(numero, update));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al actualizar cita {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @DeleteMapping("/{numero}")
    @Operation(summary = "Eliminar una cita por número")
    public ResponseEntity<?> eliminarCita(@PathVariable String numero) {
        try {
            return citaView.renderDetalle(citaGestionService.eliminarCita(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al eliminar cita {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }
}
