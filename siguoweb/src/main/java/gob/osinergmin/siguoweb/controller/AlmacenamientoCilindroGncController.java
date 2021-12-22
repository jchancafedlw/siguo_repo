package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.CilindroGncDTO;
import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.service.CilindroGncModuloService;
import gob.osinergmin.siguoweb.service.CilindroGncService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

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
public class AlmacenamientoCilindroGncController {

	private static final Logger LOG = LoggerFactory.getLogger(AlmacenamientoCilindroGncController.class);
	@Inject
	private CilindroGncModuloService cilindroGncModuloService;
	@Inject
	private CilindroGncService cilindroGncService;
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;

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

			Long numeroCilindroGnc = 0L;
			for(CilindroGncDTO cilindroGncDTO : cilindroGncDtoLst) {
				numeroCilindroGnc++;
				cilindroGncDTO.setNumero(BigInteger.valueOf(numeroCilindroGnc.intValue()));
			}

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
			e.printStackTrace();
			LOG.error("Error - buscarCilindroGnc,",e);
		}
		return resultadoMap;
	}

	@RequestMapping(value = "/abrirModuloCilindroGnc", method = RequestMethod.POST)
	public String abrirModuloCilindroGnc (String accion, HttpSession sesion, Model model ) {
		LOG.info("AlmacenamientoCilindroGncController - abrirModuloCilindroGnc - Inicio");
		
		List<MaestroColumnaDTO> tipoCilindroLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CILINDRO_CILGNV,Constantes.APPLICACION);
		if(tipoCilindroLst!=null && tipoCilindroLst.size()>0) {
			model.addAttribute("tipoCilindroLst", tipoCilindroLst);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MODULO_CILINDROGNC;
		
	}

	@RequestMapping(value = "/buscarCilindroGncModulo", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> buscarCilindroGncModulo(
			Long idUnidadSupervisada, int rows, int page, HttpSession sesion,HttpServletRequest request) {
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
	public @ResponseBody Map<String, Object> guardarModuloCilindroGnc(
			String accion, CilindroGncModuloDTO cilindroGncModuloDto, HttpServletRequest request, HttpSession session, Model model){
		LOG.info("AlmacenamientoCilindroGncController - guardarModuloCilindroGnc - Inicio");
		Map<String, Object> resultado = new HashMap<String, Object>();
		try {
			UsuarioDTO usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(Constantes.getUsuario(request));
			usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			boolean flagExisteModuloVacio = false; 
			if (cilindroGncModuloDto.getIdUnidadSupervisada() != null) {
				List<CilindroGncModuloDTO> cilindroGncModuloDtoLst = cilindroGncModuloService.getAll(cilindroGncModuloDto.getIdUnidadSupervisada().getIdUnidadSupervisada());
				for(CilindroGncModuloDTO cilindroGncModuloDTO : cilindroGncModuloDtoLst){
					if(cilindroGncModuloDTO.getNumeroCilindros().longValue() == 0){
						flagExisteModuloVacio = true;
						break;
					}
				}
			}
			if (!flagExisteModuloVacio){
				if (accion.equals(Constantes.ACCION_NUEVO)) {
					cilindroGncModuloDto.setEstado(Constantes.CONSTANTE_ACTIVO);
					resultado = cilindroGncModuloService.create(cilindroGncModuloDto,usuarioDto);
				}
			}else{
				resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
				resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_VALIDACION_MODULO_CERO_CILINDRO);
			}
			
		} catch (UnknownHostException e) {
			e.printStackTrace();
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			LOG.error("Error - guardarModuloCilindroGnc,",e);
		}
		return resultado;
	}

	@RequestMapping(value = "/deleteCilindroGncModulo", method = RequestMethod.POST)
	public @ResponseBody  Map<String, Object> deleteCilindroGncModulo(Long idModulo, HttpServletRequest request){
		LOG.info("AlmacenamientoCilindroGncController - deleteModuloCilindroGnc - Inicio");
		Map<String,Object> resultado = new HashMap<String,Object>();
		try {
			UsuarioDTO usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(Constantes.getUsuario(request));
			usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

			resultado = cilindroGncModuloService.delete(idModulo, usuarioDto);
		} catch(UnknownHostException ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			LOG.error("Error - deleteModuloCilindroGnc: " + ex);
		}
		return resultado;
	}

	@RequestMapping(value = "/abrirMantenimientoCilindroGnc", method = RequestMethod.POST)
	public String abrirMantenimientoCilindroGnc (String accion, CilindroGncDTO cilindroGncDto, HttpSession sesion, Model model ) throws UnidadMedidaException {
		LOG.info("AlmacenamientoCilindroGncController - abrirMantenimientoCilindroGnc - Inicio");

		List<CilindroGncModuloDTO> cilindroGncModuloLst =
				cilindroGncModuloService.getAll(cilindroGncDto.getIdUnidadSupervisada().getIdUnidadSupervisada());
		if (cilindroGncModuloLst != null && cilindroGncModuloLst.size() > 0)
			model.addAttribute("cilindroGncModuloLst", cilindroGncModuloLst);

		List<MaestroColumnaDTO> tipoEstadoLst =
				maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_ESTADO_CILGNV,Constantes.APPLICACION);
		if(tipoEstadoLst!=null && tipoEstadoLst.size()>0)
			model.addAttribute("tipoEstadoLst", tipoEstadoLst);

		List<MaestroColumnaDTO> mesLst =
				maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_MES_FABRICACION,Constantes.APPLICACION);
		if(mesLst!=null && mesLst.size()>0)
			model.addAttribute("mesLst", mesLst);

		List<MaestroColumnaDTO> paisLst =
				maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_PAIS, Constantes.APPLICACION);
		if (paisLst != null && paisLst.size() > 0)
			model.addAttribute("paisLst", paisLst);

		List<MaestroColumnaDTO> tipoCilindroLst =
				maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CILINDRO_CILGNV,Constantes.APPLICACION);
		if(tipoCilindroLst!=null && tipoCilindroLst.size()>0) {
			model.addAttribute("tipoCilindroLst", tipoCilindroLst);
		}

		List<MaestroColumnaDTO> tipoResultadoLst =
				maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_RES_RPRB_CILGNV,Constantes.APPLICACION);
		if(tipoResultadoLst!=null && tipoResultadoLst.size()>0)
			model.addAttribute("tipoResultadoLst", tipoResultadoLst);
		
		// Combo UM presion reprueba
        String[] unidades = Constantes.UM_PRESION.split(",");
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
									Constantes.DOMINIO_TIPO_MATERIAL_CILGNV,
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
			UsuarioDTO usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(Constantes.getUsuario(request));
			usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			//cilindroGncDto.setFechaProximaReprueba(getFechaProximaReprueba(cilindroGncDto));
			if (accion.equals(Constantes.ACCION_NUEVO)) {
				resultado = cilindroGncService.create(cilindroGncDto, usuarioDto);
			}
			if (accion.equals(Constantes.ACCION_MODIFICAR)) {
				resultado = cilindroGncService.update(cilindroGncDto, usuarioDto);
			}
		} catch (UnknownHostException ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			LOG.error("Error - guardarMantenimientoCilindroGnc,",ex);
		}
		return resultado;
	}

	@RequestMapping(value = "/deleteCilindroGnc", method = RequestMethod.POST)
	public @ResponseBody  Map<String, Object> deleteCilindroGnc(Long idCilindroGnc, HttpServletRequest request){
		LOG.info("AlmacenamientoCilindroGncController - deleteCilindroGnc - Inicio");
		Map<String,Object> resultado = new HashMap<String,Object>();
		try {
			UsuarioDTO usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(Constantes.getUsuario(request));
			usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

			resultado = cilindroGncService.delete(idCilindroGnc, usuarioDto);
		} catch(UnknownHostException ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			LOG.error("Error - deleteCilindroGnc: " + ex);
		}
		return resultado;
	}
	
	@RequestMapping(value = "/validarRegistroNuevoModulo", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> validarRegistroNuevoModulo(Long idUnidadSupervisada, HttpServletRequest request, HttpSession session, Model model){
		LOG.info("AlmacenamientoCilindroGncController - validarRegistroNuevoModulo - Inicio");
		Map<String,Object> resultado = new HashMap<String,Object>();
		
		boolean flagExisteModuloVacio = false; 
		if (idUnidadSupervisada != null) {
			List<CilindroGncModuloDTO> cilindroGncModuloDtoLst = cilindroGncModuloService.getAll(idUnidadSupervisada);
			for(CilindroGncModuloDTO cilindroGncModuloDTO : cilindroGncModuloDtoLst){
				if(cilindroGncModuloDTO.getNumeroCilindros().longValue() == 0){
					flagExisteModuloVacio = true;
					break;
				}
			}
		}
		if (!flagExisteModuloVacio){
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
		}else{
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_VALIDACION_MODULO_CERO_CILINDRO);
		}
		return resultado;
	}
	
	@RequestMapping(value = "/obtenerNumeroAniosSumarFechaProximaReprueba", method = RequestMethod.POST)
	private @ResponseBody Integer obtenerNumeroAniosSumarFechaProximaReprueba(HttpSession session){
		Integer cantidadAnios = null;
		List<MaestroColumnaDTO> listaMaestroColumna = null;
		listaMaestroColumna = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_CANT_ANIOS_SUM_FEC_PROX_REPRUEBA, Constantes.APPLICACION);
		if(listaMaestroColumna != null && listaMaestroColumna.size() > 0){
			cantidadAnios = new Integer(listaMaestroColumna.get(0).getCodigo()).intValue();
		}
		return cantidadAnios;
	}
	
}
