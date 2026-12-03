package com.ventas.abm.manager.service;

import java.util.List;

import com.ventas.abm.manager.domain.Tienda;
import com.ventas.abm.manager.model.TiendaDto;

public interface TiendaService {

	Tienda deleteTienda(Long idTienda);

	Tienda getTiendaById(Long idTienda);

	TiendaDto getTiendaByCodigo(String codigo);

	List<TiendaDto> getTiendaByDescripcion(String descripcion);

}
