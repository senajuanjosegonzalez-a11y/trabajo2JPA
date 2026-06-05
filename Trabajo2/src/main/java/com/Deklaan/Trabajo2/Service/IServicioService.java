// IServicioService.java
package com.Deklaan.Trabajo2.Service;

import com.Deklaan.Trabajo2.Dto.ServicioDto;
import java.util.List;

public interface IServicioService {
    ServicioDto guardar(ServicioDto servicioDto);
    List<ServicioDto> listarTodos();
}