package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.ActividadDTO;
import gob.osinergmin.mdicommon.domain.dto.EmpresaSupDTO;
import gob.osinergmin.mdicommon.domain.dto.EtapaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.PlantaEnvasadoraDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiRegistroHidrocarburo;
import gob.osinergmin.siguoweb.dto.PlantaEnvasadoraViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;

import java.util.ArrayList;
import java.util.List;

public class UnidadSupervisadaWSBuilder {

    public static UnidadSupervisadaDTO getUnidadSupervisadaDTO(UnidadSupervisadaViewDTO unidadSupervisadaView) {
		UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
	
		ActividadDTO actividadDTO = new ActividadDTO();
		actividadDTO.setIdActividad(unidadSupervisadaView.getIdActividad());
	
		EmpresaSupDTO empresaSupervisadaDTO = new EmpresaSupDTO();
		empresaSupervisadaDTO.setIdEmpresaSupervisada(unidadSupervisadaView.getIdEmpresaSupervisada());
	
		EtapaDTO etapaDTO = new EtapaDTO();
		etapaDTO.setIdEtapa(unidadSupervisadaView.getIdEtapa());
		unidadSupervisadaDTO.setNroRegistroHidrocarburo(unidadSupervisadaView.getNroRegistro());
		unidadSupervisadaDTO.setIdUnidadSupervisada(unidadSupervisadaView.getIdUnidadSupervisada());
		unidadSupervisadaDTO.setCodigoOsinergmin(unidadSupervisadaView.getCodigoOsinergmin());
		unidadSupervisadaDTO.setActividad(actividadDTO);
		unidadSupervisadaDTO.setDireccion(unidadSupervisadaView.getDireccion());
		unidadSupervisadaDTO.setEmpresaSupervisada(empresaSupervisadaDTO);
		//unidadSupervisadaDTO.setEtapa(etapaDTO);
		unidadSupervisadaDTO.setNombreUnidad(unidadSupervisadaView.getNombreUnidad());
		unidadSupervisadaDTO.setResolucionDirectoral(unidadSupervisadaView.getResolucionDirectoral());
		//unidadSupervisadaDTO.setTipoUnidad(unidadSupervisadaView.getTipoUnidad());
		unidadSupervisadaDTO.setZona(unidadSupervisadaView.getZona());
		unidadSupervisadaDTO.setEstado(unidadSupervisadaView.getEstado());
		unidadSupervisadaDTO.setObservacion(unidadSupervisadaView.getObservaciones());
		/* OSINE_SFS-598 - RSIS 06 - Inicio */
		unidadSupervisadaDTO.setRuc(unidadSupervisadaView.getRuc());
		unidadSupervisadaDTO.setNombreComercial(unidadSupervisadaView.getNombreComercial());
		MaestroColumnaDTO tipoEstablecimiento=new MaestroColumnaDTO();
		tipoEstablecimiento.setIdMaestroColumna(unidadSupervisadaView.getTipoEstablecimiento());
		unidadSupervisadaDTO.setTipoEstablecimiento(tipoEstablecimiento);
		unidadSupervisadaDTO.setObservacion(unidadSupervisadaView.getObservaciones());
		/* OSINE_SFS-598 - RSIS 06 - Fin */		
		return unidadSupervisadaDTO;
    }

    public static PlantaEnvasadoraViewDTO getPlantaEnvasadora(PlantaEnvasadoraDTO plantaEnvasadoraDTO) {
		PlantaEnvasadoraViewDTO plantaEnvasadoraView = new PlantaEnvasadoraViewDTO();
		plantaEnvasadoraView.setIdPlantaEnvasadora(plantaEnvasadoraDTO.getIdPlantaEnvasadora());
		plantaEnvasadoraView.setRazonSocial(plantaEnvasadoraDTO.getRazonSocial());
		return plantaEnvasadoraView;
    }

    public static List<PlantaEnvasadoraViewDTO> getListaPlantaEnvasadaora(List<PlantaEnvasadoraDTO> listaPlantaEnvasadora) {
		List<PlantaEnvasadoraViewDTO> listaPlantaEnvasadoraView = new ArrayList<PlantaEnvasadoraViewDTO>();
		if (listaPlantaEnvasadora != null) {
		    for (PlantaEnvasadoraDTO plantaEnvasadoraDTO : listaPlantaEnvasadora) {
			PlantaEnvasadoraViewDTO plantaEnvasadoraViewDTO = new PlantaEnvasadoraViewDTO();
			plantaEnvasadoraViewDTO.setIdPlantaEnvasadora(plantaEnvasadoraDTO.getIdPlantaEnvasadora());
			plantaEnvasadoraViewDTO.setRazonSocial(plantaEnvasadoraDTO.getRazonSocial());
			listaPlantaEnvasadoraView.add(plantaEnvasadoraViewDTO);
		    }
		}
		return listaPlantaEnvasadoraView;
    }
    
    /**
     * convierte de UnidadSupervisadaDTO a UnidadSupervisadaViewDTO
     * @param unidadDto UnidadSupervisadaDTO a convertir
     * @return UnidadSupervisadaViewDTO convertido
     */
    public static UnidadSupervisadaViewDTO getUnidadSupervisadaViewDTO(UnidadSupervisadaDTO unidadDto){
    	UnidadSupervisadaViewDTO unidadView = null;
    	if(unidadDto!=null){
    		unidadView = new UnidadSupervisadaViewDTO();
    		unidadView.setIdUnidadSupervisada(unidadDto.getIdUnidadSupervisada());
    		unidadView.setCodigoOsinergmin(unidadDto.getCodigoOsinergmin());
    		unidadView.setNombreUnidad(unidadDto.getNombreUnidad());
    		//unidadView.setTipoUnidad(unidadDto.getTipoUnidad());
    		unidadView.setEstado(unidadDto.getEstado());
    		unidadView.setDireccion(unidadDto.getDireccion());
    		unidadView.setZona(unidadDto.getZona());
    		unidadView.setUtm(unidadDto.getUtm());
    		unidadView.setResolucionDirectoral(unidadDto.getResolucionDirectoral());    	
    		unidadView.setObservaciones(unidadDto.getObservacion());
    		/* OSINE_SFS-598 - RSIS 06 - Inicio */
    		unidadView.setRuc(unidadDto.getRuc());
    		if(unidadDto.getTipoEstablecimiento()!=null && unidadDto.getTipoEstablecimiento().getIdMaestroColumna()!=null){
    			unidadView.setTipoEstablecimiento(unidadDto.getTipoEstablecimiento().getIdMaestroColumna());
    		}
    		unidadView.setNombreComercial(unidadDto.getNombreComercial());
    		/* OSINE_SFS-598 - RSIS 06 - Fin */
    	}
    	return unidadView;
    }

	public static MdiRegistroHidrocarburo getDominioHidrocarburo(RegistroHidrocarburoViewDTO rHO) {
		MdiRegistroHidrocarburo unidadView = null;
    	if(rHO!=null){
    		unidadView = new MdiRegistroHidrocarburo();
    		
    		unidadView.setIdRegistroHidrocarburo(rHO.getIdRegistroHidrocarburo());
    		
    	}
        	return unidadView;

	}

}
