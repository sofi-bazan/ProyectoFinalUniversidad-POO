package com.bazan.universidad.controllers;

import com.bazan.universidad.entities.Soluciones;
import com.bazan.universidad.services.SolucionesServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/soluciones")
public class SolucionesController extends BaseControllerImpl<Soluciones, SolucionesServiceImpl> {
}
