/**
* Resumen		
* Objeto			: PersonalServiceImpl.java
* Descripción		: Clase Service Implement PersonalServiceImpl
* Fecha de Creación	: 25/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.impl;
import gob.osinergmin.mdicommon.domain.ui.PersonalFilter;
import gob.osinergmin.siguoweb.domain.builder.PersonalBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.PersonalService;
import gob.osinergmin.siguoweb.service.exception.PersonalException;
import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("PersonalService")
public class PersonalServiceImpl implements PersonalService {
	private static final Logger LOG = LoggerFactory.getLogger(PersonalServiceImpl.class);
	@Inject
	private CrudService crud;
    
    @Override
    @Transactional(readOnly=true)
    public List<PersonalDTO> findPersonal(PersonalFilter filtro) throws PersonalException {
        LOG.info("inicio findPersonal");
        List<PersonalDTO> listado=null;
        try{
            Query query = getFindQuery(filtro);
            listado = PersonalBuilder.toListPersonalDto(query.getResultList());
        }catch(Exception e){
            LOG.info("Error en find",e);
        }
        return listado;
    }
    
    private Query getFindQuery(PersonalFilter filtro) {
        Query query=null;
        try{
        	if(filtro.getNombreUsuarioSiged()!=null && !filtro.getNombreUsuarioSiged().equals("")){
                query = crud.getEm().createNamedQuery("PghPersonal.findByNombreUsuarioSiged");
            }else if(filtro.getDescRol()!=null && !filtro.getDescRol().equals("")
                && filtro.getNombreUsuarioSiged()==null){
                query = crud.getEm().createNamedQuery("PghPersonal.findByDescRol");
            }else if(filtro.getIdLocador()!=null){
                query = crud.getEm().createNamedQuery("PghPersonal.findByIdLocador");
            }else if(filtro.getIdSupervisoraEmpresa()!=null){
                query = crud.getEm().createNamedQuery("PghPersonal.findByIdSupervisoraEmpresa");
            }else if(filtro.getFlagDefault()!=null && filtro.getIdPersonal()!=null){
                query = crud.getEm().createNamedQuery("PghPersonal.findByIdPersonalUnidOrgFlagDefault");
            }else if(filtro.getIdPersonal()!=null){
                query = crud.getEm().createNamedQuery("PghPersonal.findByIdPersonal");
            }else{
                query = crud.getEm().createNamedQuery("PghPersonal.findAll");
            }
            
            if(filtro.getNombreUsuarioSiged()!=null && !filtro.getNombreUsuarioSiged().equals("")){
                query.setParameter("nombreUsuarioSiged",filtro.getNombreUsuarioSiged());
            }
            if(filtro.getDescRol()!=null && !filtro.getDescRol().equals("")){
            	int pos = filtro.getDescRol().indexOf(",");
            	if(pos==-1){
            		query.setParameter("descRol",filtro.getDescRol());
            	}else{
            		String[] rol = filtro.getDescRol().split(",");
            		ArrayList<Long> roles = new ArrayList(Arrays.asList(rol[0], rol[1]));
            		query.setParameter("descRol",roles);
            	}
            }            
            if(filtro.getIdLocador()!=null){
                query.setParameter("idLocador",filtro.getIdLocador());
            }
            if(filtro.getIdSupervisoraEmpresa()!=null){
                query.setParameter("idSupervisoraEmpresa",filtro.getIdSupervisoraEmpresa());
            }
            if(filtro.getIdPersonal()!=null){
                query.setParameter("idPersonal",filtro.getIdPersonal());
            }
            if(filtro.getFlagDefault()!=null){
                query.setParameter("flagDefault",filtro.getFlagDefault());
            }        
        }catch(Exception e){
            LOG.error("Error getFindQuery: "+e.getMessage());
        }
        return query;
    }
}
