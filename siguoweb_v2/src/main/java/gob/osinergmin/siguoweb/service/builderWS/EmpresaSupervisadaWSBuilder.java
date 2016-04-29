package gob.osinergmin.siguoweb.service.builderWS;

import java.util.ArrayList;
import java.util.List;
import org.springframework.util.CollectionUtils;

import gob.osinergmin.mdicommon.domain.dto.EmpresaCompletaDTO;
import gob.osinergmin.mdicommon.domain.dto.EmpresaSupDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaCompletaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSunatViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.util_old.Constantes;

/**
 * Convertidor de EmpresaSupDTO a EmpresaSupViewDTO y viceversa
 * @author Erick Ortiz
 *
 */
public class EmpresaSupervisadaWSBuilder {
	
	/**
	 * Convierte de EmpresaSupDTO a EmpresaSupViewDTO
	 * @param empresaSupDTO Empresa a convertir 
	 * @return Empresa convertida
	 */
	public static EmpresaSupViewDTO getEmpresaSupervisadaBO(EmpresaSupDTO empresaSupDTO){
		EmpresaSupViewDTO empresaView = null;			
		if(empresaSupDTO!=null){
			empresaView = new EmpresaSupViewDTO();
			empresaView.setIdEmpresaSupervisada(empresaSupDTO.getIdEmpresaSupervisada());
			empresaView.setRazonSocial(empresaSupDTO.getRazonSocial());
			empresaView.setNroIdentificacion(empresaSupDTO.getNroIdentificacion());
			empresaView.setNombreComercial(empresaSupDTO.getNombreComercial());
			empresaView.setApellidoPaterno(empresaSupDTO.getApellidoPaterno());
			empresaView.setApellidoMaterno(empresaSupDTO.getApellidoMaterno());
			empresaView.setTelefono(empresaSupDTO.getTelefono());
			empresaView.setNombre(empresaSupDTO.getNombre());
			empresaView.setCiiuPrincipal(MaestroColumnaWSBuilder.getMaestroColumnaBO(empresaSupDTO.getCiiuPrincipal()));
			empresaView.setFlagBandera(empresaSupDTO.getFlagBandera());
			empresaView.setTipoDocumentoIdentidad(MaestroColumnaWSBuilder.getMaestroColumnaBO(empresaSupDTO.getTipoDocumentoIdentidad()));
			empresaView.setNaturaleza(empresaSupDTO.getNaturaleza());
			if(Constantes.CODIGO_CORTO_PERSONA_NATURAL.equals(empresaSupDTO.getNaturaleza())){
				empresaView.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_NATURAL);
			}else{
				empresaView.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_JURIDICA);
			}			
			empresaView.setOrigenInformacion(empresaSupDTO.getOrigenInformacion());
			empresaView.setCodigoEmpresa(empresaSupDTO.getCodigoEmpresa());
			empresaView.setRuc(empresaSupDTO.getRuc());
			empresaView.setUtm(empresaSupDTO.getUtm());
			empresaView.setNombreCorto(empresaSupDTO.getNombreCorto());
			empresaView.setEstado(empresaSupDTO.getEstado());
			
			empresaView.setFechaCreacion(empresaSupDTO.getFechaCreacion());
			empresaView.setUsuarioCreacion(empresaSupDTO.getUsuarioCreacion());
		}
		return empresaView;
	}
	
	/**
	 * Convierte lista EmpresaSupDTO a lista EmpresaSupViewDTO 
	 * @param listaEmpresaSupDTO lista Empresa a convertir
	 * @return lista Empresa convertida
	 */
	public static List<EmpresaSupViewDTO> getListEmpresaSupervisadaBO(List<EmpresaSupDTO> listaEmpresaSupDTO){
		List<EmpresaSupViewDTO> listaEmpresaView = null;
		if(!CollectionUtils.isEmpty(listaEmpresaSupDTO)){			
			listaEmpresaView = new ArrayList<EmpresaSupViewDTO>();
			EmpresaSupViewDTO empresaView = null;
			int index = 0;
			for(EmpresaSupDTO empresaDto : listaEmpresaSupDTO){
				if(Constantes.CONSTANTE_BOOLEANO_TRUE.equals(empresaDto.getEstado())){
					empresaView = getEmpresaSupervisadaBO(empresaDto);
					empresaView.setIndex(index);
					listaEmpresaView.add(empresaView);				
					index++;
				}				
			}
		}
		return listaEmpresaView;
	}	
	
	/**
	 * Convierte objeto de EmpresaCompletaDTO a EmpresaCompletaViewDTO
	 * @param empresaCompletaDto EmpresaCompletaDTO a convertir
	 * @return EmpresaCompletaViewDTO convertido
	 */
	public static EmpresaCompletaViewDTO getEmpresaCompletaViewBO(EmpresaCompletaDTO empresaCompletaDto){
		EmpresaCompletaViewDTO empresaCompletaView = null;
		if(empresaCompletaDto!=null){
			empresaCompletaView = new EmpresaCompletaViewDTO();
			//convertimos de dto a view
			EmpresaSupViewDTO empresaView = getEmpresaSupervisadaBO(empresaCompletaDto.getEmpresa());
			List<EmpresaContactoViewDTO> listaRepresentantesView = EmpresaContactoWSBuilder.getListaEmpresaContactoBO(empresaCompletaDto.getListaRepresentantes());
			List<DireccionEmpSupViewDTO> listaDireccionesView = DireccionEmpSupWSBuilder.getListaDireccionEmpSupBO(empresaCompletaDto.getListaDirecciones());							
			empresaCompletaView.setEmpresa(empresaView);
			empresaCompletaView.setListaRepresentantes(listaRepresentantesView);
			empresaCompletaView.setListaDirecciones(listaDireccionesView);
		}
		return empresaCompletaView;
	}
	
	/**
	 * Convierte de EmpresaSupViewDTO a EmpresaSupDTO
	 * @param empresaSupView EmpresaSupViewDTO a convertir
	 * @return EmpresaSupDTO convertido
	 */
	public static EmpresaSupDTO getEmpresaSupervisadaDTO(EmpresaSupViewDTO empresaSupView){
		EmpresaSupDTO empresaDto = null;			
		if(empresaSupView!=null){
			empresaDto = new EmpresaSupDTO();
			empresaDto.setIdEmpresaSupervisada(empresaSupView.getIdEmpresaSupervisada());
			empresaDto.setRazonSocial(empresaSupView.getRazonSocial());
			empresaDto.setNroIdentificacion(empresaSupView.getNroIdentificacion());
			empresaDto.setNombreComercial(empresaSupView.getNombreComercial());
			empresaDto.setApellidoPaterno(empresaSupView.getApellidoPaterno());
			empresaDto.setApellidoMaterno(empresaSupView.getApellidoMaterno());
			empresaDto.setTelefono(empresaSupView.getTelefono());
			empresaDto.setNombre(empresaSupView.getNombre());
			empresaDto.setCiiuPrincipal(MaestroColumnaWSBuilder.getMaestroColumnaDTO(empresaSupView.getCiiuPrincipal()));
			empresaDto.setFlagBandera(empresaSupView.getFlagBandera());
			empresaDto.setTipoDocumentoIdentidad(MaestroColumnaWSBuilder.getMaestroColumnaDTO(empresaSupView.getTipoDocumentoIdentidad()));
			empresaDto.setNaturaleza(empresaSupView.getNaturaleza());
			empresaDto.setOrigenInformacion(empresaSupView.getOrigenInformacion());
			empresaDto.setCodigoEmpresa(empresaSupView.getCodigoEmpresa());
			empresaDto.setRuc(empresaSupView.getRuc());
			empresaDto.setUtm(empresaSupView.getUtm());
			empresaDto.setNombreCorto(empresaSupView.getNombreCorto());
			empresaDto.setEstado(empresaSupView.getEstado());					
		}
		return empresaDto;
	}
	
	/**
	 * Convierte de EmpresaSupViewDTO a EmpresaSunatViewDTO
	 * @param empresaView EmpresaSupViewDTO a convertir
	 * @return EmpresaSunatViewDTO convertida
	 */
	public static EmpresaSunatViewDTO getEmpresaSunatViewDTO(EmpresaSupViewDTO empresaView, String direccionDomicilioFiscal){
		EmpresaSunatViewDTO empresaSunatView = null;
		if(empresaView!=null){
			empresaSunatView = new EmpresaSunatViewDTO();
			empresaSunatView.setNroRUC(empresaView.getNroIdentificacion()!=null?empresaView.getNroIdentificacion():"");
			empresaSunatView.setTipoContribuyente(empresaView.getTipoContribuyente()!=null?empresaView.getTipoContribuyente():"");
			empresaSunatView.setNombreCompletoRazonSocial(empresaView.getRazonSocialYNombreCompleto()!=null?empresaView.getRazonSocialYNombreCompleto():"");
			empresaSunatView.setFechaInscripcion(empresaView.getFechaInscripcion()!=null?empresaView.getFechaInscripcion(): "");
			empresaSunatView.setFechaInicioActividades(empresaView.getFechaInicioActividades()!=null?empresaView.getFechaInicioActividades():"");
			empresaSunatView.setCondicionContribuyente(empresaView.getCondicionContribuyente()!=null?empresaView.getCondicionContribuyente():"");
			empresaSunatView.setDireccionDomicilioFiscal(direccionDomicilioFiscal!=null?direccionDomicilioFiscal:"");
		}
		return empresaSunatView;		
	}
	
	
	/**
	 * Convierte de EmpresaCompletaViewDTO a EmpresaCompletaDTO
	 * @param empresaCompletaView EmpresaCompletaViewDTO a convertir
	 * @return EmpresaCompletaDTO convertida
	 */
	public static EmpresaCompletaDTO getEmpresaCompletaDTO(EmpresaCompletaViewDTO empresaCompletaView){
		EmpresaCompletaDTO empresaCompletaDto = null;
		if(empresaCompletaView!=null){
			empresaCompletaDto = new EmpresaCompletaDTO();
			empresaCompletaDto.setEmpresa(getEmpresaSupervisadaDTO(empresaCompletaView.getEmpresa()));
			empresaCompletaDto.setListaDirecciones(DireccionEmpSupWSBuilder.getListaDireccionEmpSupDTO(empresaCompletaView.getListaDirecciones()));
			empresaCompletaDto.setListaRepresentantes(EmpresaContactoWSBuilder.getListaEmpresContactoDTO(empresaCompletaView.getListaRepresentantes()));
		}
		return empresaCompletaDto;
	}
	
	
	
	
}
