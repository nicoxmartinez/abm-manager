package com.ventas.abm.manager.service;

import java.util.List;

import com.ventas.abm.manager.domain.MedioDePago;
import com.ventas.abm.manager.model.MedioDePagoDto;

public interface MedioDePagoService {

	MedioDePago createMedioDePago(MedioDePago medioDePago);

	MedioDePago modifyMedioDePago(MedioDePago medioDePago);

	MedioDePago deleteMedioDePago(Long idMedioPago);

	MedioDePago getMedioDePagoById(Long idMedioPago);

	List<MedioDePagoDto> getAllMedioDePagoHabilitados();

	MedioDePagoDto getMedioDePagoByCodigo(Integer codigo);

	List<MedioDePagoDto> getMedioDePagoByDetalle(String detalle);

}
