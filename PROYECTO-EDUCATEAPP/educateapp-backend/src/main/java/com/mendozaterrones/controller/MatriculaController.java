package com.mendozaterrones.controller;

import com.mendozaterrones.model.Matricula;
import com.mendozaterrones.service.MatriculaService;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @GetMapping
    public CollectionModel<EntityModel<Matricula>> listar() {
        List<EntityModel<Matricula>> matriculas = matriculaService.listar()
                .stream()
                .map(matricula -> EntityModel.of(matricula,
                        linkTo(methodOn(MatriculaController.class).buscar(matricula.getIdMatricula())).withSelfRel(),
                        linkTo(methodOn(MatriculaController.class).listar()).withRel("todos")))
                .toList();

        return CollectionModel.of(matriculas,
                linkTo(methodOn(MatriculaController.class).listar()).withSelfRel());
    }

    @GetMapping("/{id}")
    public EntityModel<Matricula> buscar(@PathVariable Long id) {
        Matricula matricula = matriculaService.buscarPorId(id);

        return EntityModel.of(matricula,
                linkTo(methodOn(MatriculaController.class).buscar(id)).withSelfRel(),
                linkTo(methodOn(MatriculaController.class).listar()).withRel("todos"));
    }

    @PostMapping
    public EntityModel<Matricula> guardar(@RequestBody Matricula matricula) {
        Matricula nueva = matriculaService.guardar(matricula);

        return EntityModel.of(nueva,
                linkTo(methodOn(MatriculaController.class).buscar(nueva.getIdMatricula())).withSelfRel(),
                linkTo(methodOn(MatriculaController.class).listar()).withRel("todos"));
    }

    @PutMapping("/{id}")
    public EntityModel<Matricula> actualizar(@PathVariable Long id, @RequestBody Matricula matricula) {
        Matricula actualizada = matriculaService.actualizar(id, matricula);

        return EntityModel.of(actualizada,
                linkTo(methodOn(MatriculaController.class).buscar(id)).withSelfRel(),
                linkTo(methodOn(MatriculaController.class).listar()).withRel("todos"));
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        matriculaService.eliminar(id);
        return "Matrícula eliminada correctamente";
    }
}