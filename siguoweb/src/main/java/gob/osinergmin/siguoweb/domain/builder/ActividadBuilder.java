package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.ActividadDTO;
import gob.osinergmin.siguoweb.domain.MdiActividad;
import gob.osinergmin.siguoweb.dto.ActividadDTO2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class ActividadBuilder {
    private static final Logger LOG = LoggerFactory.getLogger(CilindroGnvModuloBuilder.class);

	// SYCTEL ASS
    public static List<ActividadDTO2> toListActividadDto(List<MdiActividad> lista) {
        ActividadDTO2 registroDTO;
        List<ActividadDTO2> retorno = new ArrayList<ActividadDTO2>();
        if (lista != null) {
            for (MdiActividad maestro : lista) {
                registroDTO = toActividadDto(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
    } 
    public static ActividadDTO2 toActividadDto(MdiActividad registro) {
        ActividadDTO2 registroDTO = new ActividadDTO2();
       
        registroDTO.setIdActividad(registro.getIdActividad());
        registroDTO.setNombre(registro.getNombre());
        registroDTO.setDescripcionActividad(registro.getNombre());
        registroDTO.setIdActividadPadre(registro.getIdActividadPadre());
        registroDTO.setCodigo(registro.getCodigo());
        registroDTO.setOrden(registro.getOrdenNps());
        registroDTO.setEstado(registro.getEstado());

        
        return registroDTO;
    }
    //FIN SYCTEL ASS 
	
    public static List<ActividadDTO> getActividadDtoLst(List<MdiActividad> mdiActividadLst) {
        List<ActividadDTO> actividadDtoLst = new ArrayList<ActividadDTO>();
        try {
            for (MdiActividad mdiActividad : mdiActividadLst) {
                ActividadDTO actividadDto = getActividadDto(mdiActividad);
                actividadDtoLst.add(actividadDto);
            }
        } catch (Exception ex) {
            LOG.error("Error - ActividadBuilder - getActividadDtoLst", ex);
        }
        return actividadDtoLst;
    }

    public static ActividadDTO getActividadDto(MdiActividad mdiActividad) {
        ActividadDTO actividadDto = new ActividadDTO();
        if (mdiActividad.getCodigo() != null) {
            actividadDto.setCodigo(mdiActividad.getCodigo());
        }
        if (mdiActividad.getIdActividad() != null) {
            actividadDto.setIdActividad(mdiActividad.getIdActividad());
        }
        if (mdiActividad.getNombre() != null) {
            actividadDto.setNombre(mdiActividad.getNombre());
        }
        if (mdiActividad.getIdActividadPadre() != null) {
            actividadDto.setIdActividadPadre(mdiActividad.getIdActividadPadre());
        }
        if (mdiActividad.getEstado() != null) {
            actividadDto.setEstado(mdiActividad.getEstado());
        }
        return actividadDto;
    }
}
