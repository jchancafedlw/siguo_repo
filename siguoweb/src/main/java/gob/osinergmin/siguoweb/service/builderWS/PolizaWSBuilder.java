package gob.osinergmin.siguoweb.service.builderWS;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

import gob.osinergmin.mdicommon.domain.dto.PolizaDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;

/**
 * Convierte PolizaViewDTO a PolizaDTO y viceversa
 * @author eortiz
 *
 */
public class PolizaWSBuilder {

	/**
	 * Convierte PolizaViewDTO a PolizaDTO
	 * @param polizaView PolizaViewDTO a convertir
	 * @return PolizaDTO convertida
	 */
	public static PolizaDTO getPolizaDTO(PolizaViewDTO polizaView){
		PolizaDTO polizaDto = null;
		if(polizaView!=null){
			polizaDto = new PolizaDTO();
			polizaDto.setIdPoliza(polizaView.getIdPoliza());
			polizaDto.setMoneda(MaestroColumnaWSBuilder.getMaestroColumnaDTO(polizaView.getMoneda()));
			polizaDto.setIdCompaniaSeguro(MaestroColumnaWSBuilder.getMaestroColumnaDTO(polizaView.getAseguradora()));
			polizaDto.setSegundoNombreBroker(polizaView.getSegundoNombreBroker());
			polizaDto.setTipoPoliza(MaestroColumnaWSBuilder.getMaestroColumnaDTO(polizaView.getTipoPoliza()));
			polizaDto.setApellidoPaternoBroker(polizaView.getApellidoPaternoBroker());						
			polizaDto.setNumeroPoliza(polizaView.getNumeroPoliza());
			polizaDto.setApellidoMaternoBroker(polizaView.getApellidoMaternoBroker());
			polizaDto.setMontoCobertura(polizaView.getMontoCobertura());
			polizaDto.setPrimerNombreBroker(polizaView.getPrimerNombreBroker());
			polizaDto.setFechaInicio(polizaView.getFechaInicio());
			polizaDto.setFechaFin(polizaView.getFechaFin());
			polizaDto.setTelefonoContacto(polizaView.getTelefonoContacto());
			polizaDto.setTelefonoPersonal(polizaView.getTelefonoPersonal());			
			polizaDto.setTelefonoEmergencia(polizaView.getTelefonoEmergencia());
			polizaDto.setCorreoElectronico(polizaView.getCorreoElectronico());
			polizaDto.setValorUit(polizaView.getValorUit());
			polizaDto.setObservaciones(polizaView.getObservaciones());
			polizaDto.setEstado(polizaView.getEstado());
			polizaDto.setEstadoProceso(MaestroColumnaWSBuilder.getMaestroColumnaDTO(polizaView.getEstadoProceso()));
			polizaDto.setIdUnidadSupervisada(polizaView.getIdUnidadSupervisada());
			polizaDto.setIdSupervisoraEmpresa(polizaView.getIdSupervisoraEmpresa());
			polizaDto.setIdLocador(polizaView.getIdLocador());	
			polizaDto.setCertificadoPoliza(polizaView.getCertificadoPoliza());
		}
		return polizaDto;		
	}
	
	
	
	/**
	 * Convierte PolizaDTO a PolizaViewDTO
	 * @param polizaDto PolizaDTO a convertir
	 * @return PolizaViewDTO convertido
	 */
	public static PolizaViewDTO getPolizaBO(PolizaDTO polizaDto){
		PolizaViewDTO polizaView = null;
		if(polizaDto!=null){
			polizaView = new PolizaViewDTO();
			polizaView.setIdPoliza(polizaDto.getIdPoliza());
			polizaView.setMoneda(MaestroColumnaWSBuilder.getMaestroColumnaBO(polizaDto.getMoneda()));
			polizaView.setAseguradora(MaestroColumnaWSBuilder.getMaestroColumnaBO(polizaDto.getIdCompaniaSeguro()));
			polizaView.setSegundoNombreBroker(polizaDto.getSegundoNombreBroker());
			polizaView.setTipoPoliza(MaestroColumnaWSBuilder.getMaestroColumnaBO(polizaDto.getTipoPoliza()));
			polizaView.setApellidoPaternoBroker(polizaDto.getApellidoPaternoBroker());
			polizaView.setNumeroPoliza(polizaDto.getNumeroPoliza());
			polizaView.setApellidoMaternoBroker(polizaDto.getApellidoMaternoBroker());
			polizaView.setMontoCobertura(polizaDto.getMontoCobertura());
			polizaView.setPrimerNombreBroker(polizaDto.getPrimerNombreBroker());
			polizaView.setFechaInicio(polizaDto.getFechaInicio());
			polizaView.setFechaFin(polizaDto.getFechaFin());
			polizaView.setTelefonoContacto(polizaDto.getTelefonoContacto());
			polizaView.setTelefonoPersonal(polizaDto.getTelefonoPersonal());
			polizaView.setTelefonoEmergencia(polizaDto.getTelefonoEmergencia());
			polizaView.setCorreoElectronico(polizaDto.getCorreoElectronico());
			polizaView.setValorUit(polizaDto.getValorUit());
			polizaView.setObservaciones(polizaDto.getObservaciones());
			polizaView.setEstado(polizaDto.getEstado());
			polizaView.setEstadoProceso(MaestroColumnaWSBuilder.getMaestroColumnaBO(polizaDto.getEstadoProceso()));
			polizaView.setIdUnidadSupervisada(polizaDto.getIdUnidadSupervisada());
			polizaView.setIdSupervisoraEmpresa(polizaDto.getIdSupervisoraEmpresa());
			polizaView.setIdLocador(polizaDto.getIdLocador());		
			polizaView.setCertificadoPoliza(polizaDto.getCertificadoPoliza());
			
			polizaView.setUsuarioCreacion(polizaDto.getUsuarioCreacion());
			polizaView.setFechaCreacion(polizaDto.getFechaCreacion());
		}
		return polizaView;
	}
	
	/**
	 * Convierte lista de PolizaDTO a lista de PolizaViewDTO
	 * @param listaPolizaDto lista de PolizaDTO a convertir 
	 * @return lista de PolizaViewDTO convertida
	 */
	public static List<PolizaViewDTO> getListaPolizaBO(List<PolizaDTO> listaPolizaDto){
		List<PolizaViewDTO> listaPolizaView = new ArrayList<PolizaViewDTO>();
		if(!CollectionUtils.isEmpty(listaPolizaDto)){
			listaPolizaView = new ArrayList<PolizaViewDTO>();
			PolizaViewDTO polizaView = null;
			int index = 0;
			for(PolizaDTO polizaDto : listaPolizaDto){
				polizaView = getPolizaBO(polizaDto);
				polizaView.setIndex(index);
				listaPolizaView.add(polizaView);
				index++;
			}
		}
		return listaPolizaView;
	}
}
