package com.example.PracticaSpring.Controller;

import com.example.PracticaSpring.Model.Profesor;
import com.example.PracticaSpring.Service.ProfesorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    @Autowired
    private ProfesorService profesorService;

    // Crear o guardar un profesor
    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Profesor profesor) {
        return profesorService.guardar(profesor);
    }

    // Listar todos los profesores
    @GetMapping
    public ResponseEntity<?> listar() {
        return profesorService.listar();
    }

    // Buscar un profesor por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return profesorService.buscarPorId(id);
    }

    // Eliminar un profesor por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return profesorService.eliminar(id);
    }
}


