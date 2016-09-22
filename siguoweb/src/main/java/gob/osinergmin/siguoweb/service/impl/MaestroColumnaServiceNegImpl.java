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
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.in.ObtenerMaestrosColumnaInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerMaestrosColumnaOutRO;
import gob.osinergmin.mdicommon.remote.MaestroColumnaEndpoint;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("maestroColumnaServiceNeg")
public class MaestroColumnaServiceNegImpl implements MaestroColumnaServiceNeg {
    private static final Logger LOG = LoggerFactory.getLogger(MaestroColumnaServiceNegImpl.class);
    
    @Inject
    private MaestroColumnaEndpoint maestroColumnaEndpoint;
    
    @Inject
	private CrudService crudService;   
    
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
}
