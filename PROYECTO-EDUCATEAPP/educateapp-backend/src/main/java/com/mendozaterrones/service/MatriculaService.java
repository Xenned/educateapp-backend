package com.mendozaterrones.service;

import com.mendozaterrones.exception.ResourceNotFoundException;
import com.mendozaterrones.model.Matricula;
import com.mendozaterrones.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;

    public MatriculaService(MatriculaRepository matriculaRepository) {
        this.matriculaRepository = matriculaRepository;
    }

    public List<Matricula> listar() {
        return matriculaRepository.findAll();
    }

    public Matricula buscarPorId(Long id) {
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matrícula no encontrada con ID: " + id));
    }

    public Matricula guardar(Matricula matricula) {
        return matriculaRepository.save(matricula);
    }

    public Matricula actualizar(Long id, Matricula matricula) {
        Matricula existente = buscarPorId(id);

        existente.setEstudiante(matricula.getEstudiante());
        existente.setIdCurso(matricula.getIdCurso());
        existente.setPeriodoAcademico(matricula.getPeriodoAcademico());
        existente.setFechaMatricula(matricula.getFechaMatricula());
        existente.setEstado(matricula.getEstado());

        return matriculaRepository.save(existente);
    }

    public void eliminar(Long id) {
        Matricula matricula = buscarPorId(id);
        matriculaRepository.delete(matricula);
    }
}