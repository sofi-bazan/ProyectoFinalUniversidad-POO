package com.bazan.universidad.services;

import com.bazan.universidad.entities.Estudiante;
import com.bazan.universidad.repositories.EstudianteRepository;
import org.springframework.stereotype.Service;

@Service
public class EstudianteServiceImpl extends BaseServiceImpl<Estudiante, Long> implements EstudianteService {
    public EstudianteServiceImpl(EstudianteRepository repository) {
        super(repository);
    }
}
