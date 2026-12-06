package com.ada.proyecto.controller;

import com.ada.proyecto.entity.Almacen;
import com.ada.proyecto.entity.Seccion;
import com.ada.proyecto.service.AlmacenService;
import com.ada.proyecto.service.SeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/almacenapi/seccion")
public class SeccionController {

    @Autowired
    private SeccionService seccionService;

    @Autowired
    private AlmacenService almacenService;

    // 1. GET todos los registros: /almacenapi/seccion
    @GetMapping
    public ResponseEntity<Iterable<Seccion>> obtenerTodos() {
        return ResponseEntity.ok(seccionService.findAll());
    }

    // 2. POST insertar registro: /almacenapi/seccion?idAlmacen=1
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Seccion seccion, @RequestParam int idAlmacen) {
        Optional<Almacen> almacenOpt = almacenService.findById(idAlmacen);
        if (almacenOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede crear la sección: no existe el almacén con ID: " + idAlmacen);
        }

        try {
            seccion.setAlmacen(almacenOpt.get());
            Seccion nueva = seccionService.save(seccion);
            return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al insertar la sección: revisa que la categoría exista y los datos sean válidos.");
        }
    }

    // 3. GET buscar por ID: /almacenapi/seccion/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        Optional<Seccion> seccionOpt = seccionService.findById(id);
        if (seccionOpt.isPresent()) {
            return ResponseEntity.ok(seccionOpt.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No existe ninguna sección con ID: " + id);
    }

    // 4. PUT actualizar por ID: /almacenapi/seccion/{id}?idAlmacen=1
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id,
                                        @RequestBody Seccion datosNuevos,
                                        @RequestParam int idAlmacen) {
        Optional<Seccion> seccionOpt = seccionService.findById(id);
        if (seccionOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede actualizar: no existe sección con ID: " + id);
        }

        Optional<Almacen> almacenOpt = almacenService.findById(idAlmacen);
        if (almacenOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede actualizar: no existe el almacén con ID: " + idAlmacen);
        }

        try {
            Seccion existente = seccionOpt.get();
            existente.setNombreCategoria(datosNuevos.getNombreCategoria());
            existente.setNombre(datosNuevos.getNombre());
            existente.setDescripcion(datosNuevos.getDescripcion());
            existente.setDimensiones(datosNuevos.getDimensiones());
            existente.setOcupacion(datosNuevos.getOcupacion());
            existente.setCapacidad(datosNuevos.getCapacidad());
            existente.setCapacidadDePale(datosNuevos.getCapacidadDePale());
            existente.setAlmacen(almacenOpt.get());

            return ResponseEntity.ok(seccionService.save(existente));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al actualizar la sección: datos inválidos.");
        }
    }

    // 5. DELETE eliminar por ID: /almacenapi/seccion/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        Optional<Seccion> seccionOpt = seccionService.findById(id);
        if (seccionOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede eliminar: no existe sección con ID: " + id);
        }

        seccionService.deleteById(id);
        return ResponseEntity.ok("Sección con ID " + id + " eliminada correctamente.");
    }
}
