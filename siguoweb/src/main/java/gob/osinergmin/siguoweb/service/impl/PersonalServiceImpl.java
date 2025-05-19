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
import gob.osinergmin.siguoweb.domain.PghPermisoRicMasivo;
import gob.osinergmin.siguoweb.domain.PghPersonal;
import gob.osinergmin.siguoweb.domain.PghPersonalModuloSeccion;
import gob.osinergmin.siguoweb.domain.PghRol;
import gob.osinergmin.siguoweb.domain.builder.PermisoRicMasivoBuilder;
import gob.osinergmin.siguoweb.domain.builder.PersonalBuilder;
import gob.osinergmin.siguoweb.dto.ModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.PermisoRicMasivoDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.PersonalService;
import gob.osinergmin.siguoweb.service.exception.PersonalException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;
import gob.osinergmin.mdicommon.domain.dto.RolDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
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
    
    @Override
    @Transactional(readOnly=true)
    public List<PersonalDTO> findPersonalList() throws PersonalException {
        LOG.info("inicio findPersonalList");
        List<PersonalDTO> listado=null;
        try{
            Query query = getFindQueryList();
            listado = PersonalBuilder.toListPersonalDto(query.getResultList());
        }catch(Exception e){
            LOG.info("Error en findPersonalList",e);
        }
        return listado;
    }
    
    private Query getFindQueryList() {
        Query query = null;
        try {
            query = crud.getEm().createNamedQuery("PghPersonal.findPersonalList");
            query.setParameter("aplicacion", Constantes.APPLICACION); // asignación del parámetro
        } catch (Exception e) {
            LOG.error("Error getFindQueryList: " + e.getMessage(), e);
        }
        return query;
    }

    @Override
    @Transactional(readOnly=true)
    public List<RolDTO> findRolesList() throws PersonalException {
        LOG.info("inicio findRolesList");
        List<RolDTO> listado=null;
        try{
            Query query = getFindQueryRolesList();
            listado = PersonalBuilder.toListRolDto(query.getResultList());
        }catch(Exception e){
            LOG.info("Error en findRolesList",e);
        }
        return listado;
    }
    
    private Query getFindQueryRolesList() {
        Query query = null;
        try {
            query = crud.getEm().createNamedQuery("PghRol.findAll");
            query.setParameter("aplicacion", Constantes.APPLICACION); // asignación del parámetro
        } catch (Exception e) {
            LOG.error("Error getFindQueryList: " + e.getMessage(), e);
        }
        return query;
    }
    
    @Override
    @Transactional(readOnly=true)
    public List<ModuloSeccionDTO> findRolPermisosList() throws PersonalException {
        LOG.info("inicio findRolesList");
        List<ModuloSeccionDTO> listado=null;
        try{
            Query query = getFindQueryPermisosRolesList();
            listado = PersonalBuilder.toListRolPermisosDto(query.getResultList());
        }catch(Exception e){
            LOG.info("Error en findRolesList",e);
        }
        return listado;
    }
    
    private Query getFindQueryPermisosRolesList() {
        Query query = null;
        try {
            query = crud.getEm().createNamedQuery("PghModuloSeccionV.findAllActivos");
        } catch (Exception e) {
            LOG.error("Error getFindQueryList: " + e.getMessage(), e);
        }
        return query;
    }
    

    @Override
    @Transactional
    public PersonalDTO actualizarRol(Long idPersonal, Long idRol, UsuarioDTO usuarioDTO) {
        try {
            PghPersonal pghPersonalRol = crud.find(idPersonal, PghPersonal.class);
            PghRol pghRol = crud.find(idRol, PghRol.class);

            if (pghPersonalRol == null || pghRol == null) {
                LOG.warn("No se encontró el personal o el rol especificado.");
                return null;
            }

            pghPersonalRol.setDatosAuditoria(usuarioDTO);
            pghPersonalRol.setIdRol(pghRol);

            pghPersonalRol = crud.update(pghPersonalRol);

            return PersonalBuilder.toPersonalDto(pghPersonalRol);

        } catch (Exception e) {
            LOG.error("Error al actualizar el rol del usuario", e);
            return null;
        }
    }

    @Override
    @Transactional(readOnly=true)
    public List<PersonalModuloSeccionDTO> findPersonalModulo(Long idPersonal, Long idRol) {
        LOG.info("inicio findPersonalModulo");
        List<PersonalModuloSeccionDTO> listado=null;
        try{
            Query query = getFindPersonalModuloList();
            query.setParameter("idPersonal", idPersonal); 
            query.setParameter("idRol", idRol); 

            listado = PersonalBuilder.toListPersonalModuloDto(query.getResultList());

        }catch(Exception e){
            LOG.info("Error en findPersonalModulo",e);
        }
        return listado;
    }
    
    private Query getFindPersonalModuloList() {
        Query query = null;
        try {
            query = crud.getEm().createNamedQuery("PghPersonalModuloSeccion.findByIdPersonal");
        } catch (Exception e) {
            LOG.error("Error getFindQueryList: " + e.getMessage(), e);
        }
        return query;
    }
    
    @Override
    @Transactional(readOnly=true)
    public List<PersonalModuloSeccionDTO> findPersonalModuloAll() {
        LOG.info("inicio findPersonalModuloAll");
        List<PersonalModuloSeccionDTO> listado=null;
        try{
            Query query = getFindPersonalModuloAllList();

            listado = PersonalBuilder.toListPersonalModuloDto(query.getResultList());

        }catch(Exception e){
            LOG.info("Error en findRolesList",e);
        }
        return listado;
    }
    
    private Query getFindPersonalModuloAllList() {
        Query query = null;
        try {
            query = crud.getEm().createNamedQuery("PghPersonalModuloSeccion.findAll");
        } catch (Exception e) {
            LOG.error("Error getFindQueryList: " + e.getMessage(), e);
        }
        return query;
    }
    
    
    @Override
    @Transactional(readOnly=true)
    public List<PersonalModuloSeccionDTO> findPersonalModuloTrue(PersonalModuloSeccionDTO personalModuloSeccionDTO){
        LOG.info("inicio findPersonalModuloAll");
        List<PersonalModuloSeccionDTO> listado=null;
        try{
            Query query = getFindPersonalModuloTrueList();
            query.setParameter("idPersonal", personalModuloSeccionDTO.getIdPersonal()); 
            query.setParameter("idModulo", personalModuloSeccionDTO.getIdModulo()); 
            query.setParameter("idSeccion", personalModuloSeccionDTO.getIdSeccion()); 
            query.setParameter("idRol", personalModuloSeccionDTO.getIdRol()); 

            listado = PersonalBuilder.toListPersonalModuloDto(query.getResultList());

        }catch(Exception e){
            LOG.info("Error en findRolesList",e);
        }
        return listado;
    }
    
    private Query getFindPersonalModuloTrueList() {
        Query query = null;
        try {
            query = crud.getEm().createNamedQuery("PghPersonalModuloSeccion.findModuloSeccion");
        } catch (Exception e) {
            LOG.error("Error getFindQueryList: " + e.getMessage(), e);
        }
        return query;
    }
    
    @Override
    @Transactional
    public PersonalModuloSeccionDTO create(PersonalModuloSeccionDTO personalModuloSeccionDTO,UsuarioDTO usuarioDTO) {
        try {
        	PghPersonalModuloSeccion pghPersonalModuloSeccion = new PghPersonalModuloSeccion();

        	
        	pghPersonalModuloSeccion.setUsuarioCreacion(usuarioDTO.getCodigo());
        	pghPersonalModuloSeccion.setTerminalCreacion(usuarioDTO.getTerminal());
        	pghPersonalModuloSeccion.setFechaCreacion(new Date());
        	pghPersonalModuloSeccion.setIdModulo(personalModuloSeccionDTO.getIdModulo());
        	pghPersonalModuloSeccion.setIdPersonal(personalModuloSeccionDTO.getIdPersonal());
        	pghPersonalModuloSeccion.setIdSeccion(personalModuloSeccionDTO.getIdSeccion());
        	pghPersonalModuloSeccion.setTipoPermiso(personalModuloSeccionDTO.getTipoPermiso());
        	pghPersonalModuloSeccion.setIdRol(personalModuloSeccionDTO.getIdRol());
        	pghPersonalModuloSeccion.setEstado(Constantes.CONSTANTE_ESTADO_ACTIVO);

        	pghPersonalModuloSeccion = crud.create(pghPersonalModuloSeccion);

            return PersonalBuilder.toPersonalModuloSeccionDto(pghPersonalModuloSeccion);

        } catch (Exception e) {
            LOG.error("Error al actualizar el rol del usuario", e);
            return null;
        }
    }
    @Override
    @Transactional
    public PersonalModuloSeccionDTO update(PersonalModuloSeccionDTO personalModuloSeccionDTO,UsuarioDTO usuarioDTO) {
        try {
        	PghPersonalModuloSeccion pghPersonalModuloSeccion = crud.find(personalModuloSeccionDTO.getIdPersonalModuloSeccion(), PghPersonalModuloSeccion.class);
       	
        	pghPersonalModuloSeccion.setUsuarioActualizacion(usuarioDTO.getCodigo());
        	pghPersonalModuloSeccion.setTerminalActualizacion(usuarioDTO.getTerminal());
        	pghPersonalModuloSeccion.setFechaActualizacion(new Date());
        	pghPersonalModuloSeccion.setIdModulo(personalModuloSeccionDTO.getIdModulo());
        	pghPersonalModuloSeccion.setIdPersonal(personalModuloSeccionDTO.getIdPersonal());
        	pghPersonalModuloSeccion.setIdSeccion(personalModuloSeccionDTO.getIdSeccion());
        	pghPersonalModuloSeccion.setTipoPermiso(personalModuloSeccionDTO.getTipoPermiso());
        	pghPersonalModuloSeccion.setIdRol(personalModuloSeccionDTO.getIdRol());
        	pghPersonalModuloSeccion.setEstado(Constantes.CONSTANTE_ESTADO_ACTIVO);

        	pghPersonalModuloSeccion = crud.update(pghPersonalModuloSeccion);

            return PersonalBuilder.toPersonalModuloSeccionDto(pghPersonalModuloSeccion);

        } catch (Exception e) {
            LOG.error("Error al actualizar el rol del usuario", e);
            return null;
        }
    }
    
}
