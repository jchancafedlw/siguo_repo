/**
* Resumen		
* Objeto			: CoordenadaServiceImpl.java
* Descripción		: Clase ServiceImpl CoordenadaServiceImpl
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
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.CoordenadaFilter;
import gob.osinergmin.siguoweb.domain.MdiCoordenada;
import gob.osinergmin.siguoweb.domain.builder.CoordenadaBuilder;
import gob.osinergmin.siguoweb.service.CoordenadaService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.exception.CoordenadaException;
import gob.osinergmin.siguoweb.util.Constantes;

@Service
public class CoordenadaServiceImpl implements CoordenadaService {
private static final Logger log = LoggerFactory.getLogger(CoordenadaService.class);
	
	@Inject	
	private CrudService crudService;	
	
	@Override
	@Transactional(rollbackFor=CoordenadaException.class)
	public CoordenadaDTO guardarCoordenada(CoordenadaDTO coordenadaDTO, UsuarioDTO usuarioDTO) throws CoordenadaException{
		log.info("inicio guardarCoordenada");
		try {
			MdiCoordenada mdiCoordenada=CoordenadaBuilder.getMdiCoordenada(coordenadaDTO);
			mdiCoordenada.setDatosAuditoria(usuarioDTO);
			mdiCoordenada=crudService.create(mdiCoordenada);
			coordenadaDTO=CoordenadaBuilder.toCoordenadaDTO(mdiCoordenada);
			log.info("fin guardarAspersor");
		} catch (Exception e) {
			log.error("error guardarCoordenada", e);
			throw new CoordenadaException(e);
		}		
		return coordenadaDTO;
	}
	
	@Override
	@Transactional(rollbackFor=CoordenadaException.class)
	public CoordenadaDTO actualizarCoordenada(CoordenadaDTO coordenadaDTO, UsuarioDTO usuarioDTO) throws CoordenadaException{
		log.info("inicio actualizarCoordenada");
		try {
			MdiCoordenada mdiCoordenada=CoordenadaBuilder.getMdiCoordenada(coordenadaDTO);
			mdiCoordenada.setDatosAuditoria(usuarioDTO);
			mdiCoordenada=crudService.update(mdiCoordenada);
			coordenadaDTO=CoordenadaBuilder.toCoordenadaDTO(mdiCoordenada);
			log.info("fin actualizarCoordenada");
		} catch (Exception e) {
			log.error("error actualizarCoordenada", e);
			throw new CoordenadaException(e);
		}		
		return coordenadaDTO;
	}
	
	@Override
	@Transactional(rollbackFor=CoordenadaException.class)
	public Boolean eliminarCoordenada(Long idCoordenada, UsuarioDTO usuarioDTO) throws CoordenadaException{
		log.info("inicio actualizarCoordenada");
		try {
			if(idCoordenada!=null){
				MdiCoordenada registro=new MdiCoordenada();
				registro=crudService.find(idCoordenada, MdiCoordenada.class);
				registro.setEstado(Constantes.CONSTANTE_INACTIVO);
				registro.setDatosAuditoria(usuarioDTO);
				registro=crudService.update(registro);
				return true;
			}
			log.info("fin actualizarCoordenada");
		} catch (Exception e) {
			log.error("error actualizarCoordenada", e);
			throw new CoordenadaException(e);
		}		
		return false;
	}
	
	@Override
	@Transactional(readOnly=true)
	public List<CoordenadaDTO> findCoordenada(CoordenadaFilter filtro) throws CoordenadaException {
		log.info("inicio findCoordenada");
		Query query=null;
		List<CoordenadaDTO> listado=null;
        try{        	
        	if(filtro.getIdCoordenada()!=null){
        		query = crudService.getEm().createNamedQuery("MdiCoordenada.findByIdCoordenada");
        	} else if(filtro.getIdDireccionUniSup()!=null){
        		query = crudService.getEm().createNamedQuery("MdiCoordenada.findByIdDirccionUnidadSuprvisada");
        	} 
        	else {
            	query = crudService.getEm().createNamedQuery("MdiCoordenada.findAll");
            }     
        	
            if(filtro.getIdCoordenada()!=null){
    			query.setParameter("idCoordenada", filtro.getIdCoordenada());
    		} 
        	if(filtro.getIdDireccionUniSup()!=null){
    			query.setParameter("idDirccionUnidadSuprvisada", filtro.getIdDireccionUniSup());
    		}  
            listado = CoordenadaBuilder.toListCoordenadaDTO(query.getResultList());
        } catch(Exception e){
            log.error("Error findCoordenada: " + e);
            throw new CoordenadaException(e);
        }
		return listado;
	}
}
