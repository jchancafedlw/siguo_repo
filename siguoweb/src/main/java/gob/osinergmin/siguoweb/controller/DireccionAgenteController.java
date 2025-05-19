/*
* Resumen		
* Objeto			: DireccionAgenteController.java
* Descripción		: Clase Controller DireccionAgenteController
* Fecha de Creación	: 16/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS9
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.controller;
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DireccionUnidadSupervisadaFilter;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.service.DireccionUnidadSupervisadaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/direccionAgente")
public class DireccionAgenteController {
	
	private static final Logger log = LoggerFactory.getLogger(DireccionAgenteController.class);
	
	@Inject
	MaestroColumnaService maestroColumnaService;
	
	@Inject
	private DireccionUnidadSupervisadaService direccionUnidadSupervisadaService; 
	
	@Inject
	private UbigeoService ubigeoService;
	
	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
	
	@Value("${key.api.google.maps}")
	private String KEY_API_GOOGLE_MAPS;
	
	@RequestMapping(value = "/abrirDireccionAgente", method = RequestMethod.GET)
	public String abrirDireccionAgente(Long idUnidadSupervisada, Model model, HttpSession sesion) {				
		log.info("procesando GET para RequestMapping /abrirDireccionAgente");
		try {			
			model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));
			model.addAttribute(Constantes.SESION_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_UNIDAD_SUPERVISADA));			
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD));
			model.addAttribute(Constantes.SESION_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ACTIVIDAD));
			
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
			            	if(nomSeccCom.equalsIgnoreCase("Dirección del Agente")) {
				             String tipoPermiso = permiso.getTipoPermiso(); // "R", "W", etc.
				 			 model.addAttribute("tipoPermiso", tipoPermiso);

			            	}
			            }
		            } 	
		        }
		    }
		    
		    
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_DIRECCION_AGENTE;
	}
	
	@RequestMapping(value = "/abrirMantenimientoDireccionAgente", method = RequestMethod.GET)
	public String abrirMantenimientoDireccionAgente(DireccionUnidadSupervisadaFilter filtro, String accion, Model model, HttpSession sesion){
		log.info("procesando GET para RequestMapping /abrirMantenimientoDireccionAgente");
		try {
			List<DireccionUnidadSupervisadaDTO> listaDireccion=new ArrayList<DireccionUnidadSupervisadaDTO>();
			List<CoordenadaDTO> listaCoordenada=new ArrayList<CoordenadaDTO>();
			List<PuntoDTO> listaPunto=new ArrayList<PuntoDTO>();
			List<MaestroColumnaViewDTO> listaTipoVia = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_VIA);
			List<MaestroColumnaViewDTO> listaTipoDireccion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_DIRECCION);
			List<MaestroColumnaViewDTO> listaTipoCoordenada = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_COORDENADA);
			List<DepartamentoViewDTO> listaDepartamento = ubigeoService.obtenerDepartamentos();	
			DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO=new DireccionUnidadSupervisadaDTO();
			CoordenadaDTO coordenadaDTO=new CoordenadaDTO();
			PuntoDTO puntoDTO=new PuntoDTO();
			
            if(filtro!=null && filtro.getIdDirccionUnidadSuprvisada()!=null){
				listaDireccion=direccionUnidadSupervisadaService.findDireccionUnidadSupervisada(filtro);
				if(listaDireccion!=null && listaDireccion.size()!=0){
					direccionUnidadSupervisadaDTO=listaDireccion.get(0);
					listaCoordenada=direccionUnidadSupervisadaDTO.getListaCoordenadas();
					if(listaCoordenada!=null && listaCoordenada.size()!=0){
						coordenadaDTO=listaCoordenada.get(0);
						listaPunto=coordenadaDTO.getListaPuntos();
						if(listaPunto!=null && listaPunto.size()!=0){
							puntoDTO=listaPunto.get(0);
						}
					}
				}
            }
			
			model.addAttribute("listaDepartamentosDU", listaDepartamento);
			model.addAttribute("direccionAgente", direccionUnidadSupervisadaDTO);
			model.addAttribute("coordenadaAgente", coordenadaDTO);
			model.addAttribute("puntoAgente", puntoDTO);
            model.addAttribute("listaTipoVia", listaTipoVia);
            model.addAttribute("listaTipoDireccion", listaTipoDireccion);
            model.addAttribute("listaTipoCoordenada", listaTipoCoordenada);
			model.addAttribute("accionDireccionUnidadSupervisada", accion);
			model.addAttribute("keyApiGoogleMaps", KEY_API_GOOGLE_MAPS);
        	model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_DIRECCION_AGENTE;
	}
	
	@RequestMapping(value = "/listarDireccionAgente", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarDireccionAgente(DireccionUnidadSupervisadaFilter filtro, int rows, int page, HttpSession session,HttpServletRequest request) {
		log.info("procesando POST para RequestMapping /listarDireccionAgente");
    	Map<String, Object> retorno = new HashMap<String, Object>();    	
		try {
			log.info("procesando POST para RequestMapping de /listarDireccionAgente");			
			List<DireccionUnidadSupervisadaDTO> listaDireccionAgente = new ArrayList<DireccionUnidadSupervisadaDTO>();
			listaDireccionAgente = direccionUnidadSupervisadaService.findDireccionUnidadSupervisada(filtro);
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaDireccionAgente!=null && listaDireccionAgente.size()!=0)
				contador = (long)listaDireccionAgente.size();
			
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<DireccionUnidadSupervisadaDTO> listaDireccionAgentePaginada = listaDireccionAgente.subList(indiceInicial > listaDireccionAgente.size() ? listaDireccionAgente.size() : indiceInicial, indiceFinal > listaDireccionAgente.size() ? listaDireccionAgente.size() : indiceFinal);
			
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaDireccionAgentePaginada);
		} catch (Exception e) {
			log.error("error ", e);
	    }
	    return retorno;
	}
	
	@RequestMapping(value = "/eliminarDireccionAgente", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> eliminarDireccionAgente(Long idDirccionUnidadSuprvisada, HttpServletRequest request, HttpSession session, Model model){
		log.info("procesando POST para RequestMapping /eliminarDireccionAgente");
        Map<String, Object> retorno = new HashMap<String, Object>();
        boolean valor=false;
		try{
			UsuarioDTO usuarioDTO=new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
                        
        	valor=direccionUnidadSupervisadaService.eliminarDireccionUnidadSupervisadaAll(idDirccionUnidadSuprvisada, usuarioDTO);
        	if(valor){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
            } else {
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            }	
		}catch(Exception e){
			log.error("Error en eliminarDireccionAgente ",e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
		}
		return retorno;
	}
	
	@RequestMapping(value = "/actualizarDireccionUnidadSupervisada", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> actualizarDireccionUnidadSupervisada(String accion, DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO, HttpServletRequest request, HttpSession session, Model model){
		log.info("procesando POST para RequestMapping /actualizarDireccionUnidadSupervisada");
        Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			UsuarioDTO usuarioDTO=new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            List<DireccionUnidadSupervisadaDTO> listaTipoDirec = new ArrayList<DireccionUnidadSupervisadaDTO>();
            DireccionUnidadSupervisadaFilter filtroTipoDirec = new DireccionUnidadSupervisadaFilter();
            filtroTipoDirec.setIdUnidadSupervisada(direccionUnidadSupervisadaDTO.getIdUnidadSupervisada());
            filtroTipoDirec.setIdTipoDireccion(direccionUnidadSupervisadaDTO.getIdTipoDireccion().getIdMaestroColumna());
            log.info("getIdUnidadSupervisada"+filtroTipoDirec.getIdUnidadSupervisada());
        	log.info("getIdTipoDireccion"+ filtroTipoDirec.getIdTipoDireccion());
            listaTipoDirec = direccionUnidadSupervisadaService.findDireccionUnidadSupervisada(filtroTipoDirec);

        	log.info("listaTipoDirec.size"+listaTipoDirec.size());
        	
        		
            if(accion.equals(Constantes.ACCION_NUEVO)){
            	//insert Direccion
            	if(listaTipoDirec.size()<1){
            	direccionUnidadSupervisadaDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
            	direccionUnidadSupervisadaDTO=direccionUnidadSupervisadaService.actualizarDireccionUnidadSupervisadaAll(accion, direccionUnidadSupervisadaDTO, usuarioDTO);
            	retorno.put("direccionAgente", direccionUnidadSupervisadaDTO);
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
            	}else{
                retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);
                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_DIRECCION_AGENTE);	
                }
            } else { 
            	//update Direccion
            	DireccionUnidadSupervisadaFilter filtro=new DireccionUnidadSupervisadaFilter();
            	filtro.setIdDirccionUnidadSuprvisada(direccionUnidadSupervisadaDTO.getIdDirccionUnidadSuprvisada());
            	List<DireccionUnidadSupervisadaDTO> direccionList=direccionUnidadSupervisadaService.findDireccionUnidadSupervisada(filtro);
	            	if(direccionList!=null && direccionList.size()!=0){
	            		DireccionUnidadSupervisadaDTO direccionDTO=direccionList.get(0);            		
	            		direccionUnidadSupervisadaDTO=direccionUnidadSupervisadaService.actualizarDireccionUnidadSupervisadaAll(accion, getActualizarDireccionAgente(direccionDTO, direccionUnidadSupervisadaDTO), usuarioDTO);
	                	retorno.put("direccionAgente", direccionUnidadSupervisadaDTO);
	    	 			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	    	 			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
	            	}
                }
           
		}catch(Exception e){
			log.error("Error en actualizarDireccionUnidadSupervisada ", e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            if(accion.equals(Constantes.ACCION_NUEVO)){
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            } else {
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            }
		}
		return retorno;
	}
	
	public DireccionUnidadSupervisadaDTO getActualizarDireccionAgente(DireccionUnidadSupervisadaDTO direccionDTO, DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO){
		MaestroColumnaDTO tipoDireccionDTO=new MaestroColumnaDTO();
		MaestroColumnaDTO tipoViaDTO=new MaestroColumnaDTO();
		MaestroColumnaDTO tipoCoordenadaDTO=new MaestroColumnaDTO();
		UbigeoDTO departamento=new UbigeoDTO();
		UbigeoDTO provincia=new UbigeoDTO();
		UbigeoDTO distrito=new UbigeoDTO();
		boolean existeCoordenada=false;
		boolean existePunto=false;
		
		if(direccionDTO!=null){
			direccionDTO.setDescripcionVia(direccionUnidadSupervisadaDTO.getDescripcionVia());
			direccionDTO.setNumeroVia(direccionUnidadSupervisadaDTO.getNumeroVia());
			direccionDTO.setInterior(direccionUnidadSupervisadaDTO.getInterior());
			direccionDTO.setManzana(direccionUnidadSupervisadaDTO.getManzana());
			direccionDTO.setLote(direccionUnidadSupervisadaDTO.getLote());
			direccionDTO.setKilometro(direccionUnidadSupervisadaDTO.getKilometro());
			direccionDTO.setBlockChallet(direccionUnidadSupervisadaDTO.getBlockChallet());
			direccionDTO.setEtapa(direccionUnidadSupervisadaDTO.getEtapa());
			direccionDTO.setNumeroDepartamento(direccionUnidadSupervisadaDTO.getNumeroDepartamento());
			direccionDTO.setUrbanizacion(direccionUnidadSupervisadaDTO.getUrbanizacion());
			direccionDTO.setDireccionCompleta(direccionUnidadSupervisadaDTO.getDireccionCompleta());
			direccionDTO.setReferencia(direccionUnidadSupervisadaDTO.getReferencia());
			direccionDTO.setTelefono1(direccionUnidadSupervisadaDTO.getTelefono1());
			direccionDTO.setTelefono2(direccionUnidadSupervisadaDTO.getTelefono2());
			direccionDTO.setTelefono3(direccionUnidadSupervisadaDTO.getTelefono3());
			direccionDTO.setFax(direccionUnidadSupervisadaDTO.getFax());
			direccionDTO.setCorreoElectronico(direccionUnidadSupervisadaDTO.getCorreoElectronico());
			
			if(direccionUnidadSupervisadaDTO.getIdTipoDireccion()!=null && direccionUnidadSupervisadaDTO.getIdTipoDireccion().getIdMaestroColumna()!=null){
				tipoDireccionDTO.setIdMaestroColumna(direccionUnidadSupervisadaDTO.getIdTipoDireccion().getIdMaestroColumna());
				direccionDTO.setIdTipoDireccion(tipoDireccionDTO);
			}
			if(direccionUnidadSupervisadaDTO.getDepartamento()!=null && direccionUnidadSupervisadaDTO.getDepartamento().getIdDepartamento()!=null){
				departamento.setIdDepartamento(direccionUnidadSupervisadaDTO.getDepartamento().getIdDepartamento());
				direccionDTO.setDepartamento(departamento);
			}
			if(direccionUnidadSupervisadaDTO.getProvincia()!=null && direccionUnidadSupervisadaDTO.getProvincia().getIdProvincia()!=null){
				provincia.setIdProvincia(direccionUnidadSupervisadaDTO.getProvincia().getIdProvincia());
				direccionDTO.setProvincia(provincia);
			}
			if(direccionUnidadSupervisadaDTO.getDistrito()!=null && direccionUnidadSupervisadaDTO.getDistrito().getIdDistrito()!=null){
				distrito.setIdDistrito(direccionUnidadSupervisadaDTO.getDistrito().getIdDistrito());
				direccionDTO.setDistrito(distrito);
			}
			if(direccionUnidadSupervisadaDTO.getIdTipoVia()!=null && direccionUnidadSupervisadaDTO.getIdTipoVia().getIdMaestroColumna()!=null){
				tipoViaDTO.setIdMaestroColumna(direccionUnidadSupervisadaDTO.getIdTipoVia().getIdMaestroColumna());
				direccionDTO.setIdTipoVia(tipoViaDTO);
			}
			
			if(direccionDTO.getListaCoordenadas()!=null && direccionUnidadSupervisadaDTO.getListaCoordenadas()!=null){			
				for(CoordenadaDTO coordenadaNuevaDTO : direccionUnidadSupervisadaDTO.getListaCoordenadas()){
					List<CoordenadaDTO> coordenadaNuevaList=new ArrayList<CoordenadaDTO>();
					for(CoordenadaDTO coordenadaDTO : direccionDTO.getListaCoordenadas()){
						if(coordenadaNuevaDTO.getIdCoordenada()!=null && coordenadaDTO.getIdCoordenada().toString().equals(coordenadaNuevaDTO.getIdCoordenada().toString())){
							if(coordenadaNuevaDTO.getTipoCoordenada()!=null && coordenadaNuevaDTO.getTipoCoordenada().getIdMaestroColumna()!=null){
								tipoCoordenadaDTO.setIdMaestroColumna(coordenadaNuevaDTO.getTipoCoordenada().getIdMaestroColumna());
								coordenadaDTO.setTipoCoordenada(tipoCoordenadaDTO);
								existeCoordenada=true;
								if(coordenadaDTO.getListaPuntos()!=null && coordenadaNuevaDTO.getListaPuntos()!=null){								
									for(PuntoDTO puntoNuevaDTO : coordenadaNuevaDTO.getListaPuntos()){
										List<PuntoDTO> puntoNuevaList=new ArrayList<PuntoDTO>();
										for(PuntoDTO puntoDTO : coordenadaDTO.getListaPuntos()){
											if(puntoNuevaDTO.getIdPunto()!=null && puntoNuevaDTO.getIdPunto().toString().equals(puntoDTO.getIdPunto().toString())){
												puntoDTO.setCoordenadaX(puntoNuevaDTO.getCoordenadaX());
												puntoDTO.setCoordenadaY(puntoNuevaDTO.getCoordenadaY());
												puntoDTO.setBandautm(puntoNuevaDTO.getBandautm());
												puntoDTO.setZonautm(puntoNuevaDTO.getZonautm());
												puntoDTO.setNorteutm(puntoNuevaDTO.getNorteutm());
												puntoDTO.setEsteutm(puntoNuevaDTO.getEsteutm());
												puntoNuevaList.add(puntoDTO);
												existePunto=true;
												break;
											}
										}
										if(!existePunto){
											puntoNuevaList.add(puntoNuevaDTO);
										}
										coordenadaDTO.setListaPuntos(puntoNuevaList);
									}								
									
								}						
							}
							coordenadaNuevaList.add(coordenadaDTO);
							break;
						}
					}
					if(!existeCoordenada){
						coordenadaNuevaList.add(coordenadaNuevaDTO);
					}
					direccionDTO.setListaCoordenadas(coordenadaNuevaList);
				}
			}
			return direccionDTO;
		} 
		else {
			return direccionUnidadSupervisadaDTO;
		}		
	}
	
	@RequestMapping(value = "/findProvincias", method = RequestMethod.GET)
	public @ResponseBody List<ProvinciaViewDTO> obtenerListadoProvincias(String idDepartamento) {
		log.info("procesando GET para RequestMapping /findProvincias");
		List<ProvinciaViewDTO> listaProvincias = ubigeoService.obtenerProvincias(idDepartamento);
		return listaProvincias;
	}

	@RequestMapping(value = "/findDistritos", method = RequestMethod.GET)
	public @ResponseBody List<DistritoViewDTO> obtenerListadoDistritos(String idDepartamento, String idProvincia) {
		log.info("procesando GET para RequestMapping /findDistritos");		
		List<DistritoViewDTO> listaDistrito = ubigeoService.obtenerDistritos(idDepartamento, idProvincia);
		return listaDistrito;
	}
}
