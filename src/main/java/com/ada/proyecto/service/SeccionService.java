package com.ada.proyecto.service;

import com.ada.proyecto.entity.Seccion;
import java.util.Optional;

public interface SeccionService {
    Iterable<Seccion> findAll();
    Optional<Seccion> findById(int id);
    Seccion save(Seccion seccion);
    void deleteById(int id);
}