/**
* Resumen		
* Objeto			: PuntoServiceImpl.java
* Descripción		: Clase ServiceImpl PuntoServiceImpl
* Fecha de Creación	: 01/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 09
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
import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.PuntoFilter;
import gob.osinergmin.siguoweb.domain.MdiPunto;
import gob.osinergmin.siguoweb.domain.builder.PuntoBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.PuntoService;
import gob.osinergmin.siguoweb.service.exception.PuntoException;
import gob.osinergmin.siguoweb.util.Constantes;

@Service
public class PuntoServiceImpl implements PuntoService {
	private static final Logger log = LoggerFactory.getLogger(PuntoServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Override
	@Transactional(rollbackFor=PuntoException.class)
	public PuntoDTO guardarPunto(PuntoDTO puntoDTO, UsuarioDTO usuarioDTO) throws PuntoException {
		log.info("inicio guardarPunto");
		try{
			MdiPunto mdiPunto=PuntoBuilder.getMdiPunto(puntoDTO);
			mdiPunto.setDatosAuditoria(usuarioDTO);
			mdiPunto=crudService.create(mdiPunto);
			puntoDTO=PuntoBuilder.toPuntoDTO(mdiPunto);
			log.info("fin guardarPunto");
		} catch(Exception e){
			log.error("error guardarPunto", e);
			throw new PuntoException(e);
		}
		return puntoDTO;
	}

	@Override
	public PuntoDTO actualizarPunto(PuntoDTO puntoDTO, UsuarioDTO usuarioDTO) throws PuntoException {
		log.info("inicio actualizarPunto");
		try{
			MdiPunto mdiPunto=PuntoBuilder.getMdiPunto(puntoDTO);
			mdiPunto.setDatosAuditoria(usuarioDTO);
			mdiPunto=crudService.update(mdiPunto);
			puntoDTO=PuntoBuilder.toPuntoDTO(mdiPunto);
			log.info("fin actualizarPunto");
		} catch(Exception e){
			log.error("error actualizarPunto", e);
			throw new PuntoException(e);
		}
		return puntoDTO;
	}

	@Override
	public Boolean eliminarPunto(Long idPunto, UsuarioDTO usuarioDTO) throws PuntoException {
		log.info("inicio eliminarPunto");
		try{
			if(idPunto!=null){
				MdiPunto registro=new MdiPunto();
				registro=crudService.find(idPunto, MdiPunto.class);
				registro.setEstado(Constantes.CONSTANTE_INACTIVO);
				registro.setDatosAuditoria(usuarioDTO);
				crudService.update(registro);
				return true;
			}
		} catch(Exception e){
			log.error("error eliminarPunto", e);
			throw new PuntoException(e);
		}
		return false;
	}	
	
	@Override
	@Transactional(readOnly=true)
	public List<PuntoDTO> findPunto(PuntoFilter filtro) throws PuntoException {
		log.info("inicio findPunto");
		Query query=null;
		List<PuntoDTO> listado=null;
        try{
        	if(filtro.getIdPunto()!=null){
        		query = crudService.getEm().createNamedQuery("MdiPunto.findByIdPunto");
        	}
        	else if(filtro.getIdCoordenada()!=null){
        		query = crudService.getEm().createNamedQuery("MdiPunto.findByIdCoordenada");
        	}	
        	else {
            	query = crudService.getEm().createNamedQuery("MdiPunto.findAll");
            }        
            
            if(filtro.getIdPunto()!=null){
    			query.setParameter("idPunto", filtro.getIdPunto());
    		} 
            if(filtro.getIdCoordenada()!=null){
            	query.setParameter("idCoordenada", filtro.getIdCoordenada());
            }   
            
            listado = PuntoBuilder.toListPuntoDTO(query.getResultList());            
            
        } catch(Exception e){
            log.error("Error findPunto: " + e.getMessage());
            throw new PuntoException(e);
        }
		return listado;
	}
}
