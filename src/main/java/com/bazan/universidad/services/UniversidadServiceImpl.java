package com.bazan.universidad.services;

import com.bazan.universidad.entities.Universidad;
import com.bazan.universidad.repositories.UniversidadRepository;
import org.springframework.stereotype.Service;

@Service
public class UniversidadServiceImpl extends BaseServiceImpl<Universidad, Long> implements UniversidadService {
    public UniversidadServiceImpl(UniversidadRepository repository) {
        super(repository);
    }
}
