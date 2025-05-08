package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.ExportarPruebaHermeticidad;
import gob.osinergmin.siguoweb.dto.ExportarPruebaHermeticidadDTO;

public class ExportarPruebaHermeticidadBuilder {

	public static List<ExportarPruebaHermeticidadDTO> toListExportarPruebaHermeticidadDto(List<ExportarPruebaHermeticidad> lista) {
		ExportarPruebaHermeticidadDTO registroDTO;
        
		List<ExportarPruebaHermeticidadDTO> retorno = new ArrayList<ExportarPruebaHermeticidadDTO>();
	        if (lista != null) {
	            for (ExportarPruebaHermeticidad maestro : lista) {
	                registroDTO = toExportarPruebaHermeticidadGlp(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        
	   return retorno;
	}
	
	public static ExportarPruebaHermeticidadDTO toExportarPruebaHermeticidadGlp(ExportarPruebaHermeticidad registro) {
		
		ExportarPruebaHermeticidadDTO registroDTO = new ExportarPruebaHermeticidadDTO();
		
		registroDTO.setActividad(registro.getActividad());
		registroDTO.setCantReprogramaciones(registro.getCantReprogramaciones());
		registroDTO.setCapacidad(registro.getCapacidad());
		registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
		registroDTO.setDepartamento(registro.getDepartamento());
		registroDTO.setDescripcion(registro.getDescripcion());
		registroDTO.setDireccionOperativa(registro.getDireccionOperativa());
		registroDTO.setDistrito(registro.getDistrito());
		registroDTO.setEmpresaAcreditada(registro.getEmpresaAcreditada());
		registroDTO.setEstado(registro.getEstado());
		registroDTO.setFechaFin(registro.getFechaFin());
		registroDTO.setFechaInicio(registro.getFechaInicio());
		registroDTO.setFechaFinResultado(registro.getFechaFinResultado());
		registroDTO.setFechaProgramada(registro.getFechaProgramada());
		registroDTO.setFechaSolicitud(registro.getFechaSolicitud());
		registroDTO.setFlagResultadoCompartimiento(registro.getFlagResultadoCompartimiento());
		registroDTO.setFlagResultadoTuberia(registro.getFlagResultadoTuberia());
		registroDTO.setHoraFin(registro.getHoraFin());
		registroDTO.setHoraInicio(registro.getHoraInicio());
		registroDTO.setIdActividad(registro.getIdActividad());
		registroDTO.setIdEmpresaSupervisada(registro.getIdEmpresaSupervisada());
		registroDTO.setIdRegistroHidrocarburo(registro.getIdRegistroHidrocarburo());
		registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
		registroDTO.setNombre(registro.getNombre());
		registroDTO.setNombreComercial(registro.getNombreComercial());
		registroDTO.setNroSolicitudUnidadSupervisa(registro.getNroSolicitudUnidadSupervisa());
		registroDTO.setNumeroCertificado(registro.getNumeroCertificado());
		registroDTO.setNumeroIdentificacion(registro.getNumeroIdentificacion());
		registroDTO.setNumeroInforme(registro.getNumeroInforme());
		registroDTO.setNumeroTanque(registro.getNumeroTanque());
		registroDTO.setNumeroCompartimiento(registro.getNumeroCompartimiento());
		registroDTO.setObservacion(registro.getObservacion());
		registroDTO.setProducto(registro.getProducto());
		registroDTO.setProvincia(registro.getProvincia());
		registroDTO.setRazonSocial(registro.getRazonSocial());
		registroDTO.setRegistroHidrocarburo(registro.getRegistroHidrocarburo());
		registroDTO.setResultadoPrueba(registro.getResultadoPrueba());
		registroDTO.setRuc(registro.getRuc());
		registroDTO.setTipoPrueba(registro.getTipoPrueba());
				
		return registroDTO;
	}

}
