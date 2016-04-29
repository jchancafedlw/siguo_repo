package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.EmpresaContactoDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

/**
 * Convierte de EmpresaContactoDTO a EmpresaContactoViewDTO y viceversa
 * @author eortiz
 *
 */
public class EmpresaContactoWSBuilder {
	/**
	 * convierte de EmpresaContactoDTO a EmpresaContactoViewDTO
	 * @param empresaContactoDto EmpresaContactoDTO a convertir
	 * @return EmpresaContactoViewDTO convertido
	 */
	public static EmpresaContactoViewDTO getEmpresaContactoBO(EmpresaContactoDTO empresaContactoDto){
		EmpresaContactoViewDTO empresaContactoView = null;
		if(empresaContactoDto!=null){
			empresaContactoView = new EmpresaContactoViewDTO();
			empresaContactoView.setIdEmpresaContacto(empresaContactoDto.getIdEmpresaContacto());
			empresaContactoView.setNumeroDocIdentidad(empresaContactoDto.getNumeroDocIdentidad());
			empresaContactoView.setNombre(empresaContactoDto.getNombre());
			empresaContactoView.setApellidoPaterno(empresaContactoDto.getApellidoPaterno());
			empresaContactoView.setTelefonoPersonal(empresaContactoDto.getTelefonoPersonal());
			empresaContactoView.setTelefonoContacto(empresaContactoDto.getTelefonoContacto());
			empresaContactoView.setNacionalidadContacto(MaestroColumnaWSBuilder.getMaestroColumnaBO(empresaContactoDto.getNacionalidadContacto()));			
			empresaContactoView.setApellidoMaterno(empresaContactoDto.getApellidoMaterno());
			empresaContactoView.setCorreoElectronico(empresaContactoDto.getCorreoElectronico());
			empresaContactoView.setCargo(empresaContactoDto.getCargo());
			empresaContactoView.setTelefonoVivienda(empresaContactoDto.getTelefonoVivienda());
			empresaContactoView.setIdTipoDireccionEmpresa(empresaContactoDto.getIdTipoDireccionEmpresa());
			empresaContactoView.setPrincipal(empresaContactoDto.getPrincipal());
			//empresaContactoView.setTelefono(empresaContactoDto.getTelefono());
			empresaContactoView.setCelular(empresaContactoDto.getCelular());
			empresaContactoView.setNacionalidad(empresaContactoDto.getNacionalidad());
			empresaContactoView.setEstado(empresaContactoDto.getEstado());
			empresaContactoView.setTipoDocumentoIdentidad(MaestroColumnaWSBuilder.getMaestroColumnaBO(empresaContactoDto.getTipoDocumentoIdentidad()));
			empresaContactoView.setTipoContacto(MaestroColumnaWSBuilder.getMaestroColumnaBO(empresaContactoDto.getTipoContacto()));
			empresaContactoView.setIdEmpresaSupervisora(empresaContactoDto.getIdEmpresaSupervisora());
			empresaContactoView.setIdUnidadSupervisada(empresaContactoDto.getIdUnidadSupervisada());
			empresaContactoView.setIdSupervisoraEmpresa(empresaContactoDto.getIdSupervisoraEmpresa());
			empresaContactoView.setIdLocador(empresaContactoDto.getIdLocador());
			empresaContactoView.setIdEmpresaSupervisada(empresaContactoDto.getIdEmpresaSupervisada());
			
			empresaContactoView.setNombreCompleto(empresaContactoDto.getNombreCompleto());
			empresaContactoView.setOrigenInformacion(empresaContactoDto.getOrigenInformacion());

			empresaContactoView.setFechaCreacion(empresaContactoDto.getFechaCreacion());
			empresaContactoView.setUsuarioCreacion(empresaContactoDto.getUsuarioCreacion());
			
		}		
		return empresaContactoView;
	}
	
	/**
	 * Convierte lista de EmpresaContactoDTO a lista de EmpresaContactoViewDTO
	 * @param listaEmpresContactoDto lista de EmpresaContactoDTO a convertir
	 * @return lista de EmpresaContactoViewDTO convertida
	 */
	public static List<EmpresaContactoViewDTO> getListaEmpresaContactoBO(List<EmpresaContactoDTO> listaEmpresContactoDto){
		List<EmpresaContactoViewDTO> listaEmpresaContactoView = null;
		if(!CollectionUtils.isEmpty(listaEmpresContactoDto)){
			listaEmpresaContactoView = new ArrayList<EmpresaContactoViewDTO>();
			int index = 0;
			EmpresaContactoViewDTO contactoView = null;
			for(EmpresaContactoDTO empresaContactoDto : listaEmpresContactoDto){
				if(Constantes.CONSTANTE_BOOLEANO_TRUE.equals(empresaContactoDto.getEstado())){
					contactoView = getEmpresaContactoBO(empresaContactoDto);
					contactoView.setIndex(index);
					listaEmpresaContactoView.add(contactoView);
					index++;
				}				
			}
		}
		return listaEmpresaContactoView;
	}
	
	/**
	 * convierte de EmpresaContactoViewDTO a EmpresaContactoDTO 
	 * @param contactoView EmpresaContactoViewDTO a convertir
	 * @return EmpresaContactoDTO convertida
	 */
	public static EmpresaContactoDTO getEmpresContactoDTO(EmpresaContactoViewDTO contactoView){
		EmpresaContactoDTO contactoDto = null;
		if(contactoView!=null){
			contactoDto = new EmpresaContactoDTO();
			contactoDto.setIdEmpresaContacto(contactoView.getIdEmpresaContacto());
			contactoDto.setNumeroDocIdentidad(contactoView.getNumeroDocIdentidad());
			contactoDto.setNombre(contactoView.getNombre());
			contactoDto.setApellidoPaterno(contactoView.getApellidoPaterno());			
			contactoDto.setTelefonoPersonal(contactoView.getTelefonoPersonal());
			contactoDto.setTelefonoContacto(contactoView.getTelefonoContacto());
			contactoDto.setNacionalidadContacto(MaestroColumnaWSBuilder.getMaestroColumnaDTO(contactoView.getNacionalidadContacto()));
			contactoDto.setApellidoMaterno(contactoView.getApellidoMaterno());
			contactoDto.setCorreoElectronico(contactoView.getCorreoElectronico());
			contactoDto.setCargo(contactoView.getCargo());
			contactoDto.setTelefonoVivienda(contactoView.getTelefonoVivienda());
			contactoDto.setIdTipoDireccionEmpresa(contactoView.getIdTipoDireccionEmpresa());
			contactoDto.setPrincipal(contactoView.getPrincipal());
			//contactoDto.setTelefono(contactoView.getTelefono());
			contactoDto.setCelular(contactoView.getCelular());
			contactoDto.setNacionalidad(contactoView.getNacionalidad());
			contactoDto.setEstado(contactoView.getEstado());
			contactoDto.setTipoDocumentoIdentidad(MaestroColumnaWSBuilder.getMaestroColumnaDTO(contactoView.getTipoDocumentoIdentidad()));
			contactoDto.setTipoContacto(MaestroColumnaWSBuilder.getMaestroColumnaDTO(contactoView.getTipoContacto()));
			contactoDto.setIdEmpresaSupervisora(contactoView.getIdEmpresaSupervisora());
			contactoDto.setIdUnidadSupervisada(contactoView.getIdUnidadSupervisada());
			contactoDto.setIdSupervisoraEmpresa(contactoView.getIdSupervisoraEmpresa());
			contactoDto.setIdLocador(contactoView.getIdLocador());
			contactoDto.setIdEmpresaSupervisada(contactoView.getIdEmpresaSupervisada());	
			
			contactoDto.setNombreCompleto(contactoView.getNombreCompleto());
			contactoDto.setOrigenInformacion(contactoView.getOrigenInformacion());
		}
		return contactoDto;
	}
	
	/**
	 * Convierte lista de EmpresaContactoViewDTO a lista de EmpresaContactoDTO
	 * @param listaContactoView lista de EmpresaContactoViewDTO a convertir
	 * @return lista de EmpresaContactoDTO convertida
	 */
	public static List<EmpresaContactoDTO> getListaEmpresContactoDTO(List<EmpresaContactoViewDTO> listaContactoView){
		List<EmpresaContactoDTO> listaContactoDto = null;
		if(!CollectionUtils.isEmpty(listaContactoView)){
			listaContactoDto = new ArrayList<EmpresaContactoDTO>();
			for(EmpresaContactoViewDTO contactoview : listaContactoView){
				listaContactoDto.add(getEmpresContactoDTO(contactoview));
			}
		}
		return listaContactoDto;		
	}
}
