package com.bazan.universidad.controllers;

import com.bazan.universidad.entities.Estudiante;
import com.bazan.universidad.services.EstudianteServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/estudiantes")
public class EstudianteController extends BaseControllerImpl<Estudiante, EstudianteServiceImpl> {
}
