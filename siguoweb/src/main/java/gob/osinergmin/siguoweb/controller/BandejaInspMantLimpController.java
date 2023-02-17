package gob.osinergmin.siguoweb.controller;
 
 
import gob.osinergmin.siguoweb.dto.AlmacenaCompartiProdDTO;
import gob.osinergmin.siguoweb.dto.PersonaJuridicaDTO;
import gob.osinergmin.siguoweb.dto.ProgramacionVDTO;
import gob.osinergmin.siguoweb.dto.ResultadoDocumentoDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPersonaNaturalDTO;
import gob.osinergmin.siguoweb.dto.ResultadoRevisionDTO;
import gob.osinergmin.siguoweb.dto.UbigeodpdDTO;
import gob.osinergmin.siguoweb.dto.filter.AlmacenaCompartiProdFilter;
import gob.osinergmin.siguoweb.dto.filter.PersonaJuridicaFilter;
import gob.osinergmin.siguoweb.dto.filter.ProgramacionFilter;
import gob.osinergmin.siguoweb.dto.filter.ProgramacionFilterString;
import gob.osinergmin.siguoweb.dto.filter.ResultadoDocumentoFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPersonaNaturalFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoRevisionFilter;
import gob.osinergmin.siguoweb.dto.filter.UbigeoDPDFilter;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilterString;
import gob.osinergmin.siguoweb.service.AlmacenaCompartiProdService;
import gob.osinergmin.siguoweb.service.PersonaJuridicaService;
import gob.osinergmin.siguoweb.service.ProgramacionService;
import gob.osinergmin.siguoweb.service.ResultadoDocumentoService;
import gob.osinergmin.siguoweb.service.ResultadoPersonaNaturalService;
import gob.osinergmin.siguoweb.service.ResultadoRevisionService;
import gob.osinergmin.siguoweb.service.UbigeoDPDService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.StringUtil;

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
@RequestMapping("/InspMantLimp")
public class BandejaInspMantLimpController {

	private static final Logger LOG = LoggerFactory.getLogger(BandejaInspMantLimpController.class);

 

	@Inject
	private ProgramacionService programacionService;

	@Inject
	private UnidadSupervisadaService unidadSupervisadaService;
	
	@Inject
	private AlmacenaCompartiProdService almacenaCompartiProdService;
	
	@Inject
	private ResultadoRevisionService resultadoRevService;
	
	@Inject
	private ResultadoDocumentoService resultadoDocService;
	
	@Inject
	private ResultadoPersonaNaturalService resultadoPersonalService;
	
	@Inject
	private PersonaJuridicaService personajuridicaService;
	
    @Inject
    private UbigeoDPDService ubigeoDPDService;

	@RequestMapping(value = "/listarProgramacion", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> listarProgramacion(ProgramacionFilterString filtroString, String rows, String page,
			HttpSession session, HttpServletRequest request) {
		LOG.info("BandejaInspMantLimpController - listarProgramacion - Inicio");
		int rowsi = 0; int pagei = 0;
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			ProgramacionFilter filtro = new ProgramacionFilter();
			filtro.setIdProgramacion(StringUtil.StringToLong(filtroString.getIdProgramacion()));
			filtro.setIdCompartimiento(StringUtil.StringToLong(filtroString.getIdCompartimiento()));
			//filtro.setIdUnidadSupervisada(StringUtil.StringToLong(filtroString.getIdUnidadSupervisada()));
			filtro.setIdUnidadSupervisada(StringUtil.StringToLong(filtroString.getIdUnidadSupervisada()));
			filtro.setTipoRevision(filtroString.getTipoRevision());
			filtro.setNumeroProgramacion(filtroString.getNumeroProgramacion());
			filtro.setUnidadAlmacenamiento(StringUtil.StringToLong(filtroString.getUnidadAlmacenamiento()));
			filtro.setEstado(filtroString.getEstado());
			filtro.setFechaActual(StringUtil.stringToDate(filtroString.getFechaActual(),"dd/MM/yyyy"));
			filtro.setIdResultadoRevision(StringUtil.StringToLong(filtroString.getIdResultadoRevision()));
			
			List<ProgramacionVDTO> listado = programacionService.ListarProgramacion(filtro);

			rowsi = StringUtil.nullToZeroI(rows);
			pagei = StringUtil.nullToZeroI(page);

			Long contador = (long) listado.size();
			int indiceInicial = (pagei - 1) * rowsi;
			int indiceFinal = indiceInicial + rowsi;
			List<ProgramacionVDTO> listadoPaginado = listado.subList(indiceInicial,
					indiceFinal > listado.size() ? listado.size() : indiceFinal);
			Long numeroFilas = (contador / rowsi);
			if ((contador % rowsi) > 0) {
				numeroFilas = numeroFilas + 1L;
			}

			retorno.put("total", numeroFilas);
			retorno.put("pagina", pagei);
			retorno.put("registros", contador);
			retorno.put("filas", listadoPaginado);
			LOG.info("BandejaInspMantLimpController - listarProgramacion - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - listarProgramacion - Ocurrio un error ", ex.getMessage());
			retorno.put("total", 0);
			retorno.put("pagina", pagei);
			retorno.put("registros", 0);
			retorno.put("filas", 0);
            return retorno;
		}
		return retorno;
	}
	
	
	@RequestMapping(value = "/verificarUsuarioOsinergmin", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> verificarUsuarioOsinergmin(UnidadSupervisadaFilterString filtroString) {
		
		LOG.info("BandejaInspMantLimpController - verificarUsuarioOsinergmin - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter filtro = new gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter();
			filtro.setIdUnidadSupervisada(StringUtil.StringToLong(filtroString.getIdUnidadSupervisada()));
            filtro.setCodigoOsinergmin(filtroString.getCodigoOsinergmin());
          
			List<gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO> listado;
			listado = unidadSupervisadaService.ListarUnidadSupervisada(filtro);
			retorno.put("filas", listado);
			LOG.info("BandejaInspMantLimpController - verificarUsuarioOsinergmin - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - verificarUsuarioOsinergmin - Ocurrio un error " + ex.getMessage());
			retorno.put("filas", null);
			return retorno;
		}
		return retorno;
	}
	
	
	@RequestMapping(value = "/verificarProgramacionesVencidas", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> verificarProgramacionesVencidas(ProgramacionFilter filtro) {
		LOG.info("BandejaInspMantLimpController - verificarProgramacionesVencidas - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<ProgramacionVDTO> listado = programacionService.ProgramacionesVencidas(filtro);
			retorno.put("filas", listado);
			LOG.info("BandejaInspMantLimpController - verificarProgramacionesVencidas - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - verificarProgramacionesVencidas - Ocurrio un error " + ex.getMessage());
		}
		return retorno;

	}
	
	
	@RequestMapping(value = "/listarCompartimientoPorId", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> listarCompartimientoPorId(AlmacenaCompartiProdFilter filtro, int rows,
			int page, HttpSession session, HttpServletRequest request) {
		LOG.info("BandejaInspMantLimpController - listarCompartimientoPorId - Inicio");

		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			// List<CompartimientoDTO> listado =
			// compartimientoService.ListarCompartimientoPorId(filtro);
			List<AlmacenaCompartiProdDTO> listado = almacenaCompartiProdService.listarAlmacenaCompartiProd(filtro);

			Long contador = (long) listado.size();
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			List<AlmacenaCompartiProdDTO> listadoPaginado = listado.subList(indiceInicial,
					indiceFinal > listado.size() ? listado.size() : indiceFinal);
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
				numeroFilas = numeroFilas + 1L;
			}

			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listadoPaginado);
			LOG.info("BandejaInspMantLimpController - listarCompartimientoPorId - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - listarCompartimientoPorId - Ocurrio un error " + ex.getMessage());
		}
		return retorno;
	}
	
	@RequestMapping(value = "/abrirFrmRevision", method = RequestMethod.GET)
	public String abrirFrmRevision(HttpSession sesion, Model model) {
			LOG.info("BandejaInspMantLimpController - abrirFrmRevision - Inicio");
		try {
			LOG.info("BandejaInspMantLimpController - abrirFrmRevision - Fin");
		} catch (Exception e) {
			LOG.error("BandejaInspMantLimpController - abrirFrmRevision - Ocurrio un error " + e.getMessage());
		}
		return ConstantesWeb.Navegacion.PAGE_REVISION_INSPECCION_MANTENIMIENTO_LIMPIEZA;	
	}
	
	@RequestMapping(value = "/ConsultarResultadoRevision", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> ConsultarResultadoRevision(ResultadoRevisionFilter filtro) {
		LOG.info("BandejaInspMantLimpController - ConsultarResultadoRevision - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<ResultadoRevisionDTO> listado;
			listado = resultadoRevService.listarResultadoRevision(filtro);
			retorno.put("filas", listado);
			LOG.info("BandejaInspMantLimpController - ConsultarResultadoRevision - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - ConsultarResultadoRevision - Ocurrio un error " + ex.getMessage());
		}
		return retorno;
	}
	
	@RequestMapping(value = "/listarDocumentosArray", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarDocumentosArray(ResultadoDocumentoFilter filtro) {
		LOG.info("BandejaInspMantLimpController - listarDocumentosArray - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<ResultadoDocumentoDTO> listado;
			listado = resultadoDocService.listarResultadoDocumento(filtro);
			retorno.put("filas", listado);
			LOG.info("BandejaInspMantLimpController - listarDocumentosArray - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - listarDocumentosArray - Ocurrio un error " + ex.getMessage());
		}
		return retorno;
	}
	
	@RequestMapping(value = "/listarPersonas", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> listarPersonas(ResultadoPersonaNaturalFilter filtro, int rows, int page,
			HttpSession session, HttpServletRequest request) {
		LOG.info("BandejaInspMantLimpController - listarPersonas - Inicio");

		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<ResultadoPersonaNaturalDTO> listado = resultadoPersonalService.listarResultadoPersonaNatural(filtro);

			Long contador = (long) listado.size();
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			List<ResultadoPersonaNaturalDTO> listadoPaginado = listado.subList(indiceInicial,
					indiceFinal > listado.size() ? listado.size() : indiceFinal);
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
				numeroFilas = numeroFilas + 1L;
			}

			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listadoPaginado);
			LOG.info("BandejaInspMantLimpController - listarPersonas - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - listarPersonas - Ocurrio un error " + ex.getMessage());
		}
		return retorno;
	}
	
	@RequestMapping(value = "/listarPersonasArray", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarPersonasArray(ResultadoPersonaNaturalFilter filtro) {
		LOG.info("BandejaInspMantLimpController - listarPersonasArray - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<ResultadoPersonaNaturalDTO> listado;
			listado = resultadoPersonalService.listarResultadoPersonaNatural(filtro);
			retorno.put("filas", listado);
			LOG.info("BandejaInspMantLimpController - listarPersonasArray - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - listarPersonasArray - Ocurrio un error " + ex.getMessage());
		}
		return retorno;
	}
	
	@RequestMapping(value = "/cargarDatos", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> cargarDatos(PersonaJuridicaFilter filtro) {
		LOG.info("BandejaInspMantLimpController - cargarDatos - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<PersonaJuridicaDTO> listado;
			listado = personajuridicaService.listarPersonaJuridica(filtro);
			retorno.put("tamanio", listado.size());
			retorno.put("filas", listado);
			LOG.info("BandejaInspMantLimpController - cargarDatos - Fin");
		} catch (Exception ex) {
			LOG.error("BandejaInspMantLimpController - cargarDatos - Ocurrio un error " + ex.getMessage());
		}
		return retorno;
	}
	
    @RequestMapping(value = "/cargarUbigeo", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> cargarUbigeo(UbigeoDPDFilter filtro) {
        LOG.info("BandejaEmpresasAcreditadasController - cargarUbigeo - Inicio");
        LOG.info("procesando cargarUbigeo");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<UbigeodpdDTO> listado;
            listado = ubigeoDPDService.listarUbigeoDPD(filtro);
            retorno.put("filas", listado);
            LOG.info("BandejaEmpresasAcreditadasController - cargarUbigeo - Fin");
        } catch (Exception ex) {
            LOG.error("BandejaEmpresasAcreditadasController - cargarUbigeo - Ocurrio un error ", ex);
        }
        return retorno;
    }
}
