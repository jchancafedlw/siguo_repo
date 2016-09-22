/**
* Resumen		
* Objeto			: UnidSupEmprBanderaServiceImpl.java
* Descripción		: Clase Service UnidSupEmprBanderaServiceImpl
* Fecha de Creación	: 13/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 05
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.impl;
import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.UnidSupEmprBanderaFilter;
import gob.osinergmin.siguoweb.domain.PghUnidSupEmprBandera;
import gob.osinergmin.siguoweb.domain.builder.UnidSupEmprBanderaBuilder;
import gob.osinergmin.siguoweb.dto.UnidSupEmprBanderaDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.UnidSupEmprBanderaService;
import gob.osinergmin.siguoweb.service.exception.UnidSupEmprBanderaException;

@Service
public class UnidSupEmprBanderaServiceImpl implements UnidSupEmprBanderaService{
	private static final Logger log = LoggerFactory.getLogger(UnidSupEmprBanderaServiceImpl.class);
	
	@Inject	
	private CrudService crudService;

	@Override
	@Transactional(rollbackFor=UnidSupEmprBanderaException.class)
	public UnidSupEmprBanderaDTO guardarUnidSupeEmprBandera(UnidSupEmprBanderaDTO unidadDTO, UsuarioDTO usuarioDTO) throws UnidSupEmprBanderaException {
		log.info("inicio guardarUnidSupeEmprBandera");
		try{
			PghUnidSupEmprBandera pghUnidSupeEmprBandera = UnidSupEmprBanderaBuilder.getPghUnidSupeEmprBandera(unidadDTO);
			pghUnidSupeEmprBandera.setDatosAuditoria(usuarioDTO);			
			pghUnidSupeEmprBandera = crudService.create(pghUnidSupeEmprBandera);
			unidadDTO = UnidSupEmprBanderaBuilder.toUnidSupeEmprBanderaDto(pghUnidSupeEmprBandera);
			log.info("fin guardarUnidSupeEmprBandera");
		}catch(Exception ex){
			log.error("error guardarUnidSupeEmprBandera", ex);
			throw new UnidSupEmprBanderaException(ex);
		}
		return unidadDTO;
	}

	@Override
	@Transactional(rollbackFor=UnidSupEmprBanderaException.class)
	public UnidSupEmprBanderaDTO actualizarUnidSupeEmprBandera(UnidSupEmprBanderaDTO unidadDTO, UsuarioDTO usuario) throws UnidSupEmprBanderaException {
		log.info("inicio actualizarUnidSupeEmprBandera");
		try{
			PghUnidSupEmprBandera pghUnidSupeEmprBandera = UnidSupEmprBanderaBuilder.getPghUnidSupeEmprBandera(unidadDTO);
			pghUnidSupeEmprBandera.setDatosAuditoria(usuario);
			pghUnidSupeEmprBandera = crudService.update(pghUnidSupeEmprBandera);
			unidadDTO = UnidSupEmprBanderaBuilder.toUnidSupeEmprBanderaDto(pghUnidSupeEmprBandera);
			log.info("fin actualizarUnidSupeEmprBandera");
		}catch(Exception ex){
			log.error("error actualizarUnidSupeEmprBandera", ex);
			throw new UnidSupEmprBanderaException(ex);
		}
		return unidadDTO;
	}

	@Override
	@Transactional(readOnly=true)
	public List<UnidSupEmprBanderaDTO> findUnidSupeEmprBandera(UnidSupEmprBanderaFilter filtro) throws UnidSupEmprBanderaException {
		log.info("inicio findUnidSupeEmprBandera");
		Query query=null;
		List<UnidSupEmprBanderaDTO> listado=null;
		try{
        	if(filtro.getIdUnidSupEmprBandera()!=null){
        		query = crudService.getEm().createNamedQuery("PghUnidSupEmprBandera.findByidUnidSupEmprBandera");
        	}
        	else if(filtro.getIdUnidadSupervisada()!=null){
        		query = crudService.getEm().createNamedQuery("PghUnidSupEmprBandera.findByIdUnidadSupervisada");
        	}	
        	else {
            	query = crudService.getEm().createNamedQuery("PghUnidSupEmprBandera.findAll");
            }        
            
            if(filtro.getIdUnidSupEmprBandera()!=null){
    			query.setParameter("idUnidSupEmprBandera", filtro.getIdUnidSupEmprBandera());
    		} 
            if(filtro.getIdUnidadSupervisada()!=null){
            	query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
            } 
            listado = UnidSupEmprBanderaBuilder.toListUnidSupeEmprBanderaDto(query.getResultList());
        } catch(Exception e){
            log.error("Error findUnidSupeEmprBandera: " + e);
            throw new UnidSupEmprBanderaException(e);
        }
		return listado;
	}
}
