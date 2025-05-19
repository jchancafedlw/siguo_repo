/**
* Resumen
* Objeto			: UnidadOperativaRepresentantesLegalesController.java
* Descripción		: Objeto Controller para el mantenimiento de Representantes Legales.
* Fecha de Creación	: 01/08/2016.
* PR de Creación	: OSINE_SFS-598.
* Autor				: Daniel Cuse
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* --------------------------------------------------------------------------------------------------- 
* 
*/
package gob.osinergmin.siguoweb.controller;

import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import gob.osinergmin.mdicommon.domain.dto.EmpresaContactoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.service.EmpresaContactoService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/representantesLegales")
public class UnidadOperativaRepresentantesLegalesController {
	
	private static final Logger log = LoggerFactory.getLogger(UnidadOperativaRepresentantesLegalesController.class);
    
	@Inject
	EmpresaContactoService empresaContactoService ;
	
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
	
	@Inject
    private MaestroColumnaService maestroColumnaService;
	
	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
	
	@RequestMapping(value = "/obtenerRepresentantesLegales", method = RequestMethod.GET)
	public  String obtenerRepresentantesLegales( Long idUnidadSupervisada,Model model, HttpSession sesion) {
		try{ 
			model.addAttribute("idUnidadSupervisada", idUnidadSupervisada);
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			model.addAttribute("listaTipoDocumento", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_DOCUMENTO, Constantes.APPLICACION));
			model.addAttribute("listaTipoRepresentante", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CONTACTO, Constantes.APPLICACION));
					
			ActividadViewDTO actividad=(ActividadViewDTO) sesion.getAttribute(Constantes.SESION_ACTIVIDAD);


			 List<PersonalModuloSeccionDTO> personalModuloList = null;
			 
			 Object obj = sesion.getAttribute("personalModuloList");
			 if (obj instanceof List) {
				 personalModuloList = (List<PersonalModuloSeccionDTO>) obj;
			 }
			 
			 
			if(actividad!=null && actividad.getCodigo()!=null){
				model.addAttribute("codigoActividadSesion", actividad.getCodigo());
			}			
			
			
			OrgaActiModuSeccFilter orgaActiModuSeccFilter = new OrgaActiModuSeccFilter();
			orgaActiModuSeccFilter.setIdActividad(actividad.getIdActividad());

			
		    List<OrgaActiModuSeccDTO> listaComponentes= orgaActiModuSeccService.listarModulosSeccion(orgaActiModuSeccFilter);
			
		    for (OrgaActiModuSeccDTO componente : listaComponentes) {
		        Long idModuloComp = componente.getIdModulo().getIdModulo();
		        Long idSeccionComp = componente.getIdSeccion().getIdSeccion();
		        String nomModuCom = componente.getIdModulo().getDescripcion();
		        String nomSeccCom = componente.getIdSeccion().getDescripcion();
		        
		        for (PersonalModuloSeccionDTO permiso : personalModuloList) {
		            Long idModuloPerm = permiso.getIdModulo();
		            Long idSeccionPerm = permiso.getIdSeccion();

		            if (idModuloComp.equals(idModuloPerm) && idSeccionComp.equals(idSeccionPerm)) {
		           
			            if(nomModuCom.equalsIgnoreCase("Datos de la Unidad Operativa")) {
			            	if(nomSeccCom.equalsIgnoreCase("Representantes Legales")) {
				             String tipoPermiso = permiso.getTipoPermiso(); // "R", "W", etc.
				 			 model.addAttribute("tipoPermiso", tipoPermiso);

			            	}
			            }
		            } 	
		        }
		    }
			
		} catch (Exception ex) {
			log.error("error en tiempo de ejecucion", ex);
		}
		
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_REPRESENTANTES_LEGALES;
	}
	
	@RequestMapping(value = "/listarRepresentantesLegales", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> listarDatosContacto( Long idUnidadSupervisada,int rows,  int page,
    														   String sidx,  String sort,  
    														   HttpSession session,  Model model) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaContactoDTO> listaDTO = new ArrayList<EmpresaContactoDTO>();

		try {
			log.info("Controlador: Entrando al listar.....");
			 // seteamos el tipo de contacto
			Long idTipoContacto = null;
	        List<MaestroColumnaDTO>  listTipoContacto = null; 
	        listTipoContacto = maestroColumnaServiceNeg.findByDominioAplicacionCodigo(Constantes.DOMINIO_TIPO_REPRESENTANTE, Constantes.APPLICACION,Constantes.REPRESENTANTE_LEGAL);
		
	        if((listTipoContacto != null) && (listTipoContacto.size()>0)){
			   for(MaestroColumnaDTO maestroColumnaDTO: listTipoContacto){
				   idTipoContacto = maestroColumnaDTO.getIdMaestroColumna();
			   }	   
		   }			
			
		    listaDTO= empresaContactoService.listarDatosContactoTipoRepresentante(idUnidadSupervisada, idTipoContacto);
		    
		 	Long contador = new Long(listaDTO.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			
			List<EmpresaContactoDTO> listaDTOPaginada = new ArrayList<EmpresaContactoDTO>();
			
			listaDTOPaginada = listaDTO.subList( indiceInicial, indiceFinal > listaDTO.size() ? listaDTO.size() : indiceFinal );
			
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
			    numeroFilas = numeroFilas + 1L;
			}
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaDTOPaginada);
			
		} catch (Exception e) {
			e.printStackTrace();
        }
        return map;
	}


	@RequestMapping(value = "/guardarReprentanteLegal", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarReprentanteLegal(EmpresaContactoDTO datosContactoDto, HttpServletRequest request,
															HttpSession session, Model model){
		Map<String, Object> retorno = new HashMap<String, Object>(); 
		log.info("Inicio guardarReprentanteLegal ");
		try{			
			if(datosContactoDto != null && datosContactoDto.getIdUnidadSupervisada() != null){	
			
				UsuarioDTO usuarioDTO = new UsuarioDTO();
				
		        usuarioDTO.setCodigo(Constantes.getUsuario(request));
		        usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
		        
		        EmpresaContactoDTO empresaDTO = new EmpresaContactoDTO();
		        empresaDTO.setApellidoMaterno(datosContactoDto.getApellidoMaterno());
		        empresaDTO.setApellidoPaterno(datosContactoDto.getApellidoPaterno());
		        empresaDTO.setNombre(datosContactoDto.getNombre());
		        
		        empresaDTO.setCorreoElectronico(datosContactoDto.getCorreoElectronico());
		        empresaDTO.setTelefonoPersonal(datosContactoDto.getTelefonoPersonal());
		        empresaDTO.setTelefonoContacto(datosContactoDto.getTelefonoContacto());
		        empresaDTO.setIdUnidadSupervisada(datosContactoDto.getIdUnidadSupervisada());
		        empresaDTO.setPrincipal(Constantes.ID_PRINCIPAL_DATO_CONTACTO);
		        empresaDTO.setNumeroDocIdentidad(datosContactoDto.getNumeroDocIdentidad());
		        
		        if(datosContactoDto.getIdTipoContacto() != null && datosContactoDto.getIdTipoContacto().getIdMaestroColumna() != null){
			        MaestroColumnaDTO tipoContacto = new MaestroColumnaDTO();
			        tipoContacto.setIdMaestroColumna(datosContactoDto.getIdTipoContacto().getIdMaestroColumna());
			        empresaDTO.setIdTipoContacto(tipoContacto);
			    }
		        
		        MaestroColumnaDTO tipoDocumento = new MaestroColumnaDTO();
		        tipoDocumento.setIdMaestroColumna(datosContactoDto.getTipoDocumentoIdentidad().getIdMaestroColumna());
		        empresaDTO.setTipoDocumentoIdentidad(tipoDocumento);
		    			        
			        // seteamos el tipo de contacto
			        List<MaestroColumnaDTO>  listTipoContacto = new ArrayList<MaestroColumnaDTO>(); 
			        listTipoContacto = maestroColumnaServiceNeg.findByDominioAplicacionCodigo(Constantes.DOMINIO_TIPO_REPRESENTANTE, Constantes.APPLICACION,Constantes.REPRESENTANTE_LEGAL);
			        
			    
			        
				   if((listTipoContacto != null) && (listTipoContacto.size() > Constantes.TAMANO_MINIMO)){
					   for(MaestroColumnaDTO maestroColumnaDTO: listTipoContacto){
						   empresaDTO.setTipoContacto(maestroColumnaDTO);
						  
					   }
				   }
			        
			   retorno= empresaContactoService.gabarEmpresaContacto(empresaDTO, usuarioDTO);
			}
			else{
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
	        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
				
	        	log.error("Error guardarReprentanteLegal - No se identificó la Unidad Supervisada.");
			}
			   log.info("Fin guardarReprentanteLegal ");
		}
		catch(Exception ex)
		{
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
			log.error("Error guardarReprentanteLegal ", ex);
		}
		
		return retorno;
	}
	
	@RequestMapping(value = "/editarReprentanteLegal", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object>editarReprentanteLegal(EmpresaContactoDTO datosContactoDto, HttpServletRequest request,
														HttpSession session, Model model){
		log.info("Inicio editarReprentanteLegal ");
		Map<String, Object> salida = new HashMap<String, Object>();
		try{
			if(datosContactoDto != null && datosContactoDto.getIdUnidadSupervisada() != null){
				UsuarioDTO usuarioDTO = new UsuarioDTO();
		        usuarioDTO.setCodigo(Constantes.getUsuario(request));
		        usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
				
		        EmpresaContactoDTO empresaDTO=new EmpresaContactoDTO();
		        empresaDTO.setIdEmpresaContacto(datosContactoDto.getIdEmpresaContacto());
		        empresaDTO.setIdUnidadSupervisada(datosContactoDto.getIdUnidadSupervisada());
		        empresaDTO.setApellidoMaterno(datosContactoDto.getApellidoMaterno());
		        empresaDTO.setApellidoPaterno(datosContactoDto.getApellidoPaterno());
		        empresaDTO.setNombre(datosContactoDto.getNombre());
		        empresaDTO.setCargo(datosContactoDto.getCargo());
		        empresaDTO.setCorreoElectronico(datosContactoDto.getCorreoElectronico());
		        empresaDTO.setTelefonoPersonal(datosContactoDto.getTelefonoPersonal());
		        empresaDTO.setTelefonoContacto(datosContactoDto.getTelefonoContacto());
		        empresaDTO.setPrincipal(Constantes.ID_PRINCIPAL_DATO_CONTACTO);
		        empresaDTO.setNumeroDocIdentidad(datosContactoDto.getNumeroDocIdentidad());
		        
		        MaestroColumnaDTO tipoDocumento = new MaestroColumnaDTO();
		        tipoDocumento.setIdMaestroColumna(datosContactoDto.getTipoDocumentoIdentidad().getIdMaestroColumna());
		        empresaDTO.setTipoDocumentoIdentidad(tipoDocumento);
		        
		        if(datosContactoDto.getIdTipoContacto() != null && datosContactoDto.getIdTipoContacto().getIdMaestroColumna() != null){
		        MaestroColumnaDTO tipoContacto = new MaestroColumnaDTO();
		        tipoContacto.setIdMaestroColumna(datosContactoDto.getIdTipoContacto().getIdMaestroColumna());
		        empresaDTO.setIdTipoContacto(tipoContacto);
		        }
		        // seteamos el tipo de contacto
		        List<MaestroColumnaDTO>  listTipoContacto = new ArrayList<MaestroColumnaDTO>(); 
		        listTipoContacto = maestroColumnaServiceNeg.findByDominioAplicacionCodigo(Constantes.DOMINIO_TIPO_REPRESENTANTE, Constantes.APPLICACION,Constantes.REPRESENTANTE_LEGAL);
		        
			   if((listTipoContacto != null) && (listTipoContacto.size() > Constantes.TAMANO_MINIMO)){
				   for(MaestroColumnaDTO maestroColumnaDTO: listTipoContacto){
					   empresaDTO.setTipoContacto(maestroColumnaDTO);
					   log.info("listTipoContacto"+maestroColumnaDTO.getIdMaestroColumna());
				   }
			   }
		        
		        salida= empresaContactoService.actualizarEmpresaContacto(empresaDTO, usuarioDTO);
			}
			else{
				salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
				salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
				
	        	log.error("Error guardarReprentanteLegal - No se identificó la Unidad Supervisada.");
			}
	     log.info("Fin editarReprentanteLegal ");
		}
		catch(Exception ex)
		{
			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
			log.error("Error editarReprentanteLegal ", ex);
		}
		
		return salida;
	}

	@RequestMapping(value = "/eliminarReprentanteLegal", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object>eliminarReprentanteLegal(Long idEmpresaContacto, HttpServletRequest request,
														HttpSession session, Model model){
		log.info("Inicio eliminarReprentanteLegal ");	
		Map<String, Object> salida = new HashMap<String, Object>();
		try{
			if (idEmpresaContacto !=null){
				EmpresaContactoDTO empresaContacto = new EmpresaContactoDTO();
				
				UsuarioDTO usuarioDTO = new UsuarioDTO();
		        usuarioDTO.setCodigo(Constantes.getUsuario(request));
		        usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
		        empresaContacto.setIdEmpresaContacto(idEmpresaContacto);
		        salida= empresaContactoService.eliminarEmpresaContacto(empresaContacto, usuarioDTO);
			}
		    else{
		    	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
				salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
				log.error("Error eliminarReprentanteLegal - Identificador de Empresa Constacto no valido.");
		    }
		        
	    log.info("Fin eliminarReprentanteLegal ");	    
		}
		catch(Exception ex)
		{
			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
			log.error("Error eliminarReprentanteLegal ", ex);
		}
		
		return salida;
	}
}
