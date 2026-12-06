package com.ada.proyecto.service;

import com.ada.proyecto.entity.Trabajador;
import com.ada.proyecto.repository.TrabajadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TrabajadorServiceImpl implements TrabajadorService {

    @Autowired
    private TrabajadorRepository trabajadorRepository;

    @Override
    public Iterable<Trabajador> findAll() {
        return trabajadorRepository.findAll();
    }

    @Override
    public Optional<Trabajador> findById(int id) {
        return trabajadorRepository.findById(id);
    }

    @Override
    public Trabajador save(Trabajador trabajador) {
        return trabajadorRepository.save(trabajador);
    }

    @Override
    public void deleteById(int id) {
        trabajadorRepository.deleteById(id);
    }
}