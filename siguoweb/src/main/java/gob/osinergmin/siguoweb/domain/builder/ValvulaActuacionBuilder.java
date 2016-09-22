/**
* Resumen                        
* Objeto              : ValvulaActuacionBuilder.java
* Descripción         : Clase Builder PghValvulaActuacion
* Fecha de Creación   : 26/07/2016
* PR de Creación      : RSIS26
* Autor               : Kevin Pérez Marcelo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------
* RSIS26            	   26/07/2016      Kevin Pérez Marcelo              
*
*/
package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghValvulaActuacion;
import gob.osinergmin.siguoweb.domain.PghValvulaSistemaApertura;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.mdicommon.domain.dto.ValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaSistemaAperturaDTO;

public class ValvulaActuacionBuilder {
	
	public static List<ValvulaActuacionDTO> toListValvulaActuacionDto(List<PghValvulaActuacion> lista) {
		List<ValvulaActuacionDTO> retorno=new ArrayList<ValvulaActuacionDTO>();
		Long contador = 1L;	
		if (lista != null) {
            for (PghValvulaActuacion registro : lista) {
                retorno.add(toValvulaActuacionDto(registro, contador));
                contador++;
            }
        }
		return retorno;
	}
	
	public static ValvulaActuacionDTO toValvulaActuacionDto(PghValvulaActuacion registro, Long contador) {
		ValvulaActuacionDTO registroDTO=new ValvulaActuacionDTO();
		if(registro!=null){
			registroDTO.setIdValvulaActuacion(registro.getIdValvulaActuacion());
			registroDTO.setContador(contador);
			registroDTO.setMarca(registro.getMarca());
			registroDTO.setModelo(registro.getModelo());
			registroDTO.setUbicacion(registro.getUbicacion());
			registroDTO.setUbicacionPulsadores(registro.getUbicacionPulsadores());
			registroDTO.setSistemasAperturaList(ValvulaSistemaAperturaBuilder.toListValvulaSistemaAperturaDTO(registro.getPghValvulaSistemaAperturaList()));
			//Codigo de ayuda
			for(ValvulaSistemaAperturaDTO registrovalvula: registroDTO.getSistemasAperturaList()){
				if(registrovalvula.getTipoApertura()!=null && registrovalvula.getTipoApertura().getCodigo()!=null){
					if(registrovalvula.getEstado().equals(Constantes.CONSTANTE_ACTIVO)){
						if(registrovalvula.getTipoApertura().getCodigo().equals(Constantes.APERTURA_VALVULA_MAN)){
							registroDTO.setManualTipoApertura("X");
						}
						if(registrovalvula.getTipoApertura().getCodigo().equals(Constantes.APERTURA_VALVULA_REM)){
							registroDTO.setRemotoTipoApertura("X");
						}
						if(registrovalvula.getTipoApertura().getCodigo().equals(Constantes.APERTURA_VALVULA_AUT)){
							registroDTO.setAutomaticoTipoApertura("X");
						}
					}
				}
			}
			registroDTO.setEstado(registro.getEstado());
			if(registro.getIdSistemaActivacion()!=null && registro.getIdSistemaActivacion().getIdMaestroColumna()!=null){	
				registroDTO.setIdSistemaActivacion(registro.getIdSistemaActivacion().getIdMaestroColumna());
			}
			if(registro.getIdSistemaActivacion()!=null && registro.getIdSistemaActivacion().getDescripcion()!=null){					
				registroDTO.setDescripcionSistemaActivacion(registro.getIdSistemaActivacion().getDescripcion());
			}
		}
        return registroDTO;
    }
	
	public static PghValvulaActuacion getPghValvulaActuacion(ValvulaActuacionDTO registro){
		PghValvulaActuacion registroPGH=new PghValvulaActuacion();	
		if(registro!=null){
			if(registro.getIdValvulaActuacion()!=null){
				registroPGH.setIdValvulaActuacion(registro.getIdValvulaActuacion());
			}
			if(registro.getSistemasAperturaList()!=null){
				List<PghValvulaSistemaApertura> pghSistemaAperturaList=new ArrayList<PghValvulaSistemaApertura>();
				for(ValvulaSistemaAperturaDTO sistemaApertura:registro.getSistemasAperturaList()){
					PghValvulaSistemaApertura pghSistema=new PghValvulaSistemaApertura();
					MdiMaestroColumna mdiMaestro=new MdiMaestroColumna(); 
					PghValvulaActuacion pghValvula=new PghValvulaActuacion();
					pghSistema.setIdValvSistAper(sistemaApertura.getIdValvSistAper());
					pghSistema.setEstado(sistemaApertura.getEstado());
					if(sistemaApertura.getTipoApertura()!=null && sistemaApertura.getTipoApertura().getIdMaestroColumna()!=null){
						mdiMaestro.setIdMaestroColumna(sistemaApertura.getTipoApertura().getIdMaestroColumna());
						pghSistema.setIdTipoApertura(mdiMaestro);
					}
					if(sistemaApertura.getValvulaActuacion()!=null && sistemaApertura.getValvulaActuacion().getIdValvulaActuacion()!=null){
						pghValvula.setIdValvulaActuacion(sistemaApertura.getValvulaActuacion().getIdValvulaActuacion());
						pghSistema.setIdValvulaActuacion(pghValvula);
					}					
					pghSistemaAperturaList.add(pghSistema);
				}
				registroPGH.setPghValvulaSistemaAperturaList(pghSistemaAperturaList);
			}
			
			if(registro.getIdUnidadSupervisada()!=null){
				MdiUnidadSupervisada mdiUnidadSupervisada = new MdiUnidadSupervisada();
				mdiUnidadSupervisada.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
				registroPGH.setIdUnidadSupervisada(mdiUnidadSupervisada);
			}
			if(registro.getIdSistemaActivacion()!=null){
				MdiMaestroColumna mdiMaestroColumna = new MdiMaestroColumna();
				mdiMaestroColumna.setIdMaestroColumna(registro.getIdSistemaActivacion());
				registroPGH.setIdSistemaActivacion(mdiMaestroColumna);
			}			
			registroPGH.setFechaCreacion(new java.util.Date());
			registroPGH.setMarca(registro.getMarca());
			registroPGH.setModelo(registro.getModelo());
			registroPGH.setUbicacion(registro.getUbicacion());
			registroPGH.setUbicacionPulsadores(registro.getUbicacionPulsadores());
			registroPGH.setEstado(registro.getEstado());
		}
		return registroPGH;
	}
}
