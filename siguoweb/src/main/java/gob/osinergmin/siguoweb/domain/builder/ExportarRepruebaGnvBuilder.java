package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.ExportarRepruebaGNV;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;



public class ExportarRepruebaGnvBuilder {
	private static final Logger LOG = LoggerFactory.getLogger(ExportarRepruebaGnvBuilder.class);

	// Tipo de solicitud: REPRUEBA GNV
	public static List<ExportarRepruebaGnvDTO> toExportarRepruebaGnvDto(List<ExportarRepruebaGNV> lista) {
		  
			ExportarRepruebaGnvDTO registroDTO;
		    
	        List<ExportarRepruebaGnvDTO> retorno = new ArrayList<ExportarRepruebaGnvDTO>();
	        if (lista != null) {
	            for (ExportarRepruebaGNV maestro : lista) {
	                registroDTO = ExportarRepruebaGnv(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        
	        return retorno;
    } 
	
	public static ExportarRepruebaGnvDTO ExportarRepruebaGnv(ExportarRepruebaGNV registro) {
		    
			ExportarRepruebaGnvDTO registroDTO = new ExportarRepruebaGnvDTO();
		    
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
		    
//   		    LOG.INFO("GETIDUNIDADSUPERVISADA: "+REGISTRODTO.GETIDUNIDADSUPERVISADA());
//   		    LOG.INFO("GETAGENTEINSTALACION: "+REGISTRODTO.GETAGENTEINSTALACION());
//   		    LOG.INFO("GETCODIGOOSINERGMIN: "+REGISTRODTO.GETCODIGOOSINERGMIN());
//   		    LOG.INFO("GETDIRECCIONOPERATIVA: "+REGISTRODTO.GETDIRECCIONOPERATIVA());
//   		    LOG.INFO("GETRAZONSOCIAL: "+REGISTRODTO.GETRAZONSOCIAL());
//   		    LOG.INFO("GETREGISTROHIDROCARBURO: "+REGISTRODTO.GETREGISTROHIDROCARBURO());
//   		    LOG.INFO("GETRUC: "+REGISTRODTO.GETRUC());
//   		    LOG.INFO("GETDISTRITO: "+REGISTRODTO.GETDISTRITO());
//   		    LOG.INFO("GETPROVINCIA: "+REGISTRODTO.GETPROVINCIA());
//   		    LOG.INFO("GETDEPARTAMENTO: "+REGISTRODTO.GETDEPARTAMENTO());

	        return registroDTO;
	}
	
}
