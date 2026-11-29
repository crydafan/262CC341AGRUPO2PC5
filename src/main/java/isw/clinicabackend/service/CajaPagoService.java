package isw.clinicabackend.service;

import isw.clinicabackend.config.ClinicaConfigSingleton;
import isw.clinicabackend.dto.AperturaCajaRequestDTO;
import isw.clinicabackend.dto.CajaResponseDTO;
import isw.clinicabackend.dto.ComprobantePagoResponseDTO;
import isw.clinicabackend.dto.CuadreCajaResponseDTO;
import isw.clinicabackend.dto.PagoComprobanteResponseDTO;
import isw.clinicabackend.dto.PagoRequestDTO;
import isw.clinicabackend.mapper.DeudaMapper;
import isw.clinicabackend.model.Caja;
import isw.clinicabackend.model.ComprobantePago;
import isw.clinicabackend.model.DeudaPorPagar;
import isw.clinicabackend.model.MovimientoCaja;
import isw.clinicabackend.model.Pago;
import isw.clinicabackend.model.Serie;
import isw.clinicabackend.repository.CajaRepository;
import isw.clinicabackend.repository.ComprobantePagoRepository;
import isw.clinicabackend.repository.DeudaRepository;
import isw.clinicabackend.repository.MovimientoCajaRepository;
import isw.clinicabackend.repository.PagoRepository;
import isw.clinicabackend.repository.SerieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CajaPagoService {

    private final PagoRepository pagoRepository;
    private final DeudaRepository deudaRepository;
    private final SerieRepository serieRepository;
    private final ComprobantePagoRepository comprobantePagoRepository;
    private final CajaRepository cajaRepository;
    private final MovimientoCajaRepository movimientoCajaRepository;
    private final DeudaMapper deudaMapper;

    public CajaPagoService(PagoRepository pagoRepository,
                           DeudaRepository deudaRepository,
                           SerieRepository serieRepository,
                           ComprobantePagoRepository comprobantePagoRepository,
                           CajaRepository cajaRepository,
                           MovimientoCajaRepository movimientoCajaRepository,
                           DeudaMapper deudaMapper) {
        this.pagoRepository = pagoRepository;
        this.deudaRepository = deudaRepository;
        this.serieRepository = serieRepository;
        this.comprobantePagoRepository = comprobantePagoRepository;
        this.cajaRepository = cajaRepository;
        this.movimientoCajaRepository = movimientoCajaRepository;
        this.deudaMapper = deudaMapper;
    }

    public List<CajaResponseDTO> listarCajas() {
        return CajaResponseDTO.fromEntities(cajaRepository.findAll());
    }

    public CajaResponseDTO obtenerCaja(Integer numero) {
        Caja caja = cajaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Caja no encontrada: " + numero));
        return CajaResponseDTO.fromEntity(caja);
    }

    @Transactional
    public CajaResponseDTO abrirCaja(AperturaCajaRequestDTO request) {
        cajaRepository.findByCodigoCajeroAndEstado(request.getCodigoCajero(), "ABIERTA")
                .ifPresent(c -> {
                    throw new IllegalArgumentException("El cajero ya tiene una caja abierta: " + c.getNumero());
                });
        Caja caja = cajaRepository.save(Caja.builder()
                .fechaApertura(LocalDateTime.now())
                .montoInicial(request.getMontoInicial())
                .estado("ABIERTA")
                .codigoCajero(request.getCodigoCajero())
                .build());
        return CajaResponseDTO.fromEntity(caja);
    }

    @Transactional
    public CajaResponseDTO cerrarCaja(Integer numeroCaja) {
        Caja caja = cajaRepository.findById(numeroCaja)
                .orElseThrow(() -> new IllegalArgumentException("Caja no encontrada: " + numeroCaja));
        BigDecimal totalIngresos = movimientoCajaRepository.findByNumeroCaja(numeroCaja).stream()
                .filter(m -> "INGRESO".equals(m.getTipo()))
                .map(MovimientoCaja::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        caja.setFechaCierre(LocalDateTime.now());
        caja.setMontoFinal(caja.getMontoInicial().add(totalIngresos));
        caja.setEstado("CERRADA");
        return CajaResponseDTO.fromEntity(cajaRepository.save(caja));
    }

    public CuadreCajaResponseDTO cuadreCaja(Integer numeroCaja) {
        Caja caja = cajaRepository.findById(numeroCaja)
                .orElseThrow(() -> new IllegalArgumentException("Caja no encontrada: " + numeroCaja));
        List<MovimientoCaja> movimientos = movimientoCajaRepository.findByNumeroCaja(numeroCaja);
        return CuadreCajaResponseDTO.fromEntities(caja, movimientos);
    }
}
