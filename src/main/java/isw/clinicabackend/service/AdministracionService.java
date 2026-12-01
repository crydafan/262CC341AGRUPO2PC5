package isw.clinicabackend.service;

import isw.clinicabackend.dto.CajeroResponseDTO;
import isw.clinicabackend.dto.ComprobantePagoResponseDTO;
import isw.clinicabackend.dto.SerieRequestDTO;
import isw.clinicabackend.dto.SerieResponseDTO;
import isw.clinicabackend.model.ComprobantePago;
import isw.clinicabackend.model.Serie;
import isw.clinicabackend.repository.CajeroRepository;
import isw.clinicabackend.repository.ComprobantePagoRepository;
import isw.clinicabackend.repository.SerieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdministracionService {

    private final SerieRepository serieRepository;
    private final CajeroRepository cajeroRepository;
    private final ComprobantePagoRepository comprobantePagoRepository;

    public AdministracionService(SerieRepository serieRepository,
                                 CajeroRepository cajeroRepository,
                                 ComprobantePagoRepository comprobantePagoRepository) {
        this.serieRepository = serieRepository;
        this.cajeroRepository = cajeroRepository;
        this.comprobantePagoRepository = comprobantePagoRepository;
    }

    public List<SerieResponseDTO> listarSeries() {
        return SerieResponseDTO.fromEntities(serieRepository.findAll());
    }

    public SerieResponseDTO obtenerSerie(String codigo) {
        Serie serie = serieRepository.findById(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Serie no encontrada: " + codigo));
        return SerieResponseDTO.fromEntity(serie);
    }

    @Transactional
    public SerieResponseDTO crearSerie(SerieRequestDTO request) {
        Serie serie = serieRepository.save(Serie.builder()
                .codigo(request.getCodigo().toUpperCase())
                .descripcion(request.getDescripcion())
                .tipoComprobante(request.getTipoComprobante().toUpperCase())
                .numeroActual(0)
                .estado("ACTIVA")
                .build());
        return SerieResponseDTO.fromEntity(serie);
    }

    @Transactional
    public SerieResponseDTO actualizarEstadoSerie(String codigo, String estado) {
        Serie serie = serieRepository.findById(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Serie no encontrada: " + codigo));
        serie.setEstado(estado.toUpperCase());
        return SerieResponseDTO.fromEntity(serieRepository.save(serie));
    }

    public List<CajeroResponseDTO> listarCajeros() {
        return CajeroResponseDTO.fromEntities(cajeroRepository.findAll());
    }

    @Transactional
    public ComprobantePagoResponseDTO anularComprobante(Integer idComprobante, String motivo) {
        ComprobantePago comp = comprobantePagoRepository.findById(idComprobante)
                .orElseThrow(() -> new IllegalArgumentException("Comprobante no encontrado: " + idComprobante));
        comp.setEstado("ANULADO");
        comp.setMotivoAnulacion(motivo);
        return ComprobantePagoResponseDTO.fromEntity(comprobantePagoRepository.save(comp));
    }

    @Transactional
    public SerieResponseDTO eliminarSerie(String codigo) {
        Serie serie = serieRepository.findById(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Serie no encontrada: " + codigo));
        SerieResponseDTO respuesta = SerieResponseDTO.fromEntity(serie);
        serieRepository.deleteById(codigo);
        return respuesta;
    }
}
