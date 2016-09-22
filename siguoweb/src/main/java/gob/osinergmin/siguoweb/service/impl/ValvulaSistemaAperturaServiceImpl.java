/**
* Resumen		
* Objeto			: ValvulaSistemaAperturaServiceImpl.java
* Descripción		: Clase ServiceImpl ValvulaSistemaAperturaServiceImpl
* Fecha de Creación	: 17/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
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
import gob.osinergmin.mdicommon.domain.dto.ValvulaSistemaAperturaDTO;
import gob.osinergmin.mdicommon.domain.ui.ValvulaSistemaAperturaFilter;
import gob.osinergmin.siguoweb.domain.PghValvulaSistemaApertura;
import gob.osinergmin.siguoweb.domain.builder.ValvulaSistemaAperturaBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.ValvulaSistemaAperturaService;
import gob.osinergmin.siguoweb.service.exception.ValvulaSistemaAperturaException;

@Service
public class ValvulaSistemaAperturaServiceImpl implements ValvulaSistemaAperturaService {
	private static final Logger log = LoggerFactory.getLogger(ValvulaSistemaAperturaServiceImpl.class);
	@Inject
	CrudService crudService;

	@Override
	@Transactional(readOnly=true)
	public List<ValvulaSistemaAperturaDTO> findValvulaSistemaApertura(ValvulaSistemaAperturaFilter filtro) throws ValvulaSistemaAperturaException {
		log.info("inicio findValvulaSistemaApertura");
		Query query=null;
		List<ValvulaSistemaAperturaDTO> listado=null;
        try{
        	if(filtro.getIdValvSistAper()!=null){
            	query = crudService.getEm().createNamedQuery("PghValvulaSistemaApertura.findByIdValvSistAper");
            } 
        	else if(filtro.getTipoApertura()!=null && filtro.getTipoApertura().getIdMaestroColumna()!=null){
        		query = crudService.getEm().createNamedQuery("PghValvulaSistemaApertura.findByIdTipoApertura");
        	}
        	else if(filtro.getValvulaActuacion()!=null && filtro.getValvulaActuacion().getIdValvulaActuacion()!=null){
        		query = crudService.getEm().createNamedQuery("PghValvulaSistemaApertura.findByIdValvulaActuacion");
        	}
        	else if(filtro.getValvulaActuacion()!=null && filtro.getValvulaActuacion().getIdValvulaActuacion()!=null){
        		query = crudService.getEm().createNamedQuery("PghValvulaSistemaApertura.findByIdValvulaActuacion");
        	}
        	else {
            	query = crudService.getEm().createNamedQuery("PghValvulaSistemaApertura.findAll");
            }        
            
        	if(filtro.getIdValvSistAper()!=null){
    			query.setParameter("idValvSistAper", filtro.getIdValvSistAper());
    		} 
        	if(filtro.getTipoApertura()!=null && filtro.getTipoApertura().getIdMaestroColumna()!=null){
            	query.setParameter("idTipoApertura", filtro.getTipoApertura().getIdMaestroColumna());
            }   
        	if(filtro.getValvulaActuacion()!=null && filtro.getValvulaActuacion().getIdValvulaActuacion()!=null){
        		query.setParameter("idValvulaActuacion", filtro.getValvulaActuacion().getIdValvulaActuacion());
        	}
            listado = ValvulaSistemaAperturaBuilder.toListValvulaSistemaAperturaDTO(query.getResultList());
            return listado;
        } catch(Exception e){
            log.error("Error findValvulaSistemaApertura: " + e.getMessage());
        }
		return listado;
	}

	@Override
	@Transactional(rollbackFor=ValvulaSistemaAperturaException.class)
	public ValvulaSistemaAperturaDTO guardarValvulaSistemaApertura(ValvulaSistemaAperturaDTO valvulaSistemaAperturaDTO, UsuarioDTO usuario) throws ValvulaSistemaAperturaException {
		log.info("inicio guardarValvulaSistemaApertura");
		try {
			PghValvulaSistemaApertura pghValvulaSistemaApertura=ValvulaSistemaAperturaBuilder.getPghValvulaSistemaApertura(valvulaSistemaAperturaDTO);
			pghValvulaSistemaApertura.setDatosAuditoria(usuario);			
			pghValvulaSistemaApertura=crudService.create(pghValvulaSistemaApertura);			
			valvulaSistemaAperturaDTO=ValvulaSistemaAperturaBuilder.toValvulaSistemaAperturaDTO(pghValvulaSistemaApertura);
			log.info("fin guardarValvulaSistemaApertura");
		} catch(Exception e){
			log.error("error guardarValvulaSistemaApertura", e);
			throw new ValvulaSistemaAperturaException(e);
		}
		return valvulaSistemaAperturaDTO;
	}

	@Override
	@Transactional(rollbackFor=ValvulaSistemaAperturaException.class)
	public ValvulaSistemaAperturaDTO actualizarValvulaSistemaApertura(ValvulaSistemaAperturaDTO valvulaSistemaAperturaDTO, UsuarioDTO usuario) throws ValvulaSistemaAperturaException {
		log.info("inicio actualizarValvulaSistemaApertura");
		try {
			PghValvulaSistemaApertura pghValvulaSistemaApertura=ValvulaSistemaAperturaBuilder.getPghValvulaSistemaApertura(valvulaSistemaAperturaDTO);
			pghValvulaSistemaApertura.setDatosAuditoria(usuario);			
			pghValvulaSistemaApertura=crudService.update(pghValvulaSistemaApertura);			
			valvulaSistemaAperturaDTO=ValvulaSistemaAperturaBuilder.toValvulaSistemaAperturaDTO(pghValvulaSistemaApertura);
			log.info("fin actualizarValvulaSistemaApertura");
		} catch(Exception e){
			log.error("error actualizarValvulaSistemaApertura", e);
			throw new ValvulaSistemaAperturaException(e);
		}
		return valvulaSistemaAperturaDTO;
	}
}
