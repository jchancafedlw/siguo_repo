/**
* Resumen                        
* Objeto                         : AlmacenamientoAguaServiceImpl.java
* Descripción                    : Clase que contiene la implementación del service AlmacenamientoAguaService
* Fecha de Creación              : 15/08/2016
* PR de Creación                 : OSINE_SFS-598
* Autor                          : Víctor Rojas Barboza
*
*/

package gob.osinergmin.siguoweb.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoAguaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.AlmacenamientoAguaFilter;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghAlmacenamientoAgua;
import gob.osinergmin.siguoweb.domain.builder.AlmacenamientoAguaBuilder;
import gob.osinergmin.siguoweb.service.AlmacenamientoAguaService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.AlmacenamientoAguaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;


@Service("AlmacenamientoAguaService")
public class AlmacenamientoAguaServiceImpl  implements AlmacenamientoAguaService{

	private static final Logger LOG = org.slf4j.LoggerFactory.getLogger(AlmacenamientoAguaServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Inject
	private UnidadMedidaService unidadMedidaService;
	
	@Override
	@Transactional
	public Map<String, Object> guardarAlmacenamientoAgua(AlmacenamientoAguaDTO almacenamientoAguaDTO, UsuarioDTO usuarioDTO)
			throws AlmacenamientoAguaException {
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			Long idmetros3 = unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_METROS3).get(0).getIdUnidadMedida();
			PghAlmacenamientoAgua pghAlmacenamientoAgua = AlmacenamientoAguaBuilder.toAlmacenamientoPgh(almacenamientoAguaDTO);
			pghAlmacenamientoAgua.setDatosAuditoria(usuarioDTO);
			pghAlmacenamientoAgua.setEstado(Constantes.CONSTANTE_ACTIVO);
			pghAlmacenamientoAgua.setIdUnidadMedidaAlmaAgua(idmetros3);
			
			crudService.create(pghAlmacenamientoAgua);
			retorno.put("AlmacenamientoAgua", AlmacenamientoAguaBuilder.toAlmacenamientoAguaDTO(pghAlmacenamientoAgua));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
		} catch (Exception e) {
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
			LOG.error("Error en guardarAlmacenamientoAgua",e);
			throw new AlmacenamientoAguaException(e.getMessage(),e);
		}
		
		return retorno;
	}

	private Query getFindQueryAlmacenamiento(AlmacenamientoAguaFilter filtro) throws AlmacenamientoAguaException{
		LOG.info("query para listar Almacenamiento");
		Query query = null;
		try {	
				if (filtro.getIdUnidadSupervisada().getIdUnidadSupervisada() != null) {
				    query = crudService.getEm().createNamedQuery("PghAlmacenamientoAgua.findByUnidadSupervisada");
					query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada().getIdUnidadSupervisada());
				}
		} catch (Exception e) {
			LOG.error("Error getFindQueryAlmacenamiento :  " + e.getMessage());
			throw new AlmacenamientoAguaException(e.getMessage(),e);
		}
		return query;
	}
	
	
	@Override
	@Transactional
	public List<AlmacenamientoAguaDTO> listarAlmacenamientoAgua(AlmacenamientoAguaFilter almacenamientoFilter)
			throws AlmacenamientoAguaException {
		LOG.info("guardar ALMACENAMIENTO AGUA");
		List<AlmacenamientoAguaDTO> lista = new ArrayList<AlmacenamientoAguaDTO>();
		try {
			Query query = getFindQueryAlmacenamiento(almacenamientoFilter);
			List<PghAlmacenamientoAgua> resultQuery = query.getResultList();
			if( resultQuery!=null && resultQuery.size() > 0){
				lista = AlmacenamientoAguaBuilder.toListAlmacenamientoDTO(resultQuery);
			}
		} catch (Exception e) {
			LOG.error(" Error en listarAlmacenamientoAgua ",e);
			throw new AlmacenamientoAguaException(e.getMessage(), e);
		}
		return lista;
	}

	@Override
	@Transactional
	public Map<String, Object> actualizarAlmacenamiento(AlmacenamientoAguaDTO almacenamientoAguaDTO, UsuarioDTO usuarioDTO)
			throws AlmacenamientoAguaException {
		Map<String, Object> retorno = new HashMap<String, Object>();
		PghAlmacenamientoAgua pghAlmacenamientoAgua = crudService.find(almacenamientoAguaDTO.getIdAlmacenamientoAgua(), PghAlmacenamientoAgua.class);
		try {
			Long idmetros3 = unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_METROS3).get(0).getIdUnidadMedida();
			pghAlmacenamientoAgua.setIdUnidadMedidaAlmaAgua(idmetros3);
			pghAlmacenamientoAgua.setDatosAuditoria(usuarioDTO);
			pghAlmacenamientoAgua.setCapacidadAlmacenamiento(almacenamientoAguaDTO.getCapacidadAlmacenamiento());
			if( almacenamientoAguaDTO.getIdTipoMaterial()!=null){
				MdiMaestroColumna mdiMaestroColumna = new MdiMaestroColumna();
				mdiMaestroColumna.setIdMaestroColumna(almacenamientoAguaDTO.getIdTipoMaterial().getIdMaestroColumna());
				pghAlmacenamientoAgua.setIdTipoMaterial(mdiMaestroColumna);
			}
			crudService.update(pghAlmacenamientoAgua);
			retorno.put("AlmacenAgua", AlmacenamientoAguaBuilder.toAlmacenamientoAguaDTO(pghAlmacenamientoAgua));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS );
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
		} catch (Exception e) {
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR );
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
			LOG.error("Error en actualizarAlmacenamiento ",e);
			throw new AlmacenamientoAguaException(e.getMessage(), e);
		}
		return retorno;
	}

	@Override
	@Transactional
	public AlmacenamientoAguaDTO eliminarAlmacenamientoAgua(
			Long idAlmacenamientoAguaDTO, UsuarioDTO usuarioDTO) throws AlmacenamientoAguaException{
		 AlmacenamientoAguaDTO almacenamientoAguaDTO =  null;
		try {
			PghAlmacenamientoAgua pghAlmacenamientoAgua = crudService.find(idAlmacenamientoAguaDTO, PghAlmacenamientoAgua.class);
			pghAlmacenamientoAgua.setEstado(Constantes.CONSTANTE_INACTIVO);
			pghAlmacenamientoAgua.setDatosAuditoria(usuarioDTO);
			crudService.update(pghAlmacenamientoAgua);
		    almacenamientoAguaDTO = AlmacenamientoAguaBuilder.toAlmacenamientoAguaDTO(pghAlmacenamientoAgua);
		} catch (Exception e) {
			LOG.error("Error al eliminar AlmacenamientoAgua ");
			throw new AlmacenamientoAguaException(e.getMessage(), e);
		}
		return almacenamientoAguaDTO;
	}

	
}
