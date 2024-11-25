package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.CilindroGnvModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.CilindroGnvDTO;
import gob.osinergmin.siguoweb.dto.TanqueGnlDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.TanqueGnlService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.map.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/tanqueGnl")
public class AlmacenamientoTanquesGnlController extends GenericController {
	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoTanquesGnlController.class);
	
    @Inject
    private TanqueGnlService tanqueGnlService;
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
	@RequestMapping(value = "/abrirTanqueEstacionarioGnl", method = RequestMethod.GET)
	public String abrirTanqueEstacionarioGnl(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_TANQUE_ESTACIONARIO_GNL;
	}
	
	@RequestMapping(value = "/abrirTanqueMovilGnl", method = RequestMethod.GET)
	public String abrirTanqueMovilGnl(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_TANQUE_MOVIL_GNL;
	}
	
    @RequestMapping(value = "/buscarTanquesGnl", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarTanquesGnl(Long idUnidadSupervisada, String tipoTanque, int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	Map<String, Object> result = new HashMap<String, Object>();
    	try {
    		assertNotNull(idUnidadSupervisada, "La Unidad Supervisada no es valida");
    		assertNotNull(tipoTanque, "El Tipo de Tanque no es valido");

    		TanqueGnlDTO dto = new TanqueGnlDTO();
    		dto.setIdUnidadSupervisada(idUnidadSupervisada);
    		dto.setTipoTanque(tipoTanque);
    		List<TanqueGnlDTO> tanquesGnl = tanqueGnlService.listarTanquesGnl(dto);
    		
			Long contador = new Long(tanquesGnl.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
			    numeroFilas = numeroFilas + 1L;
			}
		    
		    List<TanqueGnlDTO> tanquesGnlPaginado = tanquesGnl.subList( indiceInicial, indiceFinal > tanquesGnl.size() ? tanquesGnl.size() : indiceFinal );
	    	
            Collections.sort(tanquesGnlPaginado, new Comparator<TanqueGnlDTO>() {
                @Override
                public int compare(TanqueGnlDTO o1, TanqueGnlDTO o2) {
                    int numeroTanque = o1.getNumero().compareTo(o2.getNumero());
                    
                    if (numeroTanque != 0) {
                        return numeroTanque;
                    } else {
                        return o1.getNumeroSerie().compareTo(o2.getNumeroSerie());
                    }
                }
            });
            
		    result.put("total", numeroFilas);
		    result.put("pagina", page);
		    result.put("registros", contador);
		    result.put("filas", tanquesGnlPaginado);
		} catch (Exception e) {
			log.error("Error: buscarTanquesGnl",e);
	    }
    	return result;
    }
    
	@RequestMapping(value = "/abrirMantenimientoTanqueEstacionarioGnl", method = RequestMethod.POST)
	public String abrirMantenimientoTanqueGnl (String accion, TanqueGnlDTO criteria, HttpSession sesion, Model model ) {
		try {
	        model.addAttribute("mesFabricacionList", maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoTanqueList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_TANQUE_ESTACIONARIO_GNL, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoInstalacionList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_INST_TANQUE_GNL, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoCabezalList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CAB_TANQUE_GNL, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoMaterialRecInteriorList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_MAT_TANQUE_EST_GNL_REC_INTERIOR, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoMaterialRecExteriorList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_MAT_TANQUE_EST_GNL_REC_EXTERIOR, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoCertificadoList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CERT_TANQUE_GNL, Constantes.APLICACION_SIGUO));
	        model.addAttribute("equipamientoTanqueEstacionarioList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIP_TANQUE_EST_GNL, Constantes.APLICACION_SIGUO));

	        if(accion.equals(Constantes.ACCION_NUEVO)){
	        	TanqueGnlDTO tanqueGnlDTO = new TanqueGnlDTO();
	        	tanqueGnlDTO.setNumero(tanqueGnlService.obtenerNuevoNumeroTanqueGnl(criteria.getIdUnidadSupervisada(), Constantes.TIPO_TANQUE_ESTACIONARIO_GNL));
	        	model.addAttribute("tanqueGnlDTO", tanqueGnlDTO);
			}else if(accion.equals(Constantes.ACCION_CONSULTAR)){
	        	model.addAttribute("tanqueGnlDTO", tanqueGnlService.obtenerTanqueGnlById(criteria));
	        }else if(accion.equals(Constantes.ACCION_MODIFICAR)){
	        	model.addAttribute("tanqueGnlDTO", tanqueGnlService.obtenerTanqueGnlById(criteria));
	        }
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoTanqueGnl",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_TANQUE_ESTACIONARIO_GNL;
	}
	
	@RequestMapping(value = "/abrirMantenimientoTanqueMovilGnl", method = RequestMethod.POST)
	public String abrirMantenimientoTanqueMovilGnl (String accion, TanqueGnlDTO criteria, HttpSession sesion, Model model ) {
		try {
	        model.addAttribute("mesFabricacionList", maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoInstalacionList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_INST_TANQUE_GNL, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoCabezalList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CAB_TANQUE_GNL, Constantes.APLICACION_SIGUO));   
	        model.addAttribute("tipoMaterialRecInteriorList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_MAT_TANQUE_MOV_GNL_REC_INTERIOR, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoMaterialRecExteriorList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_MAT_TANQUE_MOV_GNL_REC_EXTERIOR, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoCertificadoList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CERT_TANQUE_GNL, Constantes.APLICACION_SIGUO));
	        model.addAttribute("equipamientoTanqueMovilList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIP_TANQUE_MOV_GNL, Constantes.APLICACION_SIGUO));

	        if(accion.equals(Constantes.ACCION_NUEVO)){
	        	TanqueGnlDTO tanqueGnlDTO = new TanqueGnlDTO();
	        	tanqueGnlDTO.setNumero(tanqueGnlService.obtenerNuevoNumeroTanqueGnl(criteria.getIdUnidadSupervisada(), Constantes.TIPO_TANQUE_MOVIL_GNL));
	        	model.addAttribute("tanqueGnlDTO", tanqueGnlDTO);
			}else if(accion.equals(Constantes.ACCION_CONSULTAR)){
	        	model.addAttribute("tanqueGnlDTO", tanqueGnlService.obtenerTanqueGnlById(criteria));
	        }else if(accion.equals(Constantes.ACCION_MODIFICAR)){
	        	model.addAttribute("tanqueGnlDTO", tanqueGnlService.obtenerTanqueGnlById(criteria));
	        }
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoTanqueGnl",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_TANQUE_MOVIL_GNL;
	}
	
	@RequestMapping(value = "/guardarMantenimientoTanqueGnl", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarMantenimientoTanqueGnl(String accion, String json, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> result = new HashMap<String, Object>();
        try {
        	ObjectMapper objectMapper = new ObjectMapper();
        	TanqueGnlDTO dto = objectMapper.readValue(json, TanqueGnlDTO.class);

			setAuditoria(request, dto.getIdTanqueGnl() != null, dto);
			dto.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
			tanqueGnlService.guardarTanqueGnl(dto);
			
			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			result.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
		} catch (Exception e) {
			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			result.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
			log.error("Error al guardar el Tanque de GNL", e);
		}
		return result;
	}
	
    @RequestMapping(value = "/deleteTanqueGnl", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> deleteTanqueGnl(Long idTanqueGnl, HttpServletRequest request){
    	Map<String,Object> resultado = new HashMap<String,Object>();
    	try{
        	UsuarioDTO usuarioDto = getUserFromSession(request);
        	tanqueGnlService.eliminarTanqueGnl(idTanqueGnl, usuarioDto);
        	
    		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
    		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
    	}catch(Exception ex){
    		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
    		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error al eliminar el Tanque de GNL: ", ex);
        }
    	return resultado;
    }
}
