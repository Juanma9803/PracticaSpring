package com.example.PracticaSpring.Service;

import com.example.PracticaSpring.Model.Direccion;
import com.example.PracticaSpring.Repository.DireccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DireccionService {

    @Autowired
    private DireccionRepository direccionRepository;

    // GUARDAR
    public ResponseEntity<?> guardar(Direccion direccion) {
        try {
            Direccion nuevaDireccion = direccionRepository.save(direccion);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaDireccion);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar la dirección: " + e.getMessage());
        }
    }

    // LISTAR TODAS
    public ResponseEntity<?> listar() {
        try {
            List<Direccion> direcciones = direccionRepository.findAll();
            return ResponseEntity.ok(direcciones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar las direcciones: " + e.getMessage());
        }
    }

    // BUSCAR POR ID
    public ResponseEntity<?> buscarPorId(Long id) {
        try {
            Optional<Direccion> direccionOpt = direccionRepository.findById(id);
            if (direccionOpt.isPresent()) {
                return ResponseEntity.ok(direccionOpt.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("La dirección con ID " + id + " no existe.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al buscar la dirección: " + e.getMessage());
        }
    }

    // ELIMINAR POR ID
    public ResponseEntity<?> eliminar(Long id) {
        try {
            if (direccionRepository.existsById(id)) {
                direccionRepository.deleteById(id);
                return ResponseEntity.ok("Dirección eliminada correctamente.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No se encontró la dirección con ID " + id);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar la dirección: " + e.getMessage());
        }
    }
}


