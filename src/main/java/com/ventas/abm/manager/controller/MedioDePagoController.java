package com.ventas.abm.manager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ventas.abm.manager.domain.MedioDePago;
import com.ventas.abm.manager.model.MedioDePagoDto;
import com.ventas.abm.manager.service.MedioDePagoService;

@RestController
@RequestMapping("/medioDePago")
public class MedioDePagoController {

	@Autowired
	MedioDePagoService service;

	@PostMapping
	public ResponseEntity<MedioDePago> crearMedioDePago(@RequestBody MedioDePago medioDePago) {
		// TODO: process POST request
		MedioDePago nuevoMedioDePago = service.createMedioDePago(medioDePago);
		return ResponseEntity.ok(nuevoMedioDePago);
	}

	@PutMapping
	public ResponseEntity<MedioDePago> editarMedioDePago(@RequestBody MedioDePago medioDePago) {
		// TODO: process PUT request
		MedioDePago modificarMedioDePago = service.modifyMedioDePago(medioDePago);
		return ResponseEntity.ok(modificarMedioDePago);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<MedioDePago> bajaMedioDePago(@PathVariable("id") Long idMedioPago) {
		MedioDePago medioDePago = service.deleteMedioDePago(idMedioPago);
		return ResponseEntity.ok(medioDePago);
	}

	@GetMapping("/lista/habilitados")
	public ResponseEntity<List<MedioDePagoDto>> obtenerListaMedioDePagoHabilitados() {
		List<MedioDePagoDto> mediosDePago = service.getAllMedioDePagoHabilitados();
		return ResponseEntity.ok(mediosDePago);
	}

	@GetMapping("/id/{id}")
	public ResponseEntity<MedioDePago> obtenerMedioDePagoPorId(@PathVariable("id") Long idMedioPago) {
		MedioDePago medioDePago = service.getMedioDePagoById(idMedioPago);
		return ResponseEntity.ok(medioDePago);
	}

	@GetMapping("/codigo/{codigo}")
	public ResponseEntity<MedioDePagoDto> obtenerMedioDePagoPorCodigo(@PathVariable("codigo") Integer codigo) {
		MedioDePagoDto medioDePago = service.getMedioDePagoByCodigo(codigo);
		return ResponseEntity.ok(medioDePago);
	}

	@GetMapping("/detalle/{detalle}")
	public ResponseEntity<List<MedioDePagoDto>> obtenerMedioDePagoPorDetalle(@PathVariable("detalle") String detalle) {
		List<MedioDePagoDto> mediosDePago = service.getMedioDePagoByDetalle(detalle);
		return ResponseEntity.ok(mediosDePago);
	}

}
