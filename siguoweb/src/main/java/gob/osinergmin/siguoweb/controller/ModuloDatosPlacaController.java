package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.PlacaService;
import gob.osinergmin.siguoweb.util.StringUtil;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;
import java.beans.PropertyEditorSupport;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/unidadSupervisada/moduloDatosPlaca")
public class ModuloDatosPlacaController {
	private static final Logger log = LoggerFactory.getLogger(ModuloDatosPlacaController.class);
	
	@Inject
	private MaestroColumnaService maestroService;
	
	@Inject
	private PlacaService placaService;
	
	@InitBinder
	public void binder(WebDataBinder binder) {
		log.info("-- WebDataBinder --");
		binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
			public void setAsText(String value) {
				try {
					setValue(new SimpleDateFormat("dd/MM/yyyy").parse(value));
				} catch (ParseException e) {
					setValue(null);
				}
			}

			public String getAsText() {
				return new SimpleDateFormat("dd/MM/yyyy")
						.format((Date) getValue());
			}
		});
	}
	
	/**
     * Deveelve el usuario en sesion
     * @param session Sesion Http
     * @return UsuarioViewDTO de sesion
     */
    private UsuarioViewDTO getUsuario(HttpSession session) {
    	return (UsuarioViewDTO) session.getAttribute(Constantes.SESION_USUARIO);
    }
	
	/**
	 * Devuelve la lista de placas de la empresa supervisada de sesion
	 * @param sesion Sesion Http
	 * @return Lista de PlacaDTO en sesion
	 */
	@SuppressWarnings("unchecked")
	private List<PlacaViewDTO> getListPlacaDTO(HttpSession sesion) {
		return (List<PlacaViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_PLACAS);
	}

	/**
	 * Setea la lista de placas en sesion
	 * @param sesion
	 * @param listaPolizas
	 */
	private void setListPlacaDTO(HttpSession sesion, List<PlacaViewDTO> listaPlacas) {
		sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
	}
	
	@RequestMapping(value = "/crearPlaca", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearPlaca(PlacaViewDTO placa, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /crearPlaca");
		List<PlacaViewDTO> listaPlacas = null;
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			listaPlacas = getListPlacaDTO(sesion);			
			Long idUnidad = (Long)sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);					
			if(idUnidad!=null){
				placa.setIdUnidadSupervisada(idUnidad);
				if(!StringUtil.isEmpty(placa.getPrincipal())){
					placa.setPrincipal(Constantes.CONSTANTE_AFIRMACION);
				}else{
					placa.setPrincipal(Constantes.CONSTANTE_NEGACION);
				}
				Long idPlaca = placaService.crearPlaca(placa, getUsuario(sesion));
				if(idPlaca!=null){					
					placa.setIdPlaca(idPlaca);
					listaPlacas.add(placa);
					int index = 0;
					boolean placaPrincipal = false;
					if("1".equals(placa.getPrincipal())){
						placaPrincipal = true;
					}
					for(PlacaViewDTO placaVw : listaPlacas){
						placaVw.setIndex(index);
						//cambiar para otros ids de placas principal a cero
						if(placaPrincipal && !placaVw.getIdPlaca().equals(placa.getIdPlaca())){
							placaVw.setPrincipal("0");
						}
						index++;						
					}
					setListPlacaDTO(sesion, listaPlacas);
					map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
				}else{
					map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
				}				
			}else{
				map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
				map.put("mensaje", "no se ha registrado unidad supervisada");
			}			
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
			if(!map.containsKey("mensaje"))
				map.put("mensaje", "Error al guardar la placa");
        }
        return map;
	}
	
	@RequestMapping(value = "/editarPlaca", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarPlaca(PlacaViewDTO placa, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /editarPlaca");
		Map<String, Object> map = new HashMap<String, Object>();
		List<PlacaViewDTO> listaPlacas = null;
		try {
			listaPlacas = getListPlacaDTO(sesion);
			placa.setEstado("1");
			Long idUnidad = (Long)sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
			if(idUnidad!=null){
				placa.setIdUnidadSupervisada(idUnidad);
				Long idPlaca = placaService.editarPlaca(placa, getUsuario(sesion));
				if(idPlaca!=null){
					listaPlacas.set(placa.getIndex().intValue(), placa);
					//si la placa actual es principal
					if("1".equals(placa.getPrincipal())){
						for(PlacaViewDTO placaVw : listaPlacas){							
							//cambiar para otros ids de placas principal a cero
							if(!placaVw.getIdPlaca().equals(placa.getIdPlaca())){
								placaVw.setPrincipal("0");
							}											
						}
					}					
					setListPlacaDTO(sesion, listaPlacas);
					map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
				}else{
					map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
				}
			}else{
				map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
				map.put("mensaje", "no se ha registrado unidad supervisada");
			}					
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	@RequestMapping(value = "/findPlacas", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findPlacas(int rows, int page, String sidx, String sord, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<PlacaViewDTO> listaPlacas = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		if (true) {//user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findPlacas");
				log.debug("buscando findPlacas con filtros: " +
						"rows = " + rows + ", " +
						"page = " + page + ", " +
						"sidx = " + sidx + ", " +
						"sord = " + sord);
				listaPlacas = getListPlacaDTO(session);
				Long contador = new Long(listaPlacas.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal= indiceInicial + rows;
				List<PlacaViewDTO> listaPlacasPaginada = listaPlacas.subList(indiceInicial , indiceFinal > listaPlacas.size() ? listaPlacas.size() : indiceFinal); 
				Long numeroFilas = (contador/rows);
				if ((contador % rows) > 0){
					numeroFilas = numeroFilas + 1L;
				}
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listaPlacasPaginada);
				
			} catch (Exception e){
				log.error(e.getMessage(), e);
			} 
		}
		return map;
	}
		
	@RequestMapping(value = "/findTiposPlaca", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> obtenerListadoTiposPlaca(){
		log.info("procesando POST para RequestMapping /findTiposPlaca");
		Map<String, Object> map = new HashMap<String, Object>();		
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			List<MaestroColumnaViewDTO> listaTpoPlacas = maestroService.buscarTodos(Constantes.DOMINIO_TIPO_PLACA);
			map.put("resultado", "0");
			map.put("lista", listaTpoPlacas);				
		} catch (Exception e){
			log.error( e.getMessage() , e);
			map.put("error", e.getMessage());
		}				
		return map;
	}
	
	@RequestMapping(value = "/findPlaca", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findPlaca(int index, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<PlacaViewDTO> listaPlacas = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			listaPlacas = getListPlacaDTO(session);
			PlacaViewDTO placa = listaPlacas.get(index);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
			map.put("placa", placa);			
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return map;
	}
	
	@RequestMapping ( value = "/eliminarPlaca" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> eliminarPlaca(Integer indice,HttpSession sesion, Model model, HttpSession session) {
		log.info("inicio eliminarPlaca");
		Map<String, Object> map = new HashMap<String, Object>();
		try{
			List<PlacaViewDTO> listaPlacas = getListPlacaDTO(sesion);
			PlacaViewDTO placaView = listaPlacas.get(indice.intValue());
			
			Long idPlaca = placaService.eliminarPlaca(placaView.getIdPlaca(), getUsuario(sesion));			
			if(idPlaca!=null){
				listaPlacas.remove(indice.intValue());
				//recalcular indices
				int index = 0;
				for(PlacaViewDTO placaVw : listaPlacas){
					placaVw.setIndex(index);
					index++;
				}		
				map.put("resultado",0);
			}else{
				throw new Exception("Error al eliminar placa idPlaca="+idPlaca);
			}					
		}catch(Exception ex){
			log.error("error eliminarPlaca", ex);
			map.put("resultado", 1);		
		}		
        return map; 
	}
	
}
