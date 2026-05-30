package com.bazan.universidad.controllers;

import com.bazan.universidad.entities.PersonalDocente;
import com.bazan.universidad.services.PersonalDocenteServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/docentes")
public class PersonalDocenteController extends BaseControllerImpl<PersonalDocente, PersonalDocenteServiceImpl> {
}
