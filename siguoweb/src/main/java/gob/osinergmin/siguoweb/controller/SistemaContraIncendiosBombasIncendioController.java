/**
* Resumen
* Objeto			: SistemaContraIncendiosBombasIncendioController.java
* Descripción		: Controlador Bombas contra incendio.
* PR de Creación	: OSINE_SFS-598-RSIS24.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.controller;
import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.BombaFilter;
import gob.osinergmin.siguoweb.service.BombaIncendioService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.exception.BombaIncendioException;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import java.net.Inet4Address;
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
@RequestMapping("/sistemaBombasIncendio")
public class SistemaContraIncendiosBombasIncendioController {

	private static final Logger log = LoggerFactory.getLogger(SistemaContraIncendiosBombasIncendioController.class);
	
	@Inject
	private BombaIncendioService bombaIncendioService;
	
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
	
	@Inject
	private UnidadMedidaService unidadMedidaService;
	
	List<BombaIncendioDTO> listaBombaIncendioPaginada = new ArrayList<BombaIncendioDTO>();

	@RequestMapping(value = "/consultaBomba", method = RequestMethod.GET)
	public String abrirBomba(Long idUnidadSupervisada, Model model, HttpSession session) throws BombaIncendioException {
		log.info("procesando GET para RequestMapping /getBomba");
		try {				
			model.addAttribute("idUnidadSupervisada", idUnidadSupervisada);
		} catch (Exception exception) {
			log.error("Error en abrirBomba", exception);
			throw new BombaIncendioException(exception.getMessage(), exception);
		}
		return ConstantesWeb.Navegacion.PAGE_CONSULTA_BOMBAS;
	}
	
	@RequestMapping(value = "/mantenimientoBomba", method = RequestMethod.POST)
	public String abrirMantenimientoBomba(String accion, BombaIncendioDTO bomba, HttpSession session, Model model, Long idUnidadSupervisada) throws BombaIncendioException{
		log.info("abrirMantenimientoBomba");
		try {
			model.addAttribute("accionMantenimientoBomba", accion);
			if ( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR) ) {
				model.addAttribute("bomba", bomba);
			}
			if ( accion.equals(Constantes.ACCION_NUEVO)) {
				model.addAttribute("tipoBombaInicial", Constantes.TIPO_BOMBA_INICIAL);
				model.addAttribute("tipoMotorInicial", Constantes.TIPO_MOTOR_INICIAL);
				model.addAttribute("umPotenciaInicial", Constantes.UM_POTENCIA_INICIAL);
				model.addAttribute("tipoUnidadPotencia", Constantes.IDENTIFICADOR_POTENCIA_MOTOR);
				List<BombaIncendioDTO> listaBomba = new ArrayList<BombaIncendioDTO>();
			    listaBomba = listarBomba(idUnidadSupervisada);
				model.addAttribute("nBomba",listaBomba.size());
			}
			
			model.addAttribute("listadoTipoBomba", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_BOMBA, Constantes.APPLICACION));
			model.addAttribute("listadoTipoMotor", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_MOTOR, Constantes.APPLICACION));
			model.addAttribute("listadoUMPotenciaMotor", unidadMedidaService.listarUnidadPorIdentificador(Constantes.IDENTIFICADOR_POTENCIA_MOTOR));
		} catch (UnidadMedidaException e) {
			log.error("Error en abrirMantenimientoBomba ", e);
			throw new BombaIncendioException(e.getMessage(), e);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_BOMBA;
	}
	
	public List<BombaIncendioDTO> listarBomba(Long idUnidadSupervisada) throws BombaIncendioException{
		List<BombaIncendioDTO> listaBomba = new ArrayList<BombaIncendioDTO>();
		if( idUnidadSupervisada != null){
			  BombaFilter bombaFilter = new BombaFilter();
			  bombaFilter.setIdUnidadSupervisada( new UnidadSupervisadaDTO() );
			  bombaFilter.getIdUnidadSupervisada().setIdUnidadSupervisada(idUnidadSupervisada);
			  listaBomba = bombaIncendioService.listarBomba(bombaFilter);
		  }
		return listaBomba;
	}
	
	@RequestMapping(value="/listarBombas", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> listarBombas(Long idUnidadSupervisada, int rows, int page, HttpSession session,HttpServletRequest request) throws BombaIncendioException{
	  Map<String, Object>  bombasMap = new HashMap<String, Object>();
	  try {
		  List<BombaIncendioDTO> listaBomba = new ArrayList<BombaIncendioDTO>();
		  listaBomba = listarBomba(idUnidadSupervisada);
		  if(listaBomba.size()>0){
		   Long numeroBombaIncendio = 0L;
		   for(BombaIncendioDTO registro: listaBomba){
			   numeroBombaIncendio++;
			   registro.setNumeroBombaIncendio(numeroBombaIncendio);
		   }
		  }
			setListBombas(session, listaBomba);
		    int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = new Long(listaBomba.size());
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
		   if(numeroFilas<page){page = numeroFilas.intValue();}
           if(page == 0){rows = 0;}
           indiceInicial = (page - 1) * rows;
           indiceFinal = indiceInicial + rows;
		  
           List<BombaIncendioDTO> listaBombaPaginada = listaBomba.subList(indiceInicial > listaBomba.size() ? listaBomba.size() : indiceInicial, indiceFinal > listaBomba.size() ? listaBomba.size() : indiceFinal);
		   bombasMap.put("total", numeroFilas);
		   bombasMap.put("pagina", page);
		   bombasMap.put("registros", contador);
		   bombasMap.put("filas", listaBombaPaginada);

	  } catch (Exception e) {
		  log.error("Error en findBombas", e);
		  throw new BombaIncendioException(e.getMessage(), e);
	  }
	  return bombasMap;
	}
	
	 
	  @RequestMapping(value="/eliminarBomba", method = RequestMethod.POST )
	  public @ResponseBody Map<String, Object>  eliminarBomba(HttpServletRequest request, Long idBomba) throws BombaIncendioException{
		  Map<String, Object> retorno = new HashMap<String, Object>();
		  try {
			   BombaIncendioDTO bombaIncendio = new BombaIncendioDTO();
			   UsuarioDTO usuarioDTO = new UsuarioDTO();
			   usuarioDTO.setCodigo(Constantes.getUsuario(request));
			   usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			   bombaIncendio = bombaIncendioService.eliminarBomba(idBomba, usuarioDTO);
			   if( bombaIncendio != null){
				   retorno.put("Bomba", bombaIncendio);
				   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
				   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
			   }else{
				   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
				   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
			   }
		} catch (Exception e) {
			log.error("Error en eliminarBomba ", e);
			throw new BombaIncendioException(e.getMessage(), e);
		}
		  return retorno;
	  }
	  
	    
	@RequestMapping(value="/guardarBomba", method= RequestMethod.POST)
	 public @ResponseBody Map<String, Object> guardarBomba( String accion, BombaIncendioDTO bomba , HttpServletRequest request , HttpSession session, Model model ) throws BombaIncendioException{
		 Map<String, Object> salida = new HashMap<String, Object>();
		 try {
			 UsuarioDTO usuarioDTO = new UsuarioDTO();
	         usuarioDTO.setCodigo(Constantes.getUsuario(request));
	         usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
	         if (accion.equals(Constantes.ACCION_MODIFICAR)) {
	        	 salida = bombaIncendioService.actualizarBomba(bomba, usuarioDTO);
			 }else if( accion.equals(Constantes.ACCION_NUEVO)){
	        	 salida = bombaIncendioService.guardarBomba(bomba, usuarioDTO);
	         }
	    } catch (Exception e) {
	    	log.error("Error en guardarBomba ",e);
			throw new BombaIncendioException(e.getMessage(),e);
	    }
		return salida;
	 }
	

	private void setListBombas(HttpSession session, List<BombaIncendioDTO> listaBomba) {
    	session.setAttribute(Constantes.SESION_LISTA_BOMBA, listaBomba);
    }
	
}
