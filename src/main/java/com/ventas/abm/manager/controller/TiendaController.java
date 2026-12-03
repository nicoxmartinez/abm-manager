package com.ventas.abm.manager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ventas.abm.manager.domain.Tienda;
import com.ventas.abm.manager.model.TiendaDto;
import com.ventas.abm.manager.service.TiendaService;

@RestController
@RequestMapping("/tienda")
public class TiendaController {

	@Autowired
	TiendaService service;

	@DeleteMapping("/{id}")
	public ResponseEntity<Tienda> bajaTienda(@PathVariable("id") Long idTienda) {
		Tienda tienda = service.deleteTienda(idTienda);
		return ResponseEntity.ok(tienda);
	}

	@GetMapping("/id/{id}")
	public ResponseEntity<Tienda> obtenerTiendaPorId(@PathVariable("id") Long idTienda) {
		Tienda tienda = service.getTiendaById(idTienda);
		return ResponseEntity.ok(tienda);
	}

	@GetMapping("/codigo/{codigo}")
	public ResponseEntity<TiendaDto> obtenerTiendaPorCodigo(@PathVariable("codigo") String codigo) {
		TiendaDto tienda = service.getTiendaByCodigo(codigo);
		return ResponseEntity.ok(tienda);
	}

	@GetMapping("/descripcion/{descripcion}")
	public ResponseEntity<List<TiendaDto>> obtenerTiendaPorDescripcion(
			@PathVariable("descripcion") String descripcion) {
		List<TiendaDto> tiendas = service.getTiendaByDescripcion(descripcion);
		return ResponseEntity.ok(tiendas);
	}

}
