/**
* Resumen		
* Objeto			: EquipoContraIncendioServiceImpl.js
* Descripción		: Objeto con las implementaciones del service de EquipoContraIncendio.
* Fecha de Creación	: 30/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS24
* Autor				: vubaldo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.impl;
import gob.osinergmin.mdicommon.domain.dto.EquipoContraIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.EquipoContraIncendioFilter;
import gob.osinergmin.siguoweb.domain.PghEquipoContraIncendio;
import gob.osinergmin.siguoweb.domain.builder.EquipoContraIncendioBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.EquipoContraIncendioService;
import gob.osinergmin.siguoweb.service.exception.AspersorException;
import gob.osinergmin.siguoweb.service.exception.EquipoContraIncendioException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EquipoContraIncendioServiceImpl implements EquipoContraIncendioService {
    private static final Logger LOG = LoggerFactory.getLogger(EquipoContraIncendioServiceImpl.class);

    @Inject
    private CrudService crud;

    @Override
	@Transactional(readOnly=true)
	public List<EquipoContraIncendioDTO> findEquipoContraIncendio(EquipoContraIncendioFilter filtro) throws EquipoContraIncendioException {
    	LOG.info("inicio findEquipoContraIncendio");
		Query query=null;
		List<EquipoContraIncendioDTO> listado=null;
        try{
        	if(filtro.getIdEquipoContraIncendio()!=null){
        		query = crud.getEm().createNamedQuery("PghEquipoContraIncendio.findByIdEquipoContraIncendio");
        	} 
        	else if(filtro.getIdUnidadSupervisada()!=null){
        		query = crud.getEm().createNamedQuery("PghEquipoContraIncendio.findByIdUnidadSupervisada");
        	}
        	else {
            	query = crud.getEm().createNamedQuery("PghEquipoContraIncendio.findAll");
            }        
            
            if(filtro.getIdEquipoContraIncendio()!=null){
    			query.setParameter("idEquipoContraIncendio", filtro.getIdEquipoContraIncendio());
    		} 
            if(filtro.getIdUnidadSupervisada()!=null){
            	query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
            }   
            listado = EquipoContraIncendioBuilder.getListEquipoContraIncendioDTO(query.getResultList());
        } catch(Exception e){
        	LOG.error("Error findEquipoContraIncendio: " + e.getMessage());
            throw new EquipoContraIncendioException(e);
        }
		return listado;
	}
    
    @Override
	@Transactional(rollbackFor=AspersorException.class)
	public EquipoContraIncendioDTO guardarEquipoContraIncendio(EquipoContraIncendioDTO equipoContraIncendioDTO, UsuarioDTO usuarioDTO) throws EquipoContraIncendioException {
    	LOG.info("inicio guardarEquipoContraIncendio");
		try{
			PghEquipoContraIncendio pghEquipoContraIncendio=EquipoContraIncendioBuilder.toEquipoContraIncendioPgh(equipoContraIncendioDTO);
			pghEquipoContraIncendio.setDatosAuditoria(usuarioDTO);
			pghEquipoContraIncendio=crud.create(pghEquipoContraIncendio);
			equipoContraIncendioDTO=EquipoContraIncendioBuilder.toEquipoEquipoContraIncendioDTO(pghEquipoContraIncendio);
			LOG.info("fin guardarEquipoContraIncendio");
		} catch(Exception e){
			LOG.error("error guardarEquipoContraIncendio", e);
			throw new EquipoContraIncendioException(e);
		}
		return equipoContraIncendioDTO;
	}
    
    @Override
   	@Transactional(rollbackFor=AspersorException.class)
   	public EquipoContraIncendioDTO actualizarEquipoContraIncendio(EquipoContraIncendioDTO equipoContraIncendioDTO, UsuarioDTO usuarioDTO) throws EquipoContraIncendioException {
       	LOG.info("inicio guardarEquipoContraIncendio");
   		try{
   			PghEquipoContraIncendio pghEquipoContraIncendio=EquipoContraIncendioBuilder.toEquipoContraIncendioPgh(equipoContraIncendioDTO);
   			pghEquipoContraIncendio.setDatosAuditoria(usuarioDTO);
   			pghEquipoContraIncendio=crud.update(pghEquipoContraIncendio);
   			equipoContraIncendioDTO=EquipoContraIncendioBuilder.toEquipoEquipoContraIncendioDTO(pghEquipoContraIncendio);
   			LOG.info("fin guardarEquipoContraIncendio");
   		} catch(Exception e){
   			LOG.error("error guardarEquipoContraIncendio", e);
   			throw new EquipoContraIncendioException(e);
   		}
   		return equipoContraIncendioDTO;
   	}
 
	@Override
	@SuppressWarnings("unchecked")
	@Transactional	
	public List<EquipoContraIncendioDTO>  buscarEquipoContraIncendio(Long idUnidadSupervisada) throws EquipoContraIncendioException {
		List<EquipoContraIncendioDTO> listarDTO= new ArrayList<EquipoContraIncendioDTO>();
		try{
			LOG.info("inicio buscarEquipoContraIncendio");
			Map<String, Object> parameters = new HashMap<String, Object>();
	        parameters.put("idUnidadSupervisada",idUnidadSupervisada);
			List<PghEquipoContraIncendio> listaEquipo=null;
			listaEquipo= crud.findByNamedQuery("PghEquipoContraIncendio.findByIdEquipoContraIncendio",parameters);
			listarDTO = EquipoContraIncendioBuilder.getListEquipoContraIncendioDTO(listaEquipo);
			LOG.info("fin buscarTodos");
		}catch(Exception ex){
			LOG.error("error buscarTodos", ex);
			throw new EquipoContraIncendioException(ex);
		}		
		return listarDTO;
	} 
}
