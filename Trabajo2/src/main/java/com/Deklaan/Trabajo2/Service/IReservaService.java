package com.Deklaan.Trabajo2.Service;

import com.Deklaan.Trabajo2.Dto.ReservaRequestDto;
import com.Deklaan.Trabajo2.Dto.ReservaResponseDto;

public interface IReservaService {
    ReservaResponseDto crearReserva(ReservaRequestDto request);
    ReservaResponseDto actualizarEstado(Long id, String estado);
}