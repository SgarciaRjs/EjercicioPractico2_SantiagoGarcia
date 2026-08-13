package com.medicare.service;

import com.medicare.domain.CitaMedica;
import com.medicare.repository.CitaMedicaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaMedicaService {

    private final CitaMedicaRepository citaMedicaRepository;

    public CitaMedicaService(CitaMedicaRepository citaMedicaRepository) {
        this.citaMedicaRepository = citaMedicaRepository;
    }

    public List<CitaMedica> listarTodas() {
        return citaMedicaRepository.findAll();
    }

    public CitaMedica buscarPorId(Long id) {
        return citaMedicaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada con id: " + id));
    }

    public CitaMedica crear(CitaMedica cita) {
        return citaMedicaRepository.save(cita);
    }

    public CitaMedica actualizar(Long id, CitaMedica datos) {
        CitaMedica existente = buscarPorId(id);
        existente.setNombrePaciente(datos.getNombrePaciente());
        existente.setEspecialidad(datos.getEspecialidad());
        existente.setFechaCita(datos.getFechaCita());
        existente.setCosto(datos.getCosto());
        existente.setActiva(datos.isActiva());
        return citaMedicaRepository.save(existente);
    }

    public void eliminar(Long id) {
        citaMedicaRepository.deleteById(id);
    }

    public List<CitaMedica> buscarPorEstado(boolean activa) {
        return citaMedicaRepository.findByActiva(activa);
    }

    public List<CitaMedica> buscarPorRangoFechas(LocalDateTime desde, LocalDateTime hasta) {
        return citaMedicaRepository.findByRangoFechas(desde, hasta);
    }

    public List<CitaMedica> buscarPorEspecialidad(String especialidad) {
        return citaMedicaRepository.findByEspecialidadContaining(especialidad);
    }

    public long contarCitasActivas() {
        return citaMedicaRepository.contarCitasActivas();
    }
}
