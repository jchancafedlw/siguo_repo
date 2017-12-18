package gob.osinergmin.siguoweb.controller;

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

import gob.osinergmin.mdicommon.domain.dto.*;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

@Controller
@RequestMapping("/cilindroGnv")
public class AlmacenamientoCilindroGnvController {

	private static final Logger LOG = LoggerFactory.getLogger(AlmacenamientoCilindroGnvController.class);
	@Inject
	private CilindroGnvModuloService cilindroGnvModuloService;
	@Inject
	private CilindroGnvService cilindroGnvService;
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;

	@RequestMapping(value = "/abrirCilindroGnv", method = RequestMethod.GET)
	public  String abrirCilindroGnv(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_CILINDROGNV;
	}

	@RequestMapping(value = "/buscarCilindroGnv", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> buscarCilindroGnv(
			Long idUnidadSupervisada, int rows, int page, HttpSession sesion,HttpServletRequest request) {
		LOG.info("AlmacenamientoCilindroGnvController - buscarCilindroGnv - Inicio");
		Map<String, Object> resultadoMap = new HashMap<String, Object>();
		List<CilindroGnvDTO> cilindroGnvDtoLst = new ArrayList<CilindroGnvDTO>();
		List<CilindroGnvModuloDTO> cilindroGnvModuloDtoLst = new ArrayList<CilindroGnvModuloDTO>();
		int moduloDisponible = 0;
		try {
			if (idUnidadSupervisada != null) {
				cilindroGnvDtoLst = cilindroGnvService.getAll(idUnidadSupervisada);
				cilindroGnvModuloDtoLst = cilindroGnvModuloService.getAll(idUnidadSupervisada);
				moduloDisponible = cilindroGnvModuloDtoLst.size() > 0 ? 1 : 0;
			}
			Long contador = new Long(cilindroGnvDtoLst.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;

			Long numeroCilindroGnv = 0L;
			for(CilindroGnvDTO cilindroGnvDTO : cilindroGnvDtoLst) {
				numeroCilindroGnv++;
				cilindroGnvDTO.setNumero(BigInteger.valueOf(numeroCilindroGnv.intValue()));
			}

			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
				numeroFilas = numeroFilas + 1L;
			}

			List<CilindroGnvDTO> cilindroGnvDtoPaginadoLst = new ArrayList<CilindroGnvDTO>();
			cilindroGnvDtoPaginadoLst =
					cilindroGnvDtoLst
							.subList(indiceInicial, indiceFinal > cilindroGnvDtoLst.size() ? cilindroGnvDtoLst.size() : indiceFinal);

			resultadoMap.put("total", numeroFilas);
			resultadoMap.put("pagina", page);
			resultadoMap.put("registros", contador);
			resultadoMap.put("filas", cilindroGnvDtoPaginadoLst);
			resultadoMap.put("moduloDisponible", moduloDisponible);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Error - buscarCilindroGnv,",e);
		}
		return resultadoMap;
	}

	@RequestMapping(value = "/abrirModuloCilindroGnv", method = RequestMethod.POST)
	public String abrirModuloCilindroGnv (String accion, HttpSession sesion, Model model ) {
		LOG.info("AlmacenamientoCilindroGnvController - abrirModuloCilindroGnv - Inicio");
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MODULO_CILINDROGNV;
	}

	@RequestMapping(value = "/buscarCilindroGnvModulo", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> buscarCilindroGnvModulo(
			Long idUnidadSupervisada, int rows, int page, HttpSession sesion,HttpServletRequest request) {
		LOG.info("AlmacenamientoCilindroGnvController - buscarCilindroGnvModulo - Inicio");
		Map<String, Object> resultadoMap = new HashMap<String, Object>();
		List<CilindroGnvModuloDTO> cilindroGnvModuloDtoLst = new ArrayList<CilindroGnvModuloDTO>();
		try {
			if (idUnidadSupervisada != null) {
				cilindroGnvModuloDtoLst = cilindroGnvModuloService.getAll(idUnidadSupervisada);
			}
			Long contador = new Long(cilindroGnvModuloDtoLst.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;

			Long numeroCilindroGnvModulo = 0L;
			for(CilindroGnvModuloDTO cilindroGnvModuloDto : cilindroGnvModuloDtoLst) {
				numeroCilindroGnvModulo++;
				cilindroGnvModuloDto.setNumero(BigInteger.valueOf(numeroCilindroGnvModulo.intValue()));
			}

			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
				numeroFilas = numeroFilas + 1L;
			}

			List<CilindroGnvModuloDTO> cilindroGnvModuloDtoPaginadoLst = new ArrayList<CilindroGnvModuloDTO>();
			cilindroGnvModuloDtoPaginadoLst =
					cilindroGnvModuloDtoLst
							.subList(indiceInicial, indiceFinal > cilindroGnvModuloDtoLst.size() ? cilindroGnvModuloDtoLst.size() : indiceFinal);

			resultadoMap.put("total", numeroFilas);
			resultadoMap.put("pagina", page);
			resultadoMap.put("registros", contador);
			resultadoMap.put("filas", cilindroGnvModuloDtoPaginadoLst);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Error - buscarCilindroGnv,",e);
		}
		return resultadoMap;
	}

	@RequestMapping(value = "/guardarModuloCilindroGnv", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarModuloCilindroGnv(
			String accion, CilindroGnvModuloDTO cilindroGnvModuloDto, HttpServletRequest request, HttpSession session, Model model){
		LOG.info("AlmacenamientoCilindroGnvController - guardarModuloCilindroGnv - Inicio");
		Map<String, Object> resultado = new HashMap<String, Object>();
		try {
			UsuarioDTO usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(Constantes.getUsuario(request));
			usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

			if (accion.equals(Constantes.ACCION_NUEVO)) {
				cilindroGnvModuloDto.setEstado(Constantes.CONSTANTE_ACTIVO);
				resultado = cilindroGnvModuloService.create(cilindroGnvModuloDto,usuarioDto);
			}
		} catch (UnknownHostException e) {
			e.printStackTrace();
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			LOG.error("Error - guardarModuloCilindroGnv,",e);
		}
		return resultado;
	}

	@RequestMapping(value = "/deleteCilindroGnvModulo", method = RequestMethod.POST)
	public @ResponseBody  Map<String, Object> deleteCilindroGnvModulo(Long idModulo, HttpServletRequest request){
		LOG.info("AlmacenamientoCilindroGnvController - deleteModuloCilindroGnv - Inicio");
		Map<String,Object> resultado = new HashMap<String,Object>();
		try {
			UsuarioDTO usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(Constantes.getUsuario(request));
			usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

			resultado = cilindroGnvModuloService.delete(idModulo, usuarioDto);
		} catch(UnknownHostException ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			LOG.error("Error - deleteModuloCilindroGnv: " + ex);
		}
		return resultado;
	}

	@RequestMapping(value = "/abrirMantenimientoCilindroGnv", method = RequestMethod.POST)
	public String abrirMantenimientoCilindroGnv (String accion, CilindroGnvDTO cilindroGnvDto, HttpSession sesion, Model model ) throws UnidadMedidaException {
		LOG.info("AlmacenamientoCilindroGnvController - abrirMantenimientoCilindroGnv - Inicio");

		List<CilindroGnvModuloDTO> cilindroGnvModuloLst =
				cilindroGnvModuloService.getAll(cilindroGnvDto.getIdUnidadSupervisada().getIdUnidadSupervisada());
		if (cilindroGnvModuloLst != null && cilindroGnvModuloLst.size() > 0)
			model.addAttribute("cilindroGnvModuloLst", cilindroGnvModuloLst);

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

		if(accion.equals(Constantes.ACCION_NUEVO)){
			model.addAttribute("cilindroGnvDto", cilindroGnvDto);
		}
		if(accion.equals(Constantes.ACCION_CONSULTAR)){
			CilindroGnvDTO cilindroGnvDtoById = cilindroGnvService.getById(cilindroGnvDto);
			model.addAttribute("cilindroGnvDto", cilindroGnvDtoById);
		}
		if(accion.equals(Constantes.ACCION_MODIFICAR)){
			CilindroGnvDTO cilindroGnvDtoById = cilindroGnvService.getById(cilindroGnvDto);
			model.addAttribute("cilindroGnvDto", cilindroGnvDtoById);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_CILINDROGNV;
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

	@RequestMapping(value = "/guardarMantenimientoCilindroGnv", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarMantenimientoCilindroGnv(
			String accion, CilindroGnvDTO cilindroGnvDto, HttpServletRequest request, HttpSession session, Model model){
		LOG.info("AlmacenamientoCilindroGnvController - guardarMantenimientoCilindroGnv - Inicio");
		Map<String, Object> resultado = new HashMap<String, Object>();
		try {
			UsuarioDTO usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(Constantes.getUsuario(request));
			usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

			if (accion.equals(Constantes.ACCION_NUEVO)) {
				resultado = cilindroGnvService.create(cilindroGnvDto, usuarioDto);
			}
			if (accion.equals(Constantes.ACCION_MODIFICAR)) {
				resultado = cilindroGnvService.update(cilindroGnvDto, usuarioDto);
			}
		} catch (UnknownHostException ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			LOG.error("Error - guardarMantenimientoCilindroGnv,",ex);
		}
		return resultado;
	}

	@RequestMapping(value = "/deleteCilindroGnv", method = RequestMethod.POST)
	public @ResponseBody  Map<String, Object> deleteCilindroGnv(Long idCilindroGnv, HttpServletRequest request){
		LOG.info("AlmacenamientoCilindroGnvController - deleteCilindroGnv - Inicio");
		Map<String,Object> resultado = new HashMap<String,Object>();
		try {
			UsuarioDTO usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(Constantes.getUsuario(request));
			usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

			resultado = cilindroGnvService.delete(idCilindroGnv, usuarioDto);
		} catch(UnknownHostException ex) {
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			LOG.error("Error - deleteCilindroGnv: " + ex);
		}
		return resultado;
	}
}
