package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.ActividadDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerActividadInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerProductosInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerActividadOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerActividadesOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerProductosOutRO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadOrganicaFilter;
import gob.osinergmin.mdicommon.remote.ActividadEndpoint;
import gob.osinergmin.mdicommon.remote.ProductoEndpoint;
import gob.osinergmin.siguoweb.domain.MdiActividad;
import gob.osinergmin.siguoweb.domain.PghModuloXActividad;
import gob.osinergmin.siguoweb.domain.PghProductoXActividad;
import gob.osinergmin.siguoweb.domain.builder.ActividadBuilder;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.ModuloXActividadViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.service.ActividadService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.builderWS.ActividadWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.ProductoWSBuilder;
import gob.osinergmin.siguoweb.service.exception.ActividadException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.persistence.Query;

import gob.osinergmin.siguoweb.util.Constantes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

@Service
public class ActividadServiceImpl implements ActividadService {

	private static final Logger LOG = LoggerFactory
			.getLogger(ActividadServiceImpl.class);

	@Inject
	private ActividadEndpoint activiadadEndpoint;
	
	@Inject
	private ProductoEndpoint productoEndpoint;
	
	@Inject
	private CrudService crudService;

	@Override
	public List<ActividadViewDTO> listarActividadPadre() {

		List<ActividadViewDTO> listaActividadDTO = new ArrayList<ActividadViewDTO>();

		ObtenerActividadesOutRO response = activiadadEndpoint
				.listarActividadesPadre();

		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			List<ActividadDTO> listaActividad = response.getListaActividadDTO();
			listaActividadDTO = ActividadWSBuilder
					.listaActividadViewDTO(listaActividad);
		}
		return listaActividadDTO;
	}

	public List<ActividadViewDTO> listarActividadHijo() {

		List<ActividadViewDTO> listaActividadDTO = new ArrayList<ActividadViewDTO>();

		ObtenerActividadesOutRO response = activiadadEndpoint
				.listarActividadesHijo();
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			List<ActividadDTO> listaActividad = response.getListaActividadDTO();
			listaActividadDTO = ActividadWSBuilder
					.listaActividadViewDTO(listaActividad);
		}
		return listaActividadDTO;
	}

	public ActividadViewDTO getActividad(Long idActividad) {
		ActividadViewDTO actividadViewDTO = new ActividadViewDTO();
		ObtenerActividadInRO peticion = new ObtenerActividadInRO();
		peticion.setIdActividad(idActividad);
		ObtenerActividadOutRO response = activiadadEndpoint
				.obtenerActividad(peticion);
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			ActividadDTO actividadDTO = response.getActividadDTO();
			actividadViewDTO = ActividadWSBuilder.getActividadViewDTO(actividadDTO);
		}
		return actividadViewDTO;
	}

	@Override
	public List<ModuloXActividadViewDTO> listarModulosActividad(
			Long idActividad, String tipoOperacion) throws ActividadException {
		LOG.info("inicio listarModulosActividad");
		List<ModuloXActividadViewDTO> listaModulos = null;
		try{
			Query query = getFindQueryModuloXActividad(idActividad, tipoOperacion, Boolean.FALSE);
			List<PghModuloXActividad> modulosXActividad = query.getResultList();
			listaModulos = ActividadWSBuilder.getListaModuloXActividadViewDTO(modulosXActividad);
			if(!CollectionUtils.isEmpty(listaModulos)){
				for(ModuloXActividadViewDTO modulo : listaModulos ){
					if("C".equals(tipoOperacion)){
						modulo.setOrden(modulo.getOrdenCreacion());
					}else if("E".equals(tipoOperacion)){
						modulo.setOrden(modulo.getOrdenEdicion());
					}else{
						modulo.setOrden(modulo.getOrdenDetalle());
					}
				}
			}
			LOG.info("fin listarModulosActividad");
		}catch(Exception ex){
			LOG.error("error listarModulosActividad", ex);
			throw new ActividadException(ex);
		}
		return listaModulos;
	}
	
	/**
	 * Devuelve las consultas contador y listado para los modulos por actividad
	 * @param idActividad id de actividad
	 * @param tipoOperacion tipo de operacion
	 * @param cuenta flag de cuenta
	 * @return Objecto query
	 */
	private Query getFindQueryModuloXActividad(Long idActividad, String tipoOperacion, boolean cuenta){
		String queryString = "";
		StringBuilder jpql = new StringBuilder();
	    jpql.append("select ");
	    if(cuenta){	    	
	    	jpql.append(" count(distinct mxa.pghModuloXActividadPK.idModulo) ");
	    }else{
	    	jpql.append(" mxa ");
	    }	    
	    jpql.append(" from PghModuloXActividad mxa ");
	    if (cuenta){
	    	jpql.append(" join mxa.pghModulo ");
	    }else{
	    	jpql.append(" join fetch mxa.pghModulo ");
	    }
	    jpql.append(" where 1 = 1 ");	
	    
		if (idActividad != null) {
			jpql.append(" and mxa.pghModuloXActividadPK.idActividad = :idActividad ");
		}		
		//creacion
		if(tipoOperacion==null || tipoOperacion.equals("C")){
			jpql.append(" order by mxa.ordenCreacion ");
		}else{
			//edicion
			if(tipoOperacion.equals("E")){
				jpql.append(" order by mxa.ordenEdicion");
			}else{
				//detalle				
				jpql.append(" order by mxa.ordenDetalle");				
			}
		}	    	    
	    queryString = jpql.toString();	    
	    
	    LOG.info("query moduloXAactividad: " + queryString);
		Query query = crudService.getEm().createQuery(queryString);
		if (idActividad!= null) {
    		query.setParameter("idActividad", idActividad);
    	}		
	    //parametros de paginacion
//		if (!cuenta && filtro.getStartIndex() != null){
//			query.setFirstResult(filtro.getStartIndex());
//		}
//		if (!cuenta && filtro.getResultsNumber() != null && filtro.getResultsNumber() > 0){
//			query.setMaxResults(filtro.getResultsNumber());
//		}
		return query;
	}
	
	@Override
	@Transactional(readOnly=true)
	public List<ProductoViewDTO> buscarProductosCompartimiento(Long idActividad, String dedicado) throws ActividadException {
		LOG.info("inicio buscarProductosCompartimiento");
		List<ProductoViewDTO> listaProductos = null;		
		try{
			Map<String, Object> parameteres = new HashMap<String, Object>();
			parameteres.put("idActividad", idActividad);
			parameteres.put("estado", "1");
			List<PghProductoXActividad> listaPghProductos = crudService.findByNamedQuery("PghProductoXActividad.findByActividad", parameteres) ;
			if(!CollectionUtils.isEmpty(listaPghProductos)){
				String cadListaProductos = "";	
				int i = 0;
				for(i = 0; i<listaPghProductos.size()-1;i++){					
					cadListaProductos += listaPghProductos.get(i).getPghProductoXActividadPK().getIdProducto() +",";
				}
				cadListaProductos += listaPghProductos.get(i).getPghProductoXActividadPK().getIdProducto();
				ObtenerProductosInRO peticion = new ObtenerProductosInRO();
				ProductoFilter filtroProducto = new ProductoFilter();
				filtroProducto.setCadIdProducto(cadListaProductos);
//				filtroProducto.setDedicado(dedicado);
				peticion.setFiltroProducto(filtroProducto);				
				ObtenerProductosOutRO response = productoEndpoint.buscarProducto(peticion);
				
				if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
					listaProductos = ProductoWSBuilder.getListProductoView(response.getListaProducto());
				}else{
					throw new ActividadException("Error al buscar lista de productos");
				}									
			}			
			LOG.info("fin buscarProductosCompartimiento");
		}catch(ActividadException ex){
			LOG.error("error buscarProductosCompartimiento "+ex.getMessage(), ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarProductosCompartimiento "+ex.getMessage(), ex);
			throw new ActividadException(ex);
		}		
		return listaProductos;
	}

	// REQF-007 - BITMINDS - Inicio
	@Override
	public List<ActividadDTO> getAllById(ActividadDTO actividadDto) {
		List<ActividadDTO> actividadDtoLst = null;
		try {
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
			List<MdiActividad> mdiActividadLst = new ArrayList<MdiActividad>();
			if (actividadDto.getIdActividad() != null) {
				parameters.put("idActividad", actividadDto.getIdActividad());
                mdiActividadLst = crudService.findByNamedQuery("MdiActividad.findByIdActividad",parameters);
			} else if (actividadDto.getIdActividadPadre() != null) {
				parameters.put("idActividadPadre", actividadDto.getIdActividadPadre());
                mdiActividadLst = crudService.findByNamedQuery("MdiActividad.findByIdActividadPadre",parameters);
			} else if (actividadDto.getSector()) {
                mdiActividadLst = crudService.findByNamedQuery("MdiActividad.findBySector",parameters);
			}
            actividadDtoLst = ActividadBuilder.getActividadDtoLst(mdiActividadLst);
		} catch (Exception ex) {
            LOG.error("Error - ActividadServiceImpl - getAllById", ex);
		}
		return actividadDtoLst;
	}
    // REQF-007 - BITMINDS - Fin
}
