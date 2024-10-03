package gob.osinergmin.siguoweb.controller;

import java.util.ArrayList;
import java.util.Date;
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

import gob.osinergmin.siguoweb.dto.PersAutPorTipoPruebaDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaDocumentoVDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaPersonalDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;
import gob.osinergmin.siguoweb.dto.filter.PersAutPorTipoPruebaFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaDocumentoFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaPersonalFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilterString;
import gob.osinergmin.siguoweb.service.PersAutPorTipoPruebaService;
import gob.osinergmin.siguoweb.service.ResultadoPruebaDocumentoService;
import gob.osinergmin.siguoweb.service.ResultadoPruebaPersonalService;
import gob.osinergmin.siguoweb.service.ResultadoPruebaRepruebaService;
import gob.osinergmin.siguoweb.service.SolicitudPruebaRepruebaService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaVService;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.StringUtil;

@Controller
@RequestMapping("/repruebasCilindroGNV")
public class RepruebasCilindroGNVController {
	private static final Logger LOG = LoggerFactory.getLogger(RepruebasCilindroGNVController.class);

	@Inject
	private SolicitudPruebaRepruebaService solicitudPruebaRpbaservice;

	@Inject
	private UnidadSupervisadaService unidadsupervisadaService;

	@Inject
	private UnidadSupervisadaVService unidadSupervisadaVService;

	@Inject
	private PersAutPorTipoPruebaService persAutPorTipoPruebaService;

	@Inject
	private ResultadoPruebaRepruebaService resultadoPruebaRepruebaService;

	@Inject
	private ResultadoPruebaDocumentoService resultadoPruebaDocumentoService;
	
	@Inject
	private ResultadoPruebaPersonalService resultadoPruebaPersonalService;

	@RequestMapping(value = "/listarSolicitudPruebaReprueba", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> listarSolicitudPruebaReprueba(SolicitudPruebaRepruebaFilter filtro,
			int rows, int page, HttpSession session, HttpServletRequest request) {

		LOG.info("RepruebasCilindroGNVController - listarSolicitudPruebaReprueba - Inicio");
	    	
	        Map<String,Object> retorno=new HashMap<String,Object>();
	        try{
	        	 List<SolicitudPruebaRepruebaDTO> listado = null;
	        	if(filtro.getIdUnidSupervModulo() !=null){
	            listado = solicitudPruebaRpbaservice.listarSolicitudPruebaReprueba(filtro);
	    

//	            // Map para almacenar el �ltimo registro por cilindro (clave de tipo Long)
//	            Map<Long, SolicitudPruebaRepruebaDTO> cilindrosMap = new HashMap<Long, SolicitudPruebaRepruebaDTO>();
//
//	            // Recorrer la lista de solicitudes
//	            for (SolicitudPruebaRepruebaDTO solicitud : listado) {
//	                Long idCilindro = solicitud.getCilindro();  // El identificador del cilindro ahora es de tipo Long
//	                Date fechaSolicitud = solicitud.getFechaSolicitud();  // Obtener la fecha de solicitud
//
//	                // Si el cilindro ya est� en el mapa, se compara la fecha de solicitud
//	                if (cilindrosMap.containsKey(idCilindro)) {
//	                    Date fechaActual = cilindrosMap.get(idCilindro).getFechaSolicitud();
//
//	                    // Si la nueva fecha es posterior, se actualiza el registro
//	                    if (fechaSolicitud.after(fechaActual)) {
//	                        cilindrosMap.put(idCilindro, solicitud);
//	                    }
//	                } else {
//	                    // Si no est� en el mapa, se agrega
//	                    cilindrosMap.put(idCilindro, solicitud);
//	                }
//	            }
//
//	            // Convertir el Map a List
//	            List<SolicitudPruebaRepruebaDTO> listadoFiltrado = new ArrayList<SolicitudPruebaRepruebaDTO>(cilindrosMap.values());

	            // Paginaci�n
	            Long contador = (long) listadoFiltrado.size();
			int indiceInicial = (page - 1) * rows;
	            int indiceFinal = Math.min(indiceInicial + rows, listadoFiltrado.size());
	            List<SolicitudPruebaRepruebaDTO> listadoPaginado = listadoFiltrado.subList(indiceInicial, indiceFinal);

			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
				numeroFilas = numeroFilas + 1L;
			}
	               
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listadoPaginado);
	        	}
			LOG.info("RepruebasCilindroGNVController - listarSolicitudPruebaReprueba - Fin");
	        }catch(Exception ex){
	        	LOG.error("RepruebasCilindroGNVController - listarSolicitudPruebaReprueba - Ocurrio un error ",ex);
		}
		return retorno;
	}

	// -------------------------- ENCONTRAR UNIDAD SUPERVISADA
	// -----------------------------
	@RequestMapping(value = "/encontrarUnidadSupervisada", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> encontrarUnidadSupervisada(UnidadSupervisadaFilter filtro) {

		LOG.info("RepruebasCilindroGNVController - encontrarUnidadSupervisada - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<UnidadSupervisadaDTO> listado;
			listado = unidadsupervisadaService.ListarUnidadSupervisada(filtro);
			retorno.put("filas", listado);
			LOG.info("RepruebasCilindroGNVController - encontrarUnidadSupervisada - Fin");
		} catch (Exception ex) {
			LOG.error("RepruebasCilindroGNVController - encontrarUnidadSupervisada - Ocurrio un error ", ex);
		}
		return retorno;
	}

	@RequestMapping(value = "/verificarUsuarioOsinergmin", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> verificarUsuarioOsinergmin(UnidadSupervisadaFilterString filtroString) {

		LOG.info("RepruebasCilindroGNVController - verificarUsuarioOsinergmin - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			UnidadSupervisadaFilter filtro = new UnidadSupervisadaFilter();
			filtro.setIdUnidadSupervisada(StringUtil.StringToLong(filtroString.getIdUnidadSupervisada()));
			filtro.setCodigoOsinergmin(filtroString.getCodigoOsinergmin());
			List<UnidadSupervisadaDTO> listado;
			listado = unidadsupervisadaService.ListarUnidadSupervisada(filtro);
			retorno.put("filas", listado);
			LOG.info("RepruebasCilindroGNVController - verificarUsuarioOsinergmin - Fin");
		} catch (Exception ex) {
			LOG.error("RepruebasCilindroGNVController - verificarUsuarioOsinergmin - Ocurrio un error ", ex);
			retorno.put("filas", null);
			return retorno;
		}
		return retorno;
	}

	@RequestMapping(value = "/abrirFrmRepruebaCilindrosGNV", method = RequestMethod.GET)
	public String abrirFrmRepruebaCilindrosGNV(HttpSession sesion, Model model) {

		LOG.info("RepruebasCilindroGNVController - abrirFrmRepruebaCilindrosGNV - Inicio");
		try {

			LOG.info("RepruebasCilindroGNVController - abrirFrmRepruebaCilindrosGNV - Fin");
		} catch (Exception e) {
			LOG.error("RepruebasCilindroGNVController - abrirFrmRepruebaCilindrosGNV - Ocurrio un error ", e);
		}
		return ConstantesWeb.Navegacion.PAGE_FRM_REPRUEBA_CILINDROS_GNV;
	}

	@RequestMapping(value = "/cargarOperador", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> cargarOperador(UnidadSupervisadaFilter filtro) {

		LOG.info("RepruebasCilindroGNVController - cargarOperador - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<UnidadSupervisadaVDTO> listado;
			listado = unidadSupervisadaVService.ListarUnidadSupervisada(filtro);
			retorno.put("filas", listado);
			LOG.info("RepruebasCilindroGNVController - cargarOperador - Fin");
		} catch (Exception ex) {
			LOG.error("RepruebasCilindroGNVController - cargarOperador - Ocurrio un error ", ex);
		}
		return retorno;
	}

	@RequestMapping(value = "/cargarInspector", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> cargarInspector(PersAutPorTipoPruebaFilter filtro) {
		LOG.info("RepruebasCilindroGNVController - cargarInspector - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<PersAutPorTipoPruebaDTO> listado;
			listado = persAutPorTipoPruebaService.ListarPersonalAutorizado(filtro);
			retorno.put("filas", listado);
			LOG.info("RepruebasCilindroGNVController - cargarInspector - Fin");
		} catch (Exception ex) {
			LOG.error("RepruebasCilindroGNVController - cargarInspector - Ocurrio un error ", ex);
		}
		return retorno;
	}

	@RequestMapping(value = "/listarResultadoPruebaReprueba", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarResultadoPruebaReprueba(ResultadoPruebaRepruebaFilter filtro) {

		LOG.info("RepruebasCilindroGNVController - listarResultadoPruebaReprueba - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<ResultadoPruebaRepruebaDTO> listado;
			listado = resultadoPruebaRepruebaService.listarResultadoPruebaReprueba(filtro);
			retorno.put("filas", listado);
			LOG.info("RepruebasCilindroGNVController - listarResultadoPruebaReprueba - Fin");
		} catch (Exception ex) {
			LOG.error("RepruebasCilindroGNVController - listarResultadoPruebaReprueba - Ocurrio un error ", ex);
		}
		return retorno;
	}

	@RequestMapping(value = "/listarDocumentosArray", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarDocumentosArray(ResultadoPruebaDocumentoFilter filtro) {

		LOG.info("RepruebasCilindroGNVController - listarDocumentosArray - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<ResultadoPruebaDocumentoVDTO> listado;
			listado = resultadoPruebaDocumentoService.listarResultadoPruebaDocumento(filtro);
			retorno.put("filas", listado);
			LOG.info("RepruebasCilindroGNVController - listarDocumentosArray - Fin");
		} catch (Exception ex) {
			LOG.error("RepruebasCilindroGNVController - listarDocumentosArray - Ocurrio un error ", ex);
		}
		return retorno;
	}

	@RequestMapping(value = "/consultarTablaResultadoPruebaPersonal", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> ConsultarTablaResultadoPruebaPersonal(
			ResultadoPruebaPersonalFilter filtro) {
		LOG.info("RepruebasCilindroGNVController - ConsultarTablaResultadoPruebaPersonal - Inicio");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<ResultadoPruebaPersonalDTO> listado;
			listado = resultadoPruebaPersonalService.consultarResultadoPruebaPersonal(filtro);

			Long contador = (long) listado.size();

			retorno.put("filas", listado);
			retorno.put("registros", contador);
			LOG.info("RepruebasCilindroGNVController - ConsultarTablaResultadoPruebaPersonal - Fin");
		} catch (Exception ex) {
			LOG.error("RepruebasCilindroGNVController - ConsultarTablaResultadoPruebaPersonal - Ocurrio un error ", ex);
		}
		return retorno;
	}

}
