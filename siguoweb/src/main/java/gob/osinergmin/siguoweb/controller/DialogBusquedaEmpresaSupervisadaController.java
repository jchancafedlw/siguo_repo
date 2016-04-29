package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroEmSupViewDTO;
import gob.osinergmin.siguoweb.service.EmpresaSupervisadaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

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
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller("dialogBusquedaEmpresaSupervisadaController")
@RequestMapping("/mantenimiento/empresaSupervisada/dialogBusqueda")
public class DialogBusquedaEmpresaSupervisadaController {

private static final Logger LOG = LoggerFactory.getLogger(DialogBusquedaEmpresaSupervisadaController.class);
	
	@Inject
    private MaestroColumnaService maestroColumnaService;
	
	@Inject
    private EmpresaSupervisadaService empresaSupervisadaService;
	
	@RequestMapping(value = "/init", method = RequestMethod.GET)
	public String init(Model model, HttpServletRequest request,	HttpSession session) {
		try {
			List<MaestroColumnaViewDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
			model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);			
		} catch (MaestroColumnaException e) {
			e.printStackTrace();
		}
		return "mantenimientos/empresaSupervisada/dialog/busquedaES";
	}
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/buscarEmpresaSupervisada", method = RequestMethod.GET)
	public @ResponseBody
    Map<String, Object> buscarEmpresaSupervisada(FiltroEmSupViewDTO filtro, int rows, int page, String sidx, String sord, HttpSession sesion) {
		Map<String, Object> listaResultado = new HashMap<String, Object>();
		try{
			LOG.info("procesando GET para RequestMapping /buscarEmpresaSupervisada");
			LOG.debug("buscando empresas con filtros: " +
					"filtro = " + filtro + ", " +
					"rows = " + rows + ", " +
					"page = " + page);
			filtro.setStartIndex((page-1)*rows);
			filtro.setResultsNumber(rows);
			Map<String, Object> resultado = empresaSupervisadaService.buscarEmpresaSupervisada(filtro);
			//Se obtiene el contador y la lista
			Long contador = (Long) resultado.get(ConstantesWeb.VV_CUENTA);
			List<EmpresaSupViewDTO> listaEmpresas = (List<EmpresaSupViewDTO>) resultado.get(ConstantesWeb.VV_LISTADO);			
			Long numeroFilas = (contador/rows);
			if ((contador % rows) > 0){
				numeroFilas = numeroFilas + 1L;
			}			
			listaResultado.put("total", numeroFilas);
            listaResultado.put("pagina", page);
            listaResultado.put("registros", contador);
            listaResultado.put("filas", listaEmpresas);			
		}catch(Exception e){
			
		}
        return listaResultado;
    }
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/selectEmpresaSupervisada", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> selectEmpresaSupervisada(Long idEmpresaSupervisada, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			Map<String, Object> wrapper = empresaSupervisadaService.obtenerEmpresaSupervisadaPorId(idEmpresaSupervisada);
			EmpresaSupViewDTO empresa = (EmpresaSupViewDTO) wrapper.get("empresa");
			List<DireccionEmpSupViewDTO> direcciones = (List<DireccionEmpSupViewDTO>) wrapper.get("direcciones");
			
			if(!CollectionUtils.isEmpty(direcciones)) {//llenamos la coordenada de la primera direccion
			    	
			    	copiarDireccionPrincipal(session, direcciones.get(0));
				
			    	int index = 0;
				for(DireccionEmpSupViewDTO dir : direcciones) {
					dir.setIndex(index);
					index++;
				}
//				DireccionEmpSupViewDTO direccionView = direcciones.get(0);
//				CoordenadaDTO coordenada = new CoordenadaDTO();
//				coordenada.setEstado("SI");
//				coordenada.setIdCoordenada(1L);
//				gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO tipo = new gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO();
//				tipo.setDescripcion("GPS");
//				coordenada.setTipoCoordenada(tipo);
//				PuntoDTO punto = new PuntoDTO();
//				punto.setIdPunto(1L);
//				punto.setCoordenadaX("-77.03108355402946");
//				punto.setCoordenadaY("-12.048584624181858");
//				coordenada.agregarPunto(punto);
//				direccionView.setCoordenada(coordenada);
//				direccionView.getCoordenadaTexto();
				
			}
			List<EmpresaContactoViewDTO> representantes = (List<EmpresaContactoViewDTO>) wrapper.get("representantes");
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
			session.setAttribute(Constantes.SESION_EMPRESA_SUPERVISADA, empresa);
			session.setAttribute(Constantes.SESION_DIRECCIONES_EMPRESA_SUPERVISADA, direcciones);
			session.setAttribute(Constantes.SESION_REPRESENTANTES_EMPRESA_SUPERVISADA, representantes);			
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return map;
	}
	
//	@RequestMapping ( value = "/openDialogNuevaEmpresa" , method = RequestMethod.GET )
//	public String openDialogNuevaEmpresa(HttpSession sesion, Model model,
//			HttpSession session, final RedirectAttributes redirectAttributes) {
//		redirectAttributes.addFlashAttribute("idDialog", "dlgNuevaEmpresa");
//		redirectAttributes.addFlashAttribute("listenerJS", "listenerDlgNuevaEmpresa()");
//        return "redirect:/pages/mantenimiento/empresaSupervisada/dialog/creacionDetalleEdicion/initCreacion"; 
//	}
	
	/**
	 * Copia una direccion de empresa a direccion de unidad.
	 * @param direccionPrincipal
	 * @param idActividad
	 * @return
	 */
	private void copiarDireccionPrincipal(HttpSession sesion, DireccionEmpSupViewDTO direccionPrincipal){
	    List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisadaView = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
	    DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaView = new DireccionUnidadSupervisadaViewDTO();
		//TODO corregir
	    ActividadConfiguracionDTO actividadConfiguracion = (ActividadConfiguracionDTO)sesion.getAttribute(Constantes.SESION_ACTIVIDAD_CONFIGURACION);
	    MaestroColumnaViewDTO tipoDireccion = new MaestroColumnaViewDTO();
	    if(actividadConfiguracion.getTipoActividad().equals("LOCAL")){
		tipoDireccion.setIdMaestroColumna(new Long(510));
		tipoDireccion.setDescripcion("ESTABLECIMIENTO");
	    }else if(actividadConfiguracion.getTipoActividad().equals("TRANSPORTE")){
		tipoDireccion.setIdMaestroColumna(new Long(511));
		tipoDireccion.setDescripcion("PECNOCTACION");
	    }
	    
	    direccionUnidadSupervisadaView.setIdDireccion(new Long((listaDireccionUnidadSupervisadaView.size() + 1) * -1));
	    direccionUnidadSupervisadaView.setBlockChalet(direccionPrincipal.getBlockChalet());
	    direccionUnidadSupervisadaView.setDepartamento(direccionPrincipal.getDepartamento());
	    direccionUnidadSupervisadaView.setDescripcionVia(direccionPrincipal.getDescripcionVia());
	    direccionUnidadSupervisadaView.setDireccionCompleta(direccionPrincipal.getDireccionCompleta());
	    direccionUnidadSupervisadaView.setDistrito(direccionPrincipal.getDistrito());
	    direccionUnidadSupervisadaView.setEstado(direccionPrincipal.getEstado());
	    direccionUnidadSupervisadaView.setEtapa(direccionPrincipal.getEtapa());
	    direccionUnidadSupervisadaView.setInterior(direccionPrincipal.getInterior());
	    direccionUnidadSupervisadaView.setKilometro(direccionPrincipal.getKilometro());
	    direccionUnidadSupervisadaView.setLote(direccionPrincipal.getLote());
	    direccionUnidadSupervisadaView.setManzana(direccionPrincipal.getManzana());
	    direccionUnidadSupervisadaView.setNumeroDepartamento(direccionPrincipal.getNumeroDepartamento());
	    direccionUnidadSupervisadaView.setNumeroVia(direccionPrincipal.getNumeroVia());
	    direccionUnidadSupervisadaView.setProvincia(direccionPrincipal.getProvincia());
	    direccionUnidadSupervisadaView.setReferencia(direccionPrincipal.getReferencia());
	    direccionUnidadSupervisadaView.setTipoDireccion(tipoDireccion);
	    direccionUnidadSupervisadaView.setTipoVia(direccionPrincipal.getTipoVia());
	    direccionUnidadSupervisadaView.setUrbanizacion(direccionPrincipal.getUrbanizacion());
	    
	    listaDireccionUnidadSupervisadaView.add(direccionUnidadSupervisadaView);
	    sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, listaDireccionUnidadSupervisadaView);
	}
	
}
