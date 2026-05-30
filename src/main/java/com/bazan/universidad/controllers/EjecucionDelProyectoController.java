package com.bazan.universidad.controllers;

import com.bazan.universidad.entities.EjecucionDelProyecto;
import com.bazan.universidad.services.EjecucionDelProyectoServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ejecuciones")
public class EjecucionDelProyectoController extends BaseControllerImpl<EjecucionDelProyecto, EjecucionDelProyectoServiceImpl> {
}
