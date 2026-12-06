package com.ada.proyecto.service;

import com.ada.proyecto.entity.Seccion;
import com.ada.proyecto.repository.SeccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SeccionServiceImpl implements SeccionService {

    @Autowired
    private SeccionRepository seccionRepository;

    @Override
    public Iterable<Seccion> findAll() {
        return seccionRepository.findAll();
    }

    @Override
    public Optional<Seccion> findById(int id) {
        return seccionRepository.findById(id);
    }

    @Override
    public Seccion save(Seccion seccion) {
        return seccionRepository.save(seccion);
    }

    @Override
    public void deleteById(int id) {
        seccionRepository.deleteById(id);
    }
}