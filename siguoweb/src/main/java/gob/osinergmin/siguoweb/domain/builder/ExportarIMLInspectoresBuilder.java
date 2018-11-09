package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.ExportarIMLInspectores;
import gob.osinergmin.siguoweb.dto.ExportarIMLInspectoresDTO;



public class ExportarIMLInspectoresBuilder {
	private static final Logger LOG = LoggerFactory.getLogger(ExportarIMLInspectoresBuilder.class);

	// Tipo de solicitud: PRUEBA DE HERMETICIDAD
	public static List<ExportarIMLInspectoresDTO> toExportarIMLInspectoresDto(List<ExportarIMLInspectores> lista) {
		  
			ExportarIMLInspectoresDTO registroDTO;
		    
	        List<ExportarIMLInspectoresDTO> retorno = new ArrayList<ExportarIMLInspectoresDTO>();
	        if (lista != null) {
	            for (ExportarIMLInspectores maestro : lista) {
	                registroDTO = ExportarIMLInspectores(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        
	        return retorno;
    } 
	
	public static ExportarIMLInspectoresDTO ExportarIMLInspectores(ExportarIMLInspectores registro) {
		    
			ExportarIMLInspectoresDTO registroDTO = new ExportarIMLInspectoresDTO();
		    
			registroDTO.setIdRef(registro.getIdRef());
		    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
		    registroDTO.setAgenteInstalacion(registro.getAgenteInstalacion());
		    registroDTO.setTipoRevision(registro.getTipoRevision());
		    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
		    registroDTO.setDireccionOperativa(registro.getDireccionOperativa());
		    registroDTO.setRazonSocial(registro.getRazonSocial());
		    registroDTO.setRegistroHidrocarburo(registro.getRegistroHidrocarburo());
		    registroDTO.setRuc(registro.getRuc());
		    registroDTO.setDistrito(registro.getDistrito());
		    registroDTO.setProvincia(registro.getProvincia());
		    registroDTO.setDepartamento(registro.getDepartamento());
		    registroDTO.setNroProgramacion(registro.getNroProgramacion());
		    registroDTO.setEstado(registro.getEstado());
		    registroDTO.setFechaInicio(registro.getFechaInicio());
		    registroDTO.setHoraInicio(registro.getHoraInicio());
		    registroDTO.setFechaFin(registro.getFechaFin());
		    registroDTO.setHoraFin(registro.getHoraFin());
		    registroDTO.setTipoPersonal(registro.getTipoPersonal());
		    registroDTO.setNroDocIdentidad(registro.getNroDocIdentidad());
		    registroDTO.setInspector(registro.getInspector());
		    
		    
//		    LOG.info("------- BUILDER DE IML INSPECTORES --------");
//   		    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
//   		    LOG.info("getAgenteInstalacion: "+registroDTO.getAgenteInstalacion());
//   		    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
//   		    LOG.info("getDireccionOperativa: "+registroDTO.getDireccionOperativa());
//   		    LOG.info("getRazonSocial: "+registroDTO.getRazonSocial());
//   		    LOG.info("getRegistroHidrocarburo: "+registroDTO.getRegistroHidrocarburo());
//   		    LOG.info("getRuc: "+registroDTO.getRuc());
//   		    LOG.info("getDistrito: "+registroDTO.getDistrito());
//   		    LOG.info("getProvincia: "+registroDTO.getProvincia());
//   		    LOG.info("getDepartamento: "+registroDTO.getDepartamento());

	        return registroDTO;
	}
	
}
