/**
* Resumen		
* Objeto			: PuntoBuilder.java
* Descripción		: Clase Builder PuntoBuilder
* Fecha de Creación	: 01/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 09
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain.builder;
import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
import gob.osinergmin.siguoweb.domain.MdiCoordenada;
import gob.osinergmin.siguoweb.domain.MdiPunto;
import java.util.ArrayList;
import java.util.List;

public class PuntoBuilder {
	
	public static List<PuntoDTO> toListPuntoDTO(List<MdiPunto> listMdi){
		List<PuntoDTO> listDTO = new ArrayList<PuntoDTO>();		
		if(listMdi!=null){
			for (MdiPunto mdiPunto : listMdi) {				
				listDTO.add(toPuntoDTO(mdiPunto));
			}
		}
		return listDTO;
	}
	
	public static PuntoDTO toPuntoDTO(MdiPunto mdiPunto){
		PuntoDTO dtoPunto = new PuntoDTO();		
		if(mdiPunto!=null){
			dtoPunto.setIdPunto(mdiPunto.getIdPunto());
			if(mdiPunto.getIdCoordenada()!=null && mdiPunto.getIdCoordenada().getIdCoordenada()!=null){
				dtoPunto.setIdCoordenada(mdiPunto.getIdCoordenada().getIdCoordenada());
			}
			dtoPunto.setEstado(mdiPunto.getEstado());
			dtoPunto.setCoordenadaX(mdiPunto.getCoordenadaX());
			dtoPunto.setCoordenadaY(mdiPunto.getCoordenadaY());
			dtoPunto.setBandautm(mdiPunto.getBandautm());
			dtoPunto.setEsteutm(mdiPunto.getEsteutm());
			dtoPunto.setNorteutm(mdiPunto.getNorteutm());
			dtoPunto.setZonautm(mdiPunto.getZonautm());
		}
		
		return dtoPunto;
	}
	
	public static MdiPunto getMdiPunto(PuntoDTO dtoPunto){
		MdiPunto mdiPunto =  new MdiPunto();
		if(dtoPunto!=null){
			mdiPunto.setIdPunto(dtoPunto.getIdPunto());
			if(dtoPunto.getIdCoordenada()!=null){
				MdiCoordenada mdiCoordenada=new MdiCoordenada();
				mdiCoordenada.setIdCoordenada(dtoPunto.getIdCoordenada());
				mdiPunto.setIdCoordenada(mdiCoordenada);
			}
			mdiPunto.setEstado(dtoPunto.getEstado());
			mdiPunto.setCoordenadaX(dtoPunto.getCoordenadaX());
			mdiPunto.setCoordenadaY(dtoPunto.getCoordenadaY());
			mdiPunto.setBandautm(dtoPunto.getBandautm());
			mdiPunto.setEsteutm(dtoPunto.getEsteutm());
			mdiPunto.setNorteutm(dtoPunto.getNorteutm());
			mdiPunto.setZonautm(dtoPunto.getZonautm());
		}		
		return mdiPunto;
	}
}
