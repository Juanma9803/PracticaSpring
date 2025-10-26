package com.example.PracticaSpring.Service;

import com.example.PracticaSpring.Model.Estudiante;
import com.example.PracticaSpring.Repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    // GUARDAR
    public ResponseEntity<?> guardar(Estudiante estudiante) {
        try {
            Estudiante nuevo = estudianteRepository.save(estudiante);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar el estudiante: " + e.getMessage());
        }
    }

    // LISTAR
    public ResponseEntity<?> listar() {
        try {
            List<Estudiante> lista = estudianteRepository.findAll();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar los estudiantes: " + e.getMessage());
        }
    }

    // BUSCAR POR ID
    public ResponseEntity<?> buscarPorId(Long id) {
        try {
            Optional<Estudiante> estudianteOpt = estudianteRepository.findById(id);
            if (estudianteOpt.isPresent()) {
                return ResponseEntity.ok(estudianteOpt.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("El estudiante con ID " + id + " no existe.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al buscar el estudiante: " + e.getMessage());
        }
    }

    // ELIMINAR
    public ResponseEntity<?> eliminar(Long id) {
        try {
            if (estudianteRepository.existsById(id)) {
                estudianteRepository.deleteById(id);
                return ResponseEntity.ok("Estudiante eliminado correctamente.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No se encontró el estudiante con ID " + id);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar el estudiante: " + e.getMessage());
        }
    }
}



