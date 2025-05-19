/**
* Resumen		
* Objeto			: PersonalBuilder.java
* Descripción		: Clase Builder PersonalBuilder
* Fecha de Creación	: 25/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain.builder;
import gob.osinergmin.mdicommon.domain.dto.LocadorDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;
import gob.osinergmin.mdicommon.domain.dto.PersonalUnidadOrganicaDTO;
import gob.osinergmin.mdicommon.domain.dto.RolDTO;
import gob.osinergmin.mdicommon.domain.dto.SupervisoraEmpresaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.siguoweb.domain.PghModuloSeccionV;
import gob.osinergmin.siguoweb.domain.PghPersonal;
import gob.osinergmin.siguoweb.domain.PghPersonalModuloSeccion;
import gob.osinergmin.siguoweb.domain.PghRol;
import gob.osinergmin.siguoweb.dto.ModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PersonalBuilder {
    private static final Logger LOG = LoggerFactory.getLogger(PersonalBuilder.class);  
    
    public static List<PersonalDTO> toListPersonalDto(List<PghPersonal> lista) {
        LOG.info("Builder toListPersonalDto");
        PersonalDTO registroDTO;
        List<PersonalDTO> retorno = new ArrayList<PersonalDTO>();
        if (lista != null) {
            for (PghPersonal maestro : lista) {
                registroDTO = toPersonalDto(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
    } 
    
    public static PersonalDTO toPersonalDto(PghPersonal registro) {
        LOG.info("Builder toPersonalDto");
        PersonalDTO registroDTO = new PersonalDTO();
        
        registroDTO.setIdPersonal(registro.getIdPersonal());
        registroDTO.setIdPersonalSiged(registro.getIdPersonalSiged());
        registroDTO.setNombreUsuarioSiged(registro.getNombreUsuarioSiged());
        if(registro.getIdRol()!=null){
            RolDTO rol = new RolDTO();
            rol.setIdRol(registro.getIdRol().getIdRol());
            rol.setNombreRol(registro.getIdRol().getNombreRol());
            rol.setIdentificadorRol(registro.getIdRol().getIdentificadorRol());
            registroDTO.setRol(rol);
        }       
        registroDTO.setNombre(registro.getNombre());
        registroDTO.setApellidoPaterno(registro.getApellidoPaterno());
        registroDTO.setApellidoMaterno(registro.getApellidoMaterno());
        registroDTO.setNombreCompleto(registro.getNombreCompleto());
        registroDTO.setCorreoElectronico(registro.getCorreoElectronico());  
        if(registro.getIdLocador()!=null){
            LocadorDTO locador=new LocadorDTO();
            locador.setIdLocador(registro.getIdLocador().getIdLocador());
            locador.setPrimerNombre(registro.getIdLocador().getPrimerNombre());
            locador.setSegundoNombre(registro.getIdLocador().getSegundoNombre());
            locador.setApellidoPaterno(registro.getIdLocador().getApellidoPaterno());
            locador.setApellidoMaterno(registro.getIdLocador().getApellidoMaterno());
            locador.setNombreCompleto(registro.getIdLocador().getNombreCompleto());
            if(registro.getIdLocador().getIdTipoDocumentoIdentidad()!=null){
                MaestroColumnaDTO tipoDocumentoIdentidad=new MaestroColumnaDTO();
                tipoDocumentoIdentidad.setDescripcion(registro.getIdLocador().getIdTipoDocumentoIdentidad().getDescripcion());
                locador.setIdTipoDocumento(tipoDocumentoIdentidad);
            }
            locador.setNumeroDocumento(registro.getIdLocador().getNumeroDocumento());
            registroDTO.setLocador(locador);
        }
        if(registro.getIdSupervisoraEmpresa()!=null){
            SupervisoraEmpresaDTO supervisoraEmpresa=new SupervisoraEmpresaDTO();
            supervisoraEmpresa.setIdSupervisoraEmpresa(registro.getIdSupervisoraEmpresa().getIdSupervisoraEmpresa());
            supervisoraEmpresa.setRazonSocial(registro.getIdSupervisoraEmpresa().getRazonSocial());
            supervisoraEmpresa.setNombreConsorcio(registro.getIdSupervisoraEmpresa().getNombreConsorcio());
            supervisoraEmpresa.setRuc(registro.getIdSupervisoraEmpresa().getRuc());
            registroDTO.setSupervisoraEmpresa(supervisoraEmpresa);
        }
        if(registro.getPersonalUnidadOrganicaDefault()!=null){
            PersonalUnidadOrganicaDTO personalUnidadOrganicaDTO = new PersonalUnidadOrganicaDTO();
            personalUnidadOrganicaDTO.setIdPersonalUnidadOrganica(registro.getPersonalUnidadOrganicaDefault().getIdPersonalUnidadOrganica());
            personalUnidadOrganicaDTO.setFlagDefault(registro.getPersonalUnidadOrganicaDefault().getFlagDefault());
            if(registro.getPersonalUnidadOrganicaDefault().getIdUnidadOrganica()!=null){
                personalUnidadOrganicaDTO.setUnidadOrganica(new UnidadOrganicaDTO(registro.getPersonalUnidadOrganicaDefault().getIdUnidadOrganica().getIdUnidadOrganica()));
            }            
            registroDTO.setPersonalUnidadOrganicaDefault(personalUnidadOrganicaDTO);
        }
        return registroDTO;
    }

	public static List<RolDTO> toListRolDto(List<PghRol> lista) {
		 LOG.info("Builder toListRolDto");
	        RolDTO registroDTO;
	        List<RolDTO> retorno = new ArrayList<RolDTO>();
	        if (lista != null) {
	            for (PghRol maestro : lista) {
	                registroDTO = toRolDto(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        return retorno;
	}
	
	 public static RolDTO toRolDto(PghRol registro) {
	        LOG.info("Builder toRolDto");
	        RolDTO registroDTO = new RolDTO();
	       
	        registroDTO.setIdRol(registro.getIdRol());
	        registroDTO.setNombreRol(registro.getNombreRol());
	        registroDTO.setIdentificadorRol(registro.getIdentificadorRol());

	        return registroDTO;
	    }


	    public static List<ModuloSeccionDTO> toListRolPermisosDto(List<PghModuloSeccionV> resultList) {
	        LOG.info("Builder toListRolPermisosDto");
	        List<ModuloSeccionDTO> retorno = new ArrayList<ModuloSeccionDTO>();
	        if (resultList != null) {
	            long row = 1;
	            for (PghModuloSeccionV entity : resultList) {
	                ModuloSeccionDTO dto = toRolPermisoDto(entity);
	                dto.setIdRow(row++); 
	                retorno.add(dto);
	            }
	        }
	        return retorno;
	    }

	    public static ModuloSeccionDTO toRolPermisoDto(PghModuloSeccionV entity) {
	        LOG.info("Builder toRolPermisoDto");
	        ModuloSeccionDTO dto = new ModuloSeccionDTO();
	        dto.setIdModulo(entity.getIdModulo());
	        dto.setIdSeccion(entity.getIdSeccion());
	        dto.setDescripcionModulo(entity.getDescripcionModulo());
	        dto.setDescripcionSeccion(entity.getDescripcionSeccion());
	        return dto;
	    }
	    
	    public static List<PersonalModuloSeccionDTO> toListPersonalModuloDto(List<PghPersonalModuloSeccion> entityList) {
	        List<PersonalModuloSeccionDTO> dtoList = new ArrayList<PersonalModuloSeccionDTO>();
	        if (entityList != null) {
	            for (PghPersonalModuloSeccion entity : entityList) {
	                dtoList.add(toPersonalModuloSeccionDto(entity));
	            }
	        }
	        return dtoList;
	    }

	    public static PersonalModuloSeccionDTO toPersonalModuloSeccionDto(PghPersonalModuloSeccion entity) {
	    	PersonalModuloSeccionDTO dto = new PersonalModuloSeccionDTO();
	        if (entity != null) {
	            dto.setIdPersonalModuloSeccion(entity.getIdPersonalModuloSeccion());
	            dto.setIdPersonal(entity.getIdPersonal());
	            dto.setIdModulo(entity.getIdModulo());
	            dto.setIdSeccion(entity.getIdSeccion());
	            dto.setTipoPermiso(entity.getTipoPermiso());
	            dto.setIdRol(entity.getIdRol());

	            
	        }
	        return dto;
	    }


}
