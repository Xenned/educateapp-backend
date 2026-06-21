package com.mendozaterrones.service;

import com.mendozaterrones.exception.ResourceNotFoundException;
import com.mendozaterrones.model.Estudiante;
import com.mendozaterrones.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Servicio: aquí va la lógica del CRUD
@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<Estudiante> listar() {
        return estudianteRepository.findAll();
    }

    public Estudiante buscarPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con ID: " + id));
    }

    public Estudiante guardar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    public Estudiante actualizar(Long id, Estudiante estudiante) {
        Estudiante existente = buscarPorId(id);

        existente.setNombre(estudiante.getNombre());
        existente.setApellido(estudiante.getApellido());
        existente.setDni(estudiante.getDni());
        existente.setCorreo(estudiante.getCorreo());
        existente.setTelefono(estudiante.getTelefono());
        existente.setDireccion(estudiante.getDireccion());
        existente.setFechaNacimiento(estudiante.getFechaNacimiento());
        existente.setFechaIngreso(estudiante.getFechaIngreso());
        existente.setEstado(estudiante.getEstado());

        return estudianteRepository.save(existente);
    }

    public void eliminar(Long id) {
        Estudiante estudiante = buscarPorId(id);
        estudianteRepository.delete(estudiante);
    }
}