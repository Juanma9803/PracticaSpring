package com.example.PracticaSpring.Service;

import com.example.PracticaSpring.Model.Curso;
import com.example.PracticaSpring.Repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public ResponseEntity<?> guardar(Curso curso) {
        try {
            Curso nuevo = cursoRepository.save(curso);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar el curso: " + e.getMessage());
        }
    }

    public ResponseEntity<?> listar() {
        try {
            List<Curso> lista = cursoRepository.findAll();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar los cursos: " + e.getMessage());
        }
    }

    public ResponseEntity<?> buscarPorId(Long id) {
        try {
            Optional<Curso> cursoOpt = cursoRepository.findById(id);
            if (cursoOpt.isPresent()) {
                return ResponseEntity.ok(cursoOpt.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("El curso con ID " + id + " no existe.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al buscar el curso: " + e.getMessage());
        }
    }

    public ResponseEntity<?> eliminar(Long id) {
        try {
            if (cursoRepository.existsById(id)) {
                cursoRepository.deleteById(id);
                return ResponseEntity.ok("Curso eliminado correctamente.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No se encontró el curso con ID " + id);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar el curso: " + e.getMessage());
        }
    }
}

