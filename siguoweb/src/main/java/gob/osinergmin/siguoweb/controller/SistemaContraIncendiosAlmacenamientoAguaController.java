package gob.osinergmin.siguoweb.controller;

import java.math.BigDecimal;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoAguaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.AlmacenamientoAguaFilter;
import gob.osinergmin.siguoweb.service.AlmacenamientoAguaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.exception.AlmacenamientoAguaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import org.jfree.util.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
@RequestMapping("/almacenamientoAgua")
public class SistemaContraIncendiosAlmacenamientoAguaController {
	
	private static final Logger log = LoggerFactory.getLogger(SistemaContraIncendiosAlmacenamientoAguaController.class);
	
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
	
	@Inject
	private AlmacenamientoAguaService almacenamientoAguaService;
	

	@RequestMapping(value="/consultaAlmacenamientoAgua", method = RequestMethod.GET)
	public String abrirAlmacenaminentoAgua(Long idUnidadSupervisada, Model model , HttpSession session ){
		log.info("Procesando GET para RequestMapping /consultaAlmacenamientoAgua");
		try {
			model.addAttribute("idUnidadSupervisada", idUnidadSupervisada);
			
		} catch (Exception e) {
			log.error("Error al abrir la consultaAlmacenamientoAgua ", e);
		}
		return ConstantesWeb.Navegacion.PAGE_CONSULTA_ALMACENAMIENTO_AGUA;
	}
	
	
	
	@RequestMapping(value="/buscarAlmacenamientoAgua", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> listarAlmacenamiento(Long idUnidadSupervisada, HttpSession session, HttpServletRequest request, int rows, int page, Model model){
		Map<String, Object> retornoAlmacenamiento = new HashMap<String, Object>();
	    log.info("listado AlmacenamientoAgua");
		try {
	    	log.info("Procesando buscarAlmacenamientoAgua");
			List<AlmacenamientoAguaDTO> listaAlmacenamientoAgua = new ArrayList<AlmacenamientoAguaDTO>();
			AlmacenamientoAguaFilter almacenamientoAguaFilter = new AlmacenamientoAguaFilter();
			almacenamientoAguaFilter.setIdUnidadSupervisada(new UnidadSupervisadaDTO());
			almacenamientoAguaFilter.getIdUnidadSupervisada().setIdUnidadSupervisada(idUnidadSupervisada);
			listaAlmacenamientoAgua = almacenamientoAguaService.listarAlmacenamientoAgua(almacenamientoAguaFilter);
			
	    	Long numeroAlmacenamientoAgua = 0L;
	    	BigDecimal sumaCapacidad = new BigDecimal(0.0);
		    if(listaAlmacenamientoAgua.size()>0){
				for (AlmacenamientoAguaDTO registro : listaAlmacenamientoAgua) {
					numeroAlmacenamientoAgua++;
					sumaCapacidad= sumaCapacidad.add(registro.getCapacidadAlmacenamiento());
					registro.setSumaCapacidadAlmacenamiento(sumaCapacidad);
					registro.setNumeroAlmacenamientoAgua(numeroAlmacenamientoAgua);
				}
		     }
			session.setAttribute(Constantes.SESION_LISTA_ALMACEN_AGUA, listaAlmacenamientoAgua);
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = new Long(listaAlmacenamientoAgua.size());
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
		   if(numeroFilas<page){page = numeroFilas.intValue();}
           if(page == 0){rows = 0;}
           indiceInicial = (page - 1) * rows;
           indiceFinal = indiceInicial + rows;
		   
		   List<AlmacenamientoAguaDTO> listaPaginada = listaAlmacenamientoAgua.subList(indiceInicial > listaAlmacenamientoAgua.size() ? listaAlmacenamientoAgua.size() : indiceInicial, indiceFinal > listaAlmacenamientoAgua.size() ? listaAlmacenamientoAgua.size() : indiceFinal);
		   retornoAlmacenamiento.put("registros", contador);
		   retornoAlmacenamiento.put("pagina",page);
		   retornoAlmacenamiento.put("filas", listaPaginada);
		   retornoAlmacenamiento.put("total", numeroFilas);
	       retornoAlmacenamiento.put("sumaCapacidad", sumaCapacidad);
		   retornoAlmacenamiento.put("numeroAlmacenamientoAgua", numeroAlmacenamientoAgua);
	    	
		} catch (Exception e) {
			log.error("Error en listarAlmacenamiento ", e);
		}
		return retornoAlmacenamiento;
	}
	
	
	@RequestMapping(value="/mantenimientoAlmacenamientoAgua", method= RequestMethod.POST)
	public String abrirMantenimientoAlmacenAgua(String accion, AlmacenamientoAguaDTO almacenamientoAguaDTO, HttpSession session, Model model){
		try {
			model.addAttribute("accionMantenimientoAlmacenAgua", accion);
			 if (accion.equalsIgnoreCase(Constantes.ACCION_MODIFICAR) || accion.equalsIgnoreCase(Constantes.ACCION_CONSULTAR)) {
				model.addAttribute("almacenAgua",almacenamientoAguaDTO);
			 }else if(accion.equalsIgnoreCase(Constantes.ACCION_NUEVO)){
				 model.addAttribute("tipoMaterialInicial", Constantes.TIPO_MATERIAL_INICIAL);
			 }
			 model.addAttribute("listaTipoMaterial", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_MATERIAL,Constantes.APPLICACION));
		} catch (Exception e) {
			Log.error("Error en abrirMantenimientoAlmacenAgua",e);
		} 
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_ALMACENAMIENTO_AGUA;
	}
	
	@RequestMapping(value="/guardarAlmacenamientoAgua", method=RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarAlmacenamientoAgua(AlmacenamientoAguaDTO almacenamientoAgua ,String accion ,Model model, HttpServletRequest request, HttpSession session){
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			 UsuarioDTO usuarioDTO = new UsuarioDTO();
	         usuarioDTO.setCodigo(Constantes.getUsuario(request));
	         usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
	         if( accion.equals(Constantes.ACCION_MODIFICAR) ){
	        	 retorno = almacenamientoAguaService.actualizarAlmacenamiento(almacenamientoAgua, usuarioDTO);
	         }else if( accion.equals(Constantes.ACCION_NUEVO)){
	        	retorno = almacenamientoAguaService.guardarAlmacenamientoAgua(almacenamientoAgua, usuarioDTO);
	         }
		} catch (Exception e) {
			log.error("Error en guardarAlmacenamientoAgua ",e);
		}
		return retorno;
	}
	
	@RequestMapping(value="/eliminarAlmacenamientoAgua", method=RequestMethod.POST)
	public  @ResponseBody Map<String, Object> eliminarAlmacenamientoAgua(HttpServletRequest request, Long idAlmacenamientoAgua){
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			   AlmacenamientoAguaDTO almacenamientoAguaDTO = new AlmacenamientoAguaDTO();
			   UsuarioDTO usuarioDTO = new UsuarioDTO();
			   usuarioDTO.setCodigo(Constantes.getUsuario(request));
			   usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			   almacenamientoAguaDTO = almacenamientoAguaService.eliminarAlmacenamientoAgua(idAlmacenamientoAgua, usuarioDTO);
			   if( almacenamientoAguaDTO != null){
				   retorno.put("AlmacenamientoAgua", almacenamientoAguaDTO);
				   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
				   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
			   }else{
				   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
				   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
			   }
			   
		} catch (Exception e) {
			log.error("error al eliminar Bomba ", e);
		}
		  return retorno;
	}
	
}
