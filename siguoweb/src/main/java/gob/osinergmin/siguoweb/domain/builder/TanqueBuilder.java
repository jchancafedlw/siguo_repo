/**
* Resumen
* Objeto			: TanqueBuilder.java
* Descripción		: Objeto que transmite datos del domain al DTO.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernan Torres Saenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghTanque;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;

public class TanqueBuilder {
    
	public static List<TanqueDTO> toListTanqueDto(List<PghTanque> listaTanque){
		TanqueDTO tanqueDTO;
		List<TanqueDTO> retorno = new ArrayList<TanqueDTO>();
	    if(listaTanque != null){
	    	for (PghTanque maestro : listaTanque) {
	    		tanqueDTO = toTanqueDto(maestro);
                retorno.add(tanqueDTO);
            }
	    }
	    return retorno;
	}
	
	public static TanqueDTO toTanqueDto(PghTanque registro) {
		TanqueDTO registroDTO = new TanqueDTO();
        
		registroDTO.setIdTanque(registro.getIdTanque());
		registroDTO.setEstado(registro.getEstado());
		registroDTO.setSerie(registro.getSerie());
		registroDTO.setCapacidadNominal(registro.getCapacidadNominal());
		registroDTO.setIdUnidadMedidaCapNom(registro.getIdUnidadMedidaCapNom());
		registroDTO.setNumeroTanque(registro.getNumero());
        if(registro.getIdTipoInstalacion()!=null){
            MaestroColumnaDTO maestroInstalacion=new MaestroColumnaDTO();
            maestroInstalacion.setIdMaestroColumna(registro.getIdTipoInstalacion().getIdMaestroColumna());
            maestroInstalacion.setCodigo(registro.getIdTipoInstalacion().getCodigo());
            maestroInstalacion.setDescripcion(registro.getIdTipoInstalacion().getDescripcion());
            maestroInstalacion.setDominio(registro.getIdTipoInstalacion().getDominio());
            maestroInstalacion.setAplicacion(registro.getIdTipoInstalacion().getAplicacion());
            
            registroDTO.setIdTipoInstalacion(maestroInstalacion);
        }
        
        registroDTO.setAnioFabricacion(registro.getAnioFabricacion());
        registroDTO.setPresionDisenio(registro.getPresionDisenio());
        registroDTO.setIdUnidadMedidaPreDis(registro.getIdUnidadMedidaPreDis());
        registroDTO.setPresionPrueba(registro.getPresionPrueba());
        registroDTO.setIdUnidadMedidaPrePru(registro.getIdUnidadMedidaPrePru());
        registroDTO.setPruebaRadiografica(registro.getPruebaRadiografica());
        registroDTO.setIdUnidadMedidaPruRad(registro.getIdUnidadMedidaPruRad());
        registroDTO.setDiametroInterior(registro.getDiametroInterior());
        registroDTO.setIdUnidadMedidaDiaInt(registro.getIdUnidadMedidaDiaInt());
        registroDTO.setDiametroExterior(registro.getDiametroExterior());
        
        registroDTO.setIdUnidadMedidaDiaExt(registro.getIdUnidadMedidaDiaExt());
        registroDTO.setLongitudCilindro(registro.getLongitudCilindro());
        registroDTO.setIdUnidadMedidaLonCil(registro.getIdUnidadMedidaLonCil());
        registroDTO.setLongitudTotal(registro.getLongitudTotal());
        registroDTO.setIdUnidadMedidaLonTot(registro.getIdUnidadMedidaLonTot());
        registroDTO.setEspesorTapas(registro.getEspesorTapas());
        registroDTO.setIdUnidadMedidaEspTap(registro.getIdUnidadMedidaEspTap());
        registroDTO.setEspesorCuerpo(registro.getEspesorCuerpo());
        registroDTO.setIdUnidadMedidaEspCue(registro.getIdUnidadMedidaEspCue());
        registroDTO.setMaterialTapas(registro.getMaterialTapas());
        registroDTO.setMaterialCuerpo(registro.getMaterialCuerpo());
        
        if(registro.getIdTipoTanque()!=null){
            MaestroColumnaDTO maestroTanque=new MaestroColumnaDTO();
            maestroTanque.setIdMaestroColumna(registro.getIdTipoTanque().getIdMaestroColumna());
            maestroTanque.setCodigo(registro.getIdTipoTanque().getCodigo());
            maestroTanque.setDescripcion(registro.getIdTipoTanque().getDescripcion());
            maestroTanque.setDominio(registro.getIdTipoTanque().getDominio());
            maestroTanque.setAplicacion(registro.getIdTipoTanque().getAplicacion());
            
            registroDTO.setIdTipoTanque(maestroTanque);
        }
        
        if(registro.getIdUnidadSupervisada()!=null){
            UnidadSupervisadaDTO maestroUnidad=new UnidadSupervisadaDTO();
            maestroUnidad.setIdUnidadSupervisada(registro.getIdUnidadSupervisada().getIdUnidadSupervisada());
            maestroUnidad.setNombreUnidad(registro.getIdUnidadSupervisada().getNombreUnidad());
            maestroUnidad.setIdTipoActividad(registro.getIdUnidadSupervisada().getIdTipoActividad());
            
            registroDTO.setIdUnidadSupervisada(maestroUnidad);
        }        
        return registroDTO;
    }
	
	public static PghTanque getPghTanque(TanqueDTO registro) {
		PghTanque tanque = new PghTanque();
        
		tanque.setIdTanque(registro.getIdTanque());
		tanque.setEstado(registro.getEstado());
		tanque.setSerie(registro.getSerie());
		tanque.setCapacidadNominal(registro.getCapacidadNominal());
		tanque.setIdUnidadMedidaCapNom(registro.getIdUnidadMedidaCapNom());
		tanque.setNumero(registro.getNumeroTanque());
		
        if(registro.getIdTipoInstalacion()!=null){
            MdiMaestroColumna maestroInstalacion=new MdiMaestroColumna();
            maestroInstalacion.setIdMaestroColumna(registro.getIdTipoInstalacion().getIdMaestroColumna());
            maestroInstalacion.setCodigo(registro.getIdTipoInstalacion().getCodigo());
            maestroInstalacion.setDescripcion(registro.getIdTipoInstalacion().getDescripcion());
            maestroInstalacion.setDominio(registro.getIdTipoInstalacion().getDominio());
            maestroInstalacion.setAplicacion(registro.getIdTipoInstalacion().getAplicacion());
            
            tanque.setIdTipoInstalacion(maestroInstalacion);
        }
        
        tanque.setAnioFabricacion(registro.getAnioFabricacion());
        tanque.setPresionDisenio(registro.getPresionDisenio());
        tanque.setIdUnidadMedidaPreDis(registro.getIdUnidadMedidaPreDis());
        tanque.setPresionPrueba(registro.getPresionPrueba());
        tanque.setIdUnidadMedidaPrePru(registro.getIdUnidadMedidaPrePru());
        tanque.setPruebaRadiografica(registro.getPruebaRadiografica());
        tanque.setIdUnidadMedidaPruRad(registro.getIdUnidadMedidaPruRad());
        tanque.setDiametroInterior(registro.getDiametroInterior());
        tanque.setIdUnidadMedidaDiaInt(registro.getIdUnidadMedidaDiaInt());
        tanque.setDiametroExterior(registro.getDiametroExterior());
        
        tanque.setIdUnidadMedidaDiaExt(registro.getIdUnidadMedidaDiaExt());
        tanque.setLongitudCilindro(registro.getLongitudCilindro());
        tanque.setIdUnidadMedidaLonCil(registro.getIdUnidadMedidaLonCil());
        tanque.setLongitudTotal(registro.getLongitudTotal());
        tanque.setIdUnidadMedidaLonTot(registro.getIdUnidadMedidaLonTot());
        tanque.setEspesorTapas(registro.getEspesorTapas());
        tanque.setIdUnidadMedidaEspTap(registro.getIdUnidadMedidaEspTap());
        tanque.setEspesorCuerpo(registro.getEspesorCuerpo());
        tanque.setIdUnidadMedidaEspCue(registro.getIdUnidadMedidaEspCue());
        tanque.setMaterialTapas(registro.getMaterialTapas());
        tanque.setMaterialCuerpo(registro.getMaterialCuerpo());
        
        if(registro.getIdTipoTanque()!=null){
        	MdiMaestroColumna maestroTanque=new MdiMaestroColumna();
            maestroTanque.setIdMaestroColumna(registro.getIdTipoTanque().getIdMaestroColumna());
            maestroTanque.setCodigo(registro.getIdTipoTanque().getCodigo());
            maestroTanque.setDescripcion(registro.getIdTipoTanque().getDescripcion());
            maestroTanque.setDominio(registro.getIdTipoTanque().getDominio());
            maestroTanque.setAplicacion(registro.getIdTipoTanque().getAplicacion());
            
            tanque.setIdTipoTanque(maestroTanque);
        }
        
        if(registro.getIdUnidadSupervisada()!=null){
            MdiUnidadSupervisada maestroUnidad=new MdiUnidadSupervisada();
            maestroUnidad.setIdUnidadSupervisada(registro.getIdUnidadSupervisada().getIdUnidadSupervisada());
            maestroUnidad.setNombreUnidad(registro.getIdUnidadSupervisada().getNombreUnidad());
            maestroUnidad.setIdTipoActividad(registro.getIdUnidadSupervisada().getIdTipoActividad());
            
            tanque.setIdUnidadSupervisada(maestroUnidad);
        }        
        return tanque;
    }
}
