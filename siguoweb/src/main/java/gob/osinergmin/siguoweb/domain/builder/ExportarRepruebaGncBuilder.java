package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.ExportarRepruebaGNC;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGncDTO;



public class ExportarRepruebaGncBuilder {
	private static final Logger LOG = LoggerFactory.getLogger(ExportarRepruebaGncBuilder.class);

	// Tipo de solicitud: REPRUEBA GNC
	public static List<ExportarRepruebaGncDTO> toExportarRepruebaGncDto(List<ExportarRepruebaGNC> lista) {
		  
			ExportarRepruebaGncDTO registroDTO;
		    
	        List<ExportarRepruebaGncDTO> retorno = new ArrayList<ExportarRepruebaGncDTO>();
	        if (lista != null) {
	            for (ExportarRepruebaGNC maestro : lista) {
	                registroDTO = ExportarRepruebaGnc(maestro);
	                retorno.add(registroDTO);
	                LOG.info("" + registroDTO);
	            }
	        }
	        
	        return retorno;
    } 
	
	public static ExportarRepruebaGncDTO ExportarRepruebaGnc(ExportarRepruebaGNC registro) {
		    
			ExportarRepruebaGncDTO registroDTO = new ExportarRepruebaGncDTO();
		    
			registroDTO.setIdSolicitudPruebaReprueba(registro.getIdSolicitudPruebaReprueba());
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
		    registroDTO.setNroModulo(registro.getNroModulo());
		    registroDTO.setNroSerie(registro.getNroSerie());
		    registroDTO.setFechaReprueba(registro.getFechaReprueba());
		    registroDTO.setResultado(registro.getResultado());
		    registroDTO.setNroCertificado(registro.getNroCertificado());
		    registroDTO.setFechaEmisionCertificado(registro.getFechaEmisionCertificado());
		    registroDTO.setInspector(registro.getInspector());
		    registroDTO.setFechaProximaReprueba(registro.getFechaProximaReprueba());
	        return registroDTO;
	}
	
}
