package com.bazan.universidad.services;

import com.bazan.universidad.entities.Soluciones;
import com.bazan.universidad.repositories.SolucionesRepository;
import org.springframework.stereotype.Service;

@Service
public class SolucionesServiceImpl extends BaseServiceImpl<Soluciones, Long> implements SolucionesService {
    public SolucionesServiceImpl(SolucionesRepository repository) {
        super(repository);
    }
}
