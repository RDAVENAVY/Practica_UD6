package com.ada.proyecto.service;

import com.ada.proyecto.entity.Almacen;
import java.util.Optional;

public interface AlmacenService {
    Iterable<Almacen> findAll();
    Optional<Almacen> findById(int id);
    Almacen save(Almacen almacen);
    void deleteById(int id);
}
