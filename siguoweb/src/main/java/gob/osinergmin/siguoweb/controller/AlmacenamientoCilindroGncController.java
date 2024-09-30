package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.CilindroGncDTO;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.ActividadService;
import gob.osinergmin.siguoweb.service.CilindroGncModuloService;
import gob.osinergmin.siguoweb.service.CilindroGncService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.UtilComunes;

import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
@RequestMapping("/cilindroGnc")
public class AlmacenamientoCilindroGncController extends GenericController{

	private static final Logger LOG = LoggerFactory.getLogger(AlmacenamientoCilindroGncController.class);
	@Inject
	private CilindroGncModuloService cilindroGncModuloService;
	@Inject
	private CilindroGncService cilindroGncService;
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
	@Inject
	private ActividadService actividadService;

	@Inject
    private UnidadMedidaService unidadMedidaServiceNeg;
	
	@RequestMapping(value = "/abrirCilindroGnc", method = RequestMethod.GET)
	public  String abrirCilindroGnc(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_CILINDROGNC;
	}

	@RequestMapping(value = "/buscarCilindroGnc", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> buscarCilindroGnc(
			Long idUnidadSupervisada, int rows, int page, HttpSession sesion,HttpServletRequest request) {
		LOG.info("AlmacenamientoCilindroGncController - buscarCilindroGnc - Inicio");
		Map<String, Object> resultadoMap = new HashMap<String, Object>();
		List<CilindroGncDTO> cilindroGncDtoLst = new ArrayList<CilindroGncDTO>();
		List<CilindroGncModuloDTO> cilindroGncModuloDtoLst = new ArrayList<CilindroGncModuloDTO>();
		int moduloDisponible = 0;
		try {
			if (idUnidadSupervisada != null) {
				cilindroGncDtoLst = cilindroGncService.getAll(idUnidadSupervisada);
				cilindroGncModuloDtoLst = cilindroGncModuloService.getAll(idUnidadSupervisada);
				moduloDisponible = cilindroGncModuloDtoLst.size() > 0 ? 1 : 0;
			}
			Long contador = new Long(cilindroGncDtoLst.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
				numeroFilas = numeroFilas + 1L;
			}

			List<CilindroGncDTO> cilindroGncDtoPaginadoLst = new ArrayList<CilindroGncDTO>();
			cilindroGncDtoPaginadoLst =
					cilindroGncDtoLst
							.subList(indiceInicial, indiceFinal > cilindroGncDtoLst.size() ? cilindroGncDtoLst.size() : indiceFinal);

			resultadoMap.put("total", numeroFilas);
			resultadoMap.put("pagina", page);
			resultadoMap.put("registros", contador);
			resultadoMap.put("filas", cilindroGncDtoPaginadoLst);
			resultadoMap.put("moduloDisponible", moduloDisponible);
		} catch (Exception e) {
			LOG.error("Error - buscarCilindroGnc", e);
		}
		return resultadoMap;
	}

	@RequestMapping(value = "/abrirModuloCilindroGnc", method = RequestMethod.POST)
	public String abrirModuloCilindroGnc (String idActividad, HttpSession sesion, Model model ) {
		LOG.info("AlmacenamientoCilindroGncController - abrirModuloCilindroGnc - Inicio");
		
		assertNotBlank(idActividad, "La Actividad es requerida");
		
		ActividadViewDTO actividadViewDTO = actividadService.getActividad(Long.valueOf(idActividad));
		
		assertNotNull(actividadViewDTO, "La Actividad no es valida");
		
		List<MaestroColumnaDTO> tipoCilindroList = null;
		if( actividadViewDTO.getCodigo().equals(Constantes.CODIGO_ACTIVIDAD_VEHICULO_TRANS_GNV) ){
			tipoCilindroList = maestroColumnaServiceNeg.findByAllDominioAplicacion(Constantes.DOMINIO_TIPO_CILINDRO_CILGNC, Constantes.APPLICACION);
			//tipoCilindroList = UtilComunes.getMaestroColumnasByCodigo(tipoCilindroList, Constantes.TIPO_CILINDRO_GNC_TIPO_1);
		}else if( actividadViewDTO.getCodigo().equals(Constantes.CODIGO_ACTIVIDAD_UNIDAD_MOVIL_GNC) ){
			tipoCilindroList = maestroColumnaServiceNeg.findByAllDominioAplicacion(Constantes.DOMINIO_TIPO_CILINDRO_CILGNC, Constantes.APPLICACION);
			//tipoCilindroList = UtilComunes.getMaestroColumnasByCodigo(tipoCilindroList, Constantes.TIPO_CILINDRO_GNC_TIPO_1);
		}else{
			tipoCilindroList = maestroColumnaServiceNeg.findByAllDominioAplicacion(Constantes.DOMINIO_TIPO_CILINDRO_CILGNC, Constantes.APPLICACION);
			tipoCilindroList = UtilComunes.getMaestroColumnasByCodigo(tipoCilindroList, Constantes.TIPO_CILINDRO_GNC_TIPO_1);
		}
		
		model.addAttribute("tipoCilindroLst", tipoCilindroList);
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MODULO_CILINDROGNC;
	}

	@RequestMapping(value = "/buscarCilindroGncModulo", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> buscarCilindroGncModulo(Long idUnidadSupervisada, int rows, int page, HttpSession sesion,HttpServletRequest request) {
		LOG.info("AlmacenamientoCilindroGncController - buscarCilindroGncModulo - Inicio");
		Map<String, Object> resultadoMap = new HashMap<String, Object>();
		List<CilindroGncModuloDTO> cilindroGncModuloDtoLst = new ArrayList<CilindroGncModuloDTO>();
		try {
			if (idUnidadSupervisada != null) {
				cilindroGncModuloDtoLst = cilindroGncModuloService.getAll(idUnidadSupervisada);
			}
			Long contador = new Long(cilindroGncModuloDtoLst.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;

			Long numeroCilindroGncModulo = 0L;
			for(CilindroGncModuloDTO cilindroGncModuloDto : cilindroGncModuloDtoLst) {
				numeroCilindroGncModulo++;
				cilindroGncModuloDto.setNumero(BigInteger.valueOf(numeroCilindroGncModulo.intValue()));
			}

			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
				numeroFilas = numeroFilas + 1L;
			}

			List<CilindroGncModuloDTO> cilindroGncModuloDtoPaginadoLst = new ArrayList<CilindroGncModuloDTO>();
			cilindroGncModuloDtoPaginadoLst =
					cilindroGncModuloDtoLst
							.subList(indiceInicial, indiceFinal > cilindroGncModuloDtoLst.size() ? cilindroGncModuloDtoLst.size() : indiceFinal);

			resultadoMap.put("total", numeroFilas);
			resultadoMap.put("pagina", page);
			resultadoMap.put("registros", contador);
			resultadoMap.put("filas", cilindroGncModuloDtoPaginadoLst);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Error - buscarCilindroGnc,",e);
		}
		return resultadoMap;
	}

	@RequestMapping(value = "/guardarModuloCilindroGnc", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarModuloCilindroGnc(String accion, CilindroGncModuloDTO cilindroGncModuloDto, HttpServletRequest request, HttpSession session, Model model){
		LOG.info("AlmacenamientoCilindroGncController - guardarModuloCilindroGnc - Inicio");
		Map<String, Object> resultado = new HashMap<String, Object>();
		try {
			assertNotNull(cilindroGncModuloDto.getIdUnidadSupervisada(), "La Unidad Supervisada es requerida");
			
			boolean existeModuloVacio = cilindroGncModuloService.existeModuloVacio(cilindroGncModuloDto.getIdUnidadSupervisada().getIdUnidadSupervisada());
			assertFalse(existeModuloVacio, ConstantesWeb.mensajes.MSG_VALIDACION_MODULO_CERO_CILINDRO_GNC);
			
			cilindroGncModuloService.create(cilindroGncModuloDto, getUserFromSession(request));
			
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
		} catch (BusinessException e) {
				resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
		} catch (Exception e) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
			LOG.error("Error - guardarModuloCilindroGnc", e);
		}
		return resultado;
	}

	@RequestMapping(value = "/deleteCilindroGncModulo", method = RequestMethod.POST)
	public @ResponseBody  Map<String, Object> deleteCilindroGncModulo(Long idModulo, HttpServletRequest request){
		LOG.info("AlmacenamientoCilindroGncController - deleteModuloCilindroGnc - Inicio");
		Map<String,Object> resultado = new HashMap<String,Object>();
		try {
			CilindroGncModuloDTO cilindroGncModuloDto = cilindroGncModuloService.getById(idModulo);
			if (!cilindroGncModuloDto.getNumeroCilindros().equals(BigInteger.ZERO)) {
                throw new BusinessException(ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE_CILINDROGNC);
			}
			
			cilindroGncModuloService.delete(idModulo, getUserFromSession(request));
			
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
		} catch (BusinessException e) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
		} catch(Exception ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
			LOG.error("Error - deleteModuloCilindroGnc: " + ex);
		}
		return resultado;
	}

	@RequestMapping(value = "/abrirMantenimientoCilindroGnc", method = RequestMethod.POST)
	public String abrirMantenimientoCilindroGnc (String accion, CilindroGncDTO cilindroGncDto, HttpSession sesion, Model model ) throws UnidadMedidaException {
		LOG.info("AlmacenamientoCilindroGncController - abrirMantenimientoCilindroGnc - Inicio");

		List<CilindroGncModuloDTO> cilindroGncModuloLst = cilindroGncModuloService.getAll(cilindroGncDto.getIdUnidadSupervisada().getIdUnidadSupervisada());
		if (cilindroGncModuloLst != null && cilindroGncModuloLst.size() > 0)
			model.addAttribute("cilindroGncModuloLst", cilindroGncModuloLst);

		model.addAttribute("tipoEstadoLst", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_ESTADO_CILGNC,Constantes.APPLICACION));
		model.addAttribute("mesLst", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_MES_FABRICACION,Constantes.APPLICACION));
		model.addAttribute("paisLst", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_PAIS, Constantes.APPLICACION));
		model.addAttribute("tipoCilindroLst", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CILINDRO_CILGNC,Constantes.APPLICACION));
		model.addAttribute("tipoResultadoLst", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_RES_RPRB_CILGNC,Constantes.APPLICACION));
		
		// Combo UM presion reprueba
        String[] unidades = Constantes.UM_PRESION_CILINDRO.split(",");
        List<UnidadMedidaDTO> listaUMPresionRep = new ArrayList <UnidadMedidaDTO>();
        
        for (int i = 0; i < unidades.length; i++) {
        	List<UnidadMedidaDTO> unidadList=unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(unidades[i]);
        	if(unidadList!=null && unidadList.size()!=0)
        		listaUMPresionRep.add(unidadList.get(0));
        }
        if(listaUMPresionRep!=null && listaUMPresionRep.size() > 0){
        	model.addAttribute("listadoUMPresionReprueba", listaUMPresionRep);
        }
        
		if(accion.equals(Constantes.ACCION_NUEVO)){
			List<MaestroColumnaDTO> tipoEstadoCilGncOperativoLst = maestroColumnaServiceNeg.findByDominioAplicacionCodigo(Constantes.DOMINIO_TIPO_ESTADO_CILGNC, Constantes.APPLICACION, Constantes.CODIGO_TIPO_ESTADO_CILGNC_OPERATIVO);
			cilindroGncDto.setIdTipoEstado(tipoEstadoCilGncOperativoLst == null? null: tipoEstadoCilGncOperativoLst.get(0));
			model.addAttribute("cilindroGncDto", cilindroGncDto);
		}
		if(accion.equals(Constantes.ACCION_CONSULTAR)){
			CilindroGncDTO cilindroGncDtoById = cilindroGncService.getById(cilindroGncDto);
			model.addAttribute("cilindroGncDto", cilindroGncDtoById);
		}
		if(accion.equals(Constantes.ACCION_MODIFICAR)){
			CilindroGncDTO cilindroGncDtoById = cilindroGncService.getById(cilindroGncDto);
			model.addAttribute("cilindroGncDto", cilindroGncDtoById);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_CILINDROGNC;
	}

	// REQF-005 - BITMINDS - Inicio
	@RequestMapping(value = "/getTipoMaterialCilindroLst", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> getTipoMaterialCilindroLst(
			String codigoTipoCilindro, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> resultado = new HashMap<String, Object>();
		try {
			List<MaestroColumnaDTO> tipoMaterialCilindroLst =
					maestroColumnaServiceNeg
							.findByDominioAplicacionCodigo(
									Constantes.DOMINIO_TIPO_MATERIAL_CILGNC,
									Constantes.APPLICACION, codigoTipoCilindro);
			if(tipoMaterialCilindroLst!=null && tipoMaterialCilindroLst.size()>0) {
				resultado.put("tipoMaterialCilindroLst",tipoMaterialCilindroLst);
			}
		} catch (Exception e) {
			LOG.error("Error en getTipoMaterialCilindroLst,",e);
		}
		return resultado;
	}
	// REQF-005 - BITMINDS - Fin

	@RequestMapping(value = "/guardarMantenimientoCilindroGnc", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarMantenimientoCilindroGnc(
			String accion, CilindroGncDTO cilindroGncDto, HttpServletRequest request, HttpSession session, Model model){
		LOG.info("AlmacenamientoCilindroGncController - guardarMantenimientoCilindroGnc - Inicio");
		Map<String, Object> resultado = new HashMap<String, Object>();
		try {
			
            CilindroGncModuloDTO cilindroGncModuloDto = cilindroGncModuloService.getById(cilindroGncDto.getIdModulo().getIdModulo());
            List<MaestroColumnaDTO> maestroColumnaDTO =  maestroColumnaServiceNeg.findByDominioAplicacionCodigo(Constantes.DOMINIO_CANT_MAX_CIL_X_MOD_CILGNV, Constantes.APPLICACION, Constantes.CODIGO_CANT_MAX_CIL_X_MOD_CILGNV);
            BigInteger cantMaximoCilindros = new BigInteger(maestroColumnaDTO.get(0).getDescripcion());
            if (cilindroGncModuloDto.getNumeroCilindros().equals(cantMaximoCilindros)) {
            	throw new BusinessException(ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE_CILINDROGNC);
            }
            
			if (accion.equals(Constantes.ACCION_NUEVO)) {
				cilindroGncService.create(cilindroGncDto, getUserFromSession(request));
				
	            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
			}else if (accion.equals(Constantes.ACCION_MODIFICAR)) {
				cilindroGncService.update(cilindroGncDto, getUserFromSession(request));
				
	            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
			}
		} catch (BusinessException e) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
		} catch (Exception ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
			
			LOG.error("Error - guardarMantenimientoCilindroGnc,",ex);
		}
		return resultado;
	}

	@RequestMapping(value = "/deleteCilindroGnc", method = RequestMethod.POST)
	public @ResponseBody  Map<String, Object> deleteCilindroGnc(Long idCilindroGnc, HttpServletRequest request){
		LOG.info("AlmacenamientoCilindroGncController - deleteCilindroGnc - Inicio");
		Map<String,Object> resultado = new HashMap<String,Object>();
		try {
			cilindroGncService.delete(idCilindroGnc, getUserFromSession(request));
		
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
		} catch(Exception ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
			
			LOG.error("Error - deleteCilindroGnc: " + ex);
		}
		return resultado;
	}

	@RequestMapping(value = "/obtenerNumeroAniosSumarFechaProximaReprueba", method = RequestMethod.POST)
	private @ResponseBody Integer obtenerNumeroAniosSumarFechaProximaReprueba(String idActividad, HttpSession session){
		LOG.info("AlmacenamientoCilindroGncController - obtenerNumeroAniosSumarFechaProximaReprueba - Inicio");
		
		assertNotBlank(idActividad, "La Actividad es requerida");
		
		ActividadViewDTO actividadViewDTO = actividadService.getActividad(Long.valueOf(idActividad));
		
		assertNotNull(actividadViewDTO, "La Actividad no es valida");
	
		int cantidadAnios = 0;
		if( actividadViewDTO.getCodigo().equals(Constantes.CODIGO_ACTIVIDAD_VEHICULO_TRANS_GNV) ){
			cantidadAnios = 4;
		}else if( actividadViewDTO.getCodigo().equals(Constantes.CODIGO_ACTIVIDAD_UNIDAD_MOVIL_GNC) ){
			cantidadAnios = 4;
		}else{
			List<MaestroColumnaDTO> listaMaestroColumna = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_CANT_ANIOS_SUM_FEC_PROX_REPRUEBA, Constantes.APPLICACION);
			if( listaMaestroColumna.size() > 0){
			cantidadAnios = new Integer(listaMaestroColumna.get(0).getCodigo()).intValue();
		}
		}
		
		LOG.info("AlmacenamientoCilindroGncController - obtenerNumeroAniosSumarFechaProximaReprueba - Fin");
		
		return cantidadAnios;
	}

}
