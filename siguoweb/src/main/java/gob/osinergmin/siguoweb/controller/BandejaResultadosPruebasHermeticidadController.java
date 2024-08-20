package gob.osinergmin.siguoweb.controller;

 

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

import gob.osinergmin.siguoweb.dto.AlmacenaCompartiProdDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaDocumentoVDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaEquipoCompDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaPersonalDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;
import gob.osinergmin.siguoweb.dto.filter.AlmacenaCompartiProdFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaDocumentoFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaEquipoCompFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaPersonalFilter;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.service.AlmacenaCompartiProdService;
import gob.osinergmin.siguoweb.service.ResultadoPruebaDocumentoService;
import gob.osinergmin.siguoweb.service.ResultadoPruebaEquipoCompService;
import gob.osinergmin.siguoweb.service.ResultadoPruebaPersonalService;
import gob.osinergmin.siguoweb.service.ResultadoPruebaRepruebaService;
import gob.osinergmin.siguoweb.service.SolicitudPruebaRepruebaService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaVService;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

@Controller
@RequestMapping("/resultadosPruebasHermeticidad")
public class BandejaResultadosPruebasHermeticidadController {

    private static final Logger LOG = LoggerFactory.getLogger(BandejaResultadosPruebasHermeticidadController.class);
 
    @Inject
    private SolicitudPruebaRepruebaService solicitudPruebaRepruebaService;
 
    @Inject
    private ResultadoPruebaRepruebaService resultadoPruebaRepruebaService;
    
    @Inject
    private ResultadoPruebaPersonalService resultadoPruebaPersonalService;
    
    @Inject
    private UnidadSupervisadaVService unidadSupervisadaVService;  
    
    @Inject
    private ResultadoPruebaDocumentoService resultadoPruebaDocumentoService;
    
    @Inject
    private ResultadoPruebaEquipoCompService resultadoPruebaEquipoCompService;    
    
    @Inject
	private AlmacenaCompartiProdService almacenaCompartiProdService;
 
    @RequestMapping(value = "/listarSolicitudPruebaReprueba", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> listarSolicitudPruebaReprueba(SolicitudPruebaRepruebaFilter filtro, int rows, int page, HttpSession session, HttpServletRequest request) {

        LOG.info("BandejaResultadosPruebasHermeticidadController - listarSolicitudPruebaReprueba - Inicio"); 

        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<SolicitudPruebaRepruebaDTO> listado = solicitudPruebaRepruebaService.listarSolicitudPruebaReprueba(filtro);

            Long contador = (long) listado.size();
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;
            List<SolicitudPruebaRepruebaDTO> listadoPaginado = listado.subList(indiceInicial, indiceFinal > listado.size() ? listado.size() : indiceFinal);
            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }

            retorno.put("total", numeroFilas);
            retorno.put("pagina", page);
            retorno.put("registros", contador);
            retorno.put("filas", listadoPaginado);
            LOG.info("BandejaResultadosPruebasHermeticidadController - listarSolicitudPruebaReprueba - Fin");
        } catch (Exception ex) {
            LOG.error("BandejaResultadosPruebasHermeticidadController - listarSolicitudPruebaReprueba - Ocurrio un error", ex);
        }
        return retorno;
    }
    
    
    //--------------------------------------------------------------------------
    @RequestMapping(value = "/abrirFrmResultadoPruebaHermeticidad", method = RequestMethod.GET)
    public String abrirFrmResultadoPruebaHermeticidad(HttpSession sesion, Model model) {
        LOG.info("BandejaResultadosPruebasHermeticidadController - abrirFrmResultadoPruebaHermeticidad - Inicio");
        try {
            LOG.info("BandejaResultadosPruebasHermeticidadController - abrirFrmResultadoPruebaHermeticidad - Fin");
        } catch (Exception e) {
            LOG.error("BandejaResultadosPruebasHermeticidadController - abrirFrmResultadoPruebaHermeticidad - Ocurrio un error " + e.getMessage());
        }
        return ConstantesWeb.Navegacion.PAGE_FRM_RESULTADO_PRUEBA_HERMETICIDAD;
    }
    
    
    //-------------------------- FIN CARGAR EQUIPO COMPONENTE -----------------------------
    //-------------------------- CONSULTAR RESULTADO PRUEBA REPRUEBA -----------------------------
    @RequestMapping(value = "/consultarResultadoPruebaReprueba", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> consultarResultadoPruebaReprueba(ResultadoPruebaRepruebaFilter filtro) {
        LOG.info("BandejaResultadosPruebasHermeticidadController - consultarResultadoPruebaReprueba - Inicio");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<ResultadoPruebaRepruebaDTO> listado;
            listado = resultadoPruebaRepruebaService.listarResultadoPruebaReprueba(filtro);
            retorno.put("filas", listado);
            LOG.info("BandejaResultadosPruebasHermeticidadController - consultarResultadoPruebaReprueba - Fin");
        } catch (Exception ex) {
            LOG.error("BandejaResultadosPruebasHermeticidadController - consultarResultadoPruebaReprueba - Ocurrio un error", ex);
        }
        return retorno;
    }
    
    
    //-------------------------- FIN CONSULTAR DATOS SOLICITUD PRUEBA REPRUEBA -----------------------------
    //-------------------------- CONSULTAR RESULTADO PERSONAL -----------------------------
    @RequestMapping(value = "/consultarResultadoPersonal", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> consultarResultadoPersonal(ResultadoPruebaPersonalFilter filtro) {
        LOG.info("BandejaResultadosPruebasHermeticidadController - consultarResultadoPersonal - Inicio");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<ResultadoPruebaPersonalDTO> listado;
            listado = resultadoPruebaPersonalService.consultarResultadoPruebaPersonalV(filtro);
            retorno.put("filas", listado);
            LOG.info("BandejaResultadosPruebasHermeticidadController - consultarResultadoPersonal - Fin");
        } catch (Exception ex) {
            LOG.error("BandejaResultadosPruebasHermeticidadController - consultarResultadoPersonal - Ocurrio un error", ex);
        }
        return retorno;
    }    
    
    @RequestMapping(value = "/cargarOperador", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> cargarOperador(UnidadSupervisadaFilter filtro) {
        LOG.info("BandejaResultadosPruebasHermeticidadController - cargarOperador - Inicio");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<UnidadSupervisadaVDTO> listado;
            listado = unidadSupervisadaVService.ListarUnidadSupervisada(filtro);
            retorno.put("filas", listado);
            LOG.info("BandejaResultadosPruebasHermeticidadController - cargarOperador - Fin");
        } catch (Exception ex) {
            LOG.error("BandejaResultadosPruebasHermeticidadController - cargarOperador - Ocurrio un error", ex);
        }
        return retorno;
    }
    
    //-------------------------- CONSULTAR RESULTADO DOCUMENTO -----------------------------
    @RequestMapping(value = "/listarDocumentosArray", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> listarDocumentosArray(ResultadoPruebaDocumentoFilter filtro) {
        LOG.info("BandejaResultadosPruebasHermeticidadController - listarDocumentosArray - Inicio");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<ResultadoPruebaDocumentoVDTO> listado;
            listado = resultadoPruebaDocumentoService.listarResultadoPruebaDocumento(filtro);
            retorno.put("filas", listado);
            LOG.info("BandejaResultadosPruebasHermeticidadController - listarDocumentosArray - Fin");
        } catch (Exception ex) {
            LOG.error("BandejaResultadosPruebasHermeticidadController - listarDocumentosArray - Ocurrio un error", ex);
        }
        return retorno;
    }    
    
    //-------------------------- CONSULTAR RESULTADO EQUIPO COMPONENTE -----------------------------
    @RequestMapping(value = "/consultarResultadoEquipoComp", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> consultarResultadoEquipoComp(ResultadoPruebaEquipoCompFilter filtro) {
        LOG.info("BandejaResultadosPruebasHermeticidadController - consultarResultadoEquipoComp - Inicio");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<ResultadoPruebaEquipoCompDTO> listado;
            listado = resultadoPruebaEquipoCompService.consultarResultadoPruebaEquipoComp(filtro);
            retorno.put("filas", listado);
            LOG.info("BandejaResultadosPruebasHermeticidadController - consultarResultadoEquipoComp - Fin");
        } catch (Exception ex) {
            LOG.error("BandejaResultadosPruebasHermeticidadController - consultarResultadoEquipoComp - Ocurrio un error", ex);
        }
        return retorno;
    }
    
    @RequestMapping(value = "/listarCompartimientosXResultado", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> listarCompartimientosXResultado(AlmacenaCompartiProdFilter filtro, int rows, int page, HttpSession session, HttpServletRequest request) {
        LOG.info("BandejaResultadosPruebasHermeticidadController - listarCompartimientosXResultado - Inicio");

        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<AlmacenaCompartiProdDTO> listado = almacenaCompartiProdService.listarAlmacenaCompartiProd(filtro);

            Long contador = (long) listado.size();
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;
            List<AlmacenaCompartiProdDTO> listadoPaginado = listado.subList(indiceInicial, indiceFinal > listado.size() ? listado.size() : indiceFinal);
            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }

            retorno.put("total", numeroFilas);
            retorno.put("pagina", page);
            retorno.put("registros", contador);
            retorno.put("filas", listadoPaginado);
            LOG.info("BandejaResultadosPruebasHermeticidadController - listarCompartimientosXResultado - Fin");
        } catch (Exception ex) {
            LOG.error("BandejaResultadosPruebasHermeticidadController - listarCompartimientosXResultado - Ocurrio un error", ex);
        }
        return retorno;
    }
}
