package com.ventas.abm.manager.service.impl;

import java.util.List;
import java.util.Optional;

import org.apache.juli.logging.Log;
import org.apache.juli.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ventas.abm.manager.domain.Local;
import com.ventas.abm.manager.domain.PuntoDeVenta;
import com.ventas.abm.manager.exception.EntidadNoEncontradaException;
import com.ventas.abm.manager.exception.ExisteEntidadCodigoException;
import com.ventas.abm.manager.mapper.PuntoDeVentaMapper;
import com.ventas.abm.manager.model.PuntoDeVentaDto;
import com.ventas.abm.manager.repository.PuntoDeVentaRepository;
import com.ventas.abm.manager.service.LocalService;
import com.ventas.abm.manager.service.PuntoDeVentaService;

@Service
public class PuntoDeVentaServiceImpl implements PuntoDeVentaService {

	@Autowired
	PuntoDeVentaRepository puntoDeVentaRepository;

	@Autowired
	LocalService localService;

	@Autowired
	PuntoDeVentaMapper puntoDeVentaMapper;

	private static final Log logger = LogFactory.getLog(PuntoDeVentaServiceImpl.class);

	@Override
	public PuntoDeVenta createPuntoDeVenta(PuntoDeVenta puntoDeVenta) {
		// TODO Auto-generated method stub
		String logMensaje = "Creando registro de Punto de Venta: " + puntoDeVenta.getNumeroTerminal() + " "
				+ puntoDeVenta.getNombreTerminal();
		logger.info(logMensaje);
		PuntoDeVenta puntoDeVentaNuevo = new PuntoDeVenta();
		if (puntoDeVenta.getNumeroTerminal() != null) {
			Optional<PuntoDeVenta> verificarNumeroDePunto = puntoDeVentaRepository
					.findByNumeroTerminal(puntoDeVenta.getNumeroTerminal());
			if (verificarNumeroDePunto.isPresent()) {
				logMensaje = "Existe un Punto de Venta con el número de terminal" + puntoDeVenta.getNombreTerminal();
				logger.error(logMensaje);
				throw new ExisteEntidadCodigoException(logMensaje);
			}
		} else {
			logMensaje = "El Número del Punto de Venta es obligatorio";
			logger.error(logMensaje);
			throw new NullPointerException(logMensaje);
		}
		try {
			// Punto de venta
			puntoDeVentaNuevo.setNumeroTerminal(puntoDeVenta.getNumeroTerminal());
			puntoDeVentaNuevo.setNombreTerminal(puntoDeVenta.getNombreTerminal());
			puntoDeVentaNuevo.setNumeroDeCaja(puntoDeVenta.getNumeroDeCaja());
			// Asociar Local
			if (puntoDeVenta.getLocal() != null) {
				Local local = localService.getLocalById(puntoDeVenta.getLocal().getIdTienda());
				if (local != null) {
					puntoDeVentaNuevo.setLocal(local);
				}
			}
			puntoDeVentaRepository.save(puntoDeVentaNuevo);
			logMensaje = "Registrada correctamente Punto de Venta: " + puntoDeVentaNuevo.getIdPuntoDeVenta();
			logger.info(logMensaje);
		} catch (RuntimeException e) {
			// TODO: handle exception
			logMensaje = e.getMessage();
			logger.error(logMensaje);
			e.printStackTrace();
			throw new RuntimeException(logMensaje);

		}
		return puntoDeVentaNuevo;
	}

	@Override
	public PuntoDeVenta modifyPuntoDeVenta(PuntoDeVenta puntoDeVenta) {
		// TODO Auto-generated method stub
		String logMensaje = "Modificando registro Tienda ID: " + puntoDeVenta.getIdPuntoDeVenta();
		logger.info(logMensaje);
		Optional<PuntoDeVenta> puntoDeVentaOptional = puntoDeVentaRepository.findById(puntoDeVenta.getIdPuntoDeVenta());
		if (puntoDeVentaOptional.isPresent()) {
			// Datos de Punto de venta
			PuntoDeVenta puntoDeVentaEnBd = puntoDeVentaOptional.get();
			puntoDeVentaEnBd.setNumeroTerminal(puntoDeVenta.getNumeroTerminal());
			puntoDeVentaEnBd.setNombreTerminal(puntoDeVenta.getNombreTerminal());
			puntoDeVentaEnBd.setNumeroDeCaja(puntoDeVenta.getNumeroDeCaja());
			// Local
			if (puntoDeVenta.getLocal() != null) {
				Local local = localService.getLocalById(puntoDeVenta.getLocal().getIdTienda());
				if (local != null) {
					puntoDeVentaEnBd.setLocal(local);
				}
			} else {
				puntoDeVentaEnBd.setLocal(null);
			}
			PuntoDeVenta puntoDeVentaModificado = puntoDeVentaRepository.save(puntoDeVentaEnBd);
			logMensaje = "Modificado correctamente Punto De Venta ID: " + puntoDeVentaModificado.getNumeroTerminal();
			logger.info(logMensaje);
			return puntoDeVentaModificado;
		} else {
			logMensaje = "No existe un Punto de Venta con ID: " + puntoDeVenta.getIdPuntoDeVenta();
			logger.error(logMensaje);
			throw new EntidadNoEncontradaException(logMensaje);
		}
	}

	@Override
	public PuntoDeVenta getPuntoDeVentaById(Long idPuntoDeVenta) {
		// TODO Auto-generated method stub
		Optional<PuntoDeVenta> puntoDeVentaOptional = puntoDeVentaRepository.findById(idPuntoDeVenta);
		if (puntoDeVentaOptional.isPresent()) {
			PuntoDeVenta puntoDeVenta = puntoDeVentaOptional.get();
			return puntoDeVenta;
		} else {
			logger.error("No se encontró Punto de Venta con el ID: " + idPuntoDeVenta);
			return null;
		}
	}

	@Override
	public PuntoDeVentaDto getPuntoDeVentaByNumeroTerminal(Integer numeroTerminal) {
		// TODO Auto-generated method stub
		Optional<PuntoDeVenta> puntoDeVentaOptional = puntoDeVentaRepository.findByNumeroTerminal(numeroTerminal);
		if (puntoDeVentaOptional.isPresent()) {
			PuntoDeVentaDto dto = puntoDeVentaMapper.mapearPuntoDeVentaDto(puntoDeVentaOptional.get());
			return dto;
		} else {
			String logMensaje = "No se encontró Punto de Venta con el Número de terminal: " + numeroTerminal;
			logger.error(logMensaje);
			throw new EntidadNoEncontradaException(logMensaje);
		}
	}

	@Override
	public List<PuntoDeVentaDto> getPuntoDeVentaByNombreTerminal(String nombreTerminal) {
		// TODO Auto-generated method stub
		List<PuntoDeVenta> listaPuntosDeVenta = puntoDeVentaRepository.findByNombreTerminalLike(nombreTerminal);
		if (!listaPuntosDeVenta.isEmpty()) {
			List<PuntoDeVentaDto> listaDto = puntoDeVentaMapper.mapearListaPuntoDeVentaDto(listaPuntosDeVenta);
			return listaDto;
		} else {
			String logMensaje = "No se encontraron Punto de Venta con el nombre de terminal: " + nombreTerminal;
			logger.error(logMensaje);
			throw new EntidadNoEncontradaException(logMensaje);
		}
	}

}
