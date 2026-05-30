package com.bazan.universidad.services;

import com.bazan.universidad.entities.Resultados;
import com.bazan.universidad.repositories.ResultadosRepository;
import org.springframework.stereotype.Service;

@Service
public class ResultadosServiceImpl extends BaseServiceImpl<Resultados, Long> implements ResultadosService {
    public ResultadosServiceImpl(ResultadosRepository repository) {
        super(repository);
    }
}
