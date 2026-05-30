package com.bazan.universidad.controllers;

import com.bazan.universidad.entities.Universidad;
import com.bazan.universidad.services.UniversidadServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/universidades")
public class UniversidadController extends BaseControllerImpl<Universidad, UniversidadServiceImpl> {
}
