package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.ExportarPHInspectores;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;

public class ExportarPHInspectoresBuilder {
	private static final Logger LOG = LoggerFactory.getLogger(ExportarPHInspectoresBuilder.class);

	// Tipo de solicitud: PRUEBA DE HERMETICIDAD
	public static List<ExportarPHInspectoresDTO> toExportarPHInspectoresDto(List<ExportarPHInspectores> lista) {
		  
			ExportarPHInspectoresDTO registroDTO;
		    
	        List<ExportarPHInspectoresDTO> retorno = new ArrayList<ExportarPHInspectoresDTO>();
	        if (lista != null) {
	            for (ExportarPHInspectores maestro : lista) {
	                registroDTO = ExportarPHInspectores(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        
	        return retorno;
    } 
	
	public static ExportarPHInspectoresDTO ExportarPHInspectores(ExportarPHInspectores registro) {
		    
			ExportarPHInspectoresDTO registroDTO = new ExportarPHInspectoresDTO();
		    
			registroDTO.setIdRef(registro.getIdRef());
		    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
		    registroDTO.setAgenteInstalacion(registro.getAgenteInstalacion());
		    registroDTO.setTipoPrueba(registro.getTipoPrueba());
		    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
		    registroDTO.setDireccionOperativa(registro.getDireccionOperativa());
		    registroDTO.setRazonSocial(registro.getRazonSocial());
		    registroDTO.setRegistroHidrocarburo(registro.getRegistroHidrocarburo());
		    registroDTO.setRuc(registro.getRuc());
		    registroDTO.setDistrito(registro.getDistrito());
		    registroDTO.setProvincia(registro.getProvincia());
		    registroDTO.setDepartamento(registro.getDepartamento());
		    registroDTO.setNroSolicitudUS(registro.getNroSolicitudUS());
		    registroDTO.setEstado(registro.getEstado());
		    registroDTO.setFechaInicio(registro.getFechaInicio());
		    registroDTO.setHoraInicio(registro.getHoraInicio());
		    registroDTO.setFechaFin(registro.getFechaFin());
		    registroDTO.setHoraFin(registro.getHoraFin());
		    registroDTO.setEmpresaAcreditada(registro.getEmpresaAcreditada());
		    registroDTO.setNroDocIdentidad(registro.getNroDocIdentidad());
		    registroDTO.setInspector(registro.getInspector());
		    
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
