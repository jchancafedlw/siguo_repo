package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghPermisoRicMasivo;
import gob.osinergmin.siguoweb.dto.PermisoRicMasivoDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PermisoRicMasivoBuilder {
    private static final Logger LOG = LoggerFactory.getLogger(PermisoRicMasivoBuilder.class);  
    
    public static List<PermisoRicMasivoDTO> toListPermisoRicMasivoDto(List<PghPermisoRicMasivo> lista) {
        LOG.info("Builder toListPermisoRicMasivoDto");
        PermisoRicMasivoDTO registroDTO;
        List<PermisoRicMasivoDTO> retorno = new ArrayList<PermisoRicMasivoDTO>();
        if (lista != null) {
            for (PghPermisoRicMasivo maestro : lista) {
                registroDTO = toPermisoRicMasivoDto(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
    } 
    
    public static PermisoRicMasivoDTO toPermisoRicMasivoDto(PghPermisoRicMasivo registro) {
        LOG.info("Builder toPermisoRicMasivoDto");
        PermisoRicMasivoDTO registroDTO = new PermisoRicMasivoDTO();
        registroDTO.setIdPermisoRicMasivo(registro.getIdPermisoRicMasivo());
        registroDTO.setFechaInicio(registro.getFechaInicio());
        registroDTO.setFechaFin(registro.getFechaFin());
        registroDTO.setJustificacionRegistro(registro.getJustificacionRegistro());
        registroDTO.setJustificacionAnulacion(registro.getJustificacionAnulacion());
        registroDTO.setEstado(registro.getEstado());
    	if(registro.getIdUnidadSupervisada() != null && registro.getIdUnidadSupervisada().getIdUnidadSupervisada()!= null){
    		UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
    		unidadSupervisadaDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada().getIdUnidadSupervisada());
    		unidadSupervisadaDTO.setNombreUnidad(registro.getIdUnidadSupervisada().getNombreUnidad());
    		unidadSupervisadaDTO.setCodigoOsinergmin(registro.getIdUnidadSupervisada().getCodigoOsinergmin());
    		registroDTO.setIdUnidadSupervisada(unidadSupervisadaDTO);
    	}
        return registroDTO;
    }
    
}
