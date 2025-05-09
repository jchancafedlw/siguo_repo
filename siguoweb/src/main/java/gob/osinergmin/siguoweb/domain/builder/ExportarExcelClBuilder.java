package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.ExportarTanquesCL;
import gob.osinergmin.siguoweb.dto.ExportarExcelTanquesClDTO;

public class ExportarExcelClBuilder {

	public static List<ExportarExcelTanquesClDTO> toListExportarExcelTanquesClDto(List<ExportarTanquesCL> lista) {
	    ExportarExcelTanquesClDTO registroDTO;
	    
	    List<ExportarExcelTanquesClDTO> retorno = new ArrayList<ExportarExcelTanquesClDTO>();
	    if (lista != null) {
	        for (ExportarTanquesCL maestro : lista) {
	            if (maestro != null) {
	                registroDTO = toExportarExcelTanquesCl(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	    }

	    
	    return retorno;
	}

	public static ExportarExcelTanquesClDTO toExportarExcelTanquesCl(ExportarTanquesCL registro) {
	    
		
		 if (registro == null) {
		        return null;
		    }
		ExportarExcelTanquesClDTO registroDTO = new ExportarExcelTanquesClDTO();
	    
		 // Asignar valores a los campos del DTO, validando los null
		registroDTO.setId(registro.getId() != null ? registro.getId() : 0L);
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin() != null ? registro.getCodigoOsinergmin() : "");
	    registroDTO.setNombreUnidad(registro.getNombreUnidad() != null ? registro.getNombreUnidad() : "");
	    registroDTO.setRazonSocial(registro.getRazonSocial() != null ? registro.getRazonSocial() : "");
	    registroDTO.setNumeroRegistroHidrocarburo(registro.getNumeroRegistroHidrocarburo() != null ? registro.getNumeroRegistroHidrocarburo() : "");
	    registroDTO.setNumeroSerie(registro.getNumeroSerie() != null ? registro.getNumeroSerie() : "");
	    registroDTO.setAnioFabricacion(registro.getAnioFabricacion() != null ? registro.getAnioFabricacion() : 0);  // Valor por defecto: 0
	    registroDTO.setNombreFabricante(registro.getNombreFabricante() != null ? registro.getNombreFabricante() : "");
	    registroDTO.setMesFabricacion(registro.getMesFabricacion() != null ? registro.getMesFabricacion() : "");
	    registroDTO.setTipoInstalacion(registro.getTipoInstalacion() != null ? registro.getTipoInstalacion() : "");
	    registroDTO.setMaterial(registro.getMaterial() != null ? registro.getMaterial() : "");
	    registroDTO.setCapacidadTanque(registro.getCapacidadTanque() != null ? registro.getCapacidadTanque() : 0.0);  // Valor por defecto: 0.0
	    registroDTO.setNumeroTanque(registro.getNumeroTanque() != null ? registro.getNumeroTanque() : "");
	    registroDTO.setNumeroCopartimiento(registro.getNumeroCopartimiento() != null ? registro.getNumeroCopartimiento() : "");
	    registroDTO.setCapacidadCompartimiento(registro.getCapacidadCompartimiento() != null ? registro.getCapacidadCompartimiento() : 0.0);  // Valor por defecto: 0.0
	    registroDTO.setfProxPruebHermeticidad(registro.getfProxPruebHermeticidad() != null ? registro.getfProxPruebHermeticidad() : null);
	    registroDTO.setDireccionCompleta(registro.getDireccionCompleta() != null ? registro.getDireccionCompleta() : "");
	    registroDTO.setDepartamento(registro.getDepartamento() != null ? registro.getDepartamento() : "");
	    registroDTO.setProvincia(registro.getProvincia() != null ? registro.getProvincia() : "");
	    registroDTO.setDistrito(registro.getDistrito() != null ? registro.getDistrito() : "");
	    registroDTO.setEstadoTanque(registro.getEstadoTanque() != null ? registro.getEstadoTanque() : "");
	    
	    
	    return registroDTO;
	
	}


}
