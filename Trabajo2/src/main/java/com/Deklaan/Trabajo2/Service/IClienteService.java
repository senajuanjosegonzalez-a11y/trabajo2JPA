package com.Deklaan.Trabajo2.Service;

import com.Deklaan.Trabajo2.Dto.ClienteDto;
import java.util.List;

public interface IClienteService {
    ClienteDto guardar(ClienteDto clienteDto);
    List<ClienteDto> listarTodos();
}