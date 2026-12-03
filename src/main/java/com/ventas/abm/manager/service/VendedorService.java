package com.ventas.abm.manager.service;

import java.util.List;

import com.ventas.abm.manager.domain.Vendedor;
import com.ventas.abm.manager.model.VendedorDto;

public interface VendedorService {

	Vendedor createVendedor(Vendedor vendedor);

	Vendedor modifyVendedor(Vendedor vendedor);

	Vendedor deleteVendedor(long idVendedor);

	Vendedor getVendedorById(Long idVendedor);

	List<VendedorDto> getVendedorByNombre(String nombre);

	List<VendedorDto> getVendedorByApellido(String apellido);

	VendedorDto getVendedorByCodigo(Integer codigo);

}