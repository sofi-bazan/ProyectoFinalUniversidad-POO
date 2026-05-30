package com.bazan.universidad.services;

import com.bazan.universidad.entities.PersonalDocente;
import com.bazan.universidad.repositories.PersonalDocenteRepository;
import org.springframework.stereotype.Service;

@Service
public class PersonalDocenteServiceImpl extends BaseServiceImpl<PersonalDocente, Long> implements PersonalDocenteService {
    public PersonalDocenteServiceImpl(PersonalDocenteRepository repository) {
        super(repository);
    }
}
