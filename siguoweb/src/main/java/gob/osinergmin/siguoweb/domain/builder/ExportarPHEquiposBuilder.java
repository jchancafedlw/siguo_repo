package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.ExportarPHEquipos;
import gob.osinergmin.siguoweb.dto.ExportarPHEquiposDTO;



public class ExportarPHEquiposBuilder {
	private static final Logger LOG = LoggerFactory.getLogger(ExportarPHEquiposBuilder.class);

	// Tipo de solicitud: PRUEBA DE HERMETICIDAD
	public static List<ExportarPHEquiposDTO> toExportarPHEquiposDto(List<ExportarPHEquipos> lista) {
		  
			ExportarPHEquiposDTO registroDTO;
		    
	        List<ExportarPHEquiposDTO> retorno = new ArrayList<ExportarPHEquiposDTO>();
	        if (lista != null) {
	            for (ExportarPHEquipos maestro : lista) {
	                registroDTO = ExportarPHEquipos(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        
	        return retorno;
    } 
	
	public static ExportarPHEquiposDTO ExportarPHEquipos(ExportarPHEquipos registro) {
		    
			ExportarPHEquiposDTO registroDTO = new ExportarPHEquiposDTO();
		    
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
		    registroDTO.setTipoEquipo(registro.getTipoEquipo());
		    registroDTO.setEquipo(registro.getEquipo());
		    registroDTO.setComponente(registro.getComponente());
		    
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
