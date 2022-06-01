/**
* Resumen		
* Objeto			: MaestroColumnaServiceNegImpl.java
* Descripción		: Clase de la capa de negocio que contiene la implementación de los métodos declarados en la clase interfaz MaestroColumnaServiceNeg
* Fecha de Creación	: 01/08/2016.
* PR de Creación	: OSINE_SFS-480.
* Autor				: Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                          Descripción
* ---------------------------------------------------------------------------------------------------
*
*/

package gob.osinergmin.siguoweb.service.impl;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.builder.MaestroColumnaBuilder;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.common.util.QueryParameter;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.in.ObtenerMaestrosColumnaInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerMaestrosColumnaOutRO;
import gob.osinergmin.mdicommon.remote.MaestroColumnaEndpoint;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("maestroColumnaServiceNeg")
@Transactional(rollbackFor = Exception.class)
public class MaestroColumnaServiceNegImpl implements MaestroColumnaServiceNeg {
    private static final Logger LOG = LoggerFactory.getLogger(MaestroColumnaServiceNegImpl.class);
    
    @Inject
    private MaestroColumnaEndpoint maestroColumnaEndpoint;
    @Inject
	private CrudService crudService;
    @Inject	
	private gob.osinergmin.siguoweb.service.common.CrudService crud;
    
    @Override
    @Transactional(readOnly=true)
    public List<MaestroColumnaDTO> findByDominioAplicacionCodigo(String dominio,String aplicacion,String codigo){
        List<MaestroColumnaDTO>  retorno = null; 	
    	try{
    		List<MdiMaestroColumna> listaMaestroColumna = null;
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("dominio", dominio);
            parameters.put("aplicacion", aplicacion);
            parameters.put("codigo", codigo);
            listaMaestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByDominioAplicacionCodigo", parameters);       	
            retorno = MaestroColumnaBuilder.getMaestroColumnaDTOList(listaMaestroColumna);    		
    	}catch(Exception ex){    		
            LOG.info("error buscarByDominioAplicacionCodigo",ex);
    	}    	    
    	return retorno;
    }
    
    @Override
    @Transactional(readOnly=true)
    public List<MaestroColumnaDTO> findByDominioAplicacion(String dominio,String aplicacion){
        List<MaestroColumnaDTO>  retorno = null; 	
    	try{
    		List<MdiMaestroColumna> listaMaestroColumna = null;
    		Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("dominio", dominio);
            parameters.put("aplicacion", aplicacion);
            listaMaestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByDominioAplicacion", parameters);
            retorno = MaestroColumnaBuilder.getMaestroColumnaDTOList(listaMaestroColumna);    		
    	}catch(Exception ex){    		
            LOG.info("error findByDominioAplicacion",ex);
    	}    	    
    	return retorno;
    }
    
    @Override
    @Transactional(readOnly=true)
    public List<MaestroColumnaDTO> findByDominioAplicacionForActivity(String dominio,String aplicacion,String codigo){
        List<MaestroColumnaDTO>  retorno = null; 	
    	try{
    		List<MdiMaestroColumna> listaMaestroColumna = null;
    		Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("dominio", dominio);
            parameters.put("aplicacion", aplicacion);
            if(codigo.equalsIgnoreCase("609") || codigo.equalsIgnoreCase("652")) {
            	listaMaestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByDominioAplicacion", parameters);	
            }else {
            	listaMaestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByDominioAplicacionActivity", parameters);
            }
            retorno = MaestroColumnaBuilder.getMaestroColumnaDTOList(listaMaestroColumna);    		
    	}catch(Exception ex){    		
            LOG.info("error findByDominioAplicacion",ex);
    	}    	    
    	return retorno;
    }
    
    /* OSINE_SFS-598 - RSIS 21 - Inicio */
    @Override
    @Transactional(readOnly=true)
    public List<MaestroColumnaDTO> findByAllDominioAplicacion(String dominio,String aplicacion){
        List<MaestroColumnaDTO>  retorno = null; 	
    	try{
    		List<MdiMaestroColumna> listaMaestroColumna = null;
    		Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("dominio", dominio);
            parameters.put("aplicacion", aplicacion);
            listaMaestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByAllDominioAplicacion", parameters);
            retorno = MaestroColumnaBuilder.getMaestroColumnaDTOList(listaMaestroColumna);    		
    	}catch(Exception ex){    		
            LOG.info("error findByDominioAplicacion",ex);
    	}    	    
    	return retorno;
    }
    /* OSINE_SFS-598 - RSIS 21 - Fin */
    
    @Override
    @Transactional(readOnly=true)
    public List<MaestroColumnaDTO> findByIdMaestroColumna(Long idMaestroColumna){
        List<MaestroColumnaDTO>  retorno = null; 	
    	try{
    		List<MdiMaestroColumna> maestroColumna = null;
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idMaestroColumna", idMaestroColumna);
            maestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByIdMaestroColumna", parameters);
            retorno = MaestroColumnaBuilder.getMaestroColumnaDTOList(maestroColumna);   
    	}catch(Exception ex){    		
            LOG.info("error buscarByDominioAplicacionCodigo",ex);
    	}    	    
    	return retorno;
    }
    
	@Override
	public List<MaestroColumnaDTO> buscarTodos(String dominio) {
		List<MaestroColumnaDTO> listaColumna = null;
		try{
			LOG.info("inicio buscarTodos");
			ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
			peticion.setDominio(dominio);
			peticion.setAplicacion(Constantes.APPLICACION);
			ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerMaestrosColumna(peticion);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				listaColumna = response.getListaColumnas();
			}
			LOG.info("fin buscarTodos");
		}catch(Exception ex){
			LOG.error("error buscarTodos", ex);
			ex.printStackTrace();
		}		
		return listaColumna;
	}

	@Override
	public List<MaestroColumnaDTO>  buscarByDominioByAplicacionByCodigo(
			String dominio, String aplicacion,
			String codigo) {
		List<MaestroColumnaDTO>  retorno = null; 	
    	try{
    		List<MdiMaestroColumna> listaMaestroColumna = null;
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("dominio", dominio);
            parameters.put("aplicacion", aplicacion);
            parameters.put("codigo", codigo);
            listaMaestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByDominioAplicacionCodigo", parameters);
            retorno = MaestroColumnaBuilder.getMaestroColumnaDTOList(listaMaestroColumna);    		
    	}catch(Exception ex){    		
    		LOG.info("error web service",ex);
    	}    	    
    	return retorno;
	}
	
 	@Override
    @Transactional(readOnly=true)
 	public List<MaestroColumnaDTO> findByDominioAplicacionDescripcion(String dominio,String aplicacion,String descripcion){
        List<MaestroColumnaDTO>  retorno = null; 	
    	try{
    		List<MdiMaestroColumna> maestroColumna = null;
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("dominio", dominio);
            parameters.put("aplicacion", aplicacion);
            parameters.put("descripcion", descripcion);
            maestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByDominioAplicacionDescripcion", parameters);
            retorno = MaestroColumnaBuilder.getMaestroColumnaDTOList(maestroColumna);    		
    	}catch(Exception ex){    		
            LOG.info("error buscarfindByDominioAplicacionDescripcion",ex);
    	}    	    
    	return retorno;
    }
	
	/* OSINE_SFS-598 - RSIS 8 - Inicio */
	public MaestroColumnaDTO buscarCodigo(String dominio, String codigo) throws MaestroColumnaException{
		MaestroColumnaDTO maestroColumnaDTO = null;
		try{
			LOG.info("inicio buscarCodigo");			
			ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
			peticion.setAplicacion(Constantes.APPLICACION);
			peticion.setDominio(dominio);
			peticion.setCodigo(codigo);			
			ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerMaestroColumnaCodigo(peticion);
			
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				
				if(response.getRegistro()!=null){
					maestroColumnaDTO = response.getRegistro();
				}else{
					throw new MaestroColumnaException("Error al consumir web service buscarCodigo no resultados " + response.getMensaje());
				}				
			}else{
				throw new MaestroColumnaException("Error al consumir web service buscarCodigo " + response.getMensaje());
			}
			LOG.info("fin buscarCodigo");
		}catch(MaestroColumnaException ex){
			LOG.error("error buscarCodigo", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarCodigo", ex);
			throw new MaestroColumnaException(ex);
		}
		return maestroColumnaDTO;
	}
	/* OSINE_SFS-598 - RSIS 8 - Fin */
	
	@Override
	public List<GenericBeanDTO> listarDatosGenericosBean(String aplicacion, String dominioDatosGenericos, String estadoDatoGenerico, String ordenDatoGenerico) throws Exception{
    	List<GenericBeanDTO> datosGenericos = new ArrayList<GenericBeanDTO>();

    	if(estadoDatoGenerico != null && estadoDatoGenerico.equals(Constantes.ESTADO_TODOS)){
    		estadoDatoGenerico = null;
    	}
    	
    	List<MdiMaestroColumna> results = (List<MdiMaestroColumna>)crud.findByNamedQuery(MdiMaestroColumna.GET_DATOS_GENERICOS,
    			QueryParameter.with("aplicacion", aplicacion)
    			.and("dominio", dominioDatosGenericos)
    			.and("estado", estadoDatoGenerico)
    			.parameters(), 
    			null, null, ordenDatoGenerico, null);
    	
    	if(results != null && results.size() > 0){
    		for(MdiMaestroColumna maestroColumna : results){
    			datosGenericos.add(maestroColumna.getGenericBeanDTO());
    		}
    	}
    	
    	return datosGenericos;
    }
	
	@Override
    public MaestroColumnaDTO obtenerDatoGenerico(Long idMaestroColumna) throws Exception{
		MaestroColumnaDTO maestroColumnaDTO = null;
        if(idMaestroColumna != null){
        	MdiMaestroColumna mdiMaestroColumna = crud.find(idMaestroColumna, MdiMaestroColumna.class);
        	maestroColumnaDTO = mdiMaestroColumna.getMaestroColumnaDTO();
        }
    	return maestroColumnaDTO;
    }
	
	@Override
    public MaestroColumnaDTO obtenerDatoGenerico(String aplicacion, String dominioDatosGenericos, String codigoDatoGenerico) throws Exception{
		MaestroColumnaDTO maestroColumnaDTO = null;
        if(aplicacion != null && !aplicacion.equals("") && dominioDatosGenericos != null && !dominioDatosGenericos.equals("") && codigoDatoGenerico != null && !codigoDatoGenerico.equals("")){
        	List<MdiMaestroColumna> results = (List<MdiMaestroColumna>)crud.findByNamedQuery(MdiMaestroColumna.GET_BY_CODIGO,
        			QueryParameter.with("aplicacion", aplicacion)
        			.and("dominio", dominioDatosGenericos)
        			.and("codigo", codigoDatoGenerico)
        			.and("estado", Constantes.ESTADO_ACTIVO)
        			.parameters(), 
        			null, null, null, null);
        	
        	if(results != null && results.size() > 0){
        		MdiMaestroColumna mdiMaestroColumna = results.get(0);
            	maestroColumnaDTO = mdiMaestroColumna.getMaestroColumnaDTO();
        	}
        }
    	return maestroColumnaDTO;
    }
	
	@Override
	public List<GenericBeanDTO> listarDatosGenericosScopBean(String dominioDatosGenericos) throws Exception{
    	List<GenericBeanDTO> datosGenericos = new ArrayList<GenericBeanDTO>();
    	
    	String nativeQuery = "SELECT COD_COLUMNA, DES_COLUMNA FROM MAESTRO_COLUMNA WHERE COD_TABLA = :dominioDatosGenericos ORDER BY DES_COLUMNA"; 
    	
    	List<Object[]> results = (List<Object[]>)crud.findByNativeQuery(nativeQuery, QueryParameter.with("dominioDatosGenericos", dominioDatosGenericos).parameters(), null, null);
    	
    	if(results != null && results.size() > 0){
    		GenericBeanDTO genericBean = null;
    		for(Object[] datos : results){
    			genericBean = new GenericBeanDTO();
    			if(datos[0] != null){
    				genericBean.setValue(datos[0].toString());
    			}
    			if(datos[1] != null){
    				genericBean.setLabel(datos[1].toString());
    			}
    			datosGenericos.add(genericBean);
    		}
    	}
    	
    	return datosGenericos;
    }
	
	@Override
    public MaestroColumnaDTO obtenerDatoGenericoScop(String dominioDatosGenericos, String codigoDatoGenerico) throws Exception{
		MaestroColumnaDTO maestroColumnaDTO = null;
        if(dominioDatosGenericos != null && !dominioDatosGenericos.equals("") && codigoDatoGenerico != null && !codigoDatoGenerico.equals("")){
        	String nativeQuery = "SELECT DES_COLUMNA FROM MAESTRO_COLUMNA WHERE COD_TABLA = :dominioDatosGenericos AND COD_COLUMNA = :codigoDatoGenerico"; 
        	
        	String dato = (String)crud.findObjectByNativeQuery(nativeQuery, 
        			QueryParameter.with("dominioDatosGenericos", dominioDatosGenericos)
        			.and("codigoDatoGenerico", codigoDatoGenerico)
        			.parameters());
        	
        	if(dato != null){
        		maestroColumnaDTO = new MaestroColumnaDTO();
        		maestroColumnaDTO.setDominio(dominioDatosGenericos);
        		maestroColumnaDTO.setCodigo(codigoDatoGenerico);
            	maestroColumnaDTO.setDescripcion(dato);
        	}
        }
    	return maestroColumnaDTO;
    }
	
    @Override
    @Transactional(readOnly=true)
    public List<MaestroColumnaDTO> findByDominioAplicacionIdOrder(String dominio,String aplicacion){
        List<MaestroColumnaDTO>  retorno = null; 	
    	try{
    		List<MdiMaestroColumna> listaMaestroColumna = null;
    		Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("dominio", dominio);
            parameters.put("aplicacion", aplicacion);
            listaMaestroColumna = crudService.findByNamedQuery("MdiMaestroColumna.findByDominioAplicacionIdOrder", parameters);
            retorno = MaestroColumnaBuilder.getMaestroColumnaDTOList(listaMaestroColumna);    		
    	}catch(Exception ex){    		
            LOG.info("error findByDominioAplicacion",ex);
    	}    	    
    	return retorno;
    }
}
