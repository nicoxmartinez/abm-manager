package com.ventas.abm.manager.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ventas.abm.manager.domain.Vendedor;
import com.ventas.abm.manager.exception.EntidadNoEncontradaException;
import com.ventas.abm.manager.exception.ExisteEntidadCodigoException;
import com.ventas.abm.manager.mapper.VendedorMapper;
import com.ventas.abm.manager.model.VendedorDto;
import com.ventas.abm.manager.repository.VendedorRepository;
import com.ventas.abm.manager.service.VendedorService;

@Service
public class VendedorServiceImpl implements VendedorService {

	@Autowired
	VendedorRepository vendedorRepository;

	@Autowired
	VendedorMapper vendedorMapper;

	private static final Log logger = LogFactory.getLog(VendedorServiceImpl.class);

	@Override
	public Vendedor createVendedor(Vendedor vendedor) {
		// TODO Auto-generated method stub
		String logMensaje = "Creando registro Vendedor: " + vendedor.getNombre() + " " + vendedor.getApellido();
		logger.info(logMensaje);
		Optional<Vendedor> verificarCodigoVendedor = vendedorRepository.findByCodigo(vendedor.getCodigo());
		if (!verificarCodigoVendedor.isPresent()) {
			logMensaje = "Existe un registro con el legajo: " + vendedor.getCodigo();
			logger.error(logMensaje);
			throw new ExisteEntidadCodigoException(logMensaje);
		}
		try {
			Vendedor nuevoVendedor = new Vendedor();
			nuevoVendedor.setNombre(vendedor.getNombre());
			nuevoVendedor.setApellido(vendedor.getApellido());
			nuevoVendedor.setDocumento(vendedor.getDocumento());
			nuevoVendedor.setFechaNacimiento(vendedor.getFechaNacimiento());
			nuevoVendedor.setCodigo(vendedor.getCodigo());
			nuevoVendedor.setUsuario(vendedor.getUsuario());
			nuevoVendedor.setFechaAlta(new Date());
			nuevoVendedor.setFechaBaja(null);
			nuevoVendedor.setFechaModificacion(null);
			vendedorRepository.save(nuevoVendedor);
			logMensaje = "Registrado corretamente Vendedor: " + nuevoVendedor.getIdVendedor();
			logger.info(logMensaje);
			return nuevoVendedor;
		} catch (RuntimeException e) {
			// TODO: handle exception
			logMensaje = e.getMessage();
			logger.error(logMensaje);
			e.printStackTrace();
			throw new RuntimeException(logMensaje);
		}
	}

	@Override
	public Vendedor modifyVendedor(Vendedor vendedor) {
		// TODO Auto-generated method stub
		String logMensaje = "Modificando registro Vendedor: " + vendedor.getIdVendedor();
		logger.info(logMensaje);
		Optional<Vendedor> vendedorOptional = vendedorRepository.findById(vendedor.getIdVendedor());
		if (vendedorOptional.isPresent()) {
			Vendedor vendedorEnBd = vendedorOptional.get();
			vendedorEnBd.setNombre(vendedor.getNombre());
			vendedorEnBd.setApellido(vendedor.getApellido());
			vendedorEnBd.setDocumento(vendedor.getDocumento());
			vendedorEnBd.setFechaNacimiento(vendedor.getFechaNacimiento());
			vendedorEnBd.setCodigo(vendedor.getCodigo());
			vendedorEnBd.setUsuario(vendedor.getUsuario());
			vendedorEnBd.setFechaAlta(vendedor.getFechaAlta());
			vendedorEnBd.setFechaBaja(vendedor.getFechaBaja());
			vendedorEnBd.setFechaModificacion(new Date());
			Vendedor vendedorModificado = vendedorRepository.save(vendedorEnBd);
			logMensaje = "Modificado correctamente Vendedor " + vendedorModificado.getNombre() + " "
					+ vendedorModificado.getApellido();
			logger.info(logMensaje);
			return vendedorModificado;
		} else {
			logMensaje = "No existe un Vendedor con el ID: " + vendedor.getIdVendedor();
			logger.error(logMensaje);
			throw new EntidadNoEncontradaException(logMensaje);
		}
	}

	@Override
	public Vendedor deleteVendedor(long idVendedor) {
		// TODO Auto-generated method stub
		String logMensaje = "Baja de vendedor ID: " + idVendedor;
		logger.info(logMensaje);
		Optional<Vendedor> optional = vendedorRepository.findById(idVendedor);
		if (optional.isPresent()) {
			Vendedor vendedor = optional.get();
			vendedor.setFechaBaja(new Date());
			vendedorRepository.save(vendedor);
			logMensaje = "Se dio de baja Vendedor ID: " + idVendedor;
			logger.info(logMensaje);
			return vendedor;
		} else {
			logMensaje = "No se encontró Vendedor con el ID " + idVendedor;
			logger.error(logMensaje);
			throw new EntidadNoEncontradaException(logMensaje);
		}
	}

	@Override
	public Vendedor getVendedorById(Long idVendedor) {
		// TODO Auto-generated method stub
		Vendedor vendedor = new Vendedor();
		Optional<Vendedor> vendedorOptional = vendedorRepository.findById(idVendedor);
		if (vendedorOptional.isPresent()) {
			vendedor = vendedorOptional.get();
			return vendedor;
		} else {
			logger.error("No se encontró Vendedor con el ID: " + idVendedor);
			return null;
		}
	}

	@Override
	public List<VendedorDto> getVendedorByNombre(String nombre) {
		// TODO Auto-generated method stub
		List<Vendedor> listaVendedores = vendedorRepository.findByNombre(nombre);
		if (listaVendedores.isEmpty()) {
			String logMensaje = "No se encontro registros con el nombre: " + nombre;
			logger.error(logMensaje);
			throw new EntidadNoEncontradaException("No se encontro registros con el nombre: " + nombre);
		}
		List<VendedorDto> listaDto = vendedorMapper.mapearListaVendedorDto(listaVendedores);

		return listaDto;
	}

	@Override
	public List<VendedorDto> getVendedorByApellido(String apellido) {
		// TODO Auto-generated method stub
		List<Vendedor> listaVendedores = vendedorRepository.findByApellido(apellido);
		if (listaVendedores.isEmpty()) {
			String logMensaje = "No se encontro registros con el apellido: " + apellido;
			logger.error(logMensaje);
			throw new EntidadNoEncontradaException();
		}
		List<VendedorDto> listaDto = vendedorMapper.mapearListaVendedorDto(listaVendedores);

		return listaDto;
	}

	@Override
	public VendedorDto getVendedorByCodigo(Integer codigo) {
		// TODO Auto-generated method stub
		Optional<Vendedor> vendedor = vendedorRepository.findByCodigo(codigo);
		if (vendedor.isPresent()) {
			VendedorDto dto = vendedorMapper.mapearVendedorDto(vendedor.get());
			return dto;
		} else {
			String logMensaje = "No se encontro Vendedor con el Código " + codigo;
			logger.error(logMensaje);
			throw new EntidadNoEncontradaException(logMensaje);
		}
	}

}