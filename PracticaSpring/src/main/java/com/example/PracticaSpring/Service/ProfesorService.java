package com.example.PracticaSpring.Service;

import com.example.PracticaSpring.Model.Profesor;
import com.example.PracticaSpring.Repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepository;

    public ResponseEntity<?> guardar(Profesor profesor) {
        try {
            Profesor nuevo = profesorRepository.save(profesor);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar el profesor: " + e.getMessage());
        }
    }

    public ResponseEntity<?> listar() {
        try {
            List<Profesor> lista = profesorRepository.findAll();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar los profesores: " + e.getMessage());
        }
    }

    public ResponseEntity<?> buscarPorId(Long id) {
        try {
            Optional<Profesor> profesorOpt = profesorRepository.findById(id);
            if (profesorOpt.isPresent()) {
                return ResponseEntity.ok(profesorOpt.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("El profesor con ID " + id + " no existe.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al buscar el profesor: " + e.getMessage());
        }
    }

    public ResponseEntity<?> eliminar(Long id) {
        try {
            if (profesorRepository.existsById(id)) {
                profesorRepository.deleteById(id);
                return ResponseEntity.ok("Profesor eliminado correctamente.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No se encontró el profesor con ID " + id);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar el profesor: " + e.getMessage());
        }
    }
}




