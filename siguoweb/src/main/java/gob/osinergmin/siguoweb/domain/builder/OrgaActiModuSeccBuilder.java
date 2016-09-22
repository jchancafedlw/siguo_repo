/**
* Resumen		
* Objeto			: OrgaActiModuSeccBuilder.java
* Descripción		: Clase Builder OrgaActiModuSeccBuilder
* Fecha de Creación	: 25/07/2016
* PR de Creación	: RSIS04
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.siguoweb.domain.PghOrgaActiModuSecc;
import gob.osinergmin.siguoweb.dto.ActividadDTO;
import gob.osinergmin.siguoweb.dto.ModuloDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.SeccionDTO;

public class OrgaActiModuSeccBuilder {
	
	public static List<OrgaActiModuSeccDTO> toListOrgaActiModuSeccDto(List<PghOrgaActiModuSecc> lista) {
		List<OrgaActiModuSeccDTO> retorno=new ArrayList<OrgaActiModuSeccDTO>();
		
		if (lista != null) {
            for (PghOrgaActiModuSecc registro : lista) {
                retorno.add(toOrgaActiModuSeccDto(registro));
            }
        }
		return retorno;
	}
	
	public static OrgaActiModuSeccDTO toOrgaActiModuSeccDto(PghOrgaActiModuSecc registro) {
		OrgaActiModuSeccDTO registroDTO=new OrgaActiModuSeccDTO();
		registroDTO.setIdOrgaActiModuSecc(registro.getIdOrgaActiModuSecc());
		registroDTO.setOrdenComponente(registro.getOrdenComponente());
		registroDTO.setOrdenSeccion(registro.getOrdenSeccion());
		registroDTO.setEstado(registro.getEstado());
		if(registro.getIdSeccion()!=null && registro.getIdSeccion().getIdSeccion()!=null){
			SeccionDTO seccionDTO=new SeccionDTO();
			seccionDTO.setIdSeccion(registro.getIdSeccion().getIdSeccion());
			seccionDTO.setDescripcion(registro.getIdSeccion().getDescripcion());
			seccionDTO.setRuta(registro.getIdSeccion().getRuta());
			seccionDTO.setObservaciones(registro.getIdSeccion().getObservaciones());
			seccionDTO.setEstado(registro.getIdSeccion().getEstado());		
			registroDTO.setIdSeccion(seccionDTO);
		}
		if(registro.getIdModulo()!=null && registro.getIdModulo().getIdModulo()!=null){
			ModuloDTO moduloDTO=new ModuloDTO();
			moduloDTO.setIdModulo(registro.getIdModulo().getIdModulo());
			moduloDTO.setRuta(registro.getIdModulo().getRuta());
			moduloDTO.setDescripcion(registro.getIdModulo().getDescripcion());
			moduloDTO.setEstado(registro.getIdModulo().getEstado());
			moduloDTO.setObservaciones(registro.getIdModulo().getObservaciones());
			registroDTO.setIdModulo(moduloDTO);
		}
		if(registro.getIdUnidadOrganica()!=null && registro.getIdUnidadOrganica().getIdUnidadOrganica()!=null){
			UnidadOrganicaDTO unidadOrganicaDTO=new UnidadOrganicaDTO();
			unidadOrganicaDTO.setIdUnidadOrganica(registro.getIdUnidadOrganica().getIdUnidadOrganica());
			unidadOrganicaDTO.setDescripcion(registro.getIdUnidadOrganica().getDescripcion());
			unidadOrganicaDTO.setCodDepSiga(registro.getIdUnidadOrganica().getCodDepSiga());
			unidadOrganicaDTO.setSigla(registro.getIdUnidadOrganica().getSigla());
			unidadOrganicaDTO.setEstado(registro.getIdUnidadOrganica().getEstado());
			registroDTO.setIdUnidadOrganica(unidadOrganicaDTO);
		}
		if(registro.getIdActividad()!=null && registro.getIdActividad().getIdActividad()!=null){
			ActividadDTO actividadDTO=new ActividadDTO();
			actividadDTO.setCodigo(registro.getIdActividad().getCodigo());
			actividadDTO.setIdActividad(registro.getIdActividad().getIdActividad());
			actividadDTO.setNombre(registro.getIdActividad().getNombre());
			registroDTO.setIdActividad(actividadDTO);
		}
        return registroDTO;
    }
}
