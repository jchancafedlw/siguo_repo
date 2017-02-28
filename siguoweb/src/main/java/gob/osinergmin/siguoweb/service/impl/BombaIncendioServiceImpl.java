/**
* Resumen
* Objeto			: TanqueServiceImpl.java
* Descripción		: Clase que implementa el servicio de BombaServices
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Victor Rojas Barboza.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

//import sun.util.LocaleServiceProviderPool.LocalizedObjectGetter;


import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.BombaFilter;
import gob.osinergmin.mdicommon.domain.ui.TanqueFilter;
import gob.osinergmin.siguoweb.dao.BombaIncendioDAO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.PghAlmacenamientoAgua;
import gob.osinergmin.siguoweb.domain.PghBombaIncendio;
import gob.osinergmin.siguoweb.domain.builder.BombaIncendioBuilder;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.BombaIncendioService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.BombaIncendioException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.ConstantesWeb.mensajes;

@Service("BombaIncendioService")
public class BombaIncendioServiceImpl implements BombaIncendioService {
	
	private static final Logger LOG = LoggerFactory.getLogger(BombaIncendioServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Inject
	private UnidadMedidaService unidadMedidaService;

	@Inject
	private BombaIncendioDAO bombaIncendioDAO;
	
	@Override
	@Transactional
	public Map<String, Object> guardarBomba(BombaIncendioDTO bomba, UsuarioDTO usuario) throws BombaIncendioException {
		LOG.info("guardar BOMBA");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			Long idcaudal = unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_CAUDAL_NOMINAL).get(0).getIdUnidadMedida();
			Long idpresion = unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_PRESION_NOMINAL).get(0).getIdUnidadMedida();
			Long idvelocidad = unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_VELOCIDAD_MOTOR).get(0).getIdUnidadMedida();
		    PghBombaIncendio pghBombaIncendio = BombaIncendioBuilder.toPghBomba(bomba);
			pghBombaIncendio.setDatosAuditoria(usuario);
			pghBombaIncendio.setEstado(Constantes.CONSTANTE_ACTIVO);
			pghBombaIncendio.setIdUnidadMedidaCaudal(idcaudal);
			pghBombaIncendio.setIdUnidadMedidaPresion(idpresion);
			pghBombaIncendio.setIdUnidadMedidaVelocidad(idvelocidad);
			bombaIncendioDAO.guardar(pghBombaIncendio);
			retorno.put("BombaIncendio", BombaIncendioBuilder.toBombaDTO(pghBombaIncendio));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
		} catch (Exception e) {
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
			LOG.error("Error en guardarBomba",e);
			throw new BombaIncendioException(e.getMessage(), e);
		}
		
		return retorno;
	}

	@Override
	@Transactional
	public BombaIncendioDTO eliminarBomba(Long idbomba, UsuarioDTO usuario) throws BombaIncendioException {
		BombaIncendioDTO bombaIncendioDTO = null;
		try {
			PghBombaIncendio pghBombaIncendio = crudService.find(idbomba, PghBombaIncendio.class);
			pghBombaIncendio.setEstado(Constantes.CONSTANTE_INACTIVO);
			pghBombaIncendio.setDatosAuditoria(usuario);
			bombaIncendioDAO.actualizar(pghBombaIncendio);
			bombaIncendioDTO = BombaIncendioBuilder.toBombaDTO(pghBombaIncendio);
		} catch (Exception e) {
			LOG.error("Error al eliminar bomba");
			throw new BombaIncendioException(e.getMessage(), e);
		}
		return bombaIncendioDTO;
	}

 
	@Override
	@Transactional
	public List<BombaIncendioDTO> listarBomba(BombaFilter bombaFilter) throws BombaIncendioException {
		LOG.info("listar Bombas");
		List<BombaIncendioDTO> listaBombadto = new ArrayList<BombaIncendioDTO>();
		List<PghBombaIncendio> listaBomba = new ArrayList<PghBombaIncendio>();
		try {
			listaBomba = bombaIncendioDAO.listarBombas(bombaFilter);
			if(listaBomba!=null && listaBomba.size()>0){
				listaBombadto = BombaIncendioBuilder.toListBombaDTO(listaBomba);
			}
		} catch (Exception e) {
			LOG.error("Error en listar Bombas ",e);
			throw new BombaIncendioException(e.getMessage(), e);
		}
		return listaBombadto;
	}

	@Override
	@Transactional
	public Map<String, Object> actualizarBomba(BombaIncendioDTO bomba,
			UsuarioDTO usuario) throws BombaIncendioException {
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			PghBombaIncendio pghBombaIncendio = crudService.find(bomba.getIdBombaIncendio(), PghBombaIncendio.class);
			pghBombaIncendio.setDatosAuditoria(usuario);
			pghBombaIncendio.setCaudalNominal(bomba.getCaudalNominal());
			pghBombaIncendio.setVelocidadMotor(bomba.getVelocidadMotor());
			pghBombaIncendio.setPresionNominal(bomba.getPresionNominal());
			pghBombaIncendio.setPotenciaMotor(bomba.getPotenciaMotor());
			pghBombaIncendio.setMarcaBomba(bomba.getMarcaBomba());
			pghBombaIncendio.setCertificacionBomba(bomba.getCertificacionBomba());
			pghBombaIncendio.setMarcaMotor(bomba.getMarcaMotor());
			pghBombaIncendio.setCertificacionMotor(bomba.getCertificacionMotor());
			
			if(bomba.getIdTipoBomba()!= null){
				MdiMaestroColumna mdiMaestroColumna = new MdiMaestroColumna();
				mdiMaestroColumna.setIdMaestroColumna(bomba.getIdTipoBomba().getIdMaestroColumna());
				pghBombaIncendio.setIdTipoBomba(mdiMaestroColumna);
			}
			if(bomba.getIdTipoMotor()!=null){
				MdiMaestroColumna mdiMaestroColumna = new MdiMaestroColumna();
				mdiMaestroColumna.setIdMaestroColumna(bomba.getIdTipoMotor().getIdMaestroColumna());
				pghBombaIncendio.setIdTipoMotor(mdiMaestroColumna);
			}
			if(bomba.getIdUnidadMedidaPotencia()!=null){
				MdiUnidadMedida mdiUnidadMedida = new MdiUnidadMedida();
				mdiUnidadMedida.setIdUnidadMedida(bomba.getIdUnidadMedidaPotencia().getIdUnidadMedida());
				pghBombaIncendio.setIdUnidadMedidaPotencia(mdiUnidadMedida);
			}
			crudService.update(pghBombaIncendio);
			retorno.put("bomba", BombaIncendioBuilder.toBombaDTO(pghBombaIncendio));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS );
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
		} catch (Exception e) {
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR );
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
			LOG.error("Error al Actualizar ",e);
			throw new BombaIncendioException(e.getMessage(), e);
		}
		return retorno;
	}
	


}
