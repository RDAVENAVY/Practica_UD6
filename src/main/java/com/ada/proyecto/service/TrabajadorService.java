package com.ada.proyecto.service;

import com.ada.proyecto.entity.Trabajador;
import java.util.Optional;

public interface TrabajadorService {
    Iterable<Trabajador> findAll();
    Optional<Trabajador> findById(int id);
    Trabajador save(Trabajador trabajador);
    void deleteById(int id);
}
