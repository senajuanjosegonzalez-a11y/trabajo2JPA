package com.Deklaan.Trabajo2.Repository;

import com.Deklaan.Trabajo2.Entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {}