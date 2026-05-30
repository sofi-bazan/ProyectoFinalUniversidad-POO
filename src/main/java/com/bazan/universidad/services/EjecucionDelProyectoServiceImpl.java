package com.bazan.universidad.services;

import com.bazan.universidad.entities.EjecucionDelProyecto;
import com.bazan.universidad.repositories.EjecucionDelProyectoRepository;
import org.springframework.stereotype.Service;

@Service
public class EjecucionDelProyectoServiceImpl extends BaseServiceImpl<EjecucionDelProyecto, Long> implements EjecucionDelProyectoService {
    public EjecucionDelProyectoServiceImpl(EjecucionDelProyectoRepository repository) {
        super(repository);
    }
}
