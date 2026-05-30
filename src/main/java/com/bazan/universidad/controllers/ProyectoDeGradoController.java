package com.bazan.universidad.controllers;

import com.bazan.universidad.entities.ProyectoDeGrado;
import com.bazan.universidad.services.ProyectoDeGradoServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/proyectos")
public class ProyectoDeGradoController extends BaseControllerImpl<ProyectoDeGrado, ProyectoDeGradoServiceImpl> {
}
