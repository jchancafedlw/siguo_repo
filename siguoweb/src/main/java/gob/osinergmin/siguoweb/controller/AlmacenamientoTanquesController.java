/**
* Resumen
* Objeto			: AlmacenamientoTanquesController.java
* Descripción		: Objeto Controller para el manejo del mantenimiento de los Almacenes (tanques).
* PR de Creación	: OSINE_SFS-598-RSIS21.
* Autor				: Hernan Torres Saenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.controller;
import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoDTO;
import gob.osinergmin.mdicommon.domain.dto.CompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoXCompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoHerTempDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoTempDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.ProductoXCompartimientoTempDTO;
import gob.osinergmin.siguoweb.service.AlmacenamientoService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.NivelExistenciaCombustibleService;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaProductoException;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.beans.PropertyEditorSupport;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/almacenamiento")
public class AlmacenamientoTanquesController {

	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoTanquesController.class);
        
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
    private UnidadMedidaService unidadMedidaServiceNeg;
    
    @Inject
    private ProductoService productoService;
    
    @Inject
    private AlmacenamientoService almacenamientoService;
    
	@Inject
	private NivelExistenciaCombustibleService nivelExistenciaCombustibleService;
	
	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
	
    String mensajeError="";
    
    @RequestMapping(value = "/abrirAlmacenamiento", method = RequestMethod.GET)
	public String abrirAlmacenamiento(Long idUnidadSupervisada, Model model, HttpSession sesion,HttpServletRequest request) {
		//cambiar el usuario
		sesion.setAttribute(Constantes.SESION_USUARIO, Constantes.getUsuario(request));				
		log.info("procesando GET para RequestMapping /abrirAlmacenamiento");
		try {
			ActividadViewDTO actividad=(ActividadViewDTO) sesion.getAttribute(Constantes.SESION_ACTIVIDAD);
			if(idUnidadSupervisada == null) {
				idUnidadSupervisada= (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
	
			}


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
		           
			            if(nomModuCom.equalsIgnoreCase("Almacenamiento")) {
			            	if(nomSeccCom.equalsIgnoreCase("Tanques de CL")) {
				             String tipoPermiso = permiso.getTipoPermiso(); // "R", "W", etc.
				 			 model.addAttribute("tipoPermiso", tipoPermiso);

			            	}
			            }
		            } 	
		        }
		    }
			}
			catch (Exception e) {
				log.error("error en tiempo de ejecucion", e);
			}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_ALMACENAMIENTO;
	}

	// REQF-002 - BITMINDS - Inicio
	@RequestMapping(value = "/getTipoEstadoProductoLst", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> getTipoEstadoProductoLst(
			HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> resultado = new HashMap<String, Object>();
		try {
			List<MaestroColumnaDTO> tipoEstadoProductoLst =
					maestroColumnaServiceNeg.findByDominioAplicacion(
							Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
							Constantes.APPLICACION);
			if(tipoEstadoProductoLst!=null && tipoEstadoProductoLst.size()>0) {
				resultado.put("tipoEstadoProductoLst",tipoEstadoProductoLst);
			}
		} catch (Exception e) {
			log.error("Error en getTipoEstadoProductoLst,",e);
		}
		return resultado;
	}
	// REQF-002 - BITMINDS - Fin

    @RequestMapping(value = "/abrirMantenimientoAlmacenamiento", method = RequestMethod.POST)
    public String abrirMantenimientoAlmacenamiento (String accion,AlmacenamientoDTO almacenamiento, HttpSession sesion, Model model ) throws UnidadMedidaException {	
        log.info("abrirMantenimientoAlmacenamiento");
        model.addAttribute("accionAlmacenamiento", accion);
        model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));

        // Combo Mes de Fabricacion
        List<MaestroColumnaDTO> listaMes = maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION,Constantes.APPLICACION);
        if(listaMes!=null && listaMes.size()>0)
        	model.addAttribute("listadoMesesFabricacion", listaMes);
        
        // Combo Ubicacion
        List<MaestroColumnaDTO> listaUbicacion=maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_INSTALACION_TANQUE_CL,Constantes.APPLICACION);
        if(listaUbicacion!=null && listaUbicacion.size()>0)
        	model.addAttribute("listadoUbicacion", listaUbicacion);
        
        // Combo UM
        String[] unidades = Constantes.UM_LONGITUD_DIAMETRO.split(",");
        List<UnidadMedidaDTO> listaUM = new ArrayList <UnidadMedidaDTO>();
        
        for (int i = 0; i < unidades.length; i++) {
        	List<UnidadMedidaDTO> unidadList=unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(unidades[i]);
        	if(unidadList!=null && unidadList.size()!=0)
        		listaUM.add(unidadList.get(0));
        }
        if(listaUM!=null && listaUM.size()>0){
        	model.addAttribute("listadoUMLongitud", listaUM);
            model.addAttribute("listadoUMDiametro", listaUM);
        }
                
        // REQF-002 - BITMINDS - Inicio
        List<MaestroColumnaDTO> listaTipoTanqueCL = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_TANQUE_TANCL,Constantes.APPLICACION);
		if(listaTipoTanqueCL!=null && listaTipoTanqueCL.size()>0) {
			for (MaestroColumnaDTO maestroColumnaDTO : listaTipoTanqueCL) {
				if (maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_TANQUE_TANCL_CILINDRICO)) {
					model.addAttribute("tipoTanqueCilindrico", maestroColumnaDTO);
				} else if (maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_TANQUE_TANCL_ELIPTICO)) {
					model.addAttribute("tipoTanqueEliptico", maestroColumnaDTO);
				} else if (maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_TANQUE_TANCL_RECTANGULAR)) {
					model.addAttribute("tipoTanqueRectangular", maestroColumnaDTO);
				} else if (maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_TANQUE_TANCL_CUADRADO)) {
					model.addAttribute("tipoTanqueCuadrado", maestroColumnaDTO);
				}
			}
			model.addAttribute("listadoTipoTanqueCL", listaTipoTanqueCL);
		}

        List<MaestroColumnaDTO> listaTipoPared = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_PARED,Constantes.APPLICACION);
        if(listaTipoPared!=null && listaTipoPared.size()>0)
        	model.addAttribute("listadoTipoPared", listaTipoPared);
        
        List<MaestroColumnaDTO> listaTipoMaterial = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_MATERIAL_TANQUE_CL,Constantes.APPLICACION);
        if(listaTipoMaterial!=null && listaTipoMaterial.size()>0)
        	model.addAttribute("listadoTipoMaterial", listaTipoMaterial);            
  
        List<MaestroColumnaDTO> listaTipoEstado = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_ESTADO_TANCL,Constantes.APPLICACION);
        if(listaTipoEstado!=null && listaTipoEstado.size()>0)
        	model.addAttribute("listadoTipoEstado", listaTipoEstado);            

        List<UnidadMedidaDTO> umTipoMaterialLST = unidadMedidaServiceNeg.listarUnidadPorIdentificador("TIPO_MATERIAL-TM");
        model.addAttribute("umTipoMaterialLST", umTipoMaterialLST);
        // REQF-002 - BITMINDS - Fin
                                
        if(accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
        	model.addAttribute("almacenamiento", almacenamiento);
        }
        
        if(accion.equals(Constantes.ACCION_NUEVO)){
        	almacenamiento.setCapacidad(new BigDecimal(0));
        	model.addAttribute("almacenamiento", almacenamiento);
	    	model.addAttribute("longitudDiametroInicial", Constantes.UNIDAD_MEDIDA_POR_DEFECTO_DIAMETRO_LONGITUD);
	    	model.addAttribute("ubicacionInicial", Constantes.UBICACION_POR_DEFECTO_ALMACENAMIENTO);
        }
    	model.addAttribute("idItem", "");

        return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_ALMACENAMIENTO;
    }
    
    @RequestMapping(value = "/abrirMantenimientoAlmacenamientoTemp", method = RequestMethod.POST)
    public String abrirMantenimientoAlmacenamientoTemp (String accion,AlmacenamientoHerTempDTO almacenamiento, HttpSession sesion, Model model ) throws UnidadMedidaException {	
        log.info("abrirMantenimientoAlmacenamiento");
        model.addAttribute("accionAlmacenamiento", accion);
        model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));

        // Combo Mes de Fabricacion
        List<MaestroColumnaDTO> listaMes = maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION,Constantes.APPLICACION);
        if(listaMes!=null && listaMes.size()>0)
        	model.addAttribute("listadoMesesFabricacion", listaMes);
        
        // Combo Ubicacion
        List<MaestroColumnaDTO> listaUbicacion=maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_INSTALACION_TANQUE_CL,Constantes.APPLICACION);
        if(listaUbicacion!=null && listaUbicacion.size()>0)
        	model.addAttribute("listadoUbicacion", listaUbicacion);
        
        // Combo UM
        String[] unidades = Constantes.UM_LONGITUD_DIAMETRO.split(",");
        List<UnidadMedidaDTO> listaUM = new ArrayList <UnidadMedidaDTO>();
        
        for (int i = 0; i < unidades.length; i++) {
        	List<UnidadMedidaDTO> unidadList=unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(unidades[i]);
        	if(unidadList!=null && unidadList.size()!=0)
        		listaUM.add(unidadList.get(0));
        }
        if(listaUM!=null && listaUM.size()>0){
        	model.addAttribute("listadoUMLongitud", listaUM);
            model.addAttribute("listadoUMDiametro", listaUM);
        }
                
        // REQF-002 - BITMINDS - Inicio
        List<MaestroColumnaDTO> listaTipoTanqueCL = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_TANQUE_TANCL,Constantes.APPLICACION);
		if(listaTipoTanqueCL!=null && listaTipoTanqueCL.size()>0) {
			for (MaestroColumnaDTO maestroColumnaDTO : listaTipoTanqueCL) {
				if (maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_TANQUE_TANCL_CILINDRICO)) {
					model.addAttribute("tipoTanqueCilindrico", maestroColumnaDTO);
				} else if (maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_TANQUE_TANCL_ELIPTICO)) {
					model.addAttribute("tipoTanqueEliptico", maestroColumnaDTO);
				} else if (maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_TANQUE_TANCL_RECTANGULAR)) {
					model.addAttribute("tipoTanqueRectangular", maestroColumnaDTO);
				} else if (maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_TANQUE_TANCL_CUADRADO)) {
					model.addAttribute("tipoTanqueCuadrado", maestroColumnaDTO);
				}
			}
			model.addAttribute("listadoTipoTanqueCL", listaTipoTanqueCL);
		}

        List<MaestroColumnaDTO> listaTipoPared = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_PARED,Constantes.APPLICACION);
        if(listaTipoPared!=null && listaTipoPared.size()>0)
        	model.addAttribute("listadoTipoPared", listaTipoPared);
        
        List<MaestroColumnaDTO> listaTipoMaterial = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_MATERIAL_TANQUE_CL,Constantes.APPLICACION);
        if(listaTipoMaterial!=null && listaTipoMaterial.size()>0)
        	model.addAttribute("listadoTipoMaterial", listaTipoMaterial);            
  
        List<MaestroColumnaDTO> listaTipoEstado = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_ESTADO_TANCL,Constantes.APPLICACION);
        if(listaTipoEstado!=null && listaTipoEstado.size()>0)
        	model.addAttribute("listadoTipoEstado", listaTipoEstado);            

        List<UnidadMedidaDTO> umTipoMaterialLST = unidadMedidaServiceNeg.listarUnidadPorIdentificador("TIPO_MATERIAL-TM");
        model.addAttribute("umTipoMaterialLST", umTipoMaterialLST);
        // REQF-002 - BITMINDS - Fin
                                
        if(accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
        	model.addAttribute("almacenamiento", almacenamiento);
        }
        
        if(accion.equals(Constantes.ACCION_NUEVO)){
        	almacenamiento.setCapacidadTotal(new BigDecimal(0));
        	model.addAttribute("almacenamiento", almacenamiento);
	    	model.addAttribute("longitudDiametroInicial", Constantes.UNIDAD_MEDIDA_POR_DEFECTO_DIAMETRO_LONGITUD);
	    	model.addAttribute("ubicacionInicial", Constantes.UBICACION_POR_DEFECTO_ALMACENAMIENTO);
        }
    	model.addAttribute("idItem", almacenamiento.getIdItem());

        return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_ALMACENAMIENTO;
    }
    
    @RequestMapping(value = "/findAlmacenamientos", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findAlmacenamientos(
            Long idUnidadSupervisada, int rows, int page, HttpSession sesion, HttpServletRequest request) {
    	log.info("-- findAlmacenamientos --");
    	Map<String, Object> map = new HashMap<String, Object>();

		try {
			log.info("procesando GET para RequestMapping de /findAlmacenamientos");
			
			if(idUnidadSupervisada == null) {
				idUnidadSupervisada= (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
			}
			
			List<AlmacenamientoDTO> listaAlmacenamiento = new ArrayList<AlmacenamientoDTO>();
			
            if (idUnidadSupervisada != null) {
				AlmacenamientoDTO almacenamientoDTO = new AlmacenamientoDTO();
				almacenamientoDTO.setIdUnidadSupervisada(idUnidadSupervisada);
				listaAlmacenamiento = almacenamientoService.listarAlmacenamientos(almacenamientoDTO);
			}

			int indiceInicial = -1;
			int indiceFinal = -1;
            Long contador = (long) listaAlmacenamiento.size();
			Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }
			
            if (numeroFilas < page) {
                page = numeroFilas.intValue();
            }
            if (page == 0) {
                rows = 0;
            }
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
            List<AlmacenamientoDTO> listaAlmacenamientoPaginada = listaAlmacenamiento.subList(
                    indiceInicial > listaAlmacenamiento.size() ? listaAlmacenamiento.size() : indiceInicial,
                    indiceFinal > listaAlmacenamiento.size() ? listaAlmacenamiento.size() : indiceFinal
            );
	    	
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaAlmacenamientoPaginada);

		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
//	List<GenericBeanDTO> result = null;
//	Map<String,Object> resultado = new HashMap<String, Object>();
//	CompartimientoDTO compartimientoDTO = null;
//	try {
//		resultado.put("resultado", ConstantesWeb.SUCCESS);
//		compartimientoDTO = almacenamientoService.getCompartimientoById(idCompartimiento);
//		result = nivelExistenciaCombustibleService.listarCompartimientosUnidadSupervisadaProductoBean2(idUnidadSupervisada, idProducto, idCompartimiento, soloActivos.booleanValue());
//	} catch (Exception ex) {
//		resultado.put("resultado", ConstantesWeb.ERROR);
//		log.error("Ocurró un error al procesar el RequestMapping /almacenamiento/procesarCompartimientosUnidadSupervisadaProducto", ex);
//	}
//	resultado.put("lista", result);
//	resultado.put("compartimiento", compartimientoDTO);
//	return resultado;
//}
    

    @RequestMapping(value = "/findAlmacenamientosTemporales", method = RequestMethod.GET)
    public @ResponseBody String findAlmacenamientosTemporales(
            Long idUnidadSupervisadaTemp, int rows, int page, HttpServletResponse response, HttpSession sesion) {
        
        log.info("-- findAlmacenamientosTemp --");
		if(idUnidadSupervisadaTemp == null) {
			idUnidadSupervisadaTemp= (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
        
		}
        List<AlmacenamientoHerTempDTO> listaAlmacenamientoTemp  = null;
        Map<String, Object> mapTemp = new HashMap<String, Object>();
        AlmacenamientoHerTempDTO almacenamientoTempDTO = new AlmacenamientoHerTempDTO();

        try {
            // Validación de parámetros y obtención de datos
            if (idUnidadSupervisadaTemp != null) {
                almacenamientoTempDTO.setIdUnidadSupervisadaTemp(idUnidadSupervisadaTemp);
                listaAlmacenamientoTemp = almacenamientoService.listarAlmacenamientosTemp(almacenamientoTempDTO);
                log.info("Lista de almacenamientos temporales: " + listaAlmacenamientoTemp);
            }

            for (AlmacenamientoHerTempDTO almacenamientoTemp : listaAlmacenamientoTemp) {
            	if (almacenamientoTemp.getCapacidad() == null) {
            		almacenamientoTemp.setCapacidadAlmacenamientoGrilla("0");
            	}
            }
            // Lógica de paginación
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = Math.min(indiceInicial + rows, listaAlmacenamientoTemp.size());

            log.info("Cálculo de paginación - Indice inicial: " + indiceInicial + ", Indice final: " + indiceFinal);

            List<AlmacenamientoHerTempDTO> listaAlmacenamientoPaginadaTemp = listaAlmacenamientoTemp.subList(indiceInicial, indiceFinal);
            log.info("Lista de almacenamientos temporales paginada: " + listaAlmacenamientoPaginadaTemp);

            // Construir la respuesta en formato Map
            mapTemp.put("resultado", ConstantesWeb.SUCCESS);
            mapTemp.put("total", (listaAlmacenamientoTemp.size() / rows) + 1);
            mapTemp.put("pagina", page);
            mapTemp.put("registros", listaAlmacenamientoTemp.size());
            mapTemp.put("filas", listaAlmacenamientoPaginadaTemp);

        } catch (Exception e) {
            log.error("Error en findAlmacenamientosTemporales: " + e.getMessage(), e);
            mapTemp.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            mapTemp.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
        }

        // Convertir el Map a JSON String utilizando ObjectMapper
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(mapTemp);
        } catch (Exception e) {
            log.error("Error al convertir el Map a JSON: " + e.getMessage(), e);
            return "{\"resultado\": \"error\", \"mensaje\": \"Error al procesar la respuesta\"}";
        }
    }
    

    
    @RequestMapping(value = "/findMaestroByCodigo", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> findAlmacenamientos(Long codigo, HttpSession sesion,HttpServletRequest request) {    		
    	Map<String, Object> resultado = new HashMap<String, Object>();
    		try {

            	List<MaestroColumnaDTO> lstMaestro = maestroColumnaServiceNeg.findByIdMaestroColumna(codigo);

    			
    		resultado.put("lstMaestro",lstMaestro);

    		} catch (Exception e) {
    			log.error("Error en findMaestroByCodigo,",e);
    		}
    		return resultado;
    	}
    
    
    
    @RequestMapping(value = "/guardarAlmacenamiento", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarAlmacenamiento(
    		String accion, AlmacenamientoDTO almacenamiento, String flag, HttpServletRequest request, HttpSession session, Model model){
        log.info("procesando guardarAlmacenamiento");
        Map<String, Object> salida = new HashMap<String, Object>();

		List<AlmacenamientoDTO> listaAlmacenamientos = new ArrayList<AlmacenamientoDTO>();

        if (almacenamiento.getIdUnidadSupervisada() != null) {
			AlmacenamientoDTO almacenamientoDTO = new AlmacenamientoDTO();
			almacenamientoDTO.setIdUnidadSupervisada(almacenamiento.getIdUnidadSupervisada());
			listaAlmacenamientos = almacenamientoService.listarAlmacenamientos(almacenamientoDTO);
		}
        
        // Validar si el tanque ya existe en la lista con un for
        if(flag.equals("true")) {
       	 for (AlmacenamientoDTO dto : listaAlmacenamientos) {
                if (dto.getNumero().equals(almacenamiento.getNumero())) {
                	mensajeError= ConstantesWeb.mensajes.MSG_VALIDACION_NUMERO_TANQUE_EXISTE;

                    log.error("Error: El tanque con número " + almacenamiento.getNumero() + " ya existe.");
                    salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
                    return salida;

                }
            } 
        }
        
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	        	
            if(accion.equals(Constantes.ACCION_MODIFICAR)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
            	
        		salida=almacenamientoService.actualizarAlmacenamientoTanque(almacenamiento, usuarioDTO);
            }else if(accion.equals(Constantes.ACCION_NUEVO)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
              	 for (AlmacenamientoDTO dto : listaAlmacenamientos) {
                     if (dto.getNumero().equals(almacenamiento.getNumero())) {
                     	mensajeError= ConstantesWeb.mensajes.MSG_VALIDACION_NUMERO_TANQUE_EXISTE;

                         log.error("Error: El tanque con número " + almacenamiento.getNumero() + " ya existe.");
                         salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                     	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
                         return salida;

                     }
                 } 
            	almacenamiento.setEstado(Constantes.CONSTANTE_ACTIVO);
            	almacenamiento.setCapacidad(new BigDecimal(0));
            	salida=almacenamientoService.guardarAlmacenamientoTanque(almacenamiento, usuarioDTO);
            }
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarAlmacenamiento,",e);
        }
        return salida;
    }
    
    @RequestMapping(value = "/guardarAlmacenamientoTemp", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarAlmacenamientoTemp(
    		String accion, String flag, AlmacenamientoHerTempDTO almacenamiento, HttpServletRequest request, HttpSession session, Model model){
        log.info("procesando guardarAlmacenamientoTemp");
        Map<String, Object> salida = new HashMap<String, Object>();

        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
    		List<AlmacenamientoDTO> listaAlmacenamientos = new ArrayList<AlmacenamientoDTO>();

            if (almacenamiento.getIdUnidadSupervisada() != null) {
            	AlmacenamientoDTO almacenamientoDTO = new AlmacenamientoDTO();
    			almacenamientoDTO.setIdUnidadSupervisada(almacenamiento.getIdUnidadSupervisada());
    			listaAlmacenamientos = almacenamientoService.listarAlmacenamientos(almacenamientoDTO);
    		}
            
            // Validar si el tanque ya existe en la lista con un for
            if(flag.equals("true")) {
           	 for (AlmacenamientoDTO dto : listaAlmacenamientos) {
                    if (dto.getNumero().equals(almacenamiento.getNumero())) {
                    	
                        log.error("Error: El tanque con número " + almacenamiento.getNumero() + " ya existe.");
                    	mensajeError= ConstantesWeb.mensajes.MSG_VALIDACION_NUMERO_TANQUE_EXISTE;

                        salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                    	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
                        return salida;

                    }
                } 
            }
        	        	
            if(accion.equals(Constantes.ACCION_MODIFICAR)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
            	
        		//salida=almacenamientoService.actualizarAlmacenamientoTanque(almacenamiento, usuarioDTO);
            }else if(accion.equals(Constantes.ACCION_NUEVO)){

            	AlmacenamientoHerTempDTO listaAlmacenamiento= null;
            
            	listaAlmacenamiento = almacenamientoService.getAlmacenamientoByIdTemp(almacenamiento.getIdItem());    
            	listaAlmacenamiento.setNumero(almacenamiento.getNumero());
            	listaAlmacenamiento.setIdUnidadSupervisada(almacenamiento.getIdUnidadSupervisada());
            	List<CompartimientoTempDTO> listaCompartimiento = null;

            	
            	
            	CompartimientoTempDTO compartimientoDTO = new CompartimientoTempDTO();
				//almacenamiento.setIdItem(almacenamiento.getIdItem());
				compartimientoDTO.setIdAlmacenamiento(listaAlmacenamiento);
				
				listaCompartimiento = almacenamientoService.listarCompartimientosTemp(compartimientoDTO);    
				for (CompartimientoTempDTO comp : listaCompartimiento) {
					if (comp.getIdCompartimientoSifonHacia()!= null){
						CompartimientoTempDTO listaCompartimiento2 = almacenamientoService.getCompartimientoByIdItemTemp(comp.getIdCompartimientoSifonHacia());
						comp.setIdCompartimientoSifonHacia(listaCompartimiento2.getIdCompartimiento());
						//idProductoXCompartimiento = comp.getIdCompartimientoSifonHacia();
					}
				}
				List<ProductoXCompartimientoTempDTO> producto = new ArrayList<ProductoXCompartimientoTempDTO>();
				List<ProductoXCompartimientoTempDTO> Listaproducto = new ArrayList<ProductoXCompartimientoTempDTO>();

				for (CompartimientoTempDTO compartimiento : listaCompartimiento) {
				if (compartimiento != null) {
				ProductoXCompartimientoTempDTO productoDTO = new ProductoXCompartimientoTempDTO();
				productoDTO.setCompartimiento(compartimiento);
						productoDTO.setIdTipoEstado(compartimiento.getIdTipoEstado());
						producto = almacenamientoService.listarProductosXCompartimientoTemp(productoDTO);
						Listaproducto.addAll(producto);
					}
				}
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
            	almacenamiento.setEstado(Constantes.CONSTANTE_ACTIVO);
            	almacenamiento.setTipoEstado(Long.parseLong(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO));
            	almacenamiento.setCapacidad(new BigDecimal(0));
            	salida=almacenamientoService.guardarAlmacenamientoTanqueTemp(listaAlmacenamiento, listaCompartimiento, Listaproducto ,usuarioDTO);
            }
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarAlmacenamientoTemp,",e);
        }
        return salida;
    }
    
    @RequestMapping(value = "/eliminarAlmacenamiento", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarAlmacenamiento(Long idAlmacenamiento, boolean eliminarCompartimiento, HttpServletRequest request){
        log.info("procesando eliminarTanque");
        Map<String,Object> retorno = new HashMap<String,Object>();
        try{
        	AlmacenamientoDTO almacenamiento = new AlmacenamientoDTO();
        	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            // Verifica existencia de Compartimientos.
            CompartimientoDTO compartimiento = new CompartimientoDTO();
            
            AlmacenamientoDTO almacenamientoVerificacion = new AlmacenamientoDTO();
            almacenamientoVerificacion.setIdAlmacenamiento(idAlmacenamiento);
            compartimiento.setIdAlmacenamiento(almacenamientoVerificacion);
            List<CompartimientoDTO> listaCompartimientos = almacenamientoService.listarCompartimientos(compartimiento);   
			
            if(listaCompartimientos!=null && listaCompartimientos.size()>0 && !eliminarCompartimiento){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);
            	boolean existeProductos=false;
            	for(CompartimientoDTO compartimientoDTO: listaCompartimientos){
            		if(compartimientoDTO.getProductoXCompartimientoList()!=null && compartimientoDTO.getProductoXCompartimientoList().size()>0){
            			existeProductos=true;
            			break;
            		}
            	}
            	
            	if(existeProductos){
            		retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_COMPARTIMIENTO_PRODUCTO);
            	}else{
            		retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_COMPARTIMIENTO);
            	}
            }else{
	            
            	almacenamiento = almacenamientoService.eliminarAlmacenamientoTanque(idAlmacenamiento, Constantes.CONSTANTE_INACTIVO, usuarioDTO,eliminarCompartimiento);
	        	if(almacenamiento!=null){
	        		retorno.put("Almacenamiento",almacenamiento);
	            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
	        	}else{
	        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
	        	}
	        	
            }
        }catch(Exception ex){
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error en eliminarTanque: "+ex.getMessage());
        }
        return retorno;
    }
    
    @RequestMapping(value = "/eliminarAlmacenamientoTemp", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarAlmacenamientoTemp(Long idItem, boolean eliminarCompartimiento, HttpServletRequest request){
        log.info("procesando eliminarTanque");
        Map<String,Object> retorno = new HashMap<String,Object>();
        try{
        	AlmacenamientoHerTempDTO almacenamiento = new AlmacenamientoHerTempDTO();
        	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            // Verifica existencia de Compartimientos.
            CompartimientoTempDTO compartimiento = new CompartimientoTempDTO();
            
            AlmacenamientoHerTempDTO almacenamientoVerificacion = new AlmacenamientoHerTempDTO();
            almacenamientoVerificacion.setIdItem(idItem);
            compartimiento.setIdAlmacenamiento(almacenamientoVerificacion);
            List<CompartimientoTempDTO> listaCompartimientos = almacenamientoService.listarCompartimientosTemp(compartimiento);   
			
            if(listaCompartimientos!=null && listaCompartimientos.size()>0 && !eliminarCompartimiento){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);
            	boolean existeProductos=false;
            	for(CompartimientoTempDTO compartimientoDTO: listaCompartimientos){
            		if(compartimientoDTO.getProductoXCompartimientoList()!=null && compartimientoDTO.getProductoXCompartimientoList().size()>0){
            			existeProductos=true;
            			break;
            		}
            	}
            	
            	if(existeProductos){
            		retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_COMPARTIMIENTO_PRODUCTO);
            	}else{
            		retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_COMPARTIMIENTO);
            	}
            }else{
	            
            	almacenamiento = almacenamientoService.eliminarAlmacenamientoTanqueTemp(idItem, Constantes.CONSTANTE_INACTIVO, usuarioDTO,eliminarCompartimiento);
	        	if(almacenamiento!=null){
	        		retorno.put("Almacenamiento",almacenamiento);
	            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
	        	}else{
	        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
	        	}
	        	
            }
        }catch(Exception ex){
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error en eliminarTanque: "+ex.getMessage());
        }
        return retorno;
    }
    
    List<CompartimientoDTO> listaActualizar=null;
    List<CompartimientoTempDTO> listaActualizarTemp=null;

    @RequestMapping(value = "/abrirMantenimientoCompartimiento", method = RequestMethod.POST)
    public String abrirMantenimientoCompartimiento (String accion,CompartimientoDTO compartimiento, HttpSession sesion, Model model ) throws UnidadMedidaException {	
        log.info("abrirMantenimientoCompartimiento");
        
        model.addAttribute("accionCompartimiento", accion);
        model.addAttribute("idItem", compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
        model.addAttribute("idAlmacenamientoCompartimiento", compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
        model.addAttribute("idNumeroTanqueCompartimiento", compartimiento.getIdAlmacenamiento().getNumero());
        model.addAttribute("idCapacidadAlmacenamiento", compartimiento.getIdAlmacenamiento().getCapacidad());
        
        
        String visualizarFechaHermeticidad = Constantes.PARAMETRO_APLICA_FECHA_HERMETICIDAD_NO;
        List<MaestroColumnaDTO> lstTipoInstalacionAplicaPruebaHermeticidad = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.TIPO_INSTALACION_APLICA_PRUEBA_HERMETICIDAD, Constantes.APPLICACION);
        if (lstTipoInstalacionAplicaPruebaHermeticidad != null && lstTipoInstalacionAplicaPruebaHermeticidad.size() > 0){
        	List<MaestroColumnaDTO> lstUbicacionTanque = maestroColumnaServiceNeg.findByIdMaestroColumna(compartimiento.getIdAlmacenamiento().getIdUbicacionTanque());
        	if (lstUbicacionTanque != null && lstUbicacionTanque.size() > 0){
        		MaestroColumnaDTO ubicacionTanque = lstUbicacionTanque.get(0);
        		for(MaestroColumnaDTO tipoInstalacion : lstTipoInstalacionAplicaPruebaHermeticidad){
                	if(tipoInstalacion.getCodigo().equals(ubicacionTanque.getCodigo())){
                		visualizarFechaHermeticidad = Constantes.PARAMETRO_APLICA_FECHA_HERMETICIDAD_SI;
                		break;
                	}
                }
        	}
        }
        model.addAttribute("visualizarFechaHermeticidad", visualizarFechaHermeticidad);
        
        if(accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
        	CompartimientoDTO temp = almacenamientoService.getCompartimientoById(compartimiento.getIdCompartimiento());
        	compartimiento.setFechaProxPruebHermeticidad(temp.getFechaProxPruebHermeticidad());
        	model.addAttribute("compartimiento", compartimiento);
        }
        
        if(accion.equals(Constantes.ACCION_NUEVO)){
        	// Unidades de Medida x Defecto Compartimiento
        	List<UnidadMedidaDTO> listaUnidadesCompartimiento = unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(Constantes.UNIDAD_MEDIDA_POR_DEFECTO_UM_COMPARTIMIENTO);
            	
        	if(listaUnidadesCompartimiento!=null && listaUnidadesCompartimiento.size()>0){
        		model.addAttribute("compartimientoUMInicial", listaUnidadesCompartimiento.get(0).getNombreCorto());
        	}
	    	
        }
        // Combo UM
        String[] unidades = Constantes.UM_COMPARTIMIENTO.split(",");
        List<UnidadMedidaDTO> listaUM = new ArrayList <UnidadMedidaDTO>();
        
        for (int i = 0; i < unidades.length; i++) {
        	List<UnidadMedidaDTO> unidadList=unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(unidades[i]);
        	if(unidadList!=null && unidadList.size()!=0){
        		listaUM.add(unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(unidades[i]).get(0));
        	}
        }
        if(listaUM!=null && listaUM.size()>0){
        	model.addAttribute("listadoUMCompartimiento", listaUM);
        }
        
        return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_COMPARTIMIENTO;
    }
    
    @RequestMapping(value = "/abrirMantenimientoCompartimientoTemp", method = RequestMethod.POST)
    public String abrirMantenimientoCompartimientoTemp (String accion,CompartimientoTempDTO compartimiento, HttpSession sesion, Model model ) throws UnidadMedidaException {	
        log.info("abrirMantenimientoCompartimiento");
        
        model.addAttribute("accionCompartimiento", accion);
        model.addAttribute("idItem", compartimiento.getIdItem());
        model.addAttribute("idAlmacenamientoCompartimiento", compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
        model.addAttribute("idNumeroTanqueCompartimiento", compartimiento.getIdAlmacenamiento().getNumero());
        model.addAttribute("idCapacidadAlmacenamiento", compartimiento.getIdAlmacenamiento().getCapacidad());
        
        String visualizarFechaHermeticidad = Constantes.PARAMETRO_APLICA_FECHA_HERMETICIDAD_NO;
        List<MaestroColumnaDTO> lstTipoInstalacionAplicaPruebaHermeticidad = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.TIPO_INSTALACION_APLICA_PRUEBA_HERMETICIDAD, Constantes.APPLICACION);
        if (lstTipoInstalacionAplicaPruebaHermeticidad != null && lstTipoInstalacionAplicaPruebaHermeticidad.size() > 0){
        	List<MaestroColumnaDTO> lstUbicacionTanque = maestroColumnaServiceNeg.findByIdMaestroColumna(compartimiento.getIdAlmacenamiento().getIdUbicacionTanque());
        	if (lstUbicacionTanque != null && lstUbicacionTanque.size() > 0){
        		MaestroColumnaDTO ubicacionTanque = lstUbicacionTanque.get(0);
        		for(MaestroColumnaDTO tipoInstalacion : lstTipoInstalacionAplicaPruebaHermeticidad){
                	if(tipoInstalacion.getCodigo().equals(ubicacionTanque.getCodigo())){
                		visualizarFechaHermeticidad = Constantes.PARAMETRO_APLICA_FECHA_HERMETICIDAD_SI;
                		break;
                	}
                }
        	}
        }
        model.addAttribute("visualizarFechaHermeticidad", visualizarFechaHermeticidad);
        
        if(accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
        	CompartimientoTempDTO temp = almacenamientoService.getCompartimientoByIdTemp(compartimiento.getIdItem());
        	compartimiento.setFechaProxPruebHermeticidad(temp.getFechaProxPruebHermeticidad());
        	model.addAttribute("compartimiento", compartimiento);
        }
        
        if(accion.equals(Constantes.ACCION_NUEVO)){
        	// Unidades de Medida x Defecto Compartimiento
        	List<UnidadMedidaDTO> listaUnidadesCompartimiento = unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(Constantes.UNIDAD_MEDIDA_POR_DEFECTO_UM_COMPARTIMIENTO);
            	
        	if(listaUnidadesCompartimiento!=null && listaUnidadesCompartimiento.size()>0){
        		model.addAttribute("compartimientoUMInicial", listaUnidadesCompartimiento.get(0).getNombreCorto());
        	}
	    	
        }
        // Combo UM
        String[] unidades = Constantes.UM_COMPARTIMIENTO.split(",");
        List<UnidadMedidaDTO> listaUM = new ArrayList <UnidadMedidaDTO>();
        
        for (int i = 0; i < unidades.length; i++) {
        	List<UnidadMedidaDTO> unidadList=unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(unidades[i]);
        	if(unidadList!=null && unidadList.size()!=0){
        		listaUM.add(unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(unidades[i]).get(0));
        	}
        }
        if(listaUM!=null && listaUM.size()>0){
        	model.addAttribute("listadoUMCompartimiento", listaUM);
        }
        
        return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_COMPARTIMIENTO;
    }
    
    
    @RequestMapping(value = "/findCompartimientos", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findCompartimientos(Long idAlmacenamiento, int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	log.info("-- findCompartimientos --");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			log.info("procesando GET para RequestMapping de /findCompartimientos");
			
			List<CompartimientoDTO> listaCompartimiento = new ArrayList<CompartimientoDTO>();
			
			if(idAlmacenamiento != null){
				CompartimientoDTO compartimientoDTO = new CompartimientoDTO();
				AlmacenamientoDTO almacenamiento = new AlmacenamientoDTO();
				almacenamiento.setIdAlmacenamiento(idAlmacenamiento);
				compartimientoDTO.setIdAlmacenamiento(almacenamiento);
				listaCompartimiento = almacenamientoService.listarCompartimientos(compartimientoDTO);    
				
				AlmacenamientoDTO a = almacenamientoService.getAlmacenamientoById(idAlmacenamiento);
				
				if(listaCompartimiento!=null && listaCompartimiento.size()>0)
					map.put("UMCompartimiento", listaCompartimiento.get(0).getIdUnidMediCompartimiento().getIdUnidadMedida());
			}
			listaActualizar=new ArrayList<CompartimientoDTO>();
			listaActualizar.addAll(listaCompartimiento);
			/********************************************************************************************/
			/*Long numeroCompartimiento=0L;
			for(CompartimientoDTO registro: listaCompartimiento){
				numeroCompartimiento++;
				registro.setNumero(BigInteger.valueOf(numeroCompartimiento.intValue()));
			}*/
			/********************************************************************************************/
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaCompartimiento.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<CompartimientoDTO> listaCompartimientoPaginada = listaCompartimiento.subList(indiceInicial > listaCompartimiento.size() ? listaCompartimiento.size() : indiceInicial, indiceFinal > listaCompartimiento.size() ? listaCompartimiento.size() : indiceFinal);
			
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaCompartimientoPaginada);

		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/findCompartimientosTemp", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findCompartimientosTemp(Long idItem, String flag, int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	log.info("-- findCompartimientosTemp --");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			log.info("procesando GET para RequestMapping de /findCompartimientosTemp");
			
			List<CompartimientoTempDTO> listaCompartimiento = new ArrayList<CompartimientoTempDTO>();
			//CompartimientoTempDTO listaCompartimiento2 = new CompartimientoTempDTO();

			CompartimientoTempDTO compartimientoDTO = new CompartimientoTempDTO();
			AlmacenamientoHerTempDTO almacenamiento = new AlmacenamientoHerTempDTO();
			if(idItem != null){
			

				if(flag.equals("0")) {
				almacenamiento.setIdItem(idItem);
					compartimientoDTO.setIdAlmacenamiento(almacenamiento);
				listaCompartimiento = almacenamientoService.listarCompartimientosTemp(compartimientoDTO);    
				
				 //AlmacenamientoHerTempDTO a = almacenamientoService.getAlmacenamientoByIdTemp(idItem);
				
					
				}else {
					almacenamiento.setIdAlmacenamiento(idItem);
					compartimientoDTO.setIdAlmacenamiento(almacenamiento);
					listaCompartimiento = almacenamientoService.listarCompartimientosTempByIdAlmacen(compartimientoDTO);    
				
				}
			}
				if(listaCompartimiento!=null && listaCompartimiento.size()>0)
					map.put("UMCompartimiento", listaCompartimiento.get(0).getIdUnidMediCompartimiento().getIdUnidadMedida());
			listaActualizarTemp=new ArrayList<CompartimientoTempDTO>();
			listaActualizarTemp.addAll(listaCompartimiento);
			/********************************************************************************************/
			/*Long numeroCompartimiento=0L;
			for(CompartimientoDTO registro: listaCompartimiento){
				numeroCompartimiento++;
				registro.setNumero(BigInteger.valueOf(numeroCompartimiento.intValue()));
			}*/
			/********************************************************************************************/
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaCompartimiento.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<CompartimientoTempDTO> listaCompartimientoPaginada = listaCompartimiento.subList(indiceInicial > listaCompartimiento.size() ? listaCompartimiento.size() : indiceInicial, indiceFinal > listaCompartimiento.size() ? listaCompartimiento.size() : indiceFinal);
			
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaCompartimientoPaginada);

		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/guardarCompartimiento", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarCompartimiento(
    		String accion, BigDecimal capacidadAlmacenamiento,CompartimientoDTO compartimiento, Long idProductoXCompartimiento,
			HttpServletRequest request, HttpSession session, Model model){
        log.info("procesando guardarCompartimiento");
        Map<String, Object> salida = new HashMap<String, Object>();
        boolean flagNumero = true;
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	        	
			CompartimientoDTO compartimientoDTO = new CompartimientoDTO();
			AlmacenamientoDTO almacenamiento = new AlmacenamientoDTO();
			almacenamiento.setIdAlmacenamiento(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
			compartimientoDTO.setIdAlmacenamiento(almacenamiento);
			List<CompartimientoDTO> listaCompartimiento = almacenamientoService.listarCompartimientos(compartimientoDTO); 
            
			for (CompartimientoDTO compartimientoFin : listaCompartimiento) {
			    if (compartimientoFin.getNumero().equals(compartimiento.getNumero())) {
			    	if (!compartimientoFin.getIdCompartimiento().equals(compartimiento.getIdCompartimiento())) {
		            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE_NUMERO_COMPARTIMIENTO;
				    	flagNumero = false;
				    	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
			    	}

				}
			}
            
            if(accion.equals(Constantes.ACCION_MODIFICAR) && flagNumero){
            	BigDecimal nuevaCapacidad=new BigDecimal(0);
            	for(CompartimientoDTO compartimientoOriginal:listaActualizar){
            		if(compartimientoOriginal.getIdCompartimiento().longValue()!=compartimiento.getIdCompartimiento().longValue()){
            			nuevaCapacidad=nuevaCapacidad.add(compartimientoOriginal.getCapacidad());
            		}
            	}
            	nuevaCapacidad=nuevaCapacidad.add(compartimiento.getCapacidad());
            	compartimiento.getIdAlmacenamiento().setCapacidad(nuevaCapacidad);
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
            	
        		salida=almacenamientoService.actualizarCompartimientoTanque(compartimiento, usuarioDTO);
				// REQF-002 - BITMINDS - Inicio
        		if (idProductoXCompartimiento != null) {
        			ProductoXCompartimientoDTO productoXCompartimientoDto = new ProductoXCompartimientoDTO();
        			productoXCompartimientoDto.setIdProductoXCompartimiento(idProductoXCompartimiento);
        			if (compartimiento.getIdTipoEstado() != null) {
						productoXCompartimientoDto.setIdTipoEstado(compartimiento.getIdTipoEstado().getIdMaestroColumna());
					} else {
        				List<MaestroColumnaDTO> tipoEstadoProductoInoperativoLst =
								maestroColumnaServiceNeg
										.findByDominioAplicacionCodigo(
												Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
												Constantes.APPLICACION,
												Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_INOPERATIVO);
						productoXCompartimientoDto.setIdTipoEstado(
								tipoEstadoProductoInoperativoLst.get(0).getIdMaestroColumna());
					}
        			almacenamientoService.updateProductoXCompartimiento(compartimiento, usuarioDTO, productoXCompartimientoDto);
        		}
				// REQF-002 - BITMINDS - Fin
            }else if(accion.equals(Constantes.ACCION_NUEVO)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
            	
            	// Actualizar Almacenamiento, capacidad.
            	if (capacidadAlmacenamiento == null) {
            		capacidadAlmacenamiento = BigDecimal.ZERO;
            	}
            	capacidadAlmacenamiento = capacidadAlmacenamiento.add(compartimiento.getCapacidad());
            	
            	compartimiento.getIdAlmacenamiento().setCapacidad(capacidadAlmacenamiento);
            	compartimiento.setEstado(Constantes.CONSTANTE_ACTIVO);
            	salida=almacenamientoService.guardarCompartimientoTanque(compartimiento,usuarioDTO);
            }
            // REQF-002 - BITMINDS - Inicio
			almacenamientoService.updateTanqueClTipoEstado(compartimiento, null,usuarioDTO);
            // REQF-002 - BITMINDS - Fin
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarCompartimiento,",e);
        }
        return salida;
    }
    
    @RequestMapping(value = "/guardarCompartimientoTemp", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarCompartimientoTemp(
    		String accion, BigDecimal capacidadAlmacenamiento,CompartimientoTempDTO compartimiento, Long idProductoXCompartimiento,
			HttpServletRequest request, HttpSession session, Model model){
        log.info("procesando guardarCompartimiento");
        Map<String, Object> salida = new HashMap<String, Object>();
        boolean flagNumero = true;
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	
            CompartimientoTempDTO compartimientoDTO = new CompartimientoTempDTO();
			AlmacenamientoHerTempDTO almacenamiento = new AlmacenamientoHerTempDTO();
			almacenamiento.setIdAlmacenamiento(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
			compartimientoDTO.setIdAlmacenamiento(almacenamiento);
			List<CompartimientoTempDTO> listaCompartimiento = almacenamientoService.listarCompartimientosTemp(compartimientoDTO); 
			
			for (CompartimientoTempDTO comp : listaCompartimiento) {
				if (comp.getIdCompartimientoSifonHacia()!= null){
					CompartimientoTempDTO listaCompartimiento2 = almacenamientoService.getCompartimientoByIdItemTemp(comp.getIdCompartimientoSifonHacia());
					comp.setIdCompartimientoSifonHacia(listaCompartimiento2.getIdCompartimiento());
					//idProductoXCompartimiento = comp.getIdCompartimientoSifonHacia();
				}
			}
			
			AlmacenamientoDTO listaAlmacenamiento = almacenamientoService.getAlmacenamientoById(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento()); 

			for (CompartimientoTempDTO compartimientoFin : listaCompartimiento) {
			    if (compartimientoFin.getNumero().equals(compartimiento.getNumero())) {
			    	if(compartimientoFin.getIdCompartimiento()!= null) {
			    	if (!compartimientoFin.getIdCompartimiento().equals(compartimiento.getIdCompartimiento())) {
		            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE_NUMERO_COMPARTIMIENTO;
				    	flagNumero = false;
				    	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
			    	}
			    	}
			    	

				}
			    if(capacidadAlmacenamiento == null) {
			    	capacidadAlmacenamiento = compartimientoFin.getIdAlmacenamiento().getCapacidad();
			    }
			    if(compartimiento.getIdItem() == null) {
			    	compartimiento.setIdItem(compartimientoFin.getIdItem());
			    	
			    if(compartimiento.getIdUnidMediCompartimiento() == null) {
			    	compartimiento.setIdUnidMediCompartimiento(compartimientoFin.getIdUnidMediCompartimiento());
			    }
			    }
			}
            
            if(accion.equals(Constantes.ACCION_MODIFICAR) && flagNumero){
            	BigDecimal nuevaCapacidad=new BigDecimal(0);
            	for(CompartimientoDTO compartimientoOriginal:listaActualizar){
            		if(compartimientoOriginal.getIdCompartimiento().longValue()!=compartimiento.getIdCompartimiento().longValue()){
            			nuevaCapacidad=nuevaCapacidad.add(compartimientoOriginal.getCapacidad());
            		}
            	}
            	nuevaCapacidad=nuevaCapacidad.add(compartimiento.getCapacidad());
            	compartimiento.getIdAlmacenamiento().setCapacidad(nuevaCapacidad);
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
            	
        		//salida=almacenamientoService.actualizarCompartimientoTanque(compartimiento, usuarioDTO);
				// REQF-002 - BITMINDS - Inicio
        		if (idProductoXCompartimiento != null) {
        			ProductoXCompartimientoDTO productoXCompartimientoDto = new ProductoXCompartimientoDTO();
        			productoXCompartimientoDto.setIdProductoXCompartimiento(idProductoXCompartimiento);
        			if (compartimiento.getIdTipoEstado() != null) {
						productoXCompartimientoDto.setIdTipoEstado(compartimiento.getIdTipoEstado().getIdMaestroColumna());
					} else {
        				List<MaestroColumnaDTO> tipoEstadoProductoInoperativoLst =
								maestroColumnaServiceNeg
										.findByDominioAplicacionCodigo(
												Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
												Constantes.APPLICACION,
												Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_INOPERATIVO);
						productoXCompartimientoDto.setIdTipoEstado(
								tipoEstadoProductoInoperativoLst.get(0).getIdMaestroColumna());
					}
        			//almacenamientoService.updateProductoXCompartimiento(compartimiento, usuarioDTO, productoXCompartimientoDto);
        		}
				// REQF-002 - BITMINDS - Fin
            }else if(accion.equals(Constantes.ACCION_NUEVO)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
            	
            	// Actualizar Almacenamiento, capacidad.
            	capacidadAlmacenamiento = capacidadAlmacenamiento.add(compartimiento.getCapacidad());
                AlmacenamientoHerTempDTO idAlmacenamiento = new AlmacenamientoHerTempDTO();
                idAlmacenamiento.setIdAlmacenamiento(listaAlmacenamiento.getIdAlmacenamiento());
            	
            	for(CompartimientoTempDTO compartimientoOriginal:listaCompartimiento){
            		if(compartimientoOriginal.getNumero().equals(compartimiento.getNumero())) {
            			compartimientoOriginal.getIdAlmacenamiento().setCapacidad(capacidadAlmacenamiento);
            			compartimientoOriginal.setEstado(Constantes.CONSTANTE_ACTIVO);
                        compartimientoOriginal.setIdAlmacenamiento(idAlmacenamiento);
				List<ProductoXCompartimientoTempDTO> producto = null;
				ProductoXCompartimientoTempDTO productoDTO = new ProductoXCompartimientoTempDTO();
				productoDTO.setCompartimiento(compartimiento);
				producto = almacenamientoService.listarProductosXCompartimientoTemp(productoDTO);  
                    	salida=almacenamientoService.guardarCompartimientoTanqueTemp(listaAlmacenamiento, producto,compartimientoOriginal,usuarioDTO);
            		}
            		
            	}

				
            }
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarCompartimiento,",e);
        }
        return salida;
    }
    
    @RequestMapping(value = "/eliminarCompartimiento", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarCompartimiento(BigDecimal capacidadAlmacenamiento,CompartimientoDTO compartimiento, boolean eliminarProducto, HttpServletRequest request){
        log.info("procesando eliminarCompartimiento");
        Map<String,Object> retorno = new HashMap<String,Object>();
        try{
        	CompartimientoDTO almacenamiento = new CompartimientoDTO();
        	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
	        compartimiento.getIdAlmacenamiento().setCapacidad(capacidadAlmacenamiento.subtract(compartimiento.getCapacidad()));
	        
	        // Verifica existencia de Producto.
	        List<ProductoXCompartimientoDTO> listaProductoXCompartimiento = new ArrayList<ProductoXCompartimientoDTO>();
			
			ProductoXCompartimientoDTO productoXCompartimientoDTO = new ProductoXCompartimientoDTO();
			productoXCompartimientoDTO.setIdCompartimiento(compartimiento.getIdCompartimiento());
			listaProductoXCompartimiento = almacenamientoService.listarProductosXCompartimiento(productoXCompartimientoDTO);    
						
            if(listaProductoXCompartimiento!=null && listaProductoXCompartimiento.size()>0 && !eliminarProducto){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_PRODUCTO);
            }else{
	        	almacenamiento = almacenamientoService.eliminarCompartimientoTanque(compartimiento, Constantes.CONSTANTE_INACTIVO, usuarioDTO, eliminarProducto);
				// REQF-002 - BITMINDS - Inicio
				almacenamientoService.updateTanqueClTipoEstado(compartimiento, null,usuarioDTO);
				// REQF-002 - BITMINDS - Fin
	        	if(almacenamiento!=null){
	        		retorno.put("Compartimiento",almacenamiento);
	            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
	        	}else{
	        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
	        	}
            }
        }catch(Exception ex){
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error en eliminarCompartimiento: "+ex.getMessage());
        }
        return retorno;
    }
    
    @RequestMapping(value = "/eliminarCompartimientoTemp", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarCompartimientoTemp(BigDecimal capacidadAlmacenamiento,CompartimientoTempDTO compartimiento, boolean eliminarProducto, HttpServletRequest request){
        log.info("procesando eliminarCompartimiento");
        Map<String,Object> retorno = new HashMap<String,Object>();
        try{
        	CompartimientoTempDTO almacenamiento = new CompartimientoTempDTO();
        	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            if(capacidadAlmacenamiento != null) {
	        compartimiento.getIdAlmacenamiento().setCapacidad(capacidadAlmacenamiento.subtract(compartimiento.getCapacidad()));
            }
	        
	        // Verifica existencia de Producto.
	        List<ProductoXCompartimientoTempDTO> listaProductoXCompartimiento = new ArrayList<ProductoXCompartimientoTempDTO>();
			
			ProductoXCompartimientoTempDTO productoXCompartimientoDTO = new ProductoXCompartimientoTempDTO();
			productoXCompartimientoDTO.setIdItem(compartimiento.getIdItem());
			listaProductoXCompartimiento = almacenamientoService.listarProductosXCompartimientoTemp(productoXCompartimientoDTO);    
						
            if(listaProductoXCompartimiento!=null && listaProductoXCompartimiento.size()>0 && !eliminarProducto){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_PRODUCTO);
            }else{
            	
				CompartimientoTempDTO listaCompartimiento2 = almacenamientoService.getCompartimientoByIdItemTemp(compartimiento.getIdItem());
				//CompartimientoTempDTO listaCompartimiento2 = almacenamientoService.getAlm(compartimiento.getIdItem());

	        	almacenamiento = almacenamientoService.eliminarCompartimientoTanqueTemp(listaCompartimiento2, Constantes.CONSTANTE_INACTIVO, usuarioDTO, eliminarProducto);
	        	
				// REQF-002 - BITMINDS - Inicio
				//almacenamientoService.updateTanqueClTipoEstado(compartimiento, null,usuarioDTO);
				// REQF-002 - BITMINDS - Fin
	        	if(almacenamiento!=null){
	        		retorno.put("Compartimiento",almacenamiento);
	            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
	        	}else{
	        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
	        	}
            }
        }catch(Exception ex){
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error en eliminarCompartimiento: "+ex.getMessage());
        }
        return retorno;
    }
    
    @RequestMapping(value = "/abrirMantenimientoProducto", method = RequestMethod.POST)
	public String abrirMantenimientoProducto(String accion, CompartimientoDTO compartimiento, Model model, HttpSession sesion,HttpServletRequest request) {
					
		log.info("procesando GET para RequestMapping /abrirMantenimientoProducto");
		
		try {
			model.addAttribute("compartimiento", compartimiento);
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_PRODUCTO;
	}
    
    @RequestMapping(value = "/findProductos", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findProductos(Long idCompartimiento, BigInteger numeroCompartimiento,int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	log.info("-- findProductos --");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			log.info("procesando GET para RequestMapping de /findProductos");
			
			List<ProductoXCompartimientoDTO> listaProductoXCompartimiento = new ArrayList<ProductoXCompartimientoDTO>();
			
			if(idCompartimiento != null){
				ProductoXCompartimientoDTO productoXCompartimientoDTO = new ProductoXCompartimientoDTO();
				productoXCompartimientoDTO.setIdCompartimiento(idCompartimiento);
				listaProductoXCompartimiento = almacenamientoService.listarProductosXCompartimiento(productoXCompartimientoDTO);    
			}
			
			Long numeroProducto=0L;
			for(ProductoXCompartimientoDTO registro: listaProductoXCompartimiento){
				numeroProducto++;
				registro.setNumeroProducto(BigInteger.valueOf(numeroProducto.intValue()));
				registro.setEstadoVigencia(Constantes.ESTADO_VIGENTE);
				
			}
			
			if(numeroCompartimiento!=null && listaProductoXCompartimiento!=null && listaProductoXCompartimiento.size()>0){
				listaProductoXCompartimiento.get(0).setNumeroCompartimiento(numeroCompartimiento);
			}
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaProductoXCompartimiento.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<ProductoXCompartimientoDTO> listaCompartimientoPaginada = listaProductoXCompartimiento.subList(indiceInicial > listaProductoXCompartimiento.size() ? listaProductoXCompartimiento.size() : indiceInicial, indiceFinal > listaProductoXCompartimiento.size() ? listaProductoXCompartimiento.size() : indiceFinal);
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaCompartimientoPaginada);
			if(listaProductoXCompartimiento!=null && listaProductoXCompartimiento.size()>0){
				map.put("idExistente", listaProductoXCompartimiento.get(0).getIdProductoXCompartimiento());
				map.put("idProductoExistente", listaProductoXCompartimiento.get(0).getProducto().getIdProducto());
			}
			
		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/findProductosTemp", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findProductosTemp(Long idItem, BigInteger numeroCompartimiento,int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	log.info("-- findProductos Temporales--");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			log.info("procesando GET para RequestMapping de /findProductosTemp");
			
			List<ProductoXCompartimientoTempDTO> listaProductoXCompartimiento = new ArrayList<ProductoXCompartimientoTempDTO>();
			
			if(idItem != null){
				ProductoXCompartimientoTempDTO productoXCompartimientoTempDTO = new ProductoXCompartimientoTempDTO();
				productoXCompartimientoTempDTO.setIdItem(idItem);
				listaProductoXCompartimiento = almacenamientoService.listarProductosXCompartimientoTemp(productoXCompartimientoTempDTO);    
			}
			
			Long numeroProducto=0L;
			for(ProductoXCompartimientoTempDTO registro: listaProductoXCompartimiento){
				numeroProducto++;
				registro.setNumeroProducto(BigInteger.valueOf(numeroProducto.intValue()));
				registro.setEstadoVigencia(Constantes.ESTADO_VIGENTE);
				
			}
			
			if(numeroCompartimiento!=null && listaProductoXCompartimiento!=null && listaProductoXCompartimiento.size()>0){
				listaProductoXCompartimiento.get(0).setNumeroCompartimiento(numeroCompartimiento);
			}
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaProductoXCompartimiento.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<ProductoXCompartimientoTempDTO> listaCompartimientoPaginada = listaProductoXCompartimiento.subList(indiceInicial > listaProductoXCompartimiento.size() ? listaProductoXCompartimiento.size() : indiceInicial, indiceFinal > listaProductoXCompartimiento.size() ? listaProductoXCompartimiento.size() : indiceFinal);
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaCompartimientoPaginada);
			if(listaProductoXCompartimiento!=null && listaProductoXCompartimiento.size()>0){
				map.put("idExistente", listaProductoXCompartimiento.get(0).getIdProductoXCompartimiento());
				map.put("idProductoExistente", listaProductoXCompartimiento.get(0).getProducto().getIdProducto());
			}
			
		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/abrirBuscarProductoCompartimiento", method = RequestMethod.POST)
	public String abrirBuscarProductoCompartimiento(Long idCompartimiento, String menu,Model model, HttpSession sesion,HttpServletRequest request) {
					
		log.info("procesando GET para RequestMapping /abrirBuscarProductoCompartimiento");
		
		try {
			model.addAttribute("idCompartimientoBP", idCompartimiento);
	        
		} catch (Exception ex) {
			log.error("", ex);
		}
		
		if(menu.equals("mantenimientoProducto")){
			return ConstantesWeb.Navegacion.PAGE_ABRIR_BUSQUEDA_PRODUCTO;
		} else {
			return ConstantesWeb.Navegacion.PAGE_ABRIR_BUSQUEDA_PRODUCTO_MC;
		}
	}
    
    @RequestMapping(value="/buscarProductoBusqueda", method= RequestMethod.POST)
	public @ResponseBody Map<String, Object> buscarProductoBusqueda(int rows, int page, HttpSession session, HttpServletRequest request , Model model, String nombreCorto, String nombreLargo,String idUnidadSupervisada) throws DetalleIslaProductoException{
		Map<String, Object> retorno = new HashMap<String, Object>();
		ProductoFilter productoFilter = new ProductoFilter();
		
		productoFilter.setNombreCorto(nombreCorto.toUpperCase());
		productoFilter.setNombreLargo(nombreLargo.toUpperCase());
		productoFilter.setDedicado(idUnidadSupervisada);
		
		try {
			List<ProductoDTO> listaProducto = productoService.buscarProductosByCriteria(productoFilter);
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaProducto!=null && listaProducto.size()!=0){
				contador = (long) listaProducto.size();
			}
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
            
            List<ProductoDTO> listaProductoPaginada = listaProducto.subList(indiceInicial > listaProducto.size() ? listaProducto.size() : indiceInicial, indiceFinal > listaProducto.size() ? listaProducto.size() : indiceFinal);
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaProductoPaginada);
		} catch (Exception e) {
			log.error("Error en buscarProducto ", e);
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
		}
		return retorno;
	}
    
    @RequestMapping(value = "/insertarProducto", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> insertarProducto(ProductoXCompartimientoDTO productoXCompartimiento, Long idProdXCompExistente,HttpServletRequest request, HttpSession session, Model model){
        log.info("procesando insertarProducto");
        Map<String, Object> salida = new HashMap<String, Object>();
        
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	
	        salida=almacenamientoService.guardarProductoXCompartimiento(productoXCompartimiento, idProdXCompExistente, usuarioDTO);
	        // REQF-002 - BITMINDS - Inicio
			almacenamientoService.updateTanqueClTipoEstado(null, productoXCompartimiento, usuarioDTO);
            // REQF-002 - BITMINDS - Fin
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            log.error("Error en insertarProducto,",e);
        }
        return salida;
    }
    
    @RequestMapping(value = "/findProductosConsultaAlmacenamiento", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findProductosConsultaAlmacenamiento(Long idAlmacenamiento, Long idCompartimiento, 
    		BigInteger numeroCompartimiento, int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	log.info("-- findProductosConsultaAlmacenamiento --");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			log.info("procesando GET para RequestMapping de /findProductosConsultaAlmacenamiento");
			
			List<CompartimientoDTO> listaCompartimiento = new ArrayList<CompartimientoDTO>();
			
			if(idAlmacenamiento != null){
				CompartimientoDTO compartimientoDTO = new CompartimientoDTO();
				AlmacenamientoDTO almacenamiento = new AlmacenamientoDTO();
				almacenamiento.setIdAlmacenamiento(idAlmacenamiento);
				compartimientoDTO.setIdAlmacenamiento(almacenamiento);
				listaCompartimiento = almacenamientoService.listarCompartimientos(compartimientoDTO);    
			}
			
			List<ProductoXCompartimientoDTO> listaProductoXCompartimiento = new ArrayList<ProductoXCompartimientoDTO>();
			if(idCompartimiento!=null){
				for(CompartimientoDTO compartimiento : listaCompartimiento){
					for(ProductoXCompartimientoDTO productoXCompartimiento : compartimiento.getProductoXCompartimientoList()){
						if(productoXCompartimiento.getEstado().equals(Constantes.ESTADO_ACTIVO) && 
								productoXCompartimiento.getCompartimiento().getIdCompartimiento().longValue()==idCompartimiento.longValue()){
							
							productoXCompartimiento.setNumeroCompartimiento(numeroCompartimiento);
							productoXCompartimiento.setNumeroProducto(new BigInteger(Constantes.ESTADO_ACTIVO));
							productoXCompartimiento.setEstadoVigencia(Constantes.ESTADO_VIGENTE);
							// REQF-002 - BITMINDS - Inicio
							productoXCompartimiento.setIdTipoEstado(productoXCompartimiento.getIdTipoEstado());
							// REQF-002 - BITMINDS - Fin
							listaProductoXCompartimiento.add(productoXCompartimiento);
						}
					}
				}
			}else{
				int numero=0;
				for(CompartimientoDTO compartimiento : listaCompartimiento){
					numero++;
					for(ProductoXCompartimientoDTO productoXCompartimiento : compartimiento.getProductoXCompartimientoList()){
						if(productoXCompartimiento.getEstado().equals(Constantes.ESTADO_ACTIVO)){
							productoXCompartimiento.setNumeroCompartimiento(BigInteger.valueOf(numero));
							productoXCompartimiento.setNumeroProducto(new BigInteger(Constantes.ESTADO_ACTIVO));
							productoXCompartimiento.setEstadoVigencia(Constantes.ESTADO_VIGENTE);
							// REQF-002 - BITMINDS - Inicio
							productoXCompartimiento.setIdTipoEstado(productoXCompartimiento.getIdTipoEstado());
							// REQF-002 - BITMINDS - Fin
							listaProductoXCompartimiento.add(productoXCompartimiento);
						}
					}
				}
			}
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaProductoXCompartimiento.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<ProductoXCompartimientoDTO> listaProductoXCompartimientoPaginada = listaProductoXCompartimiento.subList(indiceInicial > listaProductoXCompartimiento.size() ? listaProductoXCompartimiento.size() : indiceInicial, indiceFinal > listaProductoXCompartimiento.size() ? listaProductoXCompartimiento.size() : indiceFinal);
			
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaProductoXCompartimientoPaginada);

		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/findProductosConsultaAlmacenamientoTemp", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findProductosConsultaAlmacenamientoTemp(Long idItem, Long idCompartimiento, 
    		BigInteger numeroCompartimiento, int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	log.info("-- findProductosConsultaAlmacenamiento --");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			log.info("procesando GET para RequestMapping de /findProductosConsultaAlmacenamiento");
			
			List<CompartimientoTempDTO> listaCompartimiento = new ArrayList<CompartimientoTempDTO>();
			
			if(idItem != null){
				CompartimientoTempDTO compartimientoDTO = new CompartimientoTempDTO();
				AlmacenamientoHerTempDTO almacenamiento = new AlmacenamientoHerTempDTO();
				almacenamiento.setIdItem(idItem);
				compartimientoDTO.setIdAlmacenamiento(almacenamiento);
				listaCompartimiento = almacenamientoService.listarCompartimientosTemp(compartimientoDTO);    
			}
			
			List<ProductoXCompartimientoTempDTO> listaProductoXCompartimiento = new ArrayList<ProductoXCompartimientoTempDTO>();
			if(idItem!=null){
				for(CompartimientoTempDTO compartimiento : listaCompartimiento){
					for(ProductoXCompartimientoTempDTO productoXCompartimiento : compartimiento.getProductoXCompartimientoList()){
						if(productoXCompartimiento.getEstado().equals(Constantes.ESTADO_ACTIVO)){
							
							productoXCompartimiento.setNumeroCompartimiento(compartimiento.getNumero());
							productoXCompartimiento.setNumeroProducto(new BigInteger(Constantes.ESTADO_ACTIVO));
							productoXCompartimiento.setEstadoVigencia(Constantes.ESTADO_VIGENTE);
							// REQF-002 - BITMINDS - Inicio
							productoXCompartimiento.setIdTipoEstado(compartimiento.getIdTipoEstado());
							// REQF-002 - BITMINDS - Fin
							listaProductoXCompartimiento.add(productoXCompartimiento);
						}
					}
				}
			}else{
				int numero=0;
				for(CompartimientoTempDTO compartimiento : listaCompartimiento){
					numero++;
					for(ProductoXCompartimientoTempDTO productoXCompartimiento : compartimiento.getProductoXCompartimientoList()){
						if(productoXCompartimiento.getEstado().equals(Constantes.ESTADO_ACTIVO)){
							productoXCompartimiento.setNumeroCompartimiento(BigInteger.valueOf(numero));
							productoXCompartimiento.setNumeroProducto(new BigInteger(Constantes.ESTADO_ACTIVO));
							productoXCompartimiento.setEstadoVigencia(Constantes.ESTADO_VIGENTE);
							// REQF-002 - BITMINDS - Inicio
							productoXCompartimiento.setIdTipoEstado(productoXCompartimiento.getIdTipoEstado());
							// REQF-002 - BITMINDS - Fin
							listaProductoXCompartimiento.add(productoXCompartimiento);
						}
					}
				}
			}
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaProductoXCompartimiento.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<ProductoXCompartimientoTempDTO> listaProductoXCompartimientoPaginada = listaProductoXCompartimiento.subList(indiceInicial > listaProductoXCompartimiento.size() ? listaProductoXCompartimiento.size() : indiceInicial, indiceFinal > listaProductoXCompartimiento.size() ? listaProductoXCompartimiento.size() : indiceFinal);
			
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaProductoXCompartimientoPaginada);

		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/eliminarProductoXCompartimiento", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarProductoXCompartimiento(ProductoXCompartimientoDTO productoXCompartimiento, HttpServletRequest request){
        log.info("procesando eliminarProductoXCompartimiento");
        Map<String,Object> retorno = new HashMap<String,Object>();
        try{
        	ProductoXCompartimientoDTO producto = new ProductoXCompartimientoDTO();
        	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
	        
            producto = almacenamientoService.eliminarProductoXCompartimiento(productoXCompartimiento.getIdProductoXCompartimiento(), Constantes.CONSTANTE_INACTIVO, usuarioDTO);
			// REQF-002 - BITMINDS - Inicio
			almacenamientoService.updateTanqueClTipoEstado(null, productoXCompartimiento, usuarioDTO);
			// REQF-002 - BITMINDS - Fin
            if(producto!=null){
        		retorno.put("ProductoXCompartimiento",producto);
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        	}else{
        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
        	}
        }catch(Exception ex){
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error en eliminarProductoXCompartimiento: "+ex.getMessage());
        }
        return retorno;
    }
    
    @InitBinder
    public void binder(WebDataBinder binder) {
        binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
	        public void setAsText(String value) {
	            try {
	                setValue(new SimpleDateFormat("dd/MM/yyyy").parse(value));
	            } catch (ParseException e) {
	                setValue(null);
	            }
	        }   
	
	        public String getAsText() {
	            return new SimpleDateFormat("dd/MM/yyyy").format((Date) getValue());
	        }

        });
    }
    
    @RequestMapping(value = "/listarCompartimientosUnidadSupervisadaProductoBean2/{idUnidadSupervisada}/{idProducto}/{idCompartimiento}/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarCompartimientosProductoUnidadSupervisadaBean2(@PathVariable Long idUnidadSupervisada, @PathVariable Long idProducto, @PathVariable Long idCompartimiento, @PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
    	try{
    		result = nivelExistenciaCombustibleService.listarCompartimientosUnidadSupervisadaProductoBean2(idUnidadSupervisada, idProducto, idCompartimiento, soloActivos.booleanValue());
    	}catch(Exception ex){
    		log.error("Ocurró un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarCompartimientosProductoUnidadSupervisadaBean", ex);
    	}
		return result;
    }
    
    @RequestMapping(value = "/procesarCompartimientosUnidadSupervisadaProducto", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> procesarCompartimientosProductoUnidadSupervisada(Long idUnidadSupervisada, Long idProducto, Long idCompartimiento, Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
    	Map<String,Object> resultado = new HashMap<String, Object>();
    	CompartimientoDTO compartimientoDTO = null;
    	try {
    		resultado.put("resultado", ConstantesWeb.SUCCESS);
    		compartimientoDTO = almacenamientoService.getCompartimientoById(idCompartimiento);
			result = nivelExistenciaCombustibleService.listarCompartimientosUnidadSupervisadaProductoBean2(idUnidadSupervisada, idProducto, idCompartimiento, soloActivos.booleanValue());
		} catch (Exception ex) {
			resultado.put("resultado", ConstantesWeb.ERROR);
			log.error("Ocurró un error al procesar el RequestMapping /almacenamiento/procesarCompartimientosUnidadSupervisadaProducto", ex);
		}
    	resultado.put("lista", result);
    	resultado.put("compartimiento", compartimientoDTO);
    	return resultado;
    }
    
    @RequestMapping(value = "/procesarCompartimientosUnidadSupervisadaProductoTemp", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> procesarCompartimientosProductoUnidadSupervisadaTemp(Long idUnidadSupervisada, Long idProducto, Long idCompartimiento, Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
    	Map<String,Object> resultado = new HashMap<String, Object>();
    	CompartimientoTempDTO compartimientoDTO = null;
    	try {
    		resultado.put("resultado", ConstantesWeb.SUCCESS);
    		compartimientoDTO = almacenamientoService.getCompartimientoByIdTemp(idCompartimiento);
			result = nivelExistenciaCombustibleService.listarCompartimientosUnidadSupervisadaProductoBean2Temp(idUnidadSupervisada, idProducto, idCompartimiento, soloActivos.booleanValue());
		} catch (Exception ex) {
			resultado.put("resultado", ConstantesWeb.ERROR);
			log.error("Ocurró un error al procesar el RequestMapping /almacenamiento/procesarCompartimientosUnidadSupervisadaProducto", ex);
		}
    	resultado.put("lista", result);
    	resultado.put("compartimiento", compartimientoDTO);
    	return resultado;
    }
    
}
