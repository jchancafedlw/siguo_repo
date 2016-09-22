/**
* Resumen                        
* Objeto              : DetalleValvulaActuacionBuilder.java
* Descripción         : Clase Builder de la entidad DetalleValvulaActuacionBuilder
* Fecha de Creación   : 22/07/2016
* PR de Creación      : RSIS26
* Autor               : Kevin Pérez Marcelo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------
* RSIS26            	   25/07/2016      Kevin Pérez Marcelo              
*
*/
package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghDetalleValvulaActuacion;
import gob.osinergmin.siguoweb.domain.PghTanque;
import gob.osinergmin.siguoweb.domain.PghValvulaActuacion;
import gob.osinergmin.mdicommon.domain.dto.DetalleValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueDTO;

public class DetalleValvulaActuacionBuilder {
	
	public static List<DetalleValvulaActuacionDTO> toListDetalleValvulaActuacionDto(List<PghDetalleValvulaActuacion> lista) {
		List<DetalleValvulaActuacionDTO> retorno=new ArrayList<DetalleValvulaActuacionDTO>();
		if (lista != null) {
            for (PghDetalleValvulaActuacion registro : lista) {
                retorno.add(toDetalleValvulaActuacionDto(registro));
            }
        }
		return retorno;
	}
	
	public static DetalleValvulaActuacionDTO toDetalleValvulaActuacionDto(PghDetalleValvulaActuacion registro) {
		DetalleValvulaActuacionDTO registroDTO=new DetalleValvulaActuacionDTO();
	    registroDTO.setIdDetalleValvulaActuacion(registro.getIdDetalleValvulaActuacion());
	    if(registro.getIdValvulaActuacion()!=null && registro.getIdValvulaActuacion().getIdValvulaActuacion()!=null){
	    	registroDTO.setIdValvulaActuacion(registro.getIdValvulaActuacion().getIdValvulaActuacion());
	    }
	    TanqueDTO tanqueDTO=new TanqueDTO();
	    if(registro.getIdTanque()!=null && registro.getIdTanque().getIdTanque()!=null){	    	
	    	tanqueDTO.setIdTanque(registro.getIdTanque().getIdTanque());
	    	tanqueDTO.setSerie(registro.getIdTanque().getSerie());
	    	tanqueDTO.setNumeroTanque(registro.getIdTanque().getNumero());
	    	if(registro.getIdTanque().getIdTipoInstalacion()!=null){
	    		MaestroColumnaDTO tipoInstalacion=new MaestroColumnaDTO();
	    		tipoInstalacion.setIdMaestroColumna(registro.getIdTanque().getIdTipoInstalacion().getIdMaestroColumna());
	    		tipoInstalacion.setDescripcion(registro.getIdTanque().getIdTipoInstalacion().getDescripcion());
	    		tipoInstalacion.setCodigo(registro.getIdTanque().getIdTipoInstalacion().getCodigo());
	    		tanqueDTO.setIdTipoInstalacion(tipoInstalacion);
	    	}
	    	if(registro.getIdTanque().getIdTipoTanque()!=null){
	    		MaestroColumnaDTO tipoTanque=new MaestroColumnaDTO();
	    		tipoTanque.setIdMaestroColumna(registro.getIdTanque().getIdTipoTanque().getIdMaestroColumna());
	    		tipoTanque.setDescripcion(registro.getIdTanque().getIdTipoTanque().getDescripcion());
	    		tipoTanque.setCodigo(registro.getIdTanque().getIdTipoTanque().getCodigo());
	    		tanqueDTO.setIdTipoTanque(tipoTanque);
	    	}	    	
	    }
	    registroDTO.setTanque(tanqueDTO);
	    registroDTO.setEstado(registro.getEstado());
	    registroDTO.setRociadorPiloto(registro.getRociadorPiloto());
	    registroDTO.setCantidad(registro.getCantidad());
	    registroDTO.setMarca(registro.getMarca());
	    registroDTO.setIdColorBulbo(registro.getIdColorBulbo());
	    registroDTO.setTemperatura(registro.getTemperatura());
	    registroDTO.setFactorK(registro.getFactorK());
	    registroDTO.setIdUnidadMedidaTemperatura(registro.getIdUnidadMedidaTemperatura());
        return registroDTO;
    }
	
	public static List<DetalleValvulaActuacionDTO> toListoObjectDetalleValvulaActuacionDto(List<Object[]> lista) {
		List<DetalleValvulaActuacionDTO> retorno=new ArrayList<DetalleValvulaActuacionDTO>();
		if (lista != null) {
            for (Object[] registro : lista) {
            	DetalleValvulaActuacionDTO registroDTO=new DetalleValvulaActuacionDTO();      	
            	TanqueDTO tanqueDTO=new TanqueDTO();
            	MaestroColumnaDTO tipoInstalacion=new MaestroColumnaDTO();
            	MaestroColumnaDTO tipoTanque=new MaestroColumnaDTO();
        	    if(registro[0]!=null){
        	    	tanqueDTO.setIdTanque(new Long(registro[0].toString()));
        	    }
        	    if(registro[1]!=null){
        	    	tanqueDTO.setSerie(registro[1].toString());
        	    }        	    
        	    if(registro[2]!=null){
        	    	tipoInstalacion.setIdMaestroColumna(new Long(registro[2].toString()));
        	    }
        	    if(registro[3]!=null){
        	    	tipoInstalacion.setDescripcion(registro[3].toString());
        	    }
        	    if(registro[4]!=null){
        	    	tipoInstalacion.setCodigo(registro[4].toString());
        	    }
        	    if(registro[5]!=null){
        	    	tipoInstalacion.setDominio(registro[5].toString());
        	    }
        	    tanqueDTO.setIdTipoInstalacion(tipoInstalacion);
        	    if(registro[6]!=null){
        	    	tipoTanque.setIdMaestroColumna(new Long(registro[6].toString()));
        	    }
        	    if(registro[7]!=null){
        	    	tipoTanque.setDescripcion(registro[7].toString());
        	    }
        	    if(registro[8]!=null){
        	    	tipoTanque.setCodigo(registro[8].toString());
        	    }
        	    if(registro[9]!=null){
        	    	tipoTanque.setDominio(registro[9].toString());
        	    }
        	    tanqueDTO.setIdTipoTanque(tipoTanque);
        	    if(registro[10]!=null){
        	    	tanqueDTO.setEstado(registro[10].toString());
        	    }
        	    if(registro[22]!=null){
        	    	tanqueDTO.setNumeroTanque(new Long(registro[22].toString()));
        	    }
        	    registroDTO.setTanque(tanqueDTO);
        	    if(registro[11]!=null){
        	    	registroDTO.setIdDetalleValvulaActuacion(new Long(registro[11].toString()));
        	    }
        	    if(registro[12]!=null){
        	    	registroDTO.setIdValvulaActuacion(new Long(registro[12].toString()));
        	    }
        	    if(registro[13]!=null){
        	    	registroDTO.setRociadorPiloto(registro[13].toString());
        	    }
        	    if(registro[14]!=null){
        	    	registroDTO.setCantidad(new Long(registro[14].toString()));
        	    }
        	    if(registro[15]!=null){
        	    	registroDTO.setMarca(registro[15].toString());
        	    }
        	    if(registro[16]!=null){
        	    	registroDTO.setIdColorBulbo(new Long(registro[16].toString()));
        	    }
        	    if(registro[17]!=null){
        	    	registroDTO.setTemperatura(new Double(registro[17].toString()));
        	    }
        	    if(registro[18]!=null){
        	    	registroDTO.setFactorK(new Double(registro[18].toString()));
        	    }
        	    if(registro[19]!=null){
        	    	registroDTO.setIdUnidadMedidaTemperatura(new Long(registro[19].toString()));
        	    }
        	    if(registro[20]!=null){
        	    	registroDTO.setEstado(registro[20].toString());
        	    }        	    
        	    retorno.add(registroDTO);
            }
        }
		return retorno;
	}
	
	public static PghDetalleValvulaActuacion getDetalleValvulaActuacion(DetalleValvulaActuacionDTO registro){
		PghDetalleValvulaActuacion registroPGH=new PghDetalleValvulaActuacion();
		registroPGH.setIdDetalleValvulaActuacion(registro.getIdDetalleValvulaActuacion());
		
		PghValvulaActuacion valvula=new PghValvulaActuacion();
		valvula.setIdValvulaActuacion(registro.getIdValvulaActuacion());
	    registroPGH.setIdValvulaActuacion(valvula);
	    
	    PghTanque tanque=new PghTanque();
	    if(registro.getTanque()!=null && registro.getTanque().getIdTanque()!=null){
	    	tanque.setIdTanque(registro.getTanque().getIdTanque());
	    	tanque.setSerie(registro.getTanque().getSerie());
	    	if(registro.getTanque().getIdTipoInstalacion()!=null){
	    		MdiMaestroColumna tipoInstalacion=new MdiMaestroColumna();
	    		tipoInstalacion.setIdMaestroColumna(registro.getTanque().getIdTipoInstalacion().getIdMaestroColumna());
	    		tipoInstalacion.setDescripcion(registro.getTanque().getIdTipoInstalacion().getDescripcion());
	    		tipoInstalacion.setCodigo(registro.getTanque().getIdTipoInstalacion().getCodigo());
	    		tanque.setIdTipoInstalacion(tipoInstalacion);
	    	}
	    	if(registro.getTanque().getIdTipoTanque()!=null){
	    		MdiMaestroColumna tipoTanque=new MdiMaestroColumna();
	    		tipoTanque.setIdMaestroColumna(registro.getTanque().getIdTipoTanque().getIdMaestroColumna());
	    		tipoTanque.setDescripcion(registro.getTanque().getIdTipoTanque().getDescripcion());
	    		tipoTanque.setCodigo(registro.getTanque().getIdTipoTanque().getCodigo());
	    		tanque.setIdTipoTanque(tipoTanque);
	    	}	    		    	
	    }
	    registroPGH.setIdTanque(tanque);
	    
	    registroPGH.setEstado(registro.getEstado());
	    registroPGH.setRociadorPiloto(registro.getRociadorPiloto());
	    registroPGH.setCantidad(registro.getCantidad());
	    registroPGH.setMarca(registro.getMarca());
	    registroPGH.setIdColorBulbo(registro.getIdColorBulbo());
	    registroPGH.setTemperatura(registro.getTemperatura());
	    registroPGH.setFactorK(registro.getFactorK());
	    registroPGH.setIdUnidadMedidaTemperatura(registro.getIdUnidadMedidaTemperatura());
		return registroPGH;
	}
}
