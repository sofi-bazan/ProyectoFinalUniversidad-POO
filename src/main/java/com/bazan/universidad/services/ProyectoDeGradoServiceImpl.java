package com.bazan.universidad.services;

import com.bazan.universidad.entities.ProyectoDeGrado;
import com.bazan.universidad.repositories.ProyectoDeGradoRepository;
import org.springframework.stereotype.Service;

@Service
public class ProyectoDeGradoServiceImpl extends BaseServiceImpl<ProyectoDeGrado, Long> implements ProyectoDeGradoService {
    public ProyectoDeGradoServiceImpl(ProyectoDeGradoRepository repository) {
        super(repository);
    }
}
