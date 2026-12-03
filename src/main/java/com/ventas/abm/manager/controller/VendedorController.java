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

import com.ventas.abm.manager.domain.Vendedor;
import com.ventas.abm.manager.model.VendedorDto;
import com.ventas.abm.manager.service.VendedorService;

@RestController
@RequestMapping("vendedor")
public class VendedorController {

	@Autowired
	VendedorService service;

	@PostMapping
	public ResponseEntity<Vendedor> crearVendedor(@RequestBody Vendedor vendedor) {
		// TODO: process POST request
		Vendedor nuevaTienda = service.createVendedor(vendedor);
		return ResponseEntity.ok(nuevaTienda);
	}

	@PutMapping
	public ResponseEntity<Vendedor> editarVendedor(@RequestBody Vendedor vendedor) {
		// TODO: process PUT request
		Vendedor modificarVendedor = service.modifyVendedor(vendedor);
		return ResponseEntity.ok(modificarVendedor);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Vendedor> bajaMVendedor(@PathVariable("id") Long idVendedor) {
		Vendedor vendedor = service.deleteVendedor(idVendedor);
		return ResponseEntity.ok(vendedor);
	}

	@GetMapping("/id/{id}")
	public ResponseEntity<Vendedor> obtenerVendedorPorId(@PathVariable("id") Long idVendedor) {
		Vendedor vendedor = service.getVendedorById(idVendedor);
		return ResponseEntity.ok(vendedor);
	}

	@GetMapping("/nombre/{nombre}")
	private ResponseEntity<List<VendedorDto>> obtenerVendedorPorNombre(@PathVariable String nombre) throws Exception {
		List<VendedorDto> vendedores = service.getVendedorByNombre(nombre);
		return ResponseEntity.ok(vendedores);
	}

	@GetMapping("/apellido/{apellido}")
	private ResponseEntity<List<VendedorDto>> obtenerVendedoPorApellido(@PathVariable String apellido)
			throws Exception {
		List<VendedorDto> vendedores = service.getVendedorByApellido(apellido);
		return ResponseEntity.ok(vendedores);
	}

	@GetMapping("/codigo/{codigo}")
	private ResponseEntity<VendedorDto> obtenerPorCodigo(@PathVariable Integer codigo) throws Exception {
		VendedorDto vendedor = service.getVendedorByCodigo(codigo);
		return ResponseEntity.ok(vendedor);
	}

}
