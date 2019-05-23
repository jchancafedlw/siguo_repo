package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueGlpDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.TanqueGlpService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.math.BigDecimal;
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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/tanqueGlp")
public class AlmacenamientoTanquesGLPController {
	
	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoTanquesGLPController.class);
	
    @Inject
    private TanqueGlpService tanqueGlpService;
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
    private UnidadMedidaService unidadMedidaServiceNeg;
	
	@RequestMapping(value = "/abrirTanqueGlp", method = RequestMethod.GET)
	public  String abrirTanqueGlp(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_TANQUEGLP;
	}
	
    @RequestMapping(value = "/buscarTanquesGlp", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarTanquesGlp(Long idUnidadSupervisada, int rows, int page, HttpSession sesion,HttpServletRequest request) {

    	Map<String, Object> resultadoMap = new HashMap<String, Object>();
    	List<TanqueGlpDTO> tanqueGlpDTOLst = new ArrayList<TanqueGlpDTO>();
    	try {
	    	if(idUnidadSupervisada != null){
	    		TanqueGlpDTO tanqueGlpDTO = new TanqueGlpDTO();
	    		tanqueGlpDTO.setIdUnidadSupervisada(idUnidadSupervisada);
	    		tanqueGlpDTO.setEstado(Constantes.ESTADO_ACTIVO);
	    		tanqueGlpDTOLst = tanqueGlpService.listarTanquesGlp(tanqueGlpDTO);
	    	}
	
			Long contador = new Long(tanqueGlpDTOLst.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			
			Long numeroTanqueGlp = 0L;
		    for(TanqueGlpDTO tanqueGlpDTO: tanqueGlpDTOLst){
		    	numeroTanqueGlp++;
		    	tanqueGlpDTO.setNumero(BigInteger.valueOf(numeroTanqueGlp.intValue()));
		    }
		    
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
			    numeroFilas = numeroFilas + 1L;
			}
		    
		    List<TanqueGlpDTO> tanqueGlpDTOPaginadoLst = new ArrayList<TanqueGlpDTO>();
		    tanqueGlpDTOPaginadoLst = tanqueGlpDTOLst.subList( indiceInicial, indiceFinal > tanqueGlpDTOLst.size() ? tanqueGlpDTOLst.size() : indiceFinal );
	    	
		    resultadoMap.put("total", numeroFilas);
		    resultadoMap.put("pagina", page);
		    resultadoMap.put("registros", contador);
		    resultadoMap.put("filas", tanqueGlpDTOPaginadoLst);
		} catch (Exception e) {
			log.error("Error: buscarTanquesGlp",e);
	    }
    	return resultadoMap;
    }
	
	@RequestMapping(value = "/abrirMantenimientoTanqueGlp", method = RequestMethod.POST)
	public String abrirMantenimientoTanqueGlp (String accion, TanqueGlpDTO tanqueGlpDTO, HttpSession sesion, Model model ) throws UnidadMedidaException {

		// Combo Tipo Estado
        List<MaestroColumnaDTO> tipoEstadoLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_ESTADO_TANGLP,Constantes.APPLICACION);
        if(tipoEstadoLst!=null && tipoEstadoLst.size()>0)
        	model.addAttribute("tipoEstadoLst", tipoEstadoLst);
        
        // Combo Mes de Fabricacion
        List<MaestroColumnaDTO> mesLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_MES_FABRICACION,Constantes.APPLICACION);
        if(mesLst!=null && mesLst.size()>0)
        	model.addAttribute("mesLst", mesLst);
        
        // Combo Um Capacidad Total
        String[] umCapacidadArr = Constantes.UM_METROS3.split(",");
        List<UnidadMedidaDTO> umCapacidadLst = new ArrayList <UnidadMedidaDTO>();
        for (int i = 0; i < umCapacidadArr.length; i++) {
        	List<UnidadMedidaDTO> umLst = unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(umCapacidadArr[i]);
        	if(umLst!=null && umLst.size()!=0)
        		umCapacidadLst.add(umLst.get(0));
        }
        if(umCapacidadLst!=null && umCapacidadLst.size()>0)
        	model.addAttribute("umCapacidadLst", umCapacidadLst);
       
        // Comobo Tipo Tanque
        List<MaestroColumnaDTO> tipoTanqueGlpLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_TANQUE_GLP,Constantes.APPLICACION);
        if(tipoTanqueGlpLst!=null && tipoTanqueGlpLst.size()>0)
        	model.addAttribute("tipoTanqueGlpLst", tipoTanqueGlpLst);
        
        // Combo Um Tipo Tanque
        String[] umTipoTanqueArr = Constantes.ABREVIATURA_TIPO_TANQUE_GLP_UM_LONGITUD_DIAMETRO.split(",");
        List<UnidadMedidaDTO> umTipoTanqueLst = new ArrayList <UnidadMedidaDTO>();
        
        for (int i = 0; i < umTipoTanqueArr.length; i++) {
        	List<UnidadMedidaDTO> umLst=unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(umTipoTanqueArr[i]);
        	if(umLst!=null && umLst.size()!=0)
        		umTipoTanqueLst.add(umLst.get(0));
        }
        if(umTipoTanqueLst!=null && umTipoTanqueLst.size()>0)
        	model.addAttribute("umTipoTanqueLst", umTipoTanqueLst);

        // Combo Tipo Acero
        List<MaestroColumnaDTO> tipoAceroLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_ACERO,Constantes.APPLICACION);
        if(tipoAceroLst!=null && tipoAceroLst.size()>0)
        	model.addAttribute("tipoAceroLst", tipoAceroLst);
        
        // Combo Um Tipo Acero
        List<UnidadMedidaDTO> umTipoAceroLst=unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(Constantes.ABREVIATURA_TIPO_ACERO_UM_ESPESOR);
        if(umTipoAceroLst!=null && umTipoAceroLst.size()>0)
        	model.addAttribute("umTipoAceroLst", umTipoAceroLst);
        
        // Combo Tipo Acero
        List<MaestroColumnaDTO> tipoInstalacionLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_INSTALACION_TANQUE_GLP,Constantes.APPLICACION);
        if(tipoInstalacionLst!=null && tipoInstalacionLst.size()>0)
        	model.addAttribute("tipoInstalacionLst", tipoInstalacionLst);
        
        // Combo Tipo Acero
        List<MaestroColumnaDTO> tipoNormaDisFabLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_NORMA_DISENIOFABRICACION,Constantes.APPLICACION);
        if(tipoNormaDisFabLst!=null && tipoNormaDisFabLst.size()>0)
        	model.addAttribute("tipoNormaDisFabLst", tipoNormaDisFabLst);
        
        // Combo Tipo Acero
        List<MaestroColumnaDTO> tipoCertificadorLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CERTIFICADOR,Constantes.APPLICACION);
        if(tipoCertificadorLst!=null && tipoCertificadorLst.size()>0)
        	model.addAttribute("tipoCertificadorLst", tipoCertificadorLst);
        
        List<GenericBeanDTO> listadoEmpresas = null;
        List<MaestroColumnaDTO> pruebaTanqueGlpLst = maestroColumnaServiceNeg.findByDominioAplicacionCodigo(Constantes.DOMINIO_TIPO_PRUEBA, Constantes.APPLICACION_SIBAD, Constantes.CODIGO_TPGLP);
        if(pruebaTanqueGlpLst != null && pruebaTanqueGlpLst.size() > 0){
        	MaestroColumnaDTO pruebaTanqueGlp = pruebaTanqueGlpLst.get(0);
        	listadoEmpresas = tanqueGlpService.getListadoEmpresasAcreditadosPorInacal(pruebaTanqueGlp.getIdMaestroColumna());
        }
        model.addAttribute("organismoInspeccionAcreditadoInacalLst", listadoEmpresas);
        
        // Model
        if(accion.equals(Constantes.ACCION_NUEVO)){
        	model.addAttribute("tanqueGlpDTO", tanqueGlpDTO);
        }
        if(accion.equals(Constantes.ACCION_CONSULTAR)){   		
        	TanqueGlpDTO tanqueGlpDtoById = tanqueGlpService.getTanqueGlpById(tanqueGlpDTO);
        	model.addAttribute("tanqueGlpDTO", tanqueGlpDtoById);
        }
        if(accion.equals(Constantes.ACCION_MODIFICAR)){
        	TanqueGlpDTO tanqueGlpDtoById = tanqueGlpService.getTanqueGlpById(tanqueGlpDTO);
        	model.addAttribute("tanqueGlpDTO", tanqueGlpDtoById);
        }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_TANQUEGLP;
	}

	@RequestMapping(value = "/guardarMantenimientoTanqueGlp", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarMantenimientoTanqueGlp(
			String accion, TanqueGlpDTO tanqueGlpDTO, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> resultado = new HashMap<String, Object>();
        try {
        	UsuarioDTO usuarioDto = new UsuarioDTO();
        	usuarioDto.setCodigo(Constantes.getUsuario(request));
        	usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	boolean flag = estaEnRangoCapacidadTotalTanqueGlp(tanqueGlpDTO);
        	
        	if(!flag){
        		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        		resultado.put(ConstantesWeb.VV_MENSAJE, getMensajeValidacion());
        		return resultado;
        	}
        	
			if (accion.equals(Constantes.ACCION_NUEVO)) {
				tanqueGlpDTO.setEstado(Constantes.CONSTANTE_ACTIVO);

				List<MaestroColumnaDTO> tipoEstadoTanGlpOperativoLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								Constantes.DOMINIO_TIPO_ESTADO_TANGLP,
								Constantes.APPLICACION,
								Constantes.CODIGO_TIPO_ESTADO_TANGLP_OPERATIVO);
				tanqueGlpDTO.setIdTipoEstado(tipoEstadoTanGlpOperativoLst.get(0));
				resultado = tanqueGlpService.guardarTanqueGlp(tanqueGlpDTO, usuarioDto);
			}
			if (accion.equals(Constantes.ACCION_MODIFICAR)) {
				resultado = tanqueGlpService.updateTanqueGlp(tanqueGlpDTO, usuarioDto);
			}
		} catch (UnknownHostException e) {
			e.printStackTrace();
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			log.error("Error en guardarAlmacenamiento,",e);
		}
		return resultado;
	}
	
    @RequestMapping(value = "/deleteTanqueGlp", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> deleteTanqueGlp(Long idTanqueGlp, HttpServletRequest request){
    	Map<String,Object> resultado = new HashMap<String,Object>();
    	try{
    		TanqueGlpDTO tanqueGlpDto = new TanqueGlpDTO();
        	UsuarioDTO usuarioDto = new UsuarioDTO();
	        usuarioDto.setCodigo(Constantes.getUsuario(request));
        	usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	
        	tanqueGlpDto = tanqueGlpService.deleteTanqueGlp(idTanqueGlp, Constantes.CONSTANTE_INACTIVO, usuarioDto);
        	
        	if(tanqueGlpDto!=null){
        		resultado.put("tanqueGlpDTO",tanqueGlpDto);
        		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
        		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        	}else{
        		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
        	}
            
    	}catch(Exception ex){
    		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
    		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error deleteTanqueGlp: "+ex.getMessage());
        }
    	return resultado;
    }
    
    private boolean estaEnRangoCapacidadTotalTanqueGlp(TanqueGlpDTO tanqueGlpDTO){
    	boolean resultado = false;
    	String rangoCapacidad = "";
    	String arrRangoCapacidad[] = null;
    	List<MaestroColumnaDTO> rangoCapacidadTotalTanqueGlpLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_RAN_CAP_TOT_TANQ_GLP,Constantes.APPLICACION);
        if(rangoCapacidadTotalTanqueGlpLst != null && rangoCapacidadTotalTanqueGlpLst.size()>0){
        	rangoCapacidad = rangoCapacidadTotalTanqueGlpLst.get(0).getCodigo();
        	arrRangoCapacidad = rangoCapacidad.split("-");
        	BigDecimal bd1 = new BigDecimal(arrRangoCapacidad[0]);
        	BigDecimal bd2 = new BigDecimal(arrRangoCapacidad[1]);
        	
        	int i = tanqueGlpDTO.getCapacidadTotal().compareTo(bd1);
        	int j = bd2.compareTo(tanqueGlpDTO.getCapacidadTotal());
        	
        	if(( i >= 0 ) && ( j >= 0)){
        		resultado = true;
        	}
        	
        }
    	return resultado;
    }
    
    private String getMensajeValidacion(){
    	String mensaje = "";
    	String rangoCapacidad = "";
    	String arrRangoCapacidad[] = null;
    	List<MaestroColumnaDTO> rangoCapacidadTotalTanqueGlpLst = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_RAN_CAP_TOT_TANQ_GLP,Constantes.APPLICACION);
    	if(rangoCapacidadTotalTanqueGlpLst != null && rangoCapacidadTotalTanqueGlpLst.size()>0){
    		rangoCapacidad = rangoCapacidadTotalTanqueGlpLst.get(0).getCodigo();
        	arrRangoCapacidad = rangoCapacidad.split("-");
        	mensaje = "La Capacidad Total debe ser mayor o igual a "+ arrRangoCapacidad[0] + " m3 y menor o igual a "+ arrRangoCapacidad[1] + " m3.";
    	}
    	return mensaje;
    }
    
}
