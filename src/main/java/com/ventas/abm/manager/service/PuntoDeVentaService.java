package com.ventas.abm.manager.service;

import java.util.List;

import com.ventas.abm.manager.domain.PuntoDeVenta;
import com.ventas.abm.manager.model.PuntoDeVentaDto;

public interface PuntoDeVentaService {

	PuntoDeVenta createPuntoDeVenta(PuntoDeVenta puntoDeVenta);

	PuntoDeVenta modifyPuntoDeVenta(PuntoDeVenta puntoDeVenta);

	PuntoDeVenta getPuntoDeVentaById(Long idPuntoDeVenta);

	PuntoDeVentaDto getPuntoDeVentaByNumeroTerminal(Integer numeroTerminal);

	List<PuntoDeVentaDto> getPuntoDeVentaByNombreTerminal(String nombreTerminal);
}
