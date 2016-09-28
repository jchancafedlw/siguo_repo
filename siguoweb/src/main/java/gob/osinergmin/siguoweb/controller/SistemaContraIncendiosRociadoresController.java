/**
* Resumen
* Objeto			: SistemaContraIncendiosRociadoresController.java
* Descripción		: Clase Controller SistemaContraIncendiosRociadoresController
* Fecha de Creación : 16/08/2016.
* PR de Creación	: OSINE_SFS-598.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.controller;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.RociadorDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.RociadorFilter;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.RociadorService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.RociadorException;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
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
@RequestMapping("/rociadores")
public class SistemaContraIncendiosRociadoresController {

	private static final Logger LOG  = LoggerFactory.getLogger(SistemaContraIncendiosRociadoresController.class);
	
	@Inject
	private RociadorService rociadorService;
	
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaService;
	
	@Inject
	private UnidadMedidaService unidadMedidaService;
	
	@RequestMapping(value="/consultaRociadores", method=RequestMethod.GET)
	public String abrirConsultarRociadores(Long idUnidadSupervisada, Model model, HttpSession session){
		try {
			if( idUnidadSupervisada !=null){
				model.addAttribute("idUnidadSupervisada", idUnidadSupervisada);
			}	
		} catch (Exception e) {
			LOG.error("Error consultarRociadores ", e);
		}
		return ConstantesWeb.Navegacion.PAGE_CONSULTA_ROCIADORES;
	}
	
	public List<RociadorDTO> listarRociador(Long idUnidadSupervisada) throws RociadorException{
		List<RociadorDTO> listaRociador = new ArrayList<RociadorDTO>();
		 if( idUnidadSupervisada!=null){
			  RociadorFilter rociadorFilter = new RociadorFilter();
			  rociadorFilter.setIdUnidadSupervisadaDTO(new UnidadSupervisadaDTO());
			  rociadorFilter.getIdUnidadSupervisadaDTO().setIdUnidadSupervisada(idUnidadSupervisada);
			  listaRociador = rociadorService.listarRociador(rociadorFilter);				  
		  }
		 return listaRociador;
	}
	
	@RequestMapping(value="/listarRociadores", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> listarRociadores(Long idUnidadSupervisada, HttpSession session,HttpServletRequest request,Model model, int rows, int page){
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			List<RociadorDTO> listaRociador = new ArrayList<RociadorDTO>();
			 listaRociador = listarRociador(idUnidadSupervisada);
			 if(listaRociador!=null){
				 //Collections.sort(listaRociador);       
			  Long numeroRociador = 0L;
			  for (RociadorDTO rociadorDTO : listaRociador) {
				numeroRociador++;
				rociadorDTO.setNumeroRociador(numeroRociador);
			 }
			  session.setAttribute(Constantes.SESION_LISTA_ROCIADOR, listaRociador);
			  int indiceInicial = -1;
			  int indiceFinal = -1;
			  Long contador = (long)listaRociador.size();
			  Long numeroFilas = (contador / rows);
			  if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			  if(numeroFilas<page){page = numeroFilas.intValue();}
	          if(page == 0){rows = 0;}
	          indiceInicial = (page - 1) * rows;
	          indiceFinal = indiceInicial + rows;
	          List<RociadorDTO> listaPaginada = listaRociador.subList(indiceInicial > listaRociador.size() ? listaRociador.size() : indiceInicial, indiceFinal > listaRociador.size() ? listaRociador.size() : indiceFinal);
	          String rociador= new String(); 
	          if(listaRociador.size()==1){
	        	  if(listaRociador.get(0).getIdTipoUbicacionRociador()!=null){
	        		  rociador = listaRociador.get(0).getIdTipoUbicacionRociador().getDescripcion();
	        	  }
	          }
			 
	          retorno.put("registros", contador);
	          retorno.put("pagina", page);
	          retorno.put("filas", listaPaginada);
	          retorno.put("total", numeroFilas);
	          retorno.put("numeroRociador", numeroRociador);
	          retorno.put("rociador", rociador);
			}	
		} catch (Exception e) {
			LOG.error("Error en listarRociadores ", e);
		}
		return retorno;
	}
	
	@RequestMapping(value="/mantenimientoRociadores", method= RequestMethod.POST)
	public String abrirMantenimientoRociadores(RociadorDTO rociadorDTO, String accion, HttpSession session, Model model) throws RociadorException{
		model.addAttribute("accionMantenimientoRociador",accion);
		
		if( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
			if(rociadorDTO.getIdTipoUbicacionRociador()!=null && rociadorDTO.getIdTipoUbicacionRociador().getCodigo()!=null){
				if(rociadorDTO.getIdTipoUbicacionRociador().getCodigo().equals(Constantes.CODIGO_UBICACION_ROCIADOR_CUARTO_BOMBAS_CONTRA_INCENDIO)){
					model.addAttribute("rociador1", rociadorDTO);
					model.addAttribute("rociador2", new RociadorDTO());
				} else if(rociadorDTO.getIdTipoUbicacionRociador().getCodigo().equals(Constantes.CODIGO_UBICACION_ROCIADOR_PLATAFORMA_ENVASADO)){
					model.addAttribute("rociador1", new RociadorDTO());
					model.addAttribute("rociador2", rociadorDTO);
				} else {
					model.addAttribute("rociador1", new RociadorDTO());
					model.addAttribute("rociador2", new RociadorDTO());
				}
			}
		}
		if(accion.equals(Constantes.ACCION_NUEVO)){		
			RociadorFilter filtro=new RociadorFilter();
			if(rociadorDTO.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
				UnidadSupervisadaDTO unidadDTO=new UnidadSupervisadaDTO();
				unidadDTO.setIdUnidadSupervisada(rociadorDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
				filtro.setIdUnidadSupervisadaDTO(unidadDTO);						
				List<RociadorDTO>listaRociador=rociadorService.findRociador(filtro);
				if(listaRociador!=null){
					for(RociadorDTO rociador:listaRociador){
						if(rociador.getIdTipoUbicacionRociador()!=null && rociador.getIdTipoUbicacionRociador().getCodigo().equals(Constantes.CODIGO_UBICACION_ROCIADOR_CUARTO_BOMBAS_CONTRA_INCENDIO)){
							model.addAttribute("rociador1", rociador);
							model.addAttribute("rociador2", new RociadorDTO());
						} else if(rociador.getIdTipoUbicacionRociador()!=null && rociador.getIdTipoUbicacionRociador().getCodigo().equals(Constantes.CODIGO_UBICACION_ROCIADOR_PLATAFORMA_ENVASADO)){
							model.addAttribute("rociador1", new RociadorDTO());
							model.addAttribute("rociador2", rociador);
						} else {
							model.addAttribute("rociador1", new RociadorDTO());
							model.addAttribute("rociador2", new RociadorDTO());
						}
					}
				}  else {
					model.addAttribute("rociador1", new RociadorDTO());
					model.addAttribute("rociador2", new RociadorDTO());
				}
			}  else {
				model.addAttribute("rociador1", new RociadorDTO());
				model.addAttribute("rociador2", new RociadorDTO());
			}
			
			model.addAttribute("radio1", Constantes.VALOR_RADIO1_INICIAL);
			model.addAttribute("radio2", Constantes.VALOR_RADIO2_INICIAL);
		}
		model.addAttribute("codigoCuartoBombas", Constantes.CODIGO_UBICACION_ROCIADOR_CUARTO_BOMBAS_CONTRA_INCENDIO);
		model.addAttribute("codigoRociadorPlataforma", Constantes.CODIGO_UBICACION_ROCIADOR_PLATAFORMA_ENVASADO);
		List<MaestroColumnaDTO> listaUbicacionRociador= this.maestroColumnaService.findByDominioAplicacion(Constantes.DOMINIO_UBICACION_ROCIADOR, Constantes.APPLICACION);	
		model.addAttribute("listaUbicacionRociador",listaUbicacionRociador );
		model.addAttribute("listaColores", maestroColumnaService.findByDominioAplicacion(Constantes.COLOR_ROCIADOR , Constantes.APPLICACION));
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_ROCIADORES;	
	}
	
	@RequestMapping(value="/eliminarRociador", method=RequestMethod.POST)
	public @ResponseBody Map<String, Object>  eliminarRociador(HttpServletRequest request, Long idRociador){
		 Map<String, Object> retorno = new HashMap<String, Object>();
		  try {
			   RociadorDTO rociadorDTO = new RociadorDTO();
			   UsuarioDTO usuarioDTO = new UsuarioDTO();
			   usuarioDTO.setCodigo(Constantes.getUsuario(request));
			   usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			   rociadorDTO = rociadorService.eliminarRociador(idRociador, usuarioDTO);
			   if( rociadorDTO != null){
				   retorno.put("Rociador", rociadorDTO);
				   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
				   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
			   }else{
				   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
				   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
			   }
			   
		} catch (Exception e) {
			LOG.error("error al eliminar Rociador ", e);
		}
		  return retorno;
	}
	
	@RequestMapping(value="/guardarRociador", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarRociador(UnidadSupervisadaDTO unidadSupervisada,String accion, String ubicacion, HttpSession session, HttpServletRequest request, Model model){
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			UsuarioDTO usuarioDTO = new UsuarioDTO();
			usuarioDTO.setCodigo(Constantes.getUsuario(request));
			usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			if( accion.equals(Constantes.ACCION_MODIFICAR)){
				if(unidadSupervisada.getRociadorlist()!=null && unidadSupervisada.getRociadorlist().size()!=0){
					RociadorDTO rociadorDTO=setUbicacion(unidadSupervisada.getRociadorlist().get(0));
					retorno = this.rociadorService.actualizarRociador(rociadorDTO, usuarioDTO);
				} else {
					retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            		retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
				}
			}else if (accion.equals(Constantes.ACCION_NUEVO)){
				if(unidadSupervisada.getRociadorlist()!=null){	
					for(RociadorDTO rociadorDTO: unidadSupervisada.getRociadorlist()){	
						RociadorFilter filtro=new RociadorFilter();
						filtro.setIdRociador(rociadorDTO.getIdRociador());
						List<RociadorDTO> listaRociador=rociadorService.findRociador(filtro);
						if(listaRociador!=null && listaRociador.size()!=0 && rociadorDTO.getIdRociador()!=null){
							RociadorDTO rociadorAntDTO=listaRociador.get(0);
							if(rociadorAntDTO.getIdRociador()!=null && rociadorAntDTO.getEstado().equals(Constantes.CONSTANTE_ACTIVO)){
								rociadorAntDTO.setEstadoUbicacion(rociadorDTO.getEstadoUbicacion());
								rociadorAntDTO.setCantidad(rociadorDTO.getCantidad());
								rociadorAntDTO.setFactorK(rociadorDTO.getFactorK());
								rociadorAntDTO.setTemperatura(rociadorDTO.getTemperatura());
								rociadorAntDTO.setMarca(rociadorDTO.getMarca());
								
								rociadorAntDTO=setUbicacion(rociadorDTO);
					 			if(rociadorDTO.getIdColorBulbo()!=null && rociadorDTO.getIdColorBulbo().getIdMaestroColumna()!=null){
					 				MaestroColumnaDTO maestroColumna = new MaestroColumnaDTO();
									maestroColumna.setIdMaestroColumna(rociadorDTO.getIdColorBulbo().getIdMaestroColumna());
									rociadorAntDTO.setIdColorBulbo(maestroColumna);
								}								
								retorno = this.rociadorService.actualizarRociador(rociadorAntDTO, usuarioDTO);
							} else {
								retorno = this.rociadorService.guardarRociador(rociadorDTO , usuarioDTO, ubicacion);
							}
						} else {
							retorno = this.rociadorService.guardarRociador(rociadorDTO , usuarioDTO, ubicacion);
						}
					}					
				} else {
					retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            		retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
				}
			}
		} catch (Exception e) {
			LOG.error("Error en guardarRociador ", e);
		}
		return retorno;
	}
	
	public RociadorDTO setUbicacion(RociadorDTO rociador) throws UnidadMedidaException{
		Long idTemperatura = null;
	
		List<UnidadMedidaDTO> listaUnidadMedida=unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_TEMPERATURA);
		if(listaUnidadMedida!=null && listaUnidadMedida.size()!=0){
			UnidadMedidaDTO unidadDTO=listaUnidadMedida.get(0);
			if(unidadDTO.getIdUnidadMedida()!=null){
				idTemperatura=unidadDTO.getIdUnidadMedida();
				rociador.setIdUnidadMedidaTemperatura(idTemperatura);
			}
		}
		
		if(rociador.getIdTipoUbicacionRociador()!=null && rociador.getIdTipoUbicacionRociador().getCodigo()!=null ){
			List<MaestroColumnaDTO> maestroUbicacionRociador=maestroColumnaService.findByDominioAplicacionCodigo(Constantes.DOMINIO_UBICACION_ROCIADOR , Constantes.APPLICACION, rociador.getIdTipoUbicacionRociador().getCodigo());
			if(maestroUbicacionRociador!=null && maestroUbicacionRociador.size()!=0){
				MaestroColumnaDTO idUbicacion = maestroUbicacionRociador.get(0);
				rociador.setIdTipoUbicacionRociador(idUbicacion);
			}
		}
		return rociador;
	}	
}
