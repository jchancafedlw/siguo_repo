/**
* Resumen		
* Objeto			: AspersorBuilder.java
* Descripción		: Clase Builder AspersorBuilder
* Fecha de Creación	: 22/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 27
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain.builder;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.AspersorDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghAspersor;
import gob.osinergmin.siguoweb.domain.PghTanque;

public class AspersorBuilder { 
	
	public static List<AspersorDTO> toListAspersorDto(List<PghAspersor> lista) {
		List<AspersorDTO> retorno=new ArrayList<AspersorDTO>();
		if (lista != null) {
            for (PghAspersor registro : lista) {
                retorno.add(toAspersorDto(registro));
            }
        }
		return retorno;
	}
	
	public static AspersorDTO toAspersorDto(PghAspersor registro) {
		AspersorDTO registroDTO=new AspersorDTO();
		if(registro!=null){
			registroDTO.setIdAspersor(registro.getIdAspersor());
			registroDTO.setEstado(registro.getEstado());
			if(registro.getIdTipoUbicacionAspersor()!=null && registro.getIdTipoUbicacionAspersor().getIdMaestroColumna()!=null) {
				MaestroColumnaDTO tipoUbicacionAspersor=new MaestroColumnaDTO();
				tipoUbicacionAspersor.setIdMaestroColumna(registro.getIdTipoUbicacionAspersor().getIdMaestroColumna());
				tipoUbicacionAspersor.setDescripcion(registro.getIdTipoUbicacionAspersor().getDescripcion());
				tipoUbicacionAspersor.setCodigo(registro.getIdTipoUbicacionAspersor().getCodigo());
				registroDTO.setTipoUbicacionAspersor(tipoUbicacionAspersor);
			}
			registroDTO.setEstadoAspersor(registro.getEstadoAspersor());
			registroDTO.setEstadoUbicacion(registro.getEstadoUbicacion());
			registroDTO.setCantidad(registro.getCantidad());
			registroDTO.setMarca(registro.getMarca());
			registroDTO.setFactork(registro.getFactorK());
			registroDTO.setModelo(registro.getModelo());
			registroDTO.setAnguloDescarga(registro.getAnguloDescarga());
			if(registro.getIdTanque()!=null && registro.getIdTanque().getIdTanque()!=null){
				TanqueDTO tanque=new TanqueDTO();
				MaestroColumnaDTO tipoInstalacion=new MaestroColumnaDTO();
				MaestroColumnaDTO tipotanque=new MaestroColumnaDTO();
				tanque.setIdTanque(registro.getIdTanque().getIdTanque());
				tanque.setSerie(registro.getIdTanque().getSerie());
				tanque.setEstado(registro.getIdTanque().getEstado());
				tanque.setNumeroTanque(registro.getIdTanque().getNumero());
				if(registro.getIdTanque().getIdTipoInstalacion()!=null && registro.getIdTanque().getIdTipoInstalacion().getIdMaestroColumna()!=null){
					tipoInstalacion.setIdMaestroColumna(registro.getIdTanque().getIdTipoInstalacion().getIdMaestroColumna());
					tipoInstalacion.setDescripcion(registro.getIdTanque().getIdTipoInstalacion().getDescripcion());
					tipoInstalacion.setCodigo(registro.getIdTanque().getIdTipoInstalacion().getCodigo());
					tanque.setIdTipoInstalacion(tipoInstalacion);
				}
				if(registro.getIdTanque().getIdTipoTanque()!=null && registro.getIdTanque().getIdTipoTanque().getIdMaestroColumna()!=null){
					tipotanque.setIdMaestroColumna(registro.getIdTanque().getIdTipoTanque().getIdMaestroColumna());
					tipotanque.setDescripcion(registro.getIdTanque().getIdTipoTanque().getDescripcion());
					tipotanque.setCodigo(registro.getIdTanque().getIdTipoTanque().getCodigo());
					tanque.setIdTipoTanque(tipotanque);
				}
				registroDTO.setTanque(tanque);
			}
			if(registro.getIdUnidadSupervisada()!=null){
				registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
			}
		}		
        return registroDTO;
    }
	
	public static PghAspersor getPghAspersor(AspersorDTO registro){
		PghAspersor registroPGH=new PghAspersor();
		if(registro!=null){ 
			registroPGH.setIdAspersor(registro.getIdAspersor());
			registroPGH.setEstado(registro.getEstado());
			if(registro.getTipoUbicacionAspersor()!=null && registro.getTipoUbicacionAspersor().getIdMaestroColumna()!=null) {
				MdiMaestroColumna tipoUbicacionAspersor=new MdiMaestroColumna();
				tipoUbicacionAspersor.setIdMaestroColumna(registro.getTipoUbicacionAspersor().getIdMaestroColumna());
				registroPGH.setIdTipoUbicacionAspersor(tipoUbicacionAspersor);
			}
			registroPGH.setEstadoAspersor(registro.getEstadoAspersor());
			registroPGH.setEstadoUbicacion(registro.getEstadoUbicacion());
			registroPGH.setCantidad(registro.getCantidad());
			registroPGH.setMarca(registro.getMarca());
			registroPGH.setFactorK(registro.getFactork());
			registroPGH.setModelo(registro.getModelo());
			registroPGH.setAnguloDescarga(registro.getAnguloDescarga());
			if(registro.getTanque()!=null && registro.getTanque().getIdTanque()!=null){
				PghTanque tanque=new PghTanque();
				tanque.setIdTanque(registro.getTanque().getIdTanque());			
				registroPGH.setIdTanque(tanque);
			}
			if(registro.getIdUnidadSupervisada()!=null){
				registroPGH.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
			}
		}
		return registroPGH;
	}
	
	public static List<AspersorDTO> toListoObjectAspersorDto(List<Object[]> lista) {
		List<AspersorDTO> retorno=new ArrayList<AspersorDTO>();
		if (lista != null) {
            for (Object[] registro : lista) {
            	AspersorDTO registroDTO=new AspersorDTO();      	
            	TanqueDTO tanqueDTO=new TanqueDTO();
            	MaestroColumnaDTO tipoInstalacion=new MaestroColumnaDTO();
            	MaestroColumnaDTO tipoTanque=new MaestroColumnaDTO();
            	MaestroColumnaDTO tipoUbicacion=new MaestroColumnaDTO();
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
        	    if(registro[21]!=null){
        	    	tanqueDTO.setNumeroTanque(new Long(registro[21].toString()));
        	    }
        	    registroDTO.setTanque(tanqueDTO);

        	    if(registro[11]!=null){
        	    	registroDTO.setIdAspersor(new Long(registro[11].toString()));
        	    }
        	    if(registro[12]!=null){
        	    	registroDTO.setEstado(registro[12].toString());
        	    }
        	    if(registro[13]!=null){
        	    	registroDTO.setIdUnidadSupervisada(new Long(registro[13].toString()));
        	    }
        	    if(registro[14]!=null){
        	    	tipoUbicacion.setIdMaestroColumna(new Long(registro[14].toString()));
        	    	registroDTO.setTipoUbicacionAspersor(tipoUbicacion);
        	    }
        	    if(registro[15]!=null){
        	    	registroDTO.setEstadoUbicacion(registro[15].toString());
        	    }
        	    if(registro[17]!=null){
        	    	registroDTO.setEstadoAspersor(registro[17].toString());
        	    }
        	    if(registro[18]!=null){
        	    	registroDTO.setCantidad(new Long(registro[18].toString()));
        	    }
        	    if(registro[19]!=null){
        	    	registroDTO.setMarca(registro[19].toString());
        	    }        	  
        	    if(registro[20]!=null){
        	    	registroDTO.setFactork(new BigDecimal(registro[20].toString()));
        	    }        	    
        	    retorno.add(registroDTO);
            }
        }
		return retorno;
	}
	
	public static PghAspersor getPghAspersor(AspersorDTO registro, PghAspersor registroPGH){		
		if(registro!=null){			
			registroPGH.setEstado(registro.getEstado());
			if(registro.getTipoUbicacionAspersor()!=null && registro.getTipoUbicacionAspersor().getIdMaestroColumna()!=null) {
				MdiMaestroColumna tipoUbicacionAspersor=new MdiMaestroColumna();
				tipoUbicacionAspersor.setIdMaestroColumna(registro.getTipoUbicacionAspersor().getIdMaestroColumna());
				registroPGH.setIdTipoUbicacionAspersor(tipoUbicacionAspersor);
			}
			registroPGH.setEstadoAspersor(registro.getEstadoAspersor());
			registroPGH.setEstadoUbicacion(registro.getEstadoUbicacion());
			registroPGH.setCantidad(registro.getCantidad());
			registroPGH.setMarca(registro.getMarca());
			registroPGH.setFactorK(registro.getFactork());
			registroPGH.setModelo(registro.getModelo());
			registroPGH.setAnguloDescarga(registro.getAnguloDescarga());
			if(registro.getTanque()!=null && registro.getTanque().getIdTanque()!=null){
				PghTanque tanque=new PghTanque();
				tanque.setIdTanque(registro.getTanque().getIdTanque());			
				registroPGH.setIdTanque(tanque);
			}
			if(registro.getIdUnidadSupervisada()!=null){
				registroPGH.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
			}
		}
		return registroPGH;
	}
	
	
}
