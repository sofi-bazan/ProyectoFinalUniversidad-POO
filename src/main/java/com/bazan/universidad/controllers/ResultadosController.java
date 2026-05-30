package com.bazan.universidad.controllers;

import com.bazan.universidad.entities.Resultados;
import com.bazan.universidad.services.ResultadosServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/resultados")
public class ResultadosController extends BaseControllerImpl<Resultados, ResultadosServiceImpl> {
}
