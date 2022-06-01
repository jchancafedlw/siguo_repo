package gob.osinergmin.siguoweb.service.impl;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadMedidaInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadMedidaOutRO;
import gob.osinergmin.mdicommon.domain.ui.UnidadMedidaFilter;
import gob.osinergmin.mdicommon.remote.UnidadMedidaEndpoint;
import gob.osinergmin.siguoweb.domain.builder.UnidadMedidaBuilder;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.builderWS.UnidadMedidaWSBuilder;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;

@Service("unidadMedidaService")
public class UnidadMedidaServiceImpl implements UnidadMedidaService{
	private static final Logger LOG = LoggerFactory.getLogger(UnidadMedidaServiceImpl.class);
	
	@Inject
	private UnidadMedidaEndpoint unidadMedidaEndpoint;
	
	@Inject
	private CrudService crud;
	
	@Override
	public UnidadMedidaViewDTO buscarUnidadMedidaPorAbbr(String abbr) throws UnidadMedidaException {
		UnidadMedidaViewDTO umView = null;
		try{
			ObtenerUnidadMedidaInRO request = new ObtenerUnidadMedidaInRO();
			ObtenerUnidadMedidaOutRO response = null;	
			request.setActivo("1");
			request.setNombreCorto(abbr);
			response = unidadMedidaEndpoint.obtenerUnidadMedida(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				if(!CollectionUtils.isEmpty(response.getListaUnidadMedida())){
					//devolver el primero
					umView = UnidadMedidaWSBuilder.getUnidadMedidaView(response.getListaUnidadMedida().get(0));
				}else{
					throw new UnidadMedidaException("No se encontraron unidades de medida para abbr="+abbr+" "+response.getMensaje());
				}								
			}else{
				throw new UnidadMedidaException("Error al consumir web service obtenerEmpresasSupervisadas "+response.getMensaje());
			}
		}catch(UnidadMedidaException ex){
			LOG.error("error buscarUnidadMedidaPorAbbr", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarUnidadMedidaPorAbbr", ex);
			throw new UnidadMedidaException(ex);
		}
		return umView;
	}

	@Override
	public List<UnidadMedidaViewDTO> buscarUnidadMedidaPorIds(List<Long> listaIds)
			throws UnidadMedidaException {
		List<UnidadMedidaViewDTO> umView = null;
		try{
			ObtenerUnidadMedidaInRO request = new ObtenerUnidadMedidaInRO();
			ObtenerUnidadMedidaOutRO response = null;	
			request.setActivo("1");
			request.setListaIds(listaIds);
			response = unidadMedidaEndpoint.obtenerUnidadMedida(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				umView = UnidadMedidaWSBuilder.getListaUnidadMedidaView(response.getListaUnidadMedida());							
			}else{
				throw new UnidadMedidaException("Error al consumir web service obtenerEmpresasSupervisadas "+response.getMensaje());
			}
		}catch(UnidadMedidaException ex){
			LOG.error("error buscarUnidadMedidaPorAbbr", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarUnidadMedidaPorAbbr", ex);
			throw new UnidadMedidaException(ex);
		}
		return umView;
	}
	/* OSINE_SFS-598 - RSIS 18 - Inicio */
	@Override
	@Transactional
	public List<UnidadMedidaDTO> listarUnidadMedidaPorNombreLargo(
			UnidadMedidaFilter nombres) throws UnidadMedidaException {
		LOG.info("listarUnidadMedidaPorNombreLargo");
        List<UnidadMedidaDTO> listado=null;
        try{
        	Query query = getFindQuery(nombres);
            
        	listado= UnidadMedidaBuilder.toListUnidadMedidaDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarUnidadMedidaPorNombreLargo",e);
        }
        return listado;
	}
	
	private Query getFindQuery(UnidadMedidaFilter filtro){
		LOG.info("getFindQuery");
        Query query=null;
        
		try{
			if(filtro.getDescripciones()!=null && !filtro.getDescripciones().equals("")){
                query = crud.getEm().createNamedQuery("MdiUnidadMedida.findByDescripcion");
            }
			
			if(filtro.getDescripciones()!=null){
	        	query.setParameter("descripcion",filtro.getDescripciones());
	        }
			
		}catch(Exception e){
			LOG.error("Error getFindQuery: "+e.getMessage());
		}
		
		return query;
	}

	@Override
	@Transactional
	public List<UnidadMedidaDTO> listarUnidadPorIdentificador(
			String identificador) throws UnidadMedidaException {
		LOG.info("listarUnidadPorIdentificador");
		Query query = null;
		List<UnidadMedidaDTO> lista =  null;
		try {
			query = crud.getEm().createNamedQuery("MdiUnidadMedida.findByIdentificador");
			query.setParameter("identificador",identificador);
			lista = UnidadMedidaBuilder.toListUnidadMedidaDto(query.getResultList());
		} catch (Exception e) {
			LOG.error(" Error en listar Unidades de medida ", e);
		}
		return lista;
	}
	
	@Override
	public List<UnidadMedidaDTO> buscarIdUnidadMedidaPorAbreviaturaCorta(String abreviatura)
			throws UnidadMedidaException {
		LOG.info("Buscar Unidad por abreviatura");
		List<UnidadMedidaDTO> listaUnidadMedida = new ArrayList<UnidadMedidaDTO>();
		Query query = null;
	    try {
	    	query = crud.getEm().createNamedQuery("MdiUnidadMedida.findByAbreviatura");
	    	query.setParameter("abreviatura", abreviatura);
	    	listaUnidadMedida = UnidadMedidaBuilder.toListUnidadMedidaDto(query.getResultList());
	    	if( listaUnidadMedida == null){
	    		return listaUnidadMedida;
	    	}
		} catch (Exception e) {
			LOG.error("Error en buscar Unidad por Abreviatura ", e);
		}		
		return listaUnidadMedida;
	}
	
	
	@Override
	public List<UnidadMedidaDTO> buscarIdUnidadMedidaPorAbreviatura(String abreviatura)
			throws UnidadMedidaException {
		LOG.info("Buscar Unidad por abreviatura");
		List<UnidadMedidaDTO> listaUnidadMedida = new ArrayList<UnidadMedidaDTO>();
		Query query = null;
	    try {
	    	query = crud.getEm().createNamedQuery("MdiUnidadMedida.findByAbreviatura");
	    	query.setParameter("abreviatura", abreviatura);
	    	listaUnidadMedida = UnidadMedidaBuilder.toListUnidadMedidaDto(query.getResultList());
	    	if( listaUnidadMedida == null){
	    		return listaUnidadMedida;
	    	}
		} catch (Exception e) {
			LOG.error("Error en buscar Unidad por Abreviatura ", e);
		}		
		return listaUnidadMedida;
	}
	/* OSINE_SFS-598 - RSIS 24 - Fin */
}
