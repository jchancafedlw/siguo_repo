package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.CilindroClDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.siguoweb.service.CilindroClService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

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
@RequestMapping("/cilindroCl")
public class AlmacenamientoCilindroClController {

    private static final Logger LOG = LoggerFactory.getLogger(AlmacenamientoCilindroClController.class);
    @Inject
    private CilindroClService cilindroClService;
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    @Inject
    private ProductoService productoService;

    @RequestMapping(value = "/abrirCilindroCl", method = RequestMethod.GET)
    public  String abrirCilindroCl(Long idUnidadSupervisada,Model model, HttpSession sesion) {
        return ConstantesWeb.Navegacion.PAGE_ABRIR_CILINDROCL;
    }

    @RequestMapping(value = "/buscarCilindroCl", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarCilindroCl(Long idUnidadSupervisada, int rows, int page, HttpSession sesion,HttpServletRequest request) {
        LOG.info("AlmacenamientoCilindroClController - buscarCilindroCl - Inicio");
        Map<String, Object> resultadoMap = new HashMap<String, Object>();
        List<CilindroClDTO> cilindroClDtoLst =  new ArrayList<CilindroClDTO>();
        try {
            if(idUnidadSupervisada != null) {
                cilindroClDtoLst = cilindroClService.getAll(idUnidadSupervisada);
            }
            Long contador = new Long(cilindroClDtoLst.size());
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;

            Long numeroCilindroCl = 0L;
            for(CilindroClDTO cilindroClDto : cilindroClDtoLst) {
                numeroCilindroCl++;
                cilindroClDto.setNumero(BigInteger.valueOf(numeroCilindroCl.intValue()));
            }

            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }

            List<CilindroClDTO> cilindroClDtoPaginadoLst = new ArrayList<CilindroClDTO>();
            cilindroClDtoPaginadoLst =
                    cilindroClDtoLst
                            .subList(indiceInicial, indiceFinal > cilindroClDtoLst.size() ? cilindroClDtoLst.size() : indiceFinal);

            resultadoMap.put("total", numeroFilas);
            resultadoMap.put("pagina", page);
            resultadoMap.put("registros", contador);
            resultadoMap.put("filas", cilindroClDtoPaginadoLst);
        } catch(Exception ex) {
            LOG.error("Error - buscarCilindroCl", ex);
        }
        return resultadoMap;
    }

    @RequestMapping(value = "/abrirBuscarProducto", method = RequestMethod.POST)
    public String abrirBuscarProducto(HttpSession session, Model model) {
        LOG.info("AlmacenamientoCilindroClController - abrirBuscarProducto - Inicio");
        return ConstantesWeb.Navegacion.PAGE_ABRIR_BUSCARPRODUCTO_CILINDROCL;
    }

    @RequestMapping(value="/buscarProducto", method= RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarProducto(
            ProductoFilter productoFilter, int rows, int page, HttpSession sesion, HttpServletRequest request) {
        Map<String, Object> resultadoMap = new HashMap<String, Object>();
        List<ProductoDTO> productoDtoLst =  new ArrayList<ProductoDTO>();
        try {
            if(productoFilter.getIdProducto() != null) {
                ProductoDTO productoDto = productoService.getById(productoFilter);
                productoDtoLst.add(productoDto);
            }
            if(productoFilter.getNombreCorto() != null || productoFilter.getNombreLargo() != null) {
                productoDtoLst = productoService.buscarProducto(productoFilter);
            }

            Long contador = new Long(productoDtoLst.size());
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;

            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }

            List<ProductoDTO> productoDtoPaginadoLst = new ArrayList<ProductoDTO>();
            productoDtoPaginadoLst =
                    productoDtoLst
                            .subList(indiceInicial, indiceFinal > productoDtoLst.size() ? productoDtoLst.size() : indiceFinal);
            resultadoMap.put("total", numeroFilas);
            resultadoMap.put("pagina", page);
            resultadoMap.put("registros", contador);
            resultadoMap.put("filas", productoDtoPaginadoLst);
        } catch (Exception ex) {
            LOG.error("Error - buscarProducto");
        }
        return resultadoMap;
    }

    @RequestMapping(value = "/abrirMantenimientoCilindroCl", method = RequestMethod.POST)
    public String abrirMantenimientoCilindroGnv (String accion, CilindroClDTO cilindroClDto, HttpSession sesion, Model model ) {
        LOG.info("AlmacenamientoCilindroClController - abrirMantenimientoCilindroCl - Inicio");

        List<MaestroColumnaDTO> tipoEstadoLst =
                maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_ESTADO_CILCL,Constantes.APPLICACION);
        if(tipoEstadoLst!=null && tipoEstadoLst.size()>0)
            model.addAttribute("tipoEstadoLst", tipoEstadoLst);

        if(accion.equals(Constantes.ACCION_NUEVO)){
            model.addAttribute("cilindroClDto", cilindroClDto);
        }
        if(accion.equals(Constantes.ACCION_CONSULTAR)){
            CilindroClDTO cilindroClDtoById = cilindroClService.getById(cilindroClDto);
            model.addAttribute("cilindroClDto", cilindroClDtoById);
        }
        if(accion.equals(Constantes.ACCION_MODIFICAR)){
            CilindroClDTO cilindroClDtoById = cilindroClService.getById(cilindroClDto);
            model.addAttribute("cilindroClDto", cilindroClDtoById);
        }
        return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_CILINDROCL;
    }

    @RequestMapping(value = "/guardarMantenimientoCilindroCl", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarMantenimientoCilindroCl(
            String accion, CilindroClDTO cilindroClDto, HttpServletRequest request, HttpSession session, Model model){
        LOG.info("AlmacenamientoCilindroClController - guardarMantenimientoCilindroCl - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            UsuarioDTO usuarioDto = new UsuarioDTO();
            usuarioDto.setCodigo(Constantes.getUsuario(request));
            usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

            if (accion.equals(Constantes.ACCION_NUEVO)) {
                resultado = cilindroClService.create(cilindroClDto, usuarioDto);
            }
            if (accion.equals(Constantes.ACCION_MODIFICAR)) {
                resultado = cilindroClService.update(cilindroClDto, usuarioDto);
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            LOG.error("Error - guardarMantenimientoCilindroCl,",e);
        }
        return resultado;
    }

    @RequestMapping(value = "/deleteCilindroCl", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> deleteCilindroCl(Long idCilindroCl, HttpServletRequest request){
        LOG.info("AlmacenamientoCilindroClController - deleteCilindroCl - Inicio");
        Map<String,Object> resultado = new HashMap<String,Object>();
        try {
            UsuarioDTO usuarioDto = new UsuarioDTO();
            usuarioDto.setCodigo(Constantes.getUsuario(request));
            usuarioDto.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());

            resultado = cilindroClService.delete(idCilindroCl, usuarioDto);
        } catch(UnknownHostException ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            LOG.error("Error - deleteCilindroCl: " + ex);
        }
        return resultado;
    }
}