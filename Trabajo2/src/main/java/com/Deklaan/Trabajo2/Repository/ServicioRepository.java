package com.Deklaan.Trabajo2.Repository;

import com.Deklaan.Trabajo2.Entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Long> {}