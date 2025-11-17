package pe.edu.cibertec.sesion2jpa.controller;


import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.sesion2jpa.model.Empleado;
import pe.edu.cibertec.sesion2jpa.repository.EmpleadoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
    private final EmpleadoRepository repo;

    public EmpleadoController(EmpleadoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Empleado> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Empleado crear(@RequestBody Empleado e) {
        return repo.save(e);
    }
}
