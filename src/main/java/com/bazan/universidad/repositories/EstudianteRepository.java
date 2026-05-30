package com.bazan.universidad.repositories;

import com.bazan.universidad.entities.Estudiante;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteRepository extends BaseRepository<Estudiante, Long> {
}
