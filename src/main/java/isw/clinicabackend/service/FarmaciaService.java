package isw.clinicabackend.service;

import isw.clinicabackend.config.ClinicaConfigSingleton;
import isw.clinicabackend.dto.EntregaMedicamentoRequestDTO;
import isw.clinicabackend.dto.MedicamentoResponseDTO;
import isw.clinicabackend.dto.OrdenEntregaResponseDTO;
import isw.clinicabackend.mapper.DeudaMapper;
import isw.clinicabackend.model.Cita;
import isw.clinicabackend.model.DetalleReceta;
import isw.clinicabackend.model.DeudaPorPagar;
import isw.clinicabackend.model.Medicamento;
import isw.clinicabackend.model.OrdenEntregaMedicamento;
import isw.clinicabackend.model.Receta;
import isw.clinicabackend.repository.CitaRepository;
import isw.clinicabackend.repository.DetalleRecetaRepository;
import isw.clinicabackend.repository.DeudaRepository;
import isw.clinicabackend.repository.MedicamentoRepository;
import isw.clinicabackend.repository.OrdenEntregaMedicamentoRepository;
import isw.clinicabackend.repository.RecetaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FarmaciaService {

    private final MedicamentoRepository medicamentoRepository;
    private final OrdenEntregaMedicamentoRepository ordenEntregaRepository;
    private final RecetaRepository recetaRepository;
    private final DetalleRecetaRepository detalleRecetaRepository;
    private final CitaRepository citaRepository;
    private final DeudaRepository deudaRepository;
    private final DeudaMapper deudaMapper;

    public FarmaciaService(MedicamentoRepository medicamentoRepository,
                           OrdenEntregaMedicamentoRepository ordenEntregaRepository,
                           RecetaRepository recetaRepository,
                           DetalleRecetaRepository detalleRecetaRepository,
                           CitaRepository citaRepository,
                           DeudaRepository deudaRepository,
                           DeudaMapper deudaMapper) {
        this.medicamentoRepository = medicamentoRepository;
        this.ordenEntregaRepository = ordenEntregaRepository;
        this.recetaRepository = recetaRepository;
        this.detalleRecetaRepository = detalleRecetaRepository;
        this.citaRepository = citaRepository;
        this.deudaRepository = deudaRepository;
        this.deudaMapper = deudaMapper;
    }

    public List<MedicamentoResponseDTO> listarMedicamentos() {
        return MedicamentoResponseDTO.fromEntities(medicamentoRepository.findAll());
    }

    public MedicamentoResponseDTO obtenerMedicamento(String codigo) {
        Medicamento med = medicamentoRepository.findById(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Medicamento no encontrado: " + codigo));
        return MedicamentoResponseDTO.fromEntity(med);
    }

    public List<OrdenEntregaResponseDTO> listarOrdenesEntrega() {
        return OrdenEntregaResponseDTO.fromEntities(ordenEntregaRepository.findAll());
    }

    @Transactional
    public OrdenEntregaResponseDTO registrarEntregaMedicamento(EntregaMedicamentoRequestDTO request) {
        Receta receta = recetaRepository.findById(request.getNumeroReceta())
                .orElseThrow(() -> new IllegalArgumentException("Receta no encontrada: " + request.getNumeroReceta()));
        Cita cita = citaRepository.findById(receta.getNumeroCita())
                .orElseThrow(() -> new IllegalArgumentException("Cita asociada no encontrada: " + receta.getNumeroCita()));
        List<DetalleReceta> detalles = detalleRecetaRepository.findByNumeroReceta(receta.getNumero());

        BigDecimal total = BigDecimal.ZERO;
        for (DetalleReceta det : detalles) {
            Medicamento med = medicamentoRepository.findById(det.getCodigoMedicamento())
                    .orElseThrow(() -> new IllegalArgumentException("Medicamento no encontrado: " + det.getCodigoMedicamento()));
            if (med.getStock() < det.getCantidad()) {
                throw new IllegalArgumentException("Stock insuficiente para: " + med.getNombre());
            }
            med.setStock(med.getStock() - det.getCantidad());
            medicamentoRepository.save(med);
            total = total.add(med.getPrecio().multiply(BigDecimal.valueOf(det.getCantidad())));
        }

        OrdenEntregaMedicamento orden = ordenEntregaRepository.save(OrdenEntregaMedicamento.builder()
                .numero(ClinicaConfigSingleton.getInstance().generarNumero("E"))
                .fecha(LocalDateTime.now())
                .numeroReceta(receta.getNumero())
                .codigoTecnico(request.getCodigoTecnico())
                .build());

        DeudaPorPagar deuda = deudaRepository.save(DeudaPorPagar.builder()
                .numero(ClinicaConfigSingleton.getInstance().generarNumero("D"))
                .concepto("MEDICINA")
                .monto(total)
                .fechaGeneracion(LocalDateTime.now())
                .estado("PENDIENTE")
                .dniPaciente(cita.getDniPaciente())
                .build());

        return OrdenEntregaResponseDTO.fromEntity(orden, deudaMapper.toResponseDTO(deuda));
    }

    @Transactional
    public OrdenEntregaResponseDTO eliminarOrdenEntrega(String numero) {
        OrdenEntregaMedicamento orden = ordenEntregaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Orden de entrega no encontrada: " + numero));
        OrdenEntregaResponseDTO respuesta = OrdenEntregaResponseDTO.fromEntity(orden, null);
        ordenEntregaRepository.deleteById(numero);
        return respuesta;
    }
}
