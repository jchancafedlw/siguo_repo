package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.GrupoCilindroClDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.service.GrupoCilindroClService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.JsonUtil;
import gob.osinergmin.siguoweb.util.ResponseUtil;

import java.net.Inet4Address;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/grupoCilindroCl")
public class AlmacenamientoGrupoCilindroClController {

    private static final Logger LOG = LoggerFactory.getLogger(AlmacenamientoGrupoCilindroClController.class);
    @Inject
    private GrupoCilindroClService grupoCilindroClService;
    @Inject
    private ProductoService productoService;
    @Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @RequestMapping(value = "/buscarGrupoCilindroCl", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarCilindroCl(Long idUnidadSupervisada, int rows, int page, HttpSession sesion,HttpServletRequest request) {
        LOG.info("AlmacenamientoGrupoCilindroClController - buscarGrupoCilindroCl - Inicio");
        Map<String, Object> resultadoMap = new HashMap<String, Object>();
        List<GrupoCilindroClDTO> grupoCilindroClDtoLst =  new ArrayList<GrupoCilindroClDTO>();
        try {
            if(idUnidadSupervisada != null) {
            	grupoCilindroClDtoLst = grupoCilindroClService.getAll(idUnidadSupervisada);
            }
            Long contador = new Long(grupoCilindroClDtoLst.size());
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;

            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }

            List<GrupoCilindroClDTO> grupoCilindroClDtoPaginadoLst = new ArrayList<GrupoCilindroClDTO>();
            grupoCilindroClDtoPaginadoLst = grupoCilindroClDtoLst.subList(indiceInicial, indiceFinal > grupoCilindroClDtoLst.size() ? grupoCilindroClDtoLst.size() : indiceFinal);

            resultadoMap.put("total", numeroFilas);
            resultadoMap.put("pagina", page);
            resultadoMap.put("registros", contador);
            resultadoMap.put("filas", grupoCilindroClDtoPaginadoLst);
        } catch(Exception ex) {
            LOG.error("Error - buscarGrupoCilindroCl", ex);
        }
        return resultadoMap;
    }

    @RequestMapping(value = "/abrirMantenimientoGrupoCilindroCl", method = RequestMethod.POST)
    public String abrirMantenimientoCilindroGnv (String accion, GrupoCilindroClDTO grupoCilindroClDto, HttpSession sesion, Model model ) {
        LOG.info("AlmacenamientoGrupoCilindroClController - abrirMantenimientoGrupoCilindroCl - Inicio");

        if(accion.equals(Constantes.ACCION_NUEVO)){
            model.addAttribute("grupoCilindroClDto", grupoCilindroClDto);
        }
        if(accion.equals(Constantes.ACCION_CONSULTAR)){
        	GrupoCilindroClDTO grupoCilindroClDtoById = grupoCilindroClService.getById(grupoCilindroClDto);
            model.addAttribute("grupoCilindroClDto", grupoCilindroClDtoById);
        }
        if(accion.equals(Constantes.ACCION_MODIFICAR)){
        	GrupoCilindroClDTO grupoCilindroClDtoById = grupoCilindroClService.getById(grupoCilindroClDto);
            model.addAttribute("grupoCilindroClDto", grupoCilindroClDtoById);  
        }
        return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_GRUPOCILINDROCL;
    }

    @RequestMapping(value = "/guardarMantenimientoGrupoCilindroCl", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarMantenimientoCilindroCl(
            String accion, GrupoCilindroClDTO grupoCilindroClDto, HttpServletRequest request, HttpSession session, Model model){
        LOG.info("AlmacenamientoGrupoCilindroClController - guardarMantenimientoGrupoCilindroCl - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            UsuarioDTO usuarioDto = new UsuarioDTO();
            usuarioDto.setCodigo(Constantes.getUsuario(request));
            usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

            if (accion.equals(Constantes.ACCION_NUEVO)) {
                resultado = grupoCilindroClService.create(grupoCilindroClDto, usuarioDto);
            }
            if (accion.equals(Constantes.ACCION_MODIFICAR)) {
                resultado = grupoCilindroClService.update(grupoCilindroClDto, usuarioDto);
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            LOG.error("Error - guardarMantenimientoGrupoCilindroCl,",e);
        }
        return resultado;
    }

    @RequestMapping(value = "/deleteGrupoCilindroCl", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> deleteCilindroCl(Long idGrupoCilindroCl, HttpServletRequest request){
        LOG.info("AlmacenamientoGrupoCilindroClController - deleteGrupoCilindroCl - Inicio");
        Map<String,Object> resultado = new HashMap<String,Object>();
        try {
            UsuarioDTO usuarioDto = new UsuarioDTO();
            usuarioDto.setCodigo(Constantes.getUsuario(request));
            usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

            resultado = grupoCilindroClService.delete(idGrupoCilindroCl, usuarioDto);
        } catch(UnknownHostException ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            LOG.error("Error - deleteGrupoCilindroCl: " + ex);
        }
        return resultado;
    }
 
    @RequestMapping(value = "/productoJSON", method = RequestMethod.GET)
    public void listarProductoJSON(HttpServletRequest request, HttpServletResponse response,
    							@RequestParam(value = "term", required = true)	String	nombreProductoLike,
    							@RequestParam(value = "idUnidad", required = true)	Long	idUnidadSupervisada
    							 
    							){
    	LOG.info("Procesando GET para RequestMapping /productoJSON");
    	List<GenericBeanDTO> result = null;
    	response.setContentType("application/json; charset=UTF-8");
        try{
        	ProductoFilter productoFilter = new ProductoFilter();
        	productoFilter.setNombreLargo(nombreProductoLike);
        	LOG.info("Procesando GET para RequestMapping /productoJSON nombreProductoLike:"+nombreProductoLike);
        	System.out.println("------------------------------------>"+idUnidadSupervisada);
        	result = getGenericBeanDtoLst(productoService.buscarProductoUnidadSupervisada(idUnidadSupervisada));
        	
        	ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /productoJSON", ex);
        	try{
        		result = new ArrayList<GenericBeanDTO>();
        		ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        	}catch(Exception ex2){}
        }
    }
    
    private  List<GenericBeanDTO> getGenericBeanDtoLst(List<ProductoDTO> productoDtoLst){
    	List<GenericBeanDTO> resultado = new ArrayList<GenericBeanDTO>();
    	GenericBeanDTO bean = null;
    	for(ProductoDTO productoDto : productoDtoLst){
    		bean = new GenericBeanDTO();
    		bean.setValue(productoDto.getIdProducto().toString());
    		bean.setLabel(productoDto.getNombreLargo());
    		resultado.add(bean);
    	}
    	return resultado;
    }
    
	@RequestMapping(value = "/obtenerCapacidadMaximaCilindroCl", method = RequestMethod.POST)
	private @ResponseBody Integer obtenerCapacidadMaximaCilindroCl(HttpSession session){
		Integer capacidadMaxima = null;
		List<MaestroColumnaDTO> listaMaestroColumna = null;
		listaMaestroColumna = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_CAPACIDAD_MAXIMA_CILINDRO_CL, Constantes.APPLICACION);
		if(listaMaestroColumna != null && listaMaestroColumna.size() > 0){
			capacidadMaxima = new Integer(listaMaestroColumna.get(0).getCodigo()).intValue();
		}
		return capacidadMaxima;
	}
	
}
