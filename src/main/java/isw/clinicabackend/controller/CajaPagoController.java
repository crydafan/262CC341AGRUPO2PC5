package isw.clinicabackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import isw.clinicabackend.dto.AperturaCajaRequestDTO;
import isw.clinicabackend.dto.CajaResponseDTO;
import isw.clinicabackend.dto.PagoRequestDTO;
import isw.clinicabackend.service.CajaPagoService;
import isw.clinicabackend.util.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/caja")
@Tag(name = "Caja y Pagos", description = "Apertura, Cuadre, Cierre de Caja y Pago con Comprobante")
public class CajaPagoController {

    private static final Logger logger = LoggerFactory.getLogger(CajaPagoController.class);

    private final CajaPagoService cajaPagoService;

    public CajaPagoController(CajaPagoService cajaPagoService) {
        this.cajaPagoService = cajaPagoService;
    }

    @GetMapping("/cajas")
    @Operation(summary = "Listar cajas registradas")
    public ResponseEntity<?> listarCajas() {
        try {
            List<CajaResponseDTO> lista = cajaPagoService.listarCajas();
            if (lista.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().mensaje("No existen cajas registradas").build());
            }
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            logger.error("Error al listar cajas: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/cajas/{numero}")
    @Operation(summary = "Obtener detalle de una caja por número")
    public ResponseEntity<?> obtenerCaja(@PathVariable Integer numero) {
        try {
            return ResponseEntity.ok(cajaPagoService.obtenerCaja(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al obtener caja {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping("/cajas/apertura")
    @Operation(summary = "Abrir caja para un cajero")
    public ResponseEntity<?> abrirCaja(@RequestBody AperturaCajaRequestDTO request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(cajaPagoService.abrirCaja(request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al abrir caja: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @GetMapping("/cajas/{numero}/cuadre")
    @Operation(summary = "Consultar cuadre y movimientos de caja")
    public ResponseEntity<?> cuadreCaja(@PathVariable Integer numero) {
        try {
            return ResponseEntity.ok(cajaPagoService.cuadreCaja(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al consultar cuadre de caja {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PutMapping("/cajas/{numero}/cierre")
    @Operation(summary = "Cerrar caja y calcular monto final")
    public ResponseEntity<?> cerrarCaja(@PathVariable Integer numero) {
        try {
            return ResponseEntity.ok(cajaPagoService.cerrarCaja(numero));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al cerrar caja {}: {}", numero, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }

    @PostMapping("/pagos")
    @Operation(summary = "Registrar pago de deuda y emitir comprobante")
    public ResponseEntity<?> registrarPago(@RequestBody PagoRequestDTO request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(cajaPagoService.registrarPagoYComprobante(request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        } catch (Exception e) {
            logger.error("Error al registrar pago: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().mensaje(e.getMessage()).build());
        }
    }
}
