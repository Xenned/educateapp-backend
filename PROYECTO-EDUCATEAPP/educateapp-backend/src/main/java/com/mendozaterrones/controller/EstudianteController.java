package com.mendozaterrones.controller;

import com.mendozaterrones.model.Estudiante;
import com.mendozaterrones.service.EstudianteService;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

// Controlador REST
@RestController

// Ruta principal
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    // GET: listar estudiantes con HATEOAS
    @GetMapping
    public CollectionModel<EntityModel<Estudiante>> listar() {
        List<EntityModel<Estudiante>> estudiantes = estudianteService.listar()
                .stream()
                .map(estudiante -> EntityModel.of(estudiante,
                        linkTo(methodOn(EstudianteController.class).buscar(estudiante.getIdEstudiante())).withSelfRel(),
                        linkTo(methodOn(EstudianteController.class).listar()).withRel("todos")))
                .toList();

        return CollectionModel.of(estudiantes,
                linkTo(methodOn(EstudianteController.class).listar()).withSelfRel());
    }

    // GET: buscar por ID
    @GetMapping("/{id}")
    public EntityModel<Estudiante> buscar(@PathVariable Long id) {
        Estudiante estudiante = estudianteService.buscarPorId(id);

        return EntityModel.of(estudiante,
                linkTo(methodOn(EstudianteController.class).buscar(id)).withSelfRel(),
                linkTo(methodOn(EstudianteController.class).listar()).withRel("todos"));
    }

    // POST: crear estudiante
    @PostMapping
    public EntityModel<Estudiante> guardar(@RequestBody Estudiante estudiante) {
        Estudiante nuevo = estudianteService.guardar(estudiante);

        return EntityModel.of(nuevo,
                linkTo(methodOn(EstudianteController.class).buscar(nuevo.getIdEstudiante())).withSelfRel(),
                linkTo(methodOn(EstudianteController.class).listar()).withRel("todos"));
    }

    // PUT: actualizar estudiante
    @PutMapping("/{id}")
    public EntityModel<Estudiante> actualizar(@PathVariable Long id, @RequestBody Estudiante estudiante) {
        Estudiante actualizado = estudianteService.actualizar(id, estudiante);

        return EntityModel.of(actualizado,
                linkTo(methodOn(EstudianteController.class).buscar(id)).withSelfRel(),
                linkTo(methodOn(EstudianteController.class).listar()).withRel("todos"));
    }

    // DELETE: eliminar estudiante
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        estudianteService.eliminar(id);
        return "Estudiante eliminado correctamente";
    }
}