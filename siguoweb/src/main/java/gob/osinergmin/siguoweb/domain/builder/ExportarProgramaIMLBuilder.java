package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.ExportarProgramaIML;
import gob.osinergmin.siguoweb.dto.ExportarProgramaIMLDTO;

public class ExportarProgramaIMLBuilder {
	private static final Logger LOG = LoggerFactory.getLogger(ExportarProgramaIMLBuilder.class);

	// Tipo de solicitud: PRUEBA DE HERMETICIDAD
	public static List<ExportarProgramaIMLDTO> toExportarProgramaIMLDto(List<ExportarProgramaIML> lista) {
		  
			ExportarProgramaIMLDTO registroDTO;
		    
	        List<ExportarProgramaIMLDTO> retorno = new ArrayList<ExportarProgramaIMLDTO>();
	        if (lista != null) {
	            for (ExportarProgramaIML maestro : lista) {
	                registroDTO = ExportarProgramaIML(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        
	        return retorno;
    } 
	
	public static ExportarProgramaIMLDTO ExportarProgramaIML(ExportarProgramaIML registro) {
		    
			ExportarProgramaIMLDTO registroDTO = new ExportarProgramaIMLDTO();
		    
			registroDTO.setIdProgramacion(registro.getIdProgramacion());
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
		    registroDTO.setNroTanque(registro.getNroTanque());
		    registroDTO.setProducto(registro.getProducto());
		    registroDTO.setCapacidad(registro.getCapacidad());
		    registroDTO.setFechaRegistro(registro.getFechaRegistro());
		    registroDTO.setFechaProgramacion(registro.getFechaProgramacion());
		    registroDTO.setCantReprogramaciones(registro.getCantReprogramaciones());
		    registroDTO.setFechaInicio(registro.getFechaInicio());
		    registroDTO.setHoraInicio(registro.getHoraInicio());
		    registroDTO.setFechaFin(registro.getFechaFin());
		    registroDTO.setHoraFin(registro.getHoraFin());
		    registroDTO.setResultadoRevision(registro.getResultadoRevision());
		    registroDTO.setTipoPersonal(registro.getTipoPersonal());
		    
//		    LOG.info("------- BUILDER DE IML --------");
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
