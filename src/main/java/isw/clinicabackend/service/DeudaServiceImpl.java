package isw.clinicabackend.service;

import isw.clinicabackend.dto.DeudaResponseDTO;
import isw.clinicabackend.mapper.DeudaMapper;
import isw.clinicabackend.model.DeudaPorPagar;
import isw.clinicabackend.repository.DeudaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DeudaServiceImpl implements DeudaService {

    private final DeudaRepository deudaRepository;
    private final DeudaMapper deudaMapper;

    public DeudaServiceImpl(DeudaRepository deudaRepository, DeudaMapper deudaMapper) {
        this.deudaRepository = deudaRepository;
        this.deudaMapper = deudaMapper;
    }

    @Override
    public List<DeudaResponseDTO> listarDeudas() {
        return deudaRepository.findAll().stream()
                .map(deudaMapper::toResponseDTO)
                .toList();
    }

    @Override
    public DeudaResponseDTO obtenerDeuda(String numero) {
        DeudaPorPagar deuda = deudaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Deuda no encontrada: " + numero));
        return deudaMapper.toResponseDTO(deuda);
    }

    @Override
    public List<DeudaResponseDTO> listarDeudasPorPaciente(String dniPaciente) {
        return deudaRepository.findByDniPaciente(dniPaciente).stream()
                .map(deudaMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public DeudaResponseDTO actualizarEstadoDeuda(String numero, String nuevoEstado) {
        DeudaPorPagar deuda = deudaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Deuda no encontrada: " + numero));
        deuda.setEstado(nuevoEstado.toUpperCase());
        return deudaMapper.toResponseDTO(deudaRepository.save(deuda));
    }

    @Override
    @Transactional
    public DeudaResponseDTO eliminarDeuda(String numero) {
        DeudaPorPagar deuda = deudaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Deuda no encontrada: " + numero));
        DeudaResponseDTO respuesta = deudaMapper.toResponseDTO(deuda);
        deudaRepository.deleteById(numero);
        return respuesta;
    }
}
