package gob.osinergmin.siguoweb.controller;
import gob.osinergmin.common.util.StringUtil;
import gob.osinergmin.mdicommon.domain.dto.*;
import gob.osinergmin.mdicommon.domain.dto.busqueda.BusquedaUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.out.FichaTecnicaUnidadOperativaOutRO;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.mdicommon.domain.ui.PersonalFilter;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadOrganicaFilter;
//import gob.osinergmin.siguoweb.domain_old.dto.InformeTecnicoDTOview;
import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.ActividadDTO2;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.FiltroInspMantLimpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.ModuloXActividadViewDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.SeccionDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaActividadViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.dto.filter.ActividadFilter;
import gob.osinergmin.siguoweb.service.*;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.service.exception.OrgaActiModuSeccException;
import gob.osinergmin.siguoweb.service.exception.PersonalException;
import gob.osinergmin.siguoweb.service.exception.UnidadOrganicaException;
import gob.osinergmin.siguoweb.service.exception.UnidadSupervisadaException;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.UtilComunes;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.io.*;
import java.net.Inet4Address;
import java.net.UnknownHostException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.inject.Inject;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.cxf.helpers.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.*;

import gob.osinergmin.mdicommon.remote.FichaTecnicaUnidadOperativaEndpoint;


@Controller
@RequestMapping("/unidadSupervisada")
public class UnidadSupervisadaController {
	private static final Logger log = LoggerFactory.getLogger(UnidadSupervisadaController.class);

	@Inject
	private FichaTecnicaUnidadOperativaEndpoint fichaTecnicaUnidadOperativaEndpoint;
	
	@Inject
	private MaestroColumnaService maestroColumnaService;

	@Inject
	private ActividadService actividadService;

	@Inject
	private UnidadSupervisadaService unidadSupervisadaService;

	@Inject
	private UbigeoService ubigeoService;

	@Inject
	private ProductoService productoService;
	
	@Inject
	private FiltroTipoSolicitudService filtroTipoSolicitudService;
	
	/* OSINE_SFS-598 - RSIS 04 - Inicio */
	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
	
	@Inject
	PersonalService personalService;
	
	@Inject
	UnidadOrganicaService unidadOrganicaService;
	/* OSINE_SFS-598 - RSIS 04 - Fin */

	// REQF-007 - BITMINDS - Inicio
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
	// REQF-007 - BITMINDS - Final
	
	@Inject
	private ActividadServiceNeg actividadServiceNeg;
	
	@Inject
	private TanqueGnlService tanqueGnlService;
	
	@Inject
	private CilindroGnvService cilindroGnvService;
	
	@Inject
	private CilindroGncService cilindroGncService;
	
	@RequestMapping(method = RequestMethod.GET)
	public String busqueda(Integer tipoBusqueda, Model model,HttpServletRequest request,ServletResponse response,HttpSession session) {
		String retorno = null;		
		try {
		//----------------------------------------------------
	        //----------------------------------------------------
	        //FRAGMENTO DE CÓDIGO TEMPORAL!!!
	        //el siguiente fragmento de código sólo se utiliza para dejar de usar el Módulo de Seguridad de Osinergmin
	        //debe ser comentado cuando se hagan despliegues a los ambientes de Osinergmin, cuando se haga esto también se debe descomentar los filter mappings del SecurityFilter en el web.xml
	        //usar la variable j_username según el usuario con el que se quiera realizar las pruebas (no es necesario el password)
	        /*String j_username = "KSILVAP";
	        session.setAttribute("j_username", j_username);
	        session.setAttribute("xxp", "IN/MO/EL/CO");
	        session.setAttribute("listarParametros", "true");
	        session.setAttribute("modificarParametros", "true");
	        session.setAttribute("subirArchivos", "true");*/
	        //----------------------------------------------------
	        //----------------------------------------------------
			
			List<MaestroColumnaViewDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
			model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
			List<MaestroColumnaViewDTO> listaEstadoProcesoRH = maestroColumnaService.buscarTodos(Constantes.DOMINIO_ESTADO_RHO);
			model.addAttribute("listaEstadoProcesoRH", listaEstadoProcesoRH);

			List<DepartamentoViewDTO> listaDepartamento = ubigeoService.obtenerDepartamentos();
			model.addAttribute("listaDepartamentos", listaDepartamento);
			
			//REQF-007 - BITMINDS - Incio
			ActividadDTO actividadDto = new ActividadDTO();
			actividadDto.setSector(true);
			List<ActividadDTO> sectorLst = actividadService.getAllById(actividadDto);
			if (sectorLst != null && sectorLst.size() > 0) {
				model.addAttribute("sectorLst", sectorLst);
			}
			List<MaestroColumnaDTO> compAlmaLst =
					maestroColumnaServiceNeg.findByDominioAplicacion(
							gob.osinergmin.siguoweb.util.Constantes.DOMINIO_UNID_OPER_COMP_ALMA,
							gob.osinergmin.siguoweb.util.Constantes.APPLICACION);
			if(compAlmaLst != null && compAlmaLst.size() > 0)
				model.addAttribute("compAlmaLst", compAlmaLst);
			//REQF-007 - BITMINDS - Fin
			
			boolean sessionUser=getSesion(model, request, response, session);
			
			if(sessionUser){
				retorno= ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_BUSQUEDA;
			}else{
				//retorno= ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_BUSQUEDA;
				retorno=ConstantesWeb.Navegacion.PAGE_SIGUO_VISTA_DESAUTORIZADA;
			}
			
		} catch (Exception ex) {
			log.error("", ex);
		}
		
		return retorno;
	}
	
	// SYCTEL ASS
	@RequestMapping(value = "/abrirPopupBusqActividad", method = RequestMethod.GET)
    public String abrirPopupBusqActividad ( String seleccion, Long idProcedimiento,Long idTramite,HttpSession sesion , HttpServletRequest request , Model model, String codActividad) {       
        model.addAttribute("seleccion", seleccion);
        model.addAttribute("idProcedimientoAct", idProcedimiento);
        model.addAttribute("idTramiteAct", idTramite);
        return ConstantesWeb.Navegacion.PAGE_REQUISITOS_FRM_SELECT_ACTIVIDADES;
    }
	
	@RequestMapping(value = "/registrarUnidad", method = RequestMethod.GET)
	@ResponseBody
	public Map<String, Object> registrarUnidad(@RequestParam String codOsi, HttpSession sesion,HttpServletRequest request,Model model,
	        @RequestParam(required = false) String codActividad) {

	    Map<String, Object> resultado = new HashMap<String, Object>();

	    try {
	        UsuarioViewDTO usuarioViewDTO = new UsuarioViewDTO();
	        usuarioViewDTO.setCodigo(gob.osinergmin.siguoweb.util.Constantes.getUsuario(request));
	        usuarioViewDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress());

	        List<UnidadSupervisadaActividadViewDTO> lista = unidadSupervisadaService.buscarUnidadSupervisadaActividad(codOsi);

	        if (lista == null || lista.isEmpty()) {
	            resultado.put("exito", false);
	            resultado.put("mensaje", "El Código de OSINERGMIN ingresado no existe.");
	            return resultado;
	        }

	        boolean algunRegistroNuevo = false;
	        Long idUniSupe = unidadSupervisadaService.obtenerIdUniSupervisada(codOsi);
	        for (UnidadSupervisadaActividadViewDTO unidad : lista) {
	        	
	        	if(unidad.getNroRegistro()== null || unidad.getNroRegistro()== "" || idUniSupe == null ) {
	        		
	        	if (idUniSupe != null) {
	            	componenteElimnar(idUniSupe, "EL", model, sesion, request);

	        	}
	                unidadSupervisadaService.guardarUnidadSupervisadaActividad(unidad, usuarioViewDTO);
	                unidadSupervisadaService.guardarRegistroHidrocarburo(unidad, usuarioViewDTO);
	                unidadSupervisadaService.guardarUnidadSupervisadaDireccion(unidad, usuarioViewDTO);
	                algunRegistroNuevo = true;
	            
	        }

	        	
	            
	        }

	        if (algunRegistroNuevo) {
	            resultado.put("exito", true);
	            resultado.put("mensaje", "La unidad operativa se ha guardado correctamente.");
	        } 
	        else {
	            resultado.put("exito", true);
	            resultado.put("mensaje", "El Código de OSINERGMIN ingresado ya existe.");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        resultado.put("exito", false);
	        resultado.put("mensaje", "Ocurrió un error con el Servicio: " + e.getMessage());
	    }

	    return resultado;
	}

	
	 @RequestMapping(value="/loadActividad",method=RequestMethod.POST)
	    public @ResponseBody Map<String,Object> loadActividad(ActividadFilter filtro){
		    log.info("procesando loadActividad");
		    log.info("idProcedimiento="+filtro.getIdProcedimiento());
		    log.info("idTramite="+filtro.getIdTramite());
	        Map<String,Object> retorno=new HashMap<String,Object>();
	        try{
	            //ActividadFilter filtro=new ActividadFilter();
	            int[] auxiliar=new int[1];
	            auxiliar[0]=0;
	            List<ActividadDTO2> listado;
	            listado=actividadServiceNeg.listarActividad(filtro,auxiliar);
	            retorno.put("filas", listado);
	            retorno.put("total", auxiliar[0]);
	        }catch(Exception ex){
	        	log.error("",ex);
	        }
	        return retorno;
	    }
	// FIN SYCTEL ASS    
	
	public boolean getSesion(Model model,HttpServletRequest request,ServletResponse response,HttpSession session) throws PersonalException, UnidadOrganicaException{
		log.info("Controlador getSesion");
		PersonalDTO personal=null;
		PersonalFilter filtro=new PersonalFilter();
		
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_UNIDAD_SUPERVISADA, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ACTIVIDAD, null);	
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_ACTIVIDAD, null);	
		
		//String j_username = "admingmp";
        //session.setAttribute("j_username", j_username);
		
        String username=  gob.osinergmin.siguoweb.util.Constantes.getUsuario(request);
        log.info("username: "+username);
        model.addAttribute("usuario", gob.osinergmin.siguoweb.util.Constantes.getUsuario(request));
        model.addAttribute("fecha", gob.osinergmin.siguoweb.util.Constantes.getFecha());
        
        List<PersonalDTO> listPersona=personalService.findPersonal(new PersonalFilter(username,null));
        
        List<PersonalModuloSeccionDTO> personalModuloList = personalService.findPersonalModulo(listPersona.get(0).getIdPersonal(),listPersona.get(0).getRol().getIdRol());
        //model.addAttribute("personalModuloList", personalModuloList);
        request.getSession().setAttribute("personalModuloList", personalModuloList);

        if(listPersona.size()>0){
            personal=listPersona.get(0);
            log.info("listPersona: "+listPersona.size());
        }
        
        if(personal!=null && personal.getRol()!=null && personal.getRol().getIdentificadorRol()!=null){
            request.getSession().setAttribute("idPersonal", personal.getIdPersonal());
            request.getSession().setAttribute("idPersonalSiged", personal.getIdPersonalSiged());
            request.getSession().setAttribute("identificadorRol", personal.getRol().getIdentificadorRol());
            model.addAttribute("nombreRol", personal.getRol().getNombreRol());
            log.info("idPersonal: "+personal.getIdPersonal());
            log.info("idPersonalSiged: "+personal.getIdPersonalSiged());
            log.info("identificadorRol: "+personal.getRol().getIdentificadorRol());
            
            filtro.setIdPersonal(personal.getIdPersonal());
            filtro.setFlagDefault(gob.osinergmin.siguoweb.util.Constantes.CONSTANTE_ACTIVO);
            List<PersonalDTO> personalUnidOrgDefault = personalService.findPersonal(filtro);
            if(personalUnidOrgDefault!=null && personalUnidOrgDefault.size()>0 
                    && personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault()!=null 
                    && personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault().getUnidadOrganica()!=null){
                
                List<UnidadOrganicaDTO> unidadUO=unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault().getUnidadOrganica().getIdUnidadOrganica(),null));
                List<UnidadOrganicaDTO> subDivUO=unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(unidadUO.get(0).getIdUnidadOrganicaSuperior(),null));
                List<UnidadOrganicaDTO> divUO=unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(subDivUO.get(0).getIdUnidadOrganicaSuperior(),null));

                request.getSession().setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getIdUnidadOrganica());
                request.getSession().setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_SIGLA_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getSigla());
                request.getSession().setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_DESCRIPCION_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getDescripcion());
                request.getSession().setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_DESCRIPCION_UNIDAD_ORGANICA, unidadUO.get(0).getDescripcion());
                log.info("idUnidadOrganica: "+divUO.get(0).getIdUnidadOrganica());
                log.info("División: "+divUO.get(0).getDescripcion());
                log.info("Unidad: "+unidadUO.get(0).getDescripcion());
                log.info("identificadorRol: "+personal.getRol().getIdentificadorRol());
            }
            return true;
        } else {
        	log.info("Usuario no existe");
        	return false;
        }
	}
	
	@RequestMapping(value = "/descargarDocumento" , method =RequestMethod.GET)
    public void descargarDocumento(Long idUnidadSupervisada,String tipo,HttpServletResponse response, HttpServletRequest request,HttpSession session){
    	try{
    		
    		/*OBTENIENDO DATOS DE UNIDAD SUPERVISADA*/
    		gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaViewDTO unidadSup= new gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaViewDTO();
    		gob.osinergmin.mdicommon.domain.dto.ActividadViewDTO actividad=new gob.osinergmin.mdicommon.domain.dto.ActividadViewDTO();	
    		gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoViewDTO RHO=new gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoViewDTO();
    		if(session.getAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA)!=null && session.getAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION)!=null){
    			idUnidadSupervisada=(Long) session.getAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA);
				tipo=(String) session.getAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION);
			}			
			if((idUnidadSupervisada!=null) && !(tipo.equals(gob.osinergmin.siguoweb.util.Constantes.ACCION_TIPO_NUEVO))){
				Map<String, Object> datosUnidad=unidadSupervisadaService.getDatosUnidad(idUnidadSupervisada);
				UnidadSupervisadaViewDTO unidadObtenida = (UnidadSupervisadaViewDTO)datosUnidad.get("unidadSupervisada");
				if(unidadObtenida != null){
					unidadSup.setIdUnidadSupervisada(unidadObtenida.getIdUnidadSupervisada());
					unidadSup.setCodigoOsinergmin(unidadObtenida.getCodigoOsinergmin());
					unidadSup.setRuc(unidadObtenida.getRuc());
					unidadSup.setNombreUnidad(unidadObtenida.getNombreUnidad());
					unidadSup.setNombreComercial(unidadObtenida.getNombreComercial());
					unidadSup.setObservaciones(unidadObtenida.getObservaciones());
				}
				
				ActividadViewDTO actividadObtenida = (ActividadViewDTO)datosUnidad.get("actividad");
				if(actividadObtenida != null){
					actividad.setCodigo(actividadObtenida.getCodigo());
					actividad.setNombre(actividadObtenida.getNombre());
					// REQF-001 - BITMINDS - Inicio
					actividad.setIdActividadPadre(actividadObtenida.getIdActividadPadre());
					actividad.setNombreActividadPadre(actividadObtenida.getNombreActividadPadre());
					// REQF-001 - BITMINDS - Fin
				}
				@SuppressWarnings("unchecked")
				List<RegistroHidrocarburoViewDTO> listaRHO=(List<RegistroHidrocarburoViewDTO>) datosUnidad.get("RHO");
				if(listaRHO!=null && listaRHO.size()!=0){
					RegistroHidrocarburoViewDTO registroObtenido = listaRHO.get(0);
					if(registroObtenido != null){
						RHO.setNumeroRegistroHidrocarburo(registroObtenido.getNumeroRegistroHidrocarburo());
					}
				}
				idUnidadSupervisada=unidadSup.getIdUnidadSupervisada();
			} else {
				ActividadViewDTO actividadObtenida = new ActividadViewDTO();
				actividadObtenida = actividadService.getActividad(idUnidadSupervisada);
				actividad.setActivo(actividadObtenida.getActivo());
				actividad.setCodigo(actividadObtenida.getCodigo());
				actividad.setEsMayor(actividadObtenida.getEsMayor());
				actividad.setEstado(actividadObtenida.getEstado());
				actividad.setIdActividad(actividadObtenida.getIdActividad());
				actividad.setNivel(actividadObtenida.getNivel());
				actividad.setNombre(actividadObtenida.getNombre());
				// REQF-001 - BITMINDS - Inicio
				actividad.setIdActividadPadre(actividadObtenida.getIdActividadPadre());
				actividad.setNombreActividadPadre(actividadObtenida.getNombreActividadPadre());
				// REQF-001 - BITMINDS - Fin
			}						
			
			/*FIN*/
    		
    		byte[] bytes = null;
    		FichaTecnicaUnidadOperativaOutRO fichaTecnicaRO = fichaTecnicaUnidadOperativaEndpoint.obtenerArchivoParaFichaTecnicaUO(unidadSup,actividad,RHO);
    		if(fichaTecnicaRO != null){
    			bytes = fichaTecnicaRO.getArchivo();
    		}
    		File someFile = new File("Reporte Ficha Técnica.pdf");
            InputStream is = null;
            if (bytes!=null) {
                FileOutputStream fos = new FileOutputStream(someFile);
                fos.write(bytes);
                fos.flush();
                fos.close();
                is = FileUtils.openInputStream(someFile);	
            }            
            if (is == null) {
                response.getWriter().write(fichaTecnicaRO.getCodError());
                return;
            }
    		response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=\""+ "Reporte Ficha Técnica.pdf" + "\"");
            IOUtils.copy(is, response.getOutputStream());
            response.flushBuffer();
    	}catch(Exception e){
    		e.getMessage();
    	}
    }
	
	//-------------------- LISTADO DE FILTROS DE BUSQUEDA -----------------------
	
	@RequestMapping(value="/filtrarXFecInicioResultado",method= RequestMethod.GET)
	public @ResponseBody Map<String,Object> filtrarXFecInicioResultado(FiltroUnidadSupervisada filtro,int rows, int page,HttpSession session,HttpServletRequest request){

        Map<String,Object> retorno=new HashMap<String,Object>();
        try{
	
            List<FiltroInspMantLimpDTO> listadoPaginado = filtroTipoSolicitudService.ListarTipoSolicitudXFecInicioResultado(filtro);
            
            Long contador = (long) listadoPaginado.size();
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;
            List<FiltroInspMantLimpDTO> listado = listadoPaginado.subList(indiceInicial, indiceFinal > listadoPaginado.size() ? listadoPaginado.size() : indiceFinal );
            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }
               
            retorno.put("total", numeroFilas);
            retorno.put("pagina", page);
            retorno.put("registros", contador);
            retorno.put("filas", listado);
            
        }catch(Exception ex){
        	log.error("",ex);
        }
        return retorno;
    }
	
	@RequestMapping(value="/filtrarXTipoSolicitud",method= RequestMethod.GET)
	public @ResponseBody Map<String,Object> filtrarXTipoSolicitud(FiltroUnidadSupervisada filtro,int rows, int page,HttpSession session,HttpServletRequest request){

        Map<String,Object> retorno=new HashMap<String,Object>();
        try{
	
            List<FiltroInspMantLimpDTO> listadoPaginado = filtroTipoSolicitudService.ListarXTipoSolicitud(filtro);

            Long contador = (long) listadoPaginado.size();
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;
            List<FiltroInspMantLimpDTO> listado = listadoPaginado.subList(indiceInicial, indiceFinal > listadoPaginado.size() ? listadoPaginado.size() : indiceFinal );
            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }
               
            retorno.put("total", numeroFilas);
            retorno.put("pagina", page);
            retorno.put("registros", contador);
            retorno.put("filas", listado);
            
        }catch(Exception ex){
        	log.error("",ex);
        }
        return retorno;
    }
	
	@RequestMapping(value="/filtrarTipoSolicitudXEstado",method= RequestMethod.GET)
	public @ResponseBody Map<String,Object> filtrarTipoSolicitudXEstado(FiltroUnidadSupervisada filtro,int rows, int page,HttpSession session,HttpServletRequest request){

        Map<String,Object> retorno=new HashMap<String,Object>();
        try{
		
            List<FiltroInspMantLimpDTO> listadoPaginado = filtroTipoSolicitudService.ListarTipoSolicitudXEstado(filtro);
            
            Long contador = (long) listadoPaginado.size();
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;
            List<FiltroInspMantLimpDTO> listado = listadoPaginado.subList(indiceInicial, indiceFinal > listadoPaginado.size() ? listadoPaginado.size() : indiceFinal );
            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }
               
            retorno.put("total", numeroFilas);
            retorno.put("pagina", page);
            retorno.put("registros", contador);
            retorno.put("filas", listado);
            
        }catch(Exception ex){
        	log.error("",ex);
        }
        return retorno;
    }
	
	@RequestMapping(value="/filtrarTipoSolicitudXEstado2",method= RequestMethod.GET)
	public @ResponseBody Map<String,Object> filtrarTipoSolicitudXEstado2(FiltroUnidadSupervisada filtro,int rows, int page,HttpSession session,HttpServletRequest request){

        Map<String,Object> retorno=new HashMap<String,Object>();
        try{
		
            List<FiltroInspMantLimpDTO> listadoPaginado = filtroTipoSolicitudService.ListarTipoSolicitudXEstado2(filtro);
            
            Long contador = (long) listadoPaginado.size();
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;
            List<FiltroInspMantLimpDTO> listado = listadoPaginado.subList(indiceInicial, indiceFinal > listadoPaginado.size() ? listadoPaginado.size() : indiceFinal );
            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }
               
            retorno.put("total", numeroFilas);
            retorno.put("pagina", page);
            retorno.put("registros", contador);
            retorno.put("filas", listado);
            
        }catch(Exception ex){
        	log.error("",ex);
        }
        return retorno;
    }
	
	@RequestMapping(value="/filtrarMdiwsSiguo",method= RequestMethod.GET)
	public @ResponseBody Map<String,Object> filtrarMdiwsSiguo(FiltroUnidadSupervisada filtro,int rows, int page,HttpSession session,HttpServletRequest request){

        Map<String,Object> retorno=new HashMap<String,Object>();
        try{
		
            List<FiltroInspMantLimpDTO> listadoPaginado = filtroTipoSolicitudService.ListarMdiwsSiguo(filtro);
            
            Long contador = (long) listadoPaginado.size();
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;
            List<FiltroInspMantLimpDTO> listado = listadoPaginado.subList(indiceInicial, indiceFinal > listadoPaginado.size() ? listadoPaginado.size() : indiceFinal );
            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }
               
            retorno.put("total", numeroFilas);
            retorno.put("pagina", page);
            retorno.put("registros", contador);
            retorno.put("filas", listado);
            
        }catch(Exception ex){
        	log.error("",ex);
        }
        return retorno;
    }
	//-------------------- FIN LISTADO DE FILTROS DE BUSQUEDA -----------------------
	
	/* OSINE_SFS-598 - RSIS 04 - Inicio */
	@RequestMapping(value = "/findUnidadSupervisada", method = {RequestMethod.POST})
    public @ResponseBody Map<String, Object> buscarUnidadSupervisada(FiltroUnidadSupervisada filtro, int rows, int page, HttpSession session, Model model, HttpServletRequest request) {
		Map<String, Object> retorno = new HashMap<String, Object>();
		List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = new ArrayList<BusquedaUnidadSupervisadaDTO>();
		try {
		    log.info("procesando POST para RequestMapping UnidiadSupervisada/findUnidadSupervisada");

		    List<PlacaViewDTO> listaPlacaDTO = new ArrayList<PlacaViewDTO>();
		    List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisada = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
		    List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisada = new ArrayList<DocuUnidadSupervisadaViewDTO>();
		    List<DetalleUnidadSupervisadaDTO> listaDetalleUnidadSupervisada = new ArrayList<DetalleUnidadSupervisadaDTO>();
		    String cadIdUnidadSupervisada = "";
		    
		    int inicio;
	        inicio=rows*page-rows;
	        
	        filtro.setStartIndex(inicio);
	        filtro.setResultsNumber(rows);
	        
	        int[] auxiliar=new int[1];
	        auxiliar[0]=0;	    
		    
//		    MaestroColumnaViewDTO EstadoProcesoRH = maestroColumnaService.buscarCodigo(gob.osinergmin.siguoweb.util.Constantes.DOMINIO_ESTADO_RHO, gob.osinergmin.siguoweb.util.Constantes.CODIGO_VIGENTE_ESTADO_RHO);
//		    if(EstadoProcesoRH!=null){
//		    	filtro.setEstadoHidrocarburo(EstadoProcesoRH.getIdMaestroColumna());
//		    }

		    String codigosActividad="";
		    List<OrgaActiModuSeccDTO> listaComponentes=orgaActiModuSeccService.listarModulosSeccion(new OrgaActiModuSeccFilter());
			for(OrgaActiModuSeccDTO registroOrga : listaComponentes){
				String codigo="";
				if(registroOrga.getIdActividad()!=null && registroOrga.getIdActividad().getCodigo()!=null){
					codigo="'" + registroOrga.getIdActividad().getCodigo();// REQF-EXTRA - BITMINDS
			   }
			   if(codigosActividad.indexOf(codigo)==-1){
				   codigosActividad+=codigo+"',";// REQF-EXTRA - BITMINDS
			   }
			}
			codigosActividad=codigosActividad.substring(0,codigosActividad.length() - 1);
			filtro.setCodigosActividad(codigosActividad);
		    
	        if( filtro.getIdComponenteAlmacenamiento() != null ){
	        	disclaimerBusquedaUnidadSupervisadaByComponente(filtro);
	        }
	
		    if (!StringUtil.isEmpty(filtro.getNroITF())) {
				log.info("Busqueda DetalleUnidadSupervisada");
		
				listaDetalleUnidadSupervisada = unidadSupervisadaService.buscarDetalleUnidadSupervisada(filtro);
		
				for (DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO : listaDetalleUnidadSupervisada) {
				    cadIdUnidadSupervisada += detalleUnidadSupervisadaDTO.getIdUnidadSupervisada() + ",";
				}
		
				if (!cadIdUnidadSupervisada.isEmpty()) {		
				    String cadenaIdUS = cadIdUnidadSupervisada.substring(0,cadIdUnidadSupervisada.length() - 1);
				    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
				    listaUnidadSupervisada = unidadSupervisadaService.buscarUnidadSupervisada(filtro, auxiliar, request);
				}
	
		    } else if (!StringUtil.isEmpty(filtro.getExpediente())) {	
				log.info("Busqueda buscarDocxUnidadSupervisada");		
				listaDocuUnidadSupervisada = unidadSupervisadaService.buscarDocxUnidadSupervisada(filtro);		
				for (DocuUnidadSupervisadaViewDTO docuUnidadSupervisadaDTO : listaDocuUnidadSupervisada) {
				    cadIdUnidadSupervisada += docuUnidadSupervisadaDTO.getIdUnidadSupervisada() + ",";
				}
	
				if (!cadIdUnidadSupervisada.isEmpty()) {		
				    String cadenaIdUS = cadIdUnidadSupervisada.substring(0,cadIdUnidadSupervisada.length() - 1);
				    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
				    listaUnidadSupervisada = unidadSupervisadaService.buscarUnidadSupervisada(filtro, auxiliar, request);
				}
		    }
	
		    else if (!StringUtil.isEmpty(filtro.getNroPlaca())) {
				log.info("Busqueda buscarPlacaxUnidadSupervisada");		
				listaPlacaDTO = unidadSupervisadaService.buscarPlacaxUnidadSupervisada(filtro);		
				for (PlacaViewDTO placaDTO : listaPlacaDTO) {		
				    cadIdUnidadSupervisada += placaDTO.getIdUnidadSupervisada() + ",";		
				}
	
				if (!cadIdUnidadSupervisada.isEmpty()) {		
				    String cadenaIdUS = cadIdUnidadSupervisada.substring(0, cadIdUnidadSupervisada.length() - 1);
				    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
				    listaUnidadSupervisada = unidadSupervisadaService.buscarUnidadSupervisada(filtro, auxiliar, request);
				}
	
		    } else {
				log.info("Busqueda buscarUnidadSupervisada");

				listaUnidadSupervisada = unidadSupervisadaService.buscarUnidadSupervisada(filtro, auxiliar, request);
				for (BusquedaUnidadSupervisadaViewDTO unidadSupervisadaDTO : listaUnidadSupervisada) {
				    cadIdUnidadSupervisada += unidadSupervisadaDTO.getIdUnidadSupervisada() + ",";
				}
	
				if (!cadIdUnidadSupervisada.isEmpty()) {
				    filtro.setCadIdUnidadSupervisada(cadIdUnidadSupervisada.substring(0, cadIdUnidadSupervisada.length() - 1));
				    listaPlacaDTO = unidadSupervisadaService.buscarPlacaxUnidadSupervisada(filtro);
				}	
		    }

		    listaResultadoUnidadSupervisadaDTO = unidadSupervisadaService.obtenerDatosUnidadSupervisada(listaUnidadSupervisada, listaPlacaDTO);

		    setListUnidadSupervisadaViewDTO(session, listaResultadoUnidadSupervisadaDTO);
		    		  
		    int total=0;
		    auxiliar=(int[]) session.getAttribute("cuenta"); 
		    int cuenta=auxiliar[0];
            if (cuenta > 0) {
                total = (int) Math.ceil((double) cuenta / (double) rows);
            }		    
            
		    retorno.put("total", total);
			retorno.put("pagina", page);
			retorno.put("registros", cuenta);
			retorno.put("filas", listaResultadoUnidadSupervisadaDTO);
		    
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
		} catch (Exception e) {
		    log.error("error findUnidadSupervisada", e);
		    retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return retorno;
    }
	
	private void disclaimerBusquedaUnidadSupervisadaByComponente(FiltroUnidadSupervisada filtro) throws MaestroColumnaException{
	    MaestroColumnaViewDTO tipoAlmacenamiento = maestroColumnaService.buscarCodigo(gob.osinergmin.siguoweb.util.Constantes.DOMINIO_UNID_OPER_COMP_ALMA, filtro.getIdComponenteAlmacenamiento().toString());
        if( tipoAlmacenamiento == null ){
        	return;
        }

        List<Long> unidadesSupervisadas = new ArrayList<Long>();
        if( gob.osinergmin.siguoweb.util.Constantes.DOMINIO_UNID_OPER_COMP_ALMA_TANQUE_EST_GNL.equalsIgnoreCase(tipoAlmacenamiento.getDescripcion()) || 
    		gob.osinergmin.siguoweb.util.Constantes.DOMINIO_UNID_OPER_COMP_ALMA_TANQUE_MOV_GNL.equalsIgnoreCase(tipoAlmacenamiento.getDescripcion())){
    	    unidadesSupervisadas = tanqueGnlService.obtenerUnidadesSupervisadasTanquesGnl();
        }else if( gob.osinergmin.siguoweb.util.Constantes.DOMINIO_UNID_OPER_COMP_ALMA_CILINDRO_GNV_C.equalsIgnoreCase(tipoAlmacenamiento.getDescripcion()) ){
    	    unidadesSupervisadas = cilindroGnvService.obtenerUnidadesSupervisadasCilindrosGnv();
        }else if( gob.osinergmin.siguoweb.util.Constantes.DOMINIO_UNID_OPER_COMP_ALMA_CILINDRO_GNC.equalsIgnoreCase(tipoAlmacenamiento.getDescripcion()) ){
    	    unidadesSupervisadas = cilindroGncService.obtenerUnidadesSupervisadasCilindrosGnc();
        }
        
        if( !unidadesSupervisadas.isEmpty() ){
    	    String criteria = "";
    	    for( Long idUnidadSupervisada: unidadesSupervisadas ){
    	    	criteria += idUnidadSupervisada + ",";
    	    }
    	    
    	    if( !criteria.isEmpty() ){
    	    	criteria = criteria.substring(0, criteria.length() - 1);
    	    }
        	filtro.setCadIdUnidadSupervisada(criteria);
        }
        
	}

//    @RequestMapping(value = "/findUnidadSupervisada", method = {RequestMethod.GET,RequestMethod.POST})
//    /* OSINE_SFS-598 - RSIS 04 - Inicio */
//    public @ResponseBody Map<String, Object> buscarUnidadSupervisada(FiltroUnidadSupervisada filtro, int rows, int page, HttpSession session, Model model, HttpServletRequest request) {
//    /* OSINE_SFS-598 - RSIS 05 - Inicio */
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = new ArrayList<BusquedaUnidadSupervisadaDTO>();
//		try {
//		    log.info("procesando GET para RequestMapping UnidiadSupervisada/findUnidadSupervisada");
//	
//		    List<PlacaViewDTO> listaPlacaDTO = new ArrayList<PlacaViewDTO>();
//		    List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisada = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
//	//	    List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTOPaginada = new ArrayList<BusquedaUnidadSupervisadaDTO>();
//		    List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisada = new ArrayList<DocuUnidadSupervisadaViewDTO>();
//		    List<DetalleUnidadSupervisadaDTO> listaDetalleUnidadSupervisada = new ArrayList<DetalleUnidadSupervisadaDTO>();
//		    String cadIdUnidadSupervisada = "";
//	
//		    if (!StringUtil.isEmpty(filtro.getNroITF())) {
//				log.info("Busqueda DetalleUnidadSupervisada");
//		
//				listaDetalleUnidadSupervisada = unidadSupervisadaService
//					.buscarDetalleUnidadSupervisada(filtro);
//		
//				for (DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO : listaDetalleUnidadSupervisada) {
//		
//				    cadIdUnidadSupervisada += detalleUnidadSupervisadaDTO
//					    .getIdUnidadSupervisada() + ",";
//				}
//		
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//		
//				    String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//					    cadIdUnidadSupervisada.length() - 1);
//				    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//				    listaUnidadSupervisada = unidadSupervisadaService
//					    .buscarUnidadSupervisada(filtro, auxiliar, request);
//				}
//	
//		    } else if (!StringUtil.isEmpty(filtro.getExpediente())) {
//	
//				log.info("Busqueda buscarDocxUnidadSupervisada");
//		
//				listaDocuUnidadSupervisada = unidadSupervisadaService
//					.buscarDocxUnidadSupervisada(filtro);
//		
//				for (DocuUnidadSupervisadaViewDTO docuUnidadSupervisadaDTO : listaDocuUnidadSupervisada) {
//		
//				    cadIdUnidadSupervisada += docuUnidadSupervisadaDTO
//					    .getIdUnidadSupervisada() + ",";
//				}
//	
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//		
//				    String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//					    cadIdUnidadSupervisada.length() - 1);
//				    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//				    listaUnidadSupervisada = unidadSupervisadaService
//					    .buscarUnidadSupervisada(filtro, auxiliar, request);
//				}
//		    }
//	
//		    else if (!StringUtil.isEmpty(filtro.getNroPlaca())) {
//	
//				log.info("Busqueda buscarPlacaxUnidadSupervisada");
//		
//				listaPlacaDTO = unidadSupervisadaService
//					.buscarPlacaxUnidadSupervisada(filtro);
//		
//				for (PlacaViewDTO placaDTO : listaPlacaDTO) {
//		
//				    cadIdUnidadSupervisada += placaDTO.getIdUnidadSupervisada()
//					    + ",";
//		
//				}
//	
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//		
//				    String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//					    cadIdUnidadSupervisada.length() - 1);
//				    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//				    listaUnidadSupervisada = unidadSupervisadaService
//					    .buscarUnidadSupervisada(filtro, auxiliar, request);
//				}
//	
//		    } else {
//				log.info("Busqueda buscarUnidadSupervisada");
//		
//				listaUnidadSupervisada = unidadSupervisadaService
//					.buscarUnidadSupervisada(filtro, auxiliar, request);
//		
//				for (BusquedaUnidadSupervisadaViewDTO unidadSupervisadaDTO : listaUnidadSupervisada) {
//				    cadIdUnidadSupervisada += unidadSupervisadaDTO
//					    .getIdUnidadSupervisada() + ",";
//				}
//	
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//				    filtro.setCadIdUnidadSupervisada(cadIdUnidadSupervisada
//					    .substring(0, cadIdUnidadSupervisada.length() - 1));
//				    listaPlacaDTO = unidadSupervisadaService
//					    .buscarPlacaxUnidadSupervisada(filtro);
//				}
//	
//		    }
//	
//		    listaResultadoUnidadSupervisadaDTO = unidadSupervisadaService.obtenerDatosUnidadSupervisada(listaUnidadSupervisada, listaPlacaDTO);
//		    	   
//		    setListUnidadSupervisadaViewDTO(session, listaResultadoUnidadSupervisadaDTO);
//		    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//		} catch (Exception e) {
//		    e.printStackTrace();
//		    log.error(e.getMessage(), e);
//		    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//		}
//		return map;
//    }
	/* OSINE_SFS-598 - RSIS 04 - Fin */
	
    @SuppressWarnings("unchecked")
    	private List<BusquedaUnidadSupervisadaDTO> getListUnidadSupervisadaViewDTO(HttpSession sesion) {
    	return (List<BusquedaUnidadSupervisadaDTO>) sesion.getAttribute(Constantes.SESION_LISTA_UNIDAD_SUPERVISADA);
    }
    
    private void setListUnidadSupervisadaViewDTO(HttpSession sesion, List<BusquedaUnidadSupervisadaDTO> listaUnidadSupervisada) {
    	sesion.setAttribute(Constantes.SESION_LISTA_UNIDAD_SUPERVISADA, listaUnidadSupervisada);
    }

	@RequestMapping(value = "/find", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> list(int rows,int page,String sidx, String sord, HttpSession session, Model model) {
		Map<String, Object> listaResultado = new HashMap<String, Object>();
		try {
			/* OSINE_SFS-598 - RSIS 04 - Inicio */
//			List<PlacaViewDTO> listaPlacaDTO = new ArrayList<PlacaViewDTO>();
//			List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisada = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
//			List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = new ArrayList<BusquedaUnidadSupervisadaDTO>();
//			List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTOPaginada = new ArrayList<BusquedaUnidadSupervisadaDTO>();
//			List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisada = new ArrayList<DocuUnidadSupervisadaViewDTO>();
//			List<DetalleUnidadSupervisadaDTO> listaDetalleUnidadSupervisada = new ArrayList<DetalleUnidadSupervisadaDTO>();
//			String cadIdUnidadSupervisada = "";
//
//			log.info("procesando GET para RequestMapping UnidiadSupervisada2/find");
//
//			if (!StringUtil.isEmpty(filtro.getNroITF())) {
//				log.info("Busqueda DetalleUnidadSupervisada");
//
//				listaDetalleUnidadSupervisada = unidadSupervisadaService
//						.buscarDetalleUnidadSupervisada(filtro);
//
//				for (DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO : listaDetalleUnidadSupervisada) {
//
//					cadIdUnidadSupervisada += detalleUnidadSupervisadaDTO
//							.getIdUnidadSupervisada() + ",";
//				}
//
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//
//					String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//							cadIdUnidadSupervisada.length() - 1);
//					filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//					listaUnidadSupervisada = unidadSupervisadaService
//							.buscarUnidadSupervisada(filtro);
//				}
//
//			} else if (!StringUtil.isEmpty(filtro.getExpediente())) {
//
//				log.info("Busqueda buscarDocxUnidadSupervisada");
//
//				listaDocuUnidadSupervisada = unidadSupervisadaService
//						.buscarDocxUnidadSupervisada(filtro);
//
//				for (DocuUnidadSupervisadaViewDTO docuUnidadSupervisadaDTO : listaDocuUnidadSupervisada) {
//
//					cadIdUnidadSupervisada += docuUnidadSupervisadaDTO
//							.getIdUnidadSupervisada() + ",";
//				}
//
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//
//					String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//							cadIdUnidadSupervisada.length() - 1);
//					filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//					listaUnidadSupervisada = unidadSupervisadaService
//							.buscarUnidadSupervisada(filtro);
//				}
//			}
//
//			else if (!StringUtil.isEmpty(filtro.getNroPlaca())) {
//
//				log.info("Busqueda buscarPlacaxUnidadSupervisada");
//
//				listaPlacaDTO = unidadSupervisadaService
//						.buscarPlacaxUnidadSupervisada(filtro);
//
//				for (PlacaViewDTO placaDTO : listaPlacaDTO) {
//
//					cadIdUnidadSupervisada += placaDTO.getIdUnidadSupervisada()
//							+ ",";
//
//				}
//
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//
//					String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//							cadIdUnidadSupervisada.length() - 1);
//					filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//					listaUnidadSupervisada = unidadSupervisadaService
//							.buscarUnidadSupervisada(filtro);
//				}
//
//			} else {
//				log.info("Busqueda buscarUnidadSupervisada");
//
//				listaUnidadSupervisada = unidadSupervisadaService
//						.buscarUnidadSupervisada(filtro);
//
//				for (BusquedaUnidadSupervisadaViewDTO unidadSupervisadaDTO : listaUnidadSupervisada) {
//					cadIdUnidadSupervisada += unidadSupervisadaDTO
//							.getIdUnidadSupervisada() + ",";
//				}
//
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//					filtro.setCadIdUnidadSupervisada(cadIdUnidadSupervisada
//							.substring(0, cadIdUnidadSupervisada.length() - 1));
//					listaPlacaDTO = unidadSupervisadaService
//							.buscarPlacaxUnidadSupervisada(filtro);
//				}
//
//			}
			
//		    List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTOPaginada = new ArrayList<BusquedaUnidadSupervisadaDTO>();
//		    List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = getListUnidadSupervisadaViewDTO(session);
//		    Map<String, Object> retorno = new HashMap<String, Object>();
//		    if(listaResultadoUnidadSupervisadaDTO == null){
//		    	FiltroUnidadSupervisada filtro = new FiltroUnidadSupervisada();				
//		    	retorno=buscarUnidadSupervisada(filtro, rows, page, session, model, request); 
//				listaResultadoUnidadSupervisadaDTO = getListUnidadSupervisadaViewDTO(session);
//		    }
//
//			listaResultadoUnidadSupervisadaDTO = unidadSupervisadaService.obtenerDatosUnidadSupervisada(listaUnidadSupervisada, listaPlacaDTO);
//			
//			log.info("buscando  unidad con filtros: " +
//				"rows = " + rows + ", " +
//				"page = " + page + ", " +
//				"sidx = " + sidx + ", " +
//				"sord = " + sord);
//			
//			Long contador = new Long(listaResultadoUnidadSupervisadaDTO.size());
//			int indiceInicial = 0;
//			int indiceFinal = 0;
//			if(contador > rows){
//			    indiceInicial = (page - 1) * rows;    
//			}else{
//			    indiceInicial = 0;
//			}
//			indiceFinal = indiceInicial + rows;
//
//			listaResultadoUnidadSupervisadaDTOPaginada = listaResultadoUnidadSupervisadaDTO
//					.subList(
//							indiceInicial,
//							indiceFinal > listaResultadoUnidadSupervisadaDTO
//									.size() ? listaResultadoUnidadSupervisadaDTO
//									.size() : indiceFinal);
//
//			Long numeroFilas = (contador / rows);
//			if ((contador % rows) > 0) {
//				numeroFilas = numeroFilas + 1L;
//			}
//			
//		    
//			listaResultado.put("total", numeroFilas);
//			listaResultado.put("pagina", page);
//			listaResultado.put("registros", contador);
//			listaResultado.put("filas",listaResultadoUnidadSupervisadaDTO);
//
			/* OSINE_SFS-598 - RSIS 04 - Fin */
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return listaResultado;
	}

	@RequestMapping(value = "/findProvincias", method = RequestMethod.GET)
	public @ResponseBody
	List<ProvinciaViewDTO> obtenerListadoProvincias(String idDepartamento) {
		log.info("procesando GET para RequestMapping UnidiadSupervisada2/findProvincias");

		List<ProvinciaViewDTO> listaProvincias = ubigeoService
				.obtenerProvincias(idDepartamento);
		return listaProvincias;
	}

	@RequestMapping(value = "/findDistritos", method = RequestMethod.GET)
	public @ResponseBody
	List<DistritoViewDTO> obtenerListadoDistritos(String idDepartamento,
			String idProvincia) {
		log.info("procesando GET para RequestMapping /findDistritos");

		List<DistritoViewDTO> listaDistrito = ubigeoService.obtenerDistritos(
				idDepartamento, idProvincia);
		return listaDistrito;
	}

	// REQF-007 - BITMINDS - Inicio
	@RequestMapping(value = "/findProductos", method = RequestMethod.POST)
	public @ResponseBody
	List<ProductoDTO> findProductos(ProductoFilter productoFilter) {
		log.info("procesando GET para RequestMapping /findProductos");
		List<ProductoDTO> productoLst = productoService.buscarProducto(productoFilter);
		return productoLst;
	}

	@RequestMapping(value = "/findActividad", method = RequestMethod.POST)
	public @ResponseBody List<ActividadDTO> findActividad(ActividadDTO actividadDto) {
    	List<ActividadDTO> actividadDtoLst = actividadService.getAllById(actividadDto);
    	return actividadDtoLst;
	}

	@RequestMapping(value = "/abrirDialogExportarExcel", method = RequestMethod.POST)
	public String abrirDialogExportarExcel (String accion, HttpSession sesion, Model model ) {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_DIALOG_EXPORTAR_EXCEL;
	}

	@RequestMapping(value = "/busquedaExportarExcel", method =RequestMethod.GET)
	public @ResponseBody void busquedaExportarExcel(
			int exportarExcel, String codigoOsinerg, String registroHidrocarburos, String direccionOperativa,
			String idDepartamento, String idProvincia, String idDistrito, String nombreUnidad, String ruc,
			String idSector, String idSubSector, String idActividad, String idAgenteInstalacion, String idComponenteAlmacenamiento,
			String numeroSerie, String idProducto,String[] ListaExportaciones, String provincia, String departamento, String distrito,
			String estado, Date fecha, String tipoRevisionSolicitud, String producto, HttpServletResponse response) {
		
		for(String pba : ListaExportaciones){
			log.info("ListaExportaciones: " + pba);
		}
		List<String> StngBytes = null; 
		ExportarExcelDTO exportarExcelDto, exportarExcelDtoNuevo, exportarExcelDtoGnv;
		String FILE_NAME = "ReporteUO";
		String FILE_NAME_EXTENSION = ".xlsx";
		DateFormat dateFormat1 = new SimpleDateFormat("ddMMyyyyHHmm");
		Date date = new Date();
		String dateTimeFmt = dateFormat1.format(date);
		int[] cuenta=new int[1];
		cuenta[0]=0;
		FiltroUnidadSupervisada filtro = new FiltroUnidadSupervisada();
		filtro.setCodigoOsinerg(codigoOsinerg);
		filtro.setRegistroHidrocarburos(registroHidrocarburos);
		filtro.setDireccionOperativa(direccionOperativa);
		filtro.setIdDepartamento(idDepartamento);
		filtro.setIdProvincia(idProvincia);
		filtro.setIdDistrito(idDistrito);
		filtro.setNombreUnidad(nombreUnidad);
		filtro.setRazonSocial(nombreUnidad);
		filtro.setDepartamento(departamento);
		filtro.setProvincia(provincia);
		filtro.setDistrito(distrito);
		filtro.setRuc(ruc);
		filtro.setEstado(estado);
		filtro.setFecha(date);
		filtro.setProducto(producto);
		
		if (!idSector.equals("")) {
			filtro.setIdSector(Long.parseLong(idSector, 10));
		}
		if (!idSubSector.equals("")) {
			filtro.setIdSubSector(Long.parseLong(idSubSector, 10));
		}
		if (!idActividad.equals("")) {
			filtro.setIdActividad(Long.parseLong(idActividad, 10));
		}
		if (!idAgenteInstalacion.equals("")) {
			filtro.setIdAgenteInstalacion(Long.parseLong(idAgenteInstalacion, 10));
		}
		if (!idComponenteAlmacenamiento.equals("")) {
			filtro.setIdComponenteAlmacenamiento(Long.parseLong(idComponenteAlmacenamiento, 10));
		}
		filtro.setNumeroSerie(numeroSerie);
		if (!idProducto.equals("")) {
			filtro.setIdProducto(Long.parseLong(idProducto, 10));
		}		

		try {
			
			if(exportarExcel > 0) {
				log.info("Imprime desde MDIWS");
				
				String fileName = FILE_NAME + "-" + dateTimeFmt + FILE_NAME_EXTENSION;
				String contentType = "application/vnd.ms-excel";
				String headerKey = "Content-Disposition";
				String headerValue = String.format("attachment; filename=\"%s\"", fileName);
				
				log.info("Exportar Excel busquedaExportarExcel");
				exportarExcelDto = unidadSupervisadaService.busquedaExportarExcel(filtro, cuenta, exportarExcel);
				byte[] byteArr = exportarExcelDto.getOutArray();
			
				File file = new File(fileName);
				FileUtils.writeByteArrayToFile(file, byteArr);
				InputStream inputStream = FileUtils.openInputStream(file);
				response.setContentType(contentType);
				response.setHeader(headerKey, "attachment; filename=" + file.getName());
				response.setContentLength((int)file.length());
				FileCopyUtils.copy(inputStream, response.getOutputStream());
				
				log.info("DESCARGA FINALIZADA MDIWS");
			}
			
			if(ListaExportaciones.length > 0) {
				log.info("Imprime desde SIGUOWEB");
				
				String fileNameN = FILE_NAME + "-" + dateTimeFmt+ 'N' + FILE_NAME_EXTENSION;
				String contentTypeN = "application/vnd.ms-excel";
				String headerKeyN = "Content-Disposition";
				String headerValue = String.format("attachment; filename=\"%s\"", fileNameN);
				
				log.info("Exportar Excel busquedaExportarExcelLocal");		
				exportarExcelDtoNuevo = unidadSupervisadaService.busquedaExportarExcelLocal(filtro, cuenta,exportarExcel, ListaExportaciones, tipoRevisionSolicitud);
				byte[] byteArrN = exportarExcelDtoNuevo.getOutArray();
				
				File fileN = new File(fileNameN);
				FileUtils.writeByteArrayToFile(fileN, byteArrN);
				InputStream inputStreamN = FileUtils.openInputStream(fileN);
				response.setContentType(contentTypeN);
				response.setHeader(headerKeyN, "attachment; filename=" + fileN.getName());
				response.setContentLength((int)fileN.length());
				FileCopyUtils.copy(inputStreamN, response.getOutputStream());
				
				log.info("DESCARGA FINALIZADA SIGUOWEB");
			}
		} catch (IOException e) {
			log.error(e.getMessage());
			e.printStackTrace();
		}
	}
	// REQF-007 - BITMINDS - Fin

	@RequestMapping(value = "/busquedaSeleccionActividad", method = RequestMethod.GET)
	public String dialogSeleccionarBusquedaActividad(HttpSession session,
			Model model) {

		List<ActividadViewDTO> listaActividadPadreDTO = new ArrayList<ActividadViewDTO>();
		List<ActividadViewDTO> listaActividadHijoDTO = new ArrayList<ActividadViewDTO>();

		listaActividadPadreDTO = actividadService.listarActividadPadre();
		listaActividadHijoDTO = actividadService.listarActividadHijo();

		log.info("procesando GET para RequestMapping UnidiadSupervisada2/busquedaSeleccionActividad");

		String arbolActividades = "<li id='0' class='folder'>ACTIVIDADES"
				+ "<ul>";

		for (ActividadViewDTO actividadPadre : listaActividadPadreDTO) {
			arbolActividades += "<li id='" + actividadPadre.getIdActividad()
					+ "' class='folder'>" + actividadPadre.getNombre() + "<ul>";
			for (ActividadViewDTO actividadHijo : listaActividadHijoDTO) {
				if (actividadPadre.getIdActividad() == actividadHijo
						.getIdActividadPadre()) {

					arbolActividades += "<li id='"
							+ actividadHijo.getIdActividad() + "'>"
							+ actividadHijo.getNombre() + "</li>";
				}
			}
			arbolActividades += "</ul>";
		}
		arbolActividades += "</li>";

		model.addAttribute("arbolActividades", arbolActividades);
		return "unidadSupervisada/mantenimiento/dialogBusquedaActividad";
	}

	@RequestMapping(value = "/nuevaUnidadSupervisada", method = RequestMethod.GET)
	public String dialogCreacionUnidadSupervisada(HttpServletRequest request, HttpSession session,Model model) throws OrgaActiModuSeccException {
		List<ActividadViewDTO> listaActividadPadreDTO_ = new ArrayList<ActividadViewDTO>();
		List<ActividadViewDTO> listaActividadHijoDTO_ = new ArrayList<ActividadViewDTO>();

		listaActividadPadreDTO_ = actividadService.listarActividadPadre();
		listaActividadHijoDTO_ = actividadService.listarActividadHijo();
		
		/* OSINE_SFS-598 - RSIS 05 - Inicio */
		List<ActividadViewDTO> listaActividadHijoDTO = new ArrayList<ActividadViewDTO>();
		List<ActividadViewDTO> listaActividadPadreDTO = new ArrayList<ActividadViewDTO>();   
		
		OrgaActiModuSeccFilter filtro=new OrgaActiModuSeccFilter();

		filtro.setIdUnidadOrganica((Long) request.getSession().getAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_UNIDAD_ORGANICA_DIVISION));
		filtro.setFlagComponente(true);
	    List<OrgaActiModuSeccDTO> listaComponentes=orgaActiModuSeccService.listarModulosSeccion(filtro);
	    boolean existe=false;
	    
	   for(ActividadViewDTO registroActividadHija : listaActividadHijoDTO_){
		   existe=false;
		   for(OrgaActiModuSeccDTO registroOrga : listaComponentes){
			   if(registroOrga.getIdActividad()!=null && registroOrga.getIdActividad().getIdActividad()!=null && registroActividadHija.getIdActividad()!=null && registroActividadHija.getIdActividadPadre()!=null){
				   if(registroOrga.getIdActividad().getIdActividad().toString().equals(registroActividadHija.getIdActividad().toString())){
					   existe=true;
					   break;
				   }
			   }
		   }
		   if(existe){
			   listaActividadHijoDTO.add(registroActividadHija);
			   for(ActividadViewDTO registroActividadPadre : listaActividadPadreDTO_){
				   if(registroActividadHija.getIdActividadPadre()!=null && registroActividadPadre.getIdActividad()!=null){
					   if(registroActividadPadre.getIdActividad().toString().equals(registroActividadHija.getIdActividadPadre().toString())){
						   listaActividadPadreDTO.add(registroActividadPadre);
						   break;
					   }
				   }
			   }
		   }
	   }   
	   /* OSINE_SFS-598 - RSIS 05 - Fin */

		String arbolActividades = "<li id='0' class='folder'>ACTIVIDADES"
				+ "<ul>";

		for (ActividadViewDTO actividadPadre : listaActividadPadreDTO) {
			arbolActividades += "<li id='" + actividadPadre.getIdActividad()
					+ "' class='folder'>" + actividadPadre.getNombre() + "<ul>";
			for (ActividadViewDTO actividadHijo : listaActividadHijoDTO) {
				if (actividadPadre.getIdActividad().toString().equals(actividadHijo.getIdActividadPadre().toString())) {
				
					arbolActividades += "<li id='"
							+ actividadHijo.getIdActividad() + "'>"
							+ actividadHijo.getNombre() + "</li>";
				}
			}
			arbolActividades += "</ul>";
		}
		arbolActividades += "</li>";

		model.addAttribute("arbolActividades", arbolActividades);
		/* OSINE_SFS-598 - RSIS 06 - Inicio */
		return ConstantesWeb.Navegacion.PAGE_NUEVA_UNIDAD_SUPERVISADA;		
		/* OSINE_SFS-598 - RSIS 06 - Fin */
	}

	@RequestMapping(value = "/nuevo", method = RequestMethod.GET)
    public String unidadSupervisada(Long idActividad, Model model, HttpSession sesion) {
		log.info("ModuloActividadController - unidadSupervisada - nuevo");
		log.info("-- idActividad = " + idActividad);
		try {
		    initCreacionUnidadSup(sesion);
		    ActividadViewDTO actividadViewDTO = actividadService.getActividad(idActividad);
		    sesion.removeAttribute("unidadSupervisada");
		    /////////////////////////////////////////////////////////////////////
		    sesion.removeAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
		    sesion.setAttribute(Constantes.SESION_ID_ACTIVIDAD, idActividad);
		    /////////////////////////////////////////////////////////////////////	    
		    ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(sesion, idActividad);		    
		    // //////////////////////////////////////////////////////////////////////////////////////
		    List<ModuloXActividadViewDTO> listaModulosPorActividad = actividadService.listarModulosActividad(idActividad, "C");// actividadService_old.listarModulosPorActividad(idActividad, "C");
		    log.info("listaModulosPorActividad" + listaModulosPorActividad.size());
		    //////////////////////////////////////////////////////////////////////////
		    model.addAttribute("claseModulosUnidad", "moduloNuevo");
		    model.addAttribute("actividad", actividadViewDTO);
		    model.addAttribute("actividadConfiguracion", actividadConfiguracion);
		    model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
		    model.addAttribute("modo", "0");
		    // ////////////////////////////////////////////////////////////////////////////////////	
//		    Map<String, Object> parametros = new HashMap<String, Object>();
//		    parametros.put("idActividad", idActividad);
//		    parametros.put("tipoOperacion", "C");
		} catch (Exception ex) {
		    log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_NUEVO;
    }
	
	/* OSINE_SFS-598 - RSIS 04 - Inicio */
	@RequestMapping(value = "/componente", method = RequestMethod.POST)
	public String componente(Long idUnidad, String tipo, Model model, HttpSession sesion, HttpServletRequest request) {
		log.info("procesando POST para RequestMapping /componente");

		UnidadSupervisadaViewDTO unidadSup=null;
		ActividadViewDTO actividad=new ActividadViewDTO();	
		RegistroHidrocarburoViewDTO RHO=new RegistroHidrocarburoViewDTO();
		OrgaActiModuSeccFilter filtro=new OrgaActiModuSeccFilter();
		Long idUnidadSupervisada=null, idActividad=null;
		String codigoOsinergmin="", datosUnidadOperativa="";
		try {
			if(sesion.getAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA)!=null && sesion.getAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION)!=null){
				idUnidad=(Long) sesion.getAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA);
				tipo=(String) sesion.getAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION);
			}			
			if((idUnidad!=null) && !(tipo.equals(gob.osinergmin.siguoweb.util.Constantes.ACCION_TIPO_NUEVO))){
				Map<String, Object> datosUnidad=unidadSupervisadaService.getDatosUnidad(idUnidad);
				unidadSup=(UnidadSupervisadaViewDTO)datosUnidad.get("unidadSupervisada");
				actividad=(ActividadViewDTO)datosUnidad.get("actividad");

				@SuppressWarnings("unchecked")
				List<RegistroHidrocarburoViewDTO> listaRHO=(List<RegistroHidrocarburoViewDTO>) datosUnidad.get("RHO");
				if(listaRHO!=null && listaRHO.size()!=0){
					RHO=listaRHO.get(0);
				}
				filtro.setIdActividad(actividad.getIdActividad());
				idUnidadSupervisada=unidadSup.getIdUnidadSupervisada();
				codigoOsinergmin=unidadSup.getCodigoOsinergmin();
				idActividad=actividad.getIdActividad();				
			} else {
				
				actividad=actividadService.getActividad(idUnidad);
				filtro.setIdActividad(idUnidad);
				filtro.setIdUnidadOrganica((Long) request.getSession().getAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_UNIDAD_ORGANICA_DIVISION));
				idActividad=actividad.getIdActividad();
			}						
			filtro.setFlagComponente(true);

			List<OrgaActiModuSeccDTO> listaComponentes = orgaActiModuSeccService.listarModulosSeccion(filtro);

			// Usamos iterador para poder eliminar
			Iterator<OrgaActiModuSeccDTO> iterModulos = listaComponentes.iterator();

			while (iterModulos.hasNext()) {
			    OrgaActiModuSeccDTO modulo = iterModulos.next();
			    List<SeccionDTO> listaSeccion = new ArrayList<SeccionDTO>();
			    List<OrgaActiModuSeccDTO> listado;

			    // Reusamos el filtro
			    filtro.setFlagComponente(false);
			    filtro.setIdModulo(modulo.getIdModulo().getIdModulo());

			    listado = orgaActiModuSeccService.listarModulosSeccion(filtro);

			    if (listado == null || listado.isEmpty()) {
			        iterModulos.remove(); // No hay secciones, eliminamos módulo
			        continue;
			    }

			    // Verificar si es módulo con nombre especial
			    String nombreModulo = listado.get(0).getIdModulo().getDescripcion();
			    if ("Almacenamiento".equalsIgnoreCase(nombreModulo) || "Prueba Hermeticidad".equalsIgnoreCase(nombreModulo) ||
			        "Datos de la Unidad Operativa".equalsIgnoreCase(nombreModulo) || "Inspecciones de Tanques de GLP".equalsIgnoreCase(nombreModulo)) {

			        List<PersonalModuloSeccionDTO> personalModuloList = null;
			        Object obj = sesion.getAttribute("personalModuloList");
			        if (obj instanceof List) {
			            personalModuloList = (List<PersonalModuloSeccionDTO>) obj;
			        }

			        // Filtramos listado por permisos
			        Iterator<OrgaActiModuSeccDTO> iterSecciones = listado.iterator();
			        while (iterSecciones.hasNext()) {
			            OrgaActiModuSeccDTO componente = iterSecciones.next();
			            Long idModuloComp = componente.getIdModulo().getIdModulo();
			            Long idSeccionComp = componente.getIdSeccion().getIdSeccion();

			            boolean tienePermiso = false;

			            if (personalModuloList != null) {
			                for (PersonalModuloSeccionDTO permiso : personalModuloList) {
			                    if (idModuloComp.equals(permiso.getIdModulo()) &&
			                        idSeccionComp.equals(permiso.getIdSeccion())) {

			                        String tipoPermiso = permiso.getTipoPermiso();
			                        if (tipoPermiso != null && !tipoPermiso.trim().isEmpty()) {
			                            tienePermiso = true;
			                            break;
			                        }
			                    }
			                }
			            }

			            if (!tienePermiso) {
			                iterSecciones.remove(); // Eliminar secciones sin permiso
			            }
			        }
			    }

			    // Al final del filtro, si no quedaron secciones, eliminamos el módulo
			    if (listado.isEmpty()) {
			        iterModulos.remove();
			    } else {
			        // opcional: llenar listaSeccion si la necesitas más adelante
			        for (OrgaActiModuSeccDTO registro : listado) {
			            listaSeccion.add(registro.getIdSeccion());
			        }
			        // podrías guardar listaSeccion en un Map por módulo si lo necesitas luego
			    }
			}
					
			model.addAttribute("listaComponenteSeccion", listaComponentes);		
			model.addAttribute("actividad", actividad);
			model.addAttribute("IdActividad", idActividad);
			model.addAttribute("unidadOperativa", unidadSup);
			model.addAttribute("IdUnidadSupervisada", idUnidadSupervisada);
			model.addAttribute("codigoOsinergmin", codigoOsinergmin);
			if(unidadSup!=null && unidadSup.getNombreUnidad()!=null){
				datosUnidadOperativa="- " + unidadSup.getNombreUnidad();
				if(unidadSup.getCodigoOsinergmin()!=null){
					datosUnidadOperativa+=" - " + unidadSup.getCodigoOsinergmin();
				}
			}
			model.addAttribute("datosUnidadOperativa", datosUnidadOperativa);
			model.addAttribute("tipo", tipo);
			sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ESTADO_RHO, RHO); 
			sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_ACTIVIDAD, idActividad); 
			sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ACTIVIDAD, actividad);
			sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA, idUnidadSupervisada);
			sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_UNIDAD_SUPERVISADA, unidadSup);
			sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION, tipo);			
			if(listaComponentes!=null && listaComponentes.size()!=0){
				if(listaComponentes.get(0).getIdModulo()!=null){
					model.addAttribute("idPrimerModulo", listaComponentes.get(0).getIdModulo().getIdModulo());
				}
			}
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_CONTENIDO;
	}
	
	/* OSINE_SFS-598 - RSIS 04 - Inicio */
	@RequestMapping(value = "/componenteEliminar", method = RequestMethod.POST)
	public String componenteElimnar(Long idUnidad, String tipo, Model model, HttpSession sesion, HttpServletRequest request) {
		log.info("procesando POST para RequestMapping /componente");
		UnidadSupervisadaViewDTO unidadSup=null;
		ActividadViewDTO actividad=new ActividadViewDTO();	
		RegistroHidrocarburoViewDTO RHO=new RegistroHidrocarburoViewDTO();

		
		try {		
			UsuarioViewDTO usuarioViewDTO = new UsuarioViewDTO();
	        usuarioViewDTO.setCodigo(gob.osinergmin.siguoweb.util.Constantes.getUsuario(request));
	        usuarioViewDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress());
	        
			if((idUnidad!=null) && (tipo.equals(gob.osinergmin.siguoweb.util.Constantes.ACCION_TIPO_ELIMINAR))){
				Map<String, Object> datosUnidad=unidadSupervisadaService.getDatosUnidad(idUnidad);
				unidadSup=(UnidadSupervisadaViewDTO)datosUnidad.get("unidadSupervisada");
				actividad=(ActividadViewDTO)datosUnidad.get("actividad");

				@SuppressWarnings("unchecked")
				List<RegistroHidrocarburoViewDTO> listaRHO=(List<RegistroHidrocarburoViewDTO>) datosUnidad.get("RHO");
				if(listaRHO!=null && listaRHO.size()!=0){
					RHO=listaRHO.get(0);
				}
				RHO.setIdUnidadSupervisada(unidadSup.getIdUnidadSupervisada());
				unidadSupervisadaService.eliminarRegistroHidrocarburo(RHO, usuarioViewDTO);
						
			} 
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_BUSQUEDA;
	}
	
	
	@RequestMapping(value = "/limpiarSesion", method = RequestMethod.POST)
	public @ResponseBody String limpiarSesion(HttpSession sesion){
		log.info("procesando POST para RequestMapping /limpiarSesion");
		sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ESTADO_RHO, null); 
		sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_ACTIVIDAD, null); 
		sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ACTIVIDAD, null);
		sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA, null);
		sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_UNIDAD_SUPERVISADA, null);
		sesion.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION, null);	
		return ConstantesWeb.SUCCESS;
	}
	
	@RequestMapping(value = "/seccion", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> seccion(
	        @RequestParam("idModulo") Long idModulo,
	        Model model, HttpSession session, HttpServletRequest request)
	        throws UnidadSupervisadaException, OrgaActiModuSeccException {

		log.info("procesando POST para RequestMapping /seccion");
	
	    Map<String, Object> retorno = new HashMap<String, Object>();
	    List<SeccionDTO> listaSeccion = new ArrayList<SeccionDTO>();
	    OrgaActiModuSeccFilter filtro = new OrgaActiModuSeccFilter();
	    List<OrgaActiModuSeccDTO> listado;

	    filtro.setIdActividad((Long) request.getSession().getAttribute(
	            gob.osinergmin.siguoweb.util.Constantes.SESION_ID_ACTIVIDAD));
		filtro.setFlagComponente(false);
		filtro.setIdModulo(idModulo);		
	    listado = orgaActiModuSeccService.listarModulosSeccion(filtro);

	    // Si la lista está vacía, salimos temprano
	    if (listado == null || listado.isEmpty()) {
	        retorno.put("claseModulosUnidad", "seccion");
	        retorno.put("listaSeccion", listaSeccion);
	        return retorno;
	    }

	    // Obtenemos el nombre del módulo (de la primera entrada, ya que todas deben ser del mismo módulo)
	    String nombreModulo = listado.get(0).getIdModulo().getDescripcion();

	    // Solo aplicar filtro si el nombre del módulo coincide
	    if ("Almacenamiento".equalsIgnoreCase(nombreModulo) ||
	        "Datos de la Unidad Operativa".equalsIgnoreCase(nombreModulo)) {

	        List<PersonalModuloSeccionDTO> personalModuloList = null;
	        Object obj = session.getAttribute("personalModuloList");
	        if (obj instanceof List) {
	            personalModuloList = (List<PersonalModuloSeccionDTO>) obj;
	        }

	        Iterator<OrgaActiModuSeccDTO> iter = listado.iterator();
	        while (iter.hasNext()) {
	            OrgaActiModuSeccDTO componente = iter.next();
	            Long idModuloComp = componente.getIdModulo().getIdModulo();
	            Long idSeccionComp = componente.getIdSeccion().getIdSeccion();

	            boolean tienePermiso = false;

	            for (PersonalModuloSeccionDTO permiso : personalModuloList) {
	                Long idModuloPerm = permiso.getIdModulo();
	                Long idSeccionPerm = permiso.getIdSeccion();

	                if (idModuloComp.equals(idModuloPerm) && idSeccionComp.equals(idSeccionPerm)) {
	                    String tipoPermiso = permiso.getTipoPermiso();
	                    if (tipoPermiso != null && !tipoPermiso.trim().isEmpty()) {
	                        model.addAttribute("tipoPermiso", tipoPermiso);
	                        tienePermiso = true;
	                        break;
	                    }
	                }
	            }
		
	            if (!tienePermiso) {
	                iter.remove();
	            }
	        }
	    }
		
	    // Cargar solo los registros que quedan después del filtro (o todos si no se filtró)
	    for (OrgaActiModuSeccDTO registro : listado) {
			listaSeccion.add(registro.getIdSeccion());
		}		
		
		retorno.put("claseModulosUnidad", "seccion");			
		retorno.put("listaSeccion", listaSeccion);
	    if (!listaSeccion.isEmpty()) {
			retorno.put("idPrimerSeccion", listaSeccion.get(0).getIdSeccion());
		}
		return retorno;
	}
	/* OSINE_SFS-598 - RSIS 04 - Fin */
	
	@RequestMapping(value = "/editar", method = RequestMethod.GET)
	public String editar(Long unidadSupervisada, Model model, HttpSession sesion) {
		//cambiar el usuario
		sesion.setAttribute(Constantes.SESION_USUARIO, getUsuario());				
		log.info("procesando GET para RequestMapping /editar");
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = null;
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionesUnidad = null;
		List<ProductoViewDTO> listaProductos = null;
		List<CertificadoConformidadViewDTO> listaCertificados = null;
		List<RegistroHidrocarburoViewDTO> listaRho = null;
		List<DocuUnidadSupervisadaViewDTO> listaDocumentos = null;
		List<PlacaViewDTO> listaPlacas = null;
		List<AlmacenamientoViewDTO> listaAlmacenamiento = null;
		List<PolizaViewDTO> listaPoliza = null;
		EmpresaSupViewDTO empresa = null;
		UnidadSupervisadaViewDTO unidadSup=null;
		ActividadViewDTO actividad = null;					
		try {				
			Map<String, Object> datosUnidad = unidadSupervisadaService.getDatosUnidad(unidadSupervisada);
			unidadSup = (UnidadSupervisadaViewDTO)datosUnidad.get("unidadSupervisada");
			actividad = (ActividadViewDTO)datosUnidad.get("actividad");
			empresa = (EmpresaSupViewDTO)datosUnidad.get("empresaSupervisada");
			listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>)datosUnidad.get("direccionesEmpresa");
			listaRepresentantesLegalesEmpresaSupervisada = (List<EmpresaContactoViewDTO>)datosUnidad.get("representantes");
			listaDireccionesUnidad = (List<DireccionUnidadSupervisadaViewDTO>)datosUnidad.get("direccionesUnidad");
			listaRho = (List<RegistroHidrocarburoViewDTO>)datosUnidad.get("rhos");
			listaDocumentos = (List<DocuUnidadSupervisadaViewDTO>)datosUnidad.get("documentos");
			listaPlacas = (List<PlacaViewDTO>)datosUnidad.get("placas");
			listaAlmacenamiento = (List<AlmacenamientoViewDTO>)datosUnidad.get("almacenamientos");
			listaPoliza = (List<PolizaViewDTO>)datosUnidad.get("polizas");
			
			listaEmpresasSupervisadas = new ArrayList<EmpresaSupViewDTO>();			
			if(empresa!=null){
				listaEmpresasSupervisadas.add(empresa);
				empresa.setIndex(0);
			}			
			if(CollectionUtils.isEmpty(listaDireccionesEmpresaSupervisada)){
				listaDireccionesEmpresaSupervisada = new ArrayList<DireccionEmpSupViewDTO>();				
			}
			if(CollectionUtils.isEmpty(listaRepresentantesLegalesEmpresaSupervisada)){
				listaRepresentantesLegalesEmpresaSupervisada = new ArrayList<EmpresaContactoViewDTO>();				
			}
			if(CollectionUtils.isEmpty(listaDireccionesUnidad)){
				listaDireccionesUnidad = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaRho)){
				listaRho = new ArrayList<RegistroHidrocarburoViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaDocumentos)){
				listaDocumentos = new ArrayList<DocuUnidadSupervisadaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaPlacas)){
				listaPlacas = new ArrayList<PlacaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaAlmacenamiento)){
				listaAlmacenamiento = new ArrayList<AlmacenamientoViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaPoliza)){
				listaPoliza = new ArrayList<PolizaViewDTO>();
			}
			
			Long idActividad = actividad.getIdActividad();
			ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(sesion, idActividad);
			
			//trayendo los modulos
			List<ModuloXActividadViewDTO> listaModulosPorActividad = actividadService.listarModulosActividad(actividad.getIdActividad(), "E");
//			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(actividadBuscarModulo,"E");
			//eog hasta aqui vale todo
						
//		    Long actividad = null;
//			String codigoActividad = "";
//			log.info("-- listadoUnidadSupervisada = "+listadoUnidadSupervisada.size());	
//			for (UnidadSupervisadaDTO unidadSupervisadaDTO : listadoUnidadSupervisada) {
//			    if(unidadSupervisadaDTO.getIdUnidadSupervisada().equals(unidadSupervisada) ){
//					actividad = unidadSupervisadaDTO.getActividad().getIdActividad();
//					codigoActividad = unidadSupervisadaDTO.getActividad().getCodigo();
//			    }			    
//			}
//			ActividadConfiguracionDTO actividadConfiguracion = new ActividadConfiguracionDTO();
//			log.info("-- codigoActividad = "+codigoActividad);
//			if(!listadoUnidadSupervisada.isEmpty()){
//			    actividadConfiguracion = obtenerActividadConfiguracion(codigoActividad);
////			    idActividad = new Long(actividadConfiguracion.getTipoActividad());    
//			}
//			log.info("idActividad" + idActividad);
//			
//			Long actividadBuscarModulo = idActividad;
//			if(idActividad.equals(3L)){
//				actividadBuscarModulo = 1L;
//			}
//			sesion.setAttribute("unidadSupervisada", unidadSupervisada);
//			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(actividadBuscarModulo,"E");
//										
//			//dummy for ITF
//			ConfiguracionDTO configuracion = new ConfiguracionDTO();
//			configuracion.setIdUnidadMedida(2L);
//			configuracion.setMaximaCapacidad(new BigDecimal("500"));
//			configuracion.setMinimaCapacidad(new BigDecimal("0"));
//			UnidadMedidaDTO unidadMedida = new UnidadMedidaDTO();
//			ActividadDTO actividadDto = new ActividadDTO();			
//			String codigoOsinergmin = null;
//			String nombreComercial = null;
//			String Observaciones = null;
//			if(actividad.equals(1L)){
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("GAL");			
//				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("640");
//				actividadDto.setNombre("TRANPORTES DE COMBUSTIBLES LIQUIDOS Y/U OTROS PRODUCTOS DERIVADOS DE LOS HIDROCARBUROS EN CILINDROS");
//				codigoOsinergmin="39856";
//				nombreComercial="NOMBRE COMERCIAL";
//			}else if(actividad.equals(3L)){
////				unidadMedida.setId(2L);
////				unidadMedida.setNombreCorto("GAL");			
////				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("060");
//				actividadDto.setNombre("CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE COMBUSTIBLE LIQUIDOS Y OPDH");
//				codigoOsinergmin="18996";
//				nombreComercial="A & M TRANSPORTES S.R.L.";
//				Observaciones = "Con fecha 04/09/2013 se notificó al administrado la ficha de registro de hidrocarburos 18996-060-190813";
//			}else{
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("KG.");			
//				unidadMedida.setNombreLargo("KILOGRAMOS");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("074");
//				actividadDto.setNombre("LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");
//				codigoOsinergmin="1002380";
//				nombreComercial="DISTRIBUIDORA Y NEGOCIOS ARROYO VASQUEZ SAC";
//			}						
//			List<ProductoDTO> listaProductosxActividad = obtenerListaProductosxActividad();
//			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductosxActividad);
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
//			model.addAttribute("actividadDto", actividadDto);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
//			model.addAttribute("codigoOsinergmin",codigoOsinergmin);
//			model.addAttribute("nombreComercial",nombreComercial);
//			model.addAttribute("observaciones",Observaciones);
//			//chancando las listas
//			Map<String,Object> unidad = unidadSupervisadaService.getUnidadSupervisada(unidadSupervisada);
//			//TODO corregir
//			//listaEmpresasSupervisadas = (List<EmpresaSupervisadaDTOView>) unidad.get("listaEmpresasSupervisadas");
//			//listaDireccionesEmpresaSupervisada = (List<DireccionEmpresaSupDTOView>) unidad.get("listaDireccionesEmpresaSupervisada");
//			//listaRepresentantesLegalesEmpresaSupervisada =  (List<RepresentanteLegalDTOView>) unidad.get("listaRepresentantesLegalesEmpresaSupervisada");
//			listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
//			listaDireccionesEmpresaSupervisada  = (List<DireccionEmpSupViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
//			listaRepresentantesLegalesEmpresaSupervisada  = (List<EmpresaContactoViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS);
//			
//			listaInformesTecnicos = (List<InformeTecnicoDTOview>) sesion.getAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS);
//			
//			
//			listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) unidad.get("listaEmpresasSupervisadas");
//			listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>) unidad.get("listaDireccionesEmpresaSupervisada");
//			listaRepresentantesLegalesEmpresaSupervisada =  (List<EmpresaContactoViewDTO>) unidad.get("listaRepresentantesLegalesEmpresaSupervisada");
//						
//			
//			listaDireccionesUnidadSupervisada = (List<DireccionUnidadSupDTOView>) unidad.get("listaDireccionesUnidadSupervisada");
//			for (DireccionUnidadSupDTOView direccionUnidadSupDTO : listaDireccionesUnidadSupervisada) {
//			    if(idActividad.equals(new Long(1))){
//					direccionUnidadSupDTO.setCodigoTipoDireccion("01");
//					direccionUnidadSupDTO.setDescripcionTipoDireccion("PECNOCTACION");
//			    }else if(idActividad.equals(new Long(2))){
//					direccionUnidadSupDTO.setCodigoTipoDireccion("02");
//					direccionUnidadSupDTO.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//			    }
//			}
//			listaPolizas = (List<PolizaViewDTO>) unidad.get("listaPolizas");				
//			listaExpedientes = (List<ExpedienteDTO>) unidad.get("listaExpedientes");
//			listaCertificados = (List<CertificadoConformidadDTO>) unidad.get("listaCertificados");
//			listaInformesTecnicos = (List<InformeTecnicoDTOview>) unidad.get("listaInformesTecnicos");
//			//listaInformeTecnicoTransporte = listaInformesTecnicos; 
//			listaRegistrosHidrocarburos = (List<RegistroHidrocarburoDTO>) unidad.get("listaRho");//
//			listaPlacas= (List<PlacaDTO>) unidad.get("listaPlacas");
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
//			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
//			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, listaInformesTecnicos);
//			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRegistrosHidrocarburos);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPolizas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaExpedientes);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, ModuloDatosAlmacenamientoController.gerAlmacenamiento());
//			sesion.setAttribute(Constantes.SESION_LISTA_COMPARTIMIENTO, ModuloDatosAlmacenamientoController.getCompartimiento());
//			
//			log.info("listaModulosPorActividad" + listaModulosPorActividad.size());
//			log.info("unidadSupervisada" + unidadSupervisada);
//			
//			for (UnidadSupervisadaDTO unidadSupervisadaDTO : listadoUnidadSupervisada) {
//			    if(unidadSupervisadaDTO.equals(unidadSupervisada)){
//			    	idActividad = unidadSupervisadaDTO.getActividad().getIdActividad();
//			    }
//			}
//			log.info("idActividad" + idActividad);//	
			
			
			
			//eog desde aqui vale todo
			//seteamos las colecciones en sesion
			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, listaDireccionesUnidad);
			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductos);
			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaDocumentos);
			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRho);
			sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
			sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, listaAlmacenamiento);
			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPoliza);
			sesion.setAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, unidadSupervisada);									
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
			sesion.setAttribute(Constantes.SESION_ID_ACTIVIDAD, actividad.getIdActividad());
			model.addAttribute("actividad", actividad);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
			model.addAttribute("codigoOsinergmin",unidadSup.getCodigoOsinergmin());
			model.addAttribute("nombreComercial",unidadSup.getNombreUnidad());
			model.addAttribute("observaciones",""); //TODO corregir
			model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
			model.addAttribute("claseModulosUnidad", "moduloEditar");
//            model.addAttribute("actividadConfiguracion", actividadConfiguracion);
			//model.addAttribute("idUnidadSupervisadaMant", unidadSupervisada);
			model.addAttribute("actividadConfiguracion", actividadConfiguracion);
			model.addAttribute("modo", "1");
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_EDITAR;
	}
	
	@RequestMapping(value = "/detalle", method = RequestMethod.GET)
	public String detalle(Long unidadSupervisada, Model model, HttpSession sesion) {
		log.info("procesando GET para RequestMapping /detalle");
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = null;
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionesUnidad = null;
		List<ProductoViewDTO> listaProductos = null;
		List<CertificadoConformidadViewDTO> listaCertificados = null;
		List<RegistroHidrocarburoViewDTO> listaRho = null;
		List<DocuUnidadSupervisadaViewDTO> listaDocumentos = null;
		List<PlacaViewDTO> listaPlacas = null;
		List<AlmacenamientoViewDTO> listaAlmacenamiento = null;
		List<PolizaViewDTO> listaPoliza = null;
		EmpresaSupViewDTO empresa = null;
		UnidadSupervisadaViewDTO unidadSup=null;
		ActividadViewDTO actividad = null;						
		try {				
			Map<String, Object> datosUnidad = unidadSupervisadaService.getDatosUnidad(unidadSupervisada);
			unidadSup = (UnidadSupervisadaViewDTO)datosUnidad.get("unidadSupervisada");
			actividad = (ActividadViewDTO)datosUnidad.get("actividad");
			empresa = (EmpresaSupViewDTO)datosUnidad.get("empresaSupervisada");
			listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>)datosUnidad.get("direccionesEmpresa");
			listaRepresentantesLegalesEmpresaSupervisada = (List<EmpresaContactoViewDTO>)datosUnidad.get("representantes");
			listaDireccionesUnidad = (List<DireccionUnidadSupervisadaViewDTO>)datosUnidad.get("direccionesUnidad");
			listaRho = (List<RegistroHidrocarburoViewDTO>)datosUnidad.get("rhos");
			listaDocumentos = (List<DocuUnidadSupervisadaViewDTO>)datosUnidad.get("documentos");
			listaPlacas = (List<PlacaViewDTO>)datosUnidad.get("placas");
			listaAlmacenamiento = (List<AlmacenamientoViewDTO>)datosUnidad.get("almacenamientos");
			listaPoliza = (List<PolizaViewDTO>)datosUnidad.get("polizas");
			
			listaEmpresasSupervisadas = new ArrayList<EmpresaSupViewDTO>();			
			if(empresa!=null){
				listaEmpresasSupervisadas.add(empresa);
				empresa.setIndex(0);
			}			
			if(CollectionUtils.isEmpty(listaDireccionesEmpresaSupervisada)){
				listaDireccionesEmpresaSupervisada = new ArrayList<DireccionEmpSupViewDTO>();				
			}
			if(CollectionUtils.isEmpty(listaRepresentantesLegalesEmpresaSupervisada)){
				listaRepresentantesLegalesEmpresaSupervisada = new ArrayList<EmpresaContactoViewDTO>();				
			}
			if(CollectionUtils.isEmpty(listaDireccionesUnidad)){
				listaDireccionesUnidad = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaRho)){
				listaRho = new ArrayList<RegistroHidrocarburoViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaDocumentos)){
				listaDocumentos = new ArrayList<DocuUnidadSupervisadaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaPlacas)){
				listaPlacas = new ArrayList<PlacaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaAlmacenamiento)){
				listaAlmacenamiento = new ArrayList<AlmacenamientoViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaPoliza)){
				listaPoliza = new ArrayList<PolizaViewDTO>();
			}
			
			
			//trayendo los modulos
			List<ModuloXActividadViewDTO> listaModulosPorActividad = actividadService.listarModulosActividad(actividad.getIdActividad(), "E");
			
			//eog desde aqui vale todo
			//seteamos las colecciones en sesion
			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, listaDireccionesUnidad);
			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductos);
			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaDocumentos);
			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRho);
			sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
			sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, listaAlmacenamiento);
			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPoliza);
			sesion.setAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, unidadSupervisada);
			sesion.setAttribute(Constantes.SESION_ID_ACTIVIDAD, actividad.getIdActividad());
			
			Long idActividad = actividad.getIdActividad();
			ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(sesion, idActividad);
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
			sesion.setAttribute(Constantes.SESION_ID_ACTIVIDAD, actividad.getIdActividad());
			model.addAttribute("actividad", actividad);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
			model.addAttribute("codigoOsinergmin",unidadSup.getCodigoOsinergmin());
			model.addAttribute("nombreComercial",unidadSup.getNombreUnidad());
			model.addAttribute("observaciones",""); //TODO corregir
			model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
			model.addAttribute("claseModulosUnidad", "moduloDetalle");
            model.addAttribute("actividadConfiguracion", actividadConfiguracion);
            model.addAttribute("idUnidadSupervisadaMant", unidadSupervisada);
            model.addAttribute("modo", "2");
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_EDITAR;
	}

	/**
	 * Devuelve el usuario de sesion
	 * @return
	 */
	private UsuarioViewDTO getUsuario(){
		UsuarioViewDTO usuarioView = new UsuarioViewDTO();
		usuarioView.setCodigo("USU01");
		usuarioView.setTerminal("terminal");
		return usuarioView;
	}
	
    /**
     * Iniciar las listas en sesion
     * @param sesion Session Http
     */
    private void initCreacionUnidadSup(HttpSession sesion) {    	
		log.info("inicio initCreacionUnidadSup");		
		//cambiar el usuario
		sesion.setAttribute(Constantes.SESION_USUARIO, getUsuario());
		// modulo datos empresa
		sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, new ArrayList<EmpresaSupViewDTO>());
		sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, new ArrayList<DireccionEmpSupViewDTO>());
		sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, new ArrayList<EmpresaContactoViewDTO>());
		//modulo direcciones unidad supervisada	
				sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, new ArrayList<DireccionUnidadSupervisadaViewDTO>());
		// modulo datos tecnicos local de venta
		sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, new ArrayList<ProductoViewDTO>());
		sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, new ArrayList<CertificadoConformidadViewDTO>());
		// modulo datos tecnicos transporte
		//sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, new ArrayList<InformeTecnicoDTOview>());	
		//modulo datos documentos
		sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, new ArrayList<DocuUnidadSupervisadaViewDTO>());
		//modulo datos rho
		sesion.setAttribute(Constantes.SESION_LISTA_RHO, new ArrayList<RegistroHidrocarburoViewDTO>());
		//modulo datos placas
		sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, new ArrayList<PlacaViewDTO>());
		//modulo datos almacenamiento
		sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, new ArrayList<AlmacenamientoViewDTO>());	
		//modulo datos poliza
		sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, new ArrayList<PolizaViewDTO>());
		log.info("fin initCreacionUnidadSup");
    }

    private ActividadConfiguracionDTO obtenerActividadConfiguracion(HttpSession sesion, Long idActividad) {
	System.out.println("-- inicio - obtenerActividadConfiguracion --");
	System.out.println("-- idActividad = "+idActividad);	
	ActividadConfiguracionDTO actividadConfiguracion = null;
	try{
	    actividadConfiguracion = unidadSupervisadaService.obtenerActividadConfiguracion(idActividad);
	    if(actividadConfiguracion == null){
		actividadConfiguracion = new ActividadConfiguracionDTO();
		actividadConfiguracion.setGuardarDireccion(true);
		actividadConfiguracion.setIdActividad(idActividad);
		actividadConfiguracion.setNameTipoDireccion("Dirección");
		actividadConfiguracion.setTieneDireccion(true);
		actividadConfiguracion.setTipoActividad("LOCAL");
	    }
	    
	}catch(Exception ex){
	    ex.printStackTrace();
	}
	System.out.println("-- fin - obtenerActividadConfiguracion --");
//		if (idActividad.equals(1701L)) {
//		    actividadConfiguracion.setNameTipoDireccion("Dirección Establecimiento");
//		    actividadConfiguracion.setTieneDireccion(true);
//		    actividadConfiguracion.setIdActividad(idActividad);
//		    actividadConfiguracion.setGuardarDireccion(true);
//		    actividadConfiguracion.setTipoActividad("LOCAL");
//		} else if (idActividad.equals(1816L)) {
//			actividadConfiguracion.setNameTipoDireccion("");
//		    actividadConfiguracion.setTieneDireccion(false);
//		    actividadConfiguracion.setIdActividad(idActividad);
//		    actividadConfiguracion.setGuardarDireccion(false);
//		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
//		} 
		/*else if (idActividad.equals(XXXXL)) {
			// AQUI LA LOGICA PARA ACTIVIDADES CON DIRECCION DE PERNOCTACION			
			actividadConfiguracion.setNameTipoDireccion("Dirección de Pernoctación ");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} */		
		/* LOGICA ANTIGUA
		if (idActividad.equals(2L)) {
		    actividadConfiguracion.setNameTipoDireccion("Dirección Establecimiento");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(true);
		    actividadConfiguracion.setTipoActividad("LOCAL");
		} else if (idActividad.equals(3L)) {
		    actividadConfiguracion.setNameTipoDireccion("Dirección Establecimiento");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(true);
		    actividadConfiguracion.setTipoActividad("LOCAL");
		} else if (idActividad.equals(7L)) {
		    actividadConfiguracion.setNameTipoDireccion("");
		    actividadConfiguracion.setTieneDireccion(false);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} else if (idActividad.equals(9L)) {
		    actividadConfiguracion.setNameTipoDireccion("");
		    actividadConfiguracion.setTieneDireccion(false);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} else if (idActividad.equals(5L)) {
		    actividadConfiguracion.setNameTipoDireccion("Dirección de Pernoctación ");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} else if (idActividad.equals(6L)) {
		    actividadConfiguracion.setNameTipoDireccion("Dirección de Pernoctación ");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} */		
		sesion.setAttribute(Constantes.SESION_ACTIVIDAD_CONFIGURACION, actividadConfiguracion);
		return actividadConfiguracion;
    }
    
	/**
	 * verifica si la empresa es valida
	 * @param model
	 * @param session
	 * @return
	 */
	@RequestMapping ( value = "/isEmpresaValida" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> isEmpresaValida(Model model, HttpSession session){
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) session.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>) session.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = (List<EmpresaContactoViewDTO>) session.getAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS);
		if(!CollectionUtils.isEmpty(listaEmpresasSupervisadas) && !CollectionUtils.isEmpty(listaDireccionesEmpresaSupervisada) && !CollectionUtils.isEmpty(listaRepresentantesLegalesEmpresaSupervisada)) {			
			map.put("resultado", 0);
		}else {
			map.put("resultado", 1);
		}				
		return map;
	}
	
//	/**
//	 * Retorna constantes javascript para la aplicacion
//	 * @param sesion
//	 * @param model
//	 * @param request
//	 * @param response
//	 */
//	@RequestMapping ( value = "/constantes.js" , method = RequestMethod.GET )//, produces=MediaType.TEXT_HTML_VALUE)
//	public void getConstantes(HttpSession sesion, Model model, HttpServletRequest request, HttpServletResponse response){
//		response.setContentType("html=text/html");
//	    response.setCharacterEncoding("UTF-8");
//	    
//	    String contenido = "var aplicationBase = '"+request.getContextPath()+"';";
//	    //response.
//	    //return 					
//	}
}
