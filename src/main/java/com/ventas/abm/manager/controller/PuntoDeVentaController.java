package com.ventas.abm.manager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ventas.abm.manager.domain.PuntoDeVenta;
import com.ventas.abm.manager.model.PuntoDeVentaDto;
import com.ventas.abm.manager.service.PuntoDeVentaService;

@RestController
@RequestMapping("/puntoDeVenta")
public class PuntoDeVentaController {

	@Autowired
	PuntoDeVentaService service;

	@PostMapping
	public ResponseEntity<PuntoDeVenta> crearPuntoDeVenta(@RequestBody PuntoDeVenta puntoDeVenta) {
		// TODO: process POST request
		PuntoDeVenta nuevoPuntoDeVenta = service.createPuntoDeVenta(puntoDeVenta);
		return ResponseEntity.ok(nuevoPuntoDeVenta);
	}

	@PutMapping
	public ResponseEntity<PuntoDeVenta> modificarPuntoDeVenta(@RequestBody PuntoDeVenta puntoDeVenta) {
		// TODO: process PUT request
		PuntoDeVenta modificarPuntoDeVenta = service.modifyPuntoDeVenta(puntoDeVenta);
		return ResponseEntity.ok(modificarPuntoDeVenta);
	}

	@GetMapping("/id/{id}")
	public ResponseEntity<PuntoDeVenta> obtenerPuntoDeVentaPorId(@PathVariable("id") Long idPuntoDeVenta) {
		PuntoDeVenta puntoDeVenta = service.getPuntoDeVentaById(idPuntoDeVenta);
		return ResponseEntity.ok(puntoDeVenta);
	}

	@GetMapping("/numero/{numeroTerminal}")
	public ResponseEntity<PuntoDeVentaDto> obtenerPuntoDeVentaPorNumero(
			@PathVariable("numeroTerminal") Integer numeroTerminal) {
		PuntoDeVentaDto puntoDeVenta = service.getPuntoDeVentaByNumeroTerminal(numeroTerminal);
		return ResponseEntity.ok(puntoDeVenta);
	}

	@GetMapping("/nombre/{nombreTerminal}")
	public ResponseEntity<List<PuntoDeVentaDto>> obtenerPuntoDeVentaPorNombre(
			@PathVariable("nombreTerminal") String nombreTerminal) {
		List<PuntoDeVentaDto> puntosDeVenta = service.getPuntoDeVentaByNombreTerminal(nombreTerminal);
		return ResponseEntity.ok(puntosDeVenta);
	}

}
