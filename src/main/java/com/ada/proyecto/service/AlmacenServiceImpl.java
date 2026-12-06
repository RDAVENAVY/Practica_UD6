package com.ada.proyecto.service;

import com.ada.proyecto.entity.Almacen;
import com.ada.proyecto.repository.AlmacenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AlmacenServiceImpl implements AlmacenService {

    @Autowired
    private AlmacenRepository almacenRepository;

    @Override
    public Iterable<Almacen> findAll() {
        return almacenRepository.findAll();
    }

    @Override
    public Optional<Almacen> findById(int id) {
        return almacenRepository.findById(id);
    }

    @Override
    public Almacen save(Almacen almacen) {
        return almacenRepository.save(almacen);
    }

    @Override
    public void deleteById(int id) {
        almacenRepository.deleteById(id);
    }
}
