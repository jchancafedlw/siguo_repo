package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghActividadConfiguracion;
import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;

public class ActividadConfiguracionBuilder {
    
    /**
	 * Convierte de PghActividadCaracteristica a ActividadConfiguracionDTO
	 * @param pghActividadCaracteristica PghActividadCaracteristica fuente
	 * @return ActividadConfiguracionDTO destino
	 */
	public static ActividadConfiguracionDTO getPghAlmacenamientoMerged(PghActividadConfiguracion pghActividadConfiguracion){
	    ActividadConfiguracionDTO actvidadConfiguracion = null;
	    if(pghActividadConfiguracion != null){
		actvidadConfiguracion = new ActividadConfiguracionDTO();
		actvidadConfiguracion.setGuardarDireccion(Boolean.valueOf(pghActividadConfiguracion.getHabilitarGuardarDireccion()));
		actvidadConfiguracion.setIdActividad(pghActividadConfiguracion.getIdActividad());
		actvidadConfiguracion.setNameTipoDireccion(pghActividadConfiguracion.getEtiqueta());
		actvidadConfiguracion.setTieneDireccion(Boolean.valueOf(pghActividadConfiguracion.getHabilitarDireccion()));
		actvidadConfiguracion.setTipoActividad(pghActividadConfiguracion.getTipoActividad());
	    }
	    return actvidadConfiguracion;
	}

}
