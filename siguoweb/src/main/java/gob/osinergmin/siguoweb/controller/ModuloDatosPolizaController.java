package gob.osinergmin.siguoweb.controller;


import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.PolizaService;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;
import java.beans.PropertyEditorSupport;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/unidadSupervisada/moduloDatosPoliza")
public class ModuloDatosPolizaController {
	private static final Logger log = LoggerFactory.getLogger(ModuloDatosPolizaController.class);
    
	@Inject
	private MaestroColumnaService maestroColumnaService;
	
	@Inject
	private PolizaService polizaService;	
	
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
     * Devuelve la lista de polizas de la empresa supervisada de sesion
     * @param sesion Sesion Http
     * @return Lista de PolizaDTO en sesion
     */
    @SuppressWarnings("unchecked")
	private List<PolizaViewDTO> getListPolizaDTO(HttpSession sesion){
		return (List<PolizaViewDTO>)sesion.getAttribute(Constantes.SESION_LISTA_POLIZAS);
	}
    
    /**
	 * Setea la lista de polizas en sesion
	 * @param sesion
	 * @param listaPolizas 
	 */
	private void setListPolizaDTO(HttpSession sesion, List<PolizaViewDTO> listaPolizas){		
		sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPolizas);
	}
	
	/************************************************** METODOS POLIZA **************************************************/
	
	@RequestMapping(value = "/findAseguradoras", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> obtenerListadoAseguradoras(){
		log.info("procesando POST para RequestMapping /findAseguradoras");
		Map<String, Object> map = new HashMap<String, Object>();
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			List<MaestroColumnaViewDTO> listaAseguradoras = maestroColumnaService.buscarTodos(Constantes.DOMINIO_EMPRESA_ASEGURADORA);
			map.put("lista", listaAseguradoras);			
		} catch (MaestroColumnaException e) {
			log.error( e.getMessage() , e);
			map.put("error", e.getMessage());
		} catch (Exception e){
			log.error( e.getMessage() , e);
			map.put("error", e.getMessage());
		}				
		return map;
	}
	
	
	
	@RequestMapping(value = "/findTiposPoliza", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> obtenerListadoTiposPoliza(){
		log.info("procesando POST para RequestMapping /findTiposPoliza");
		Map<String, Object> map = new HashMap<String, Object>();
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			List<MaestroColumnaViewDTO> listaTiposPoliza = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_POLIZA);
			map.put("lista", listaTiposPoliza);			
		} catch (MaestroColumnaException e) {
			log.error( e.getMessage() , e);
			map.put("error", e.getMessage());
		} catch (Exception e){
			log.error( e.getMessage() , e);
			map.put("error", e.getMessage());
		}				
		return map;
	}
	
	@RequestMapping(value = "/findTiposMoneda", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> obtenerListadoTiposMoneda(){
		log.info("procesando POST para RequestMapping /findTiposMoneda");
		Map<String, Object> map = new HashMap<String, Object>();
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			List<MaestroColumnaViewDTO> listaTiposMoneda = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_MONEDA);
			map.put("lista", listaTiposMoneda);			
		} catch (MaestroColumnaException e) {
			log.error( e.getMessage() , e);
			map.put("error", e.getMessage());
		} catch (Exception e){
			log.error( e.getMessage() , e);
			map.put("error", e.getMessage());
		}				
		return map;
	}
	
	@RequestMapping(value = "/findPolizas", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findPolizas(int rows, int page, String sidx, String sord, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<PolizaViewDTO> listaPolizas = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		if (true) {//user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findPolizas");
				log.debug("buscando polizas con filtros: " +
						"rows = " + rows + ", " +
						"page = " + page + ", " +
						"sidx = " + sidx + ", " +
						"sord = " + sord);
				listaPolizas = getListPolizaDTO(session);
				Long contador = new Long(listaPolizas.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal= indiceInicial + rows;
				List<PolizaViewDTO> listaPolizasPaginada = listaPolizas.subList(indiceInicial , indiceFinal > listaPolizas.size() ? listaPolizas.size() : indiceFinal); 
				Long numeroFilas = (contador/rows);
				if ((contador % rows) > 0){
					numeroFilas = numeroFilas + 1L;
				}
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listaPolizasPaginada);
				
			} catch (Exception e){
				log.error(e.getMessage(), e);
			} 
		}
		return map;
	}
	
	@RequestMapping(value = "/crearPoliza", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearPoliza(PolizaViewDTO poliza, HttpSession sesion, Model model, String montoCoberturaString, String valorUitString) {
		log.info("procesando GET para RequestMapping /crearPoliza");		
		List<PolizaViewDTO> listaPolizas = null;
		Map<String, Object> map = new HashMap<String, Object>();
		try {			
			listaPolizas = getListPolizaDTO(sesion);
			Long idUnidad = (Long)sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
			if(idUnidad!=null){
				poliza.setMontoCobertura(new Float(montoCoberturaString));
				poliza.setValorUit(new BigDecimal(valorUitString));
				poliza.setIdUnidadSupervisada(idUnidad);				
				Long idPoliza = polizaService.crearPoliza(poliza, getUsuario(sesion));
				if(idPoliza!=null){
					poliza.setIdPoliza(idPoliza);
					poliza.setIndex(listaPolizas.size());
					listaPolizas.add(poliza);
					setListPolizaDTO(sesion, listaPolizas);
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
	
	@RequestMapping(value = "/editarPoliza", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarPoliza(PolizaViewDTO poliza, HttpSession sesion, Model model,String montoCoberturaString, String valorUitString) {
		log.info("procesando GET para RequestMapping /editarPoliza");
		Map<String, Object> map = new HashMap<String, Object>();
		List<PolizaViewDTO> listaPolizas = null;
		try {
			listaPolizas = getListPolizaDTO(sesion);
			poliza.setEstado("1");
			Long idUnidad = (Long)sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
			if(idUnidad!=null){
				poliza.setMontoCobertura(new Float(montoCoberturaString));
				poliza.setValorUit(new BigDecimal(valorUitString));
				poliza.setIdUnidadSupervisada(idUnidad);
				Long idPoliza = polizaService.editarPoliza(poliza, getUsuario(sesion));
				if(idPoliza!=null){
					listaPolizas.set(poliza.getIndex().intValue(), poliza);
					setListPolizaDTO(sesion, listaPolizas);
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
	
	@RequestMapping(value = "/findPoliza", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findPoliza(int index, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<PolizaViewDTO> listaPolizas = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			listaPolizas = getListPolizaDTO(session);
			PolizaViewDTO poliza = listaPolizas.get(index);			
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
			map.put("poliza", poliza);
			
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return map;
	}
	/************************************************** FIN METODOS POLIZA **************************************************/
	
	
	@RequestMapping ( value = "/eliminarPoliza" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> eliminarPlaca(Integer indice,HttpSession sesion, Model model, HttpSession session) {
		log.info("inicio eliminarPoliza");
		Map<String, Object> map = new HashMap<String, Object>();
		try{
			List<PolizaViewDTO> listaPolizas = getListPolizaDTO(sesion);
			PolizaViewDTO polizaView = listaPolizas.get(indice.intValue());
			
			Long idPoliza = polizaService.eliminarPoliza(polizaView.getIdPoliza(), getUsuario(sesion));			
			if(idPoliza!=null){
				listaPolizas.remove(indice.intValue());
				//recalcular indices
				int index = 0;
				for(PolizaViewDTO polizaVw : listaPolizas){
					polizaVw.setIndex(index);
					index++;
				}		
				map.put("resultado",0);
			}else{
				throw new Exception("Error al eliminar poliza idPoliza="+idPoliza);
			}					
		}catch(Exception ex){
			log.error("error eliminarPoliza", ex);
			map.put("resultado", 1);		
		}		
        return map; 
	}
}
