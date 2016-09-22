/**
* Resumen		
* Objeto			: EquipoContraIncendioBuilder.java
* Descripción		: Clase Builder EquipoContraIncendioBuilder.java
* Fecha de Creación	: 30/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS24
* Autor				: vubaldo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.EquipoContraIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghEquipoContraIncendio;

public class EquipoContraIncendioBuilder {

	public static EquipoContraIncendioDTO toEquipoEquipoContraIncendioDTO(PghEquipoContraIncendio pghEquipoContraIncendio){
		EquipoContraIncendioDTO equipoContraIncendioDTO = new EquipoContraIncendioDTO();
		if(pghEquipoContraIncendio!=null){
			equipoContraIncendioDTO.setIdEquipoContraIncendio(pghEquipoContraIncendio.getIdEquipoContraIncendio());
			equipoContraIncendioDTO.setConexionBomberos(pghEquipoContraIncendio.getConexionBomberos());
			equipoContraIncendioDTO.setGabineteManguerasClaseI(pghEquipoContraIncendio.getGabineteManguerasClaseI());
			equipoContraIncendioDTO.setGabineteManguerasClaseIi(pghEquipoContraIncendio.getGabineteManguerasClaseIi());
			equipoContraIncendioDTO.setGabineteManguerasClaseIii(pghEquipoContraIncendio.getGabineteManguerasClaseIii());
			equipoContraIncendioDTO.setMonitoresAgua(pghEquipoContraIncendio.getMonitoresAgua());
			equipoContraIncendioDTO.setEstado(pghEquipoContraIncendio.getEstado());
			equipoContraIncendioDTO.setHidrantesPlanta(pghEquipoContraIncendio.getHidrantesPlanta());
			if(pghEquipoContraIncendio.getIdUnidadSupervisada()!=null && pghEquipoContraIncendio.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
				UnidadSupervisadaDTO unidadSupervisadaDTO=new UnidadSupervisadaDTO();
				unidadSupervisadaDTO.setIdUnidadSupervisada(pghEquipoContraIncendio.getIdUnidadSupervisada().getIdUnidadSupervisada());
				equipoContraIncendioDTO.setIdUnidadSupervisada(unidadSupervisadaDTO);
			}
		}
		return equipoContraIncendioDTO;
	}
	
	
	public static PghEquipoContraIncendio toEquipoContraIncendioPgh(EquipoContraIncendioDTO equipoContraIncendioDTO){		
		PghEquipoContraIncendio pghEquipoContraIncendio = new PghEquipoContraIncendio();
		if(equipoContraIncendioDTO!=null){
			pghEquipoContraIncendio.setIdEquipoContraIncendio(equipoContraIncendioDTO.getIdEquipoContraIncendio());
			pghEquipoContraIncendio.setGabineteManguerasClaseI(equipoContraIncendioDTO.getGabineteManguerasClaseI());
			pghEquipoContraIncendio.setGabineteManguerasClaseIi(equipoContraIncendioDTO.getGabineteManguerasClaseIi());
			pghEquipoContraIncendio.setGabineteManguerasClaseIii(equipoContraIncendioDTO.getGabineteManguerasClaseIii());
			pghEquipoContraIncendio.setConexionBomberos(equipoContraIncendioDTO.getConexionBomberos());
			pghEquipoContraIncendio.setHidrantesPlanta(equipoContraIncendioDTO.getHidrantesPlanta());
			pghEquipoContraIncendio.setMonitoresAgua(equipoContraIncendioDTO.getMonitoresAgua());
			pghEquipoContraIncendio.setEstado(equipoContraIncendioDTO.getEstado());
			MdiUnidadSupervisada unidad=new MdiUnidadSupervisada();
			if(equipoContraIncendioDTO.getIdUnidadSupervisada()!=null && equipoContraIncendioDTO.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
				unidad.setIdUnidadSupervisada(equipoContraIncendioDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
				pghEquipoContraIncendio.setIdUnidadSupervisada(unidad);
			}
		}
		return pghEquipoContraIncendio;
	}
	
	
	public static List<EquipoContraIncendioDTO> getListEquipoContraIncendioDTO(List<PghEquipoContraIncendio> listPghEquipoContraIncendio) {	
		List<EquipoContraIncendioDTO> listEquipoContraIncendioDTO = new ArrayList<EquipoContraIncendioDTO>();
		if(listPghEquipoContraIncendio!=null){
	 		for (PghEquipoContraIncendio PghEquipoContraIncendio: listPghEquipoContraIncendio){
	 			EquipoContraIncendioDTO equipoContraIncendioDTO  = new EquipoContraIncendioDTO();			
				equipoContraIncendioDTO.setIdEquipoContraIncendio(PghEquipoContraIncendio.getIdEquipoContraIncendio());
				equipoContraIncendioDTO.setGabineteManguerasClaseI(PghEquipoContraIncendio.getGabineteManguerasClaseI());
				equipoContraIncendioDTO.setGabineteManguerasClaseIi(PghEquipoContraIncendio.getGabineteManguerasClaseIi());
				equipoContraIncendioDTO.setGabineteManguerasClaseIii(PghEquipoContraIncendio.getGabineteManguerasClaseIii());
				equipoContraIncendioDTO.setConexionBomberos(PghEquipoContraIncendio.getConexionBomberos());
				equipoContraIncendioDTO.setHidrantesPlanta(PghEquipoContraIncendio.getHidrantesPlanta());
				equipoContraIncendioDTO.setMonitoresAgua(PghEquipoContraIncendio.getMonitoresAgua());
				equipoContraIncendioDTO.setEstado(PghEquipoContraIncendio.getEstado());
				listEquipoContraIncendioDTO.add(equipoContraIncendioDTO);
				if(PghEquipoContraIncendio.getIdUnidadSupervisada()!=null && PghEquipoContraIncendio.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
					UnidadSupervisadaDTO unidadSupervisadaDTO=new UnidadSupervisadaDTO();
					unidadSupervisadaDTO.setIdUnidadSupervisada(PghEquipoContraIncendio.getIdUnidadSupervisada().getIdUnidadSupervisada());
					equipoContraIncendioDTO.setIdUnidadSupervisada(unidadSupervisadaDTO);
				}
			}
		}
		return listEquipoContraIncendioDTO;
	}
}
