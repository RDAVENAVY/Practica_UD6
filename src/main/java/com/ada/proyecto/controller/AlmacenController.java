package com.ada.proyecto.controller;

import com.ada.proyecto.entity.Almacen;
import com.ada.proyecto.entity.Trabajador;
import com.ada.proyecto.service.AlmacenService;
import com.ada.proyecto.service.TrabajadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/almacenapi/almacen")
public class AlmacenController {

    @Autowired
    private AlmacenService almacenService;

    @Autowired
    private TrabajadorService trabajadorService;

    // 1. GET todos los registros: /almacenapi/almacen
    @GetMapping
    public ResponseEntity<Iterable<Almacen>> obtenerTodos() {
        return ResponseEntity.ok(almacenService.findAll());
    }

    // 2. POST insertar registro: /almacenapi/almacen?idTrabajador=1
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Almacen almacen, @RequestParam int idTrabajador) {
        Optional<Trabajador> trabajadorOpt = trabajadorService.findById(idTrabajador);
        if (trabajadorOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede crear el almacén: no existe el trabajador con ID: " + idTrabajador);
        }

        try {
            almacen.setTrabajador(trabajadorOpt.get());
            Almacen nuevo = almacenService.save(almacen);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al insertar el almacén: revisa campos obligatorios o nombre duplicado.");
        }
    }

    // 3. GET buscar por ID: /almacenapi/almacen/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        Optional<Almacen> almacenOpt = almacenService.findById(id);
        if (almacenOpt.isPresent()) {
            return ResponseEntity.ok(almacenOpt.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No existe ningún almacén con ID: " + id);
    }

    // 4. PUT actualizar por ID: /almacenapi/almacen/{id}?idTrabajador=1
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id,
                                        @RequestBody Almacen datosNuevos,
                                        @RequestParam int idTrabajador) {
        Optional<Almacen> almacenOpt = almacenService.findById(id);
        if (almacenOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede actualizar: no existe almacén con ID: " + id);
        }

        Optional<Trabajador> trabajadorOpt = trabajadorService.findById(idTrabajador);
        if (trabajadorOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede actualizar: no existe el trabajador con ID: " + idTrabajador);
        }

        try {
            Almacen existente = almacenOpt.get();
            existente.setNombre(datosNuevos.getNombre());
            existente.setDescripcion(datosNuevos.getDescripcion());
            existente.setDimensiones(datosNuevos.getDimensiones());
            existente.setOcupacion(datosNuevos.getOcupacion());
            existente.setCapacidadDePale(datosNuevos.getCapacidadDePale());
            existente.setDireccion(datosNuevos.getDireccion());
            existente.setTrabajador(trabajadorOpt.get());

            return ResponseEntity.ok(almacenService.save(existente));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al actualizar el almacén: datos inválidos.");
        }
    }

    // 5. DELETE eliminar por ID: /almacenapi/almacen/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        Optional<Almacen> almacenOpt = almacenService.findById(id);
        if (almacenOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede eliminar: no existe almacén con ID: " + id);
        }

        almacenService.deleteById(id);
        return ResponseEntity.ok("Almacén con ID " + id + " eliminado correctamente.");
    }
}
