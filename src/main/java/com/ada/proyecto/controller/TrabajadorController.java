package com.ada.proyecto.controller;

import com.ada.proyecto.entity.Trabajador;
import com.ada.proyecto.service.TrabajadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/almacenapi/trabajador")
public class TrabajadorController {

    @Autowired
    private TrabajadorService trabajadorService;

    // 1. GET todos los registros: /almacenapi/trabajador
    @GetMapping
    public ResponseEntity<Iterable<Trabajador>> obtenerTodos() {
        return ResponseEntity.ok(trabajadorService.findAll());
    }

    // 2. POST insertar registro: /almacenapi/trabajador
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Trabajador trabajador) {
        try {
            Trabajador nuevo = trabajadorService.save(trabajador);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al insertar el trabajador: revisa campos obligatorios o DNI duplicado.");
        }
    }

    // 3. GET buscar por ID: /almacenapi/trabajador/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        Optional<Trabajador> trabajadorOpt = trabajadorService.findById(id);
        if (trabajadorOpt.isPresent()) {
            return ResponseEntity.ok(trabajadorOpt.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No existe ningún trabajador con ID: " + id);
    }

    // 4. PUT actualizar por ID: /almacenapi/trabajador/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id, @RequestBody Trabajador datosNuevos) {
        Optional<Trabajador> trabajadorOpt = trabajadorService.findById(id);
        if (trabajadorOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede actualizar: no existe trabajador con ID: " + id);
        }

        try {
            Trabajador existente = trabajadorOpt.get();
            existente.setDni(datosNuevos.getDni());
            existente.setNombre(datosNuevos.getNombre());
            existente.setApellidos(datosNuevos.getApellidos());
            existente.setRol(datosNuevos.getRol());
            existente.setTurno(datosNuevos.getTurno());
            existente.setFInsercion(datosNuevos.getFInsercion());
            existente.setFNacimiento(datosNuevos.getFNacimiento());
            existente.setTelefono(datosNuevos.getTelefono());
            existente.setResidencia(datosNuevos.getResidencia());
            existente.setCorreo(datosNuevos.getCorreo());

            return ResponseEntity.ok(trabajadorService.save(existente));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al actualizar el trabajador: datos inválidos.");
        }
    }

    // 5. DELETE eliminar por ID: /almacenapi/trabajador/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        Optional<Trabajador> trabajadorOpt = trabajadorService.findById(id);
        if (trabajadorOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede eliminar: no existe trabajador con ID: " + id);
        }

        trabajadorService.deleteById(id);
        return ResponseEntity.ok("Trabajador con ID " + id + " eliminado correctamente.");
    }
}