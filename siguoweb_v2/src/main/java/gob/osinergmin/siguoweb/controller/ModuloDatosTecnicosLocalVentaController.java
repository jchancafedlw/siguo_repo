package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.MarcaViewDTO;
import gob.osinergmin.siguoweb.dto.PlantaEnvasadoraViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductosDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.DatosTecnicosLocalService;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.bouncycastle.jce.provider.JCEBlockCipher.SEED;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.theme.SessionThemeResolver;

@Controller
@RequestMapping("/unidadSupervisada/moduloDatosTecnicoLocalVenta")
public class ModuloDatosTecnicosLocalVentaController {

    private static final Logger log = LoggerFactory.getLogger(ModuloDatosTecnicosLocalVentaController.class);

    @Inject
    private DatosTecnicosLocalService datosTecnicosLocalService;
    
    /**
     * Devuelve la lista de certificados de conformidad de la empresa supervisada de sesion
     * @param sesion Sesion Http
     * @return Lista de CertificadoConformidadDTO en sesion
     */
    @SuppressWarnings("unchecked")
    private List<CertificadoConformidadViewDTO> getListCertificadoConformidad(HttpSession sesion) {
	return (List<CertificadoConformidadViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD);
    }

    /**
     * Setea la lista de informes tecnicos en sesion
     * @param sesion
     * @param listaEmpresas
     */
    private void setListCertificadoConformidad(HttpSession sesion, List<CertificadoConformidadViewDTO> listaCertificadosConformidad) {
	sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificadosConformidad);
    }
    
    private CertificadoConformidadViewDTO getCertificadoConformidad(HttpSession sesion, Long idCertificadoConformidad) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosTecnicosLocalVentaController - getCertificadoConformidad --");
	CertificadoConformidadViewDTO certificadoConformidad = new CertificadoConformidadViewDTO();
	List<CertificadoConformidadViewDTO> listaCertificadoConformidad = getListCertificadoConformidad(sesion);
	if (listaCertificadoConformidad != null) {
	    for (CertificadoConformidadViewDTO certificadoConformidadViewDTO : listaCertificadoConformidad) {
		if (certificadoConformidadViewDTO.getIdCertificadoConformidad().equals(idCertificadoConformidad)) {
		    certificadoConformidad = certificadoConformidadViewDTO;
		}
	    }
	}
	return certificadoConformidad;
    }
    
    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 1L;
//	}
	return idUnidadSupervisada;
    }
    
    private UsuarioViewDTO getUsuario(HttpSession sesion) {
	UsuarioViewDTO usuarioView = (UsuarioViewDTO) sesion.getAttribute(Constantes.SESION_USUARIO);
	return usuarioView;
    }

    @RequestMapping(value = "/obtenerProductos", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> obtenerProductos(HttpServletRequest request, HttpSession session, Model model) {
	log.info("ModuloDatosTecnicosLocalVentaController -- obtenerProductos");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    Long idActividad = (Long) session.getAttribute(Constantes.SESION_ID_ACTIVIDAD);
	    List<ProductoViewDTO> listaProductoView = datosTecnicosLocalService.obtenerProductos(idActividad);
	    UnidadMedidaViewDTO unidadMedida = datosTecnicosLocalService.obtenerUnidadMedida(idActividad);
	    map.put("productos", listaProductoView);
	    map.put("unidadMedida", unidadMedida);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/obtenerProductosUnidadSupervidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> obtenerProductosUnidadSupervidad(HttpServletRequest request, HttpSession session, Model model) {
	log.info("ModuloDatosTecnicosLocalVentaController -- obtenerProductosUnidad");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	    log.info("-- idUnidadSupervisada = "+idUnidadSupervisada);
	    List<ProductoUnidadSupervisadaDTO> listaProductoUnidadSupervisada = datosTecnicosLocalService.getListaProductoUnidadSupervisada(idUnidadSupervisada);
	    DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO = datosTecnicosLocalService.getDetalleUnidadSupervisadaDTO(idUnidadSupervisada);
	    if(detalleUnidadSupervisadaDTO != null){
		map.put("cantidad", detalleUnidadSupervisadaDTO.getCapacidad());
	    }
	    map.put("productosUnidadSupervisada", listaProductoUnidadSupervisada);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    @RequestMapping(value = "/guardarProductos", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> guardarProductos(ProductosDTO productos, BigInteger capacidad, Long idUnidadMedida, HttpServletRequest request, HttpSession session, Model model) {
	log.info("ModuloDatosTecnicosLocalVentaController -- findCertificados");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	    UsuarioViewDTO usuarioView = getUsuario(session);
	    List<ProductoViewDTO> listaProductos = productos.getProductos();
	    datosTecnicosLocalService.guardarDatosTecnicosLocal(listaProductos, capacidad, idUnidadMedida, idUnidadSupervisada, usuarioView);
//	    if(capacidad != null){
//		DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO = new DetalleUnidadSupervisadaDTO();
//		detalleUnidadSupervisadaDTO.setIdUnidadSupervisada(idUnidadSupervisada);
//		detalleUnidadSupervisadaDTO.setCapacidad(capacidad);
//		detalleUnidadSupervisadaDTO.setIdUnidadMedida(idUnidadMedida);
//		datosTecnicosLocalService.guardarDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO, usuarioView);
//	    }
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/findPlantasEnvasadoras", method = RequestMethod.GET)
    public @ResponseBody
    List<PlantaEnvasadoraViewDTO> findPlantasEnvasadoras(String term, HttpServletRequest request, HttpSession sesion, Model model) {
	log.info("ModuloDatosTecnicosLocalVentaController -- findPlantasEnvasadoras");
	List<PlantaEnvasadoraViewDTO> listaPlantaEnvasadoras = new ArrayList<PlantaEnvasadoraViewDTO>();
	listaPlantaEnvasadoras = datosTecnicosLocalService.obtenerPlantasEnvasadoras(term.toUpperCase());
	return listaPlantaEnvasadoras;
    }
    
    @RequestMapping(value = "/obtenerMarcar", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> obtenerMarcar(Long idPlantaEnvasadora, HttpServletRequest request, HttpSession sesion, Model model) {
	log.info("ModuloDatosTecnicosLocalVentaController -- findPobtenerMarcarlantasEnvasadoras");
	Map<String, Object> map = new HashMap<String, Object>();
	MarcaViewDTO marcaView = new MarcaViewDTO();
	try {
	    marcaView = datosTecnicosLocalService.obtenerMarcar(idPlantaEnvasadora);
	    map.put("marca", marcaView);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/crearCertificado", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearCertificado(CertificadoConformidadViewDTO certificado, HttpServletRequest request, HttpSession session, Model model) {
	log.info("ModuloDatosTecnicosLocalVentaController -- crearCertificado");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    UsuarioViewDTO usuarioView = getUsuario(session);
	    Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	    certificado.setIdUnidadSupervisada(idUnidadSupervisada);
	    certificado.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
	    datosTecnicosLocalService.guardarCertificadoConformidad(certificado, usuarioView);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    
    
    @RequestMapping(value = "/findCertificados", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findCertificados(int rows, int page, String sidx, String sord, HttpSession session) {
	log.info("ModuloDatosTecnicosLocalVentaController -- findCertificados");
	Map<String, Object> map = new HashMap<String, Object>();
	List<CertificadoConformidadViewDTO> listaCertificados = new ArrayList<CertificadoConformidadViewDTO>();
	/* UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg"); */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findCertificados");
		log.debug("buscando certificados con filtros: " +
			"rows = " + rows + ", " +
			"page = " + page + ", " +
			"sidx = " + sidx + ", " +
			"sord = " + sord);
		Long idUnidadSupervisada = getIdUnidadSupervisada(session);
		if(idUnidadSupervisada != null){
		    listaCertificados = datosTecnicosLocalService.obtenerCertificadoConformidad(idUnidadSupervisada);    
		}
		setListCertificadoConformidad(session, listaCertificados);
		Long contador = new Long(listaCertificados.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<CertificadoConformidadViewDTO> listaCertificadosPaginada = listaCertificados.subList(indiceInicial, indiceFinal > listaCertificados
			.size() ? listaCertificados.size() : indiceFinal);
		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaCertificadosPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }
    
    @RequestMapping(value = "/findCertificado", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findCertificado(Long idCertificadoConformidad, HttpSession session) {
	log.info("ModuloDatosTecnicosLocalVentaController -- findCertificado");
	Map<String, Object> map = new HashMap<String, Object>();
	/* UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg"); */
	try {
	    CertificadoConformidadViewDTO certificado = getCertificadoConformidad(session, idCertificadoConformidad);
	    MarcaViewDTO marcaView = datosTecnicosLocalService.obtenerMarcar(certificado.getIdPlanta());
	    PlantaEnvasadoraViewDTO plantaEnvasadora = datosTecnicosLocalService.obtenerPlantaEnvasadora(certificado.getIdPlanta());
	    certificado.setSignoPlanta(marcaView.getSigno());
	    certificado.setColorPlanta(marcaView.getColor());
	    certificado.setNombrePlanta(plantaEnvasadora.getRazonSocial());
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	    map.put("certificado", certificado);

	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/editarCertificado", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarCertificado(CertificadoConformidadViewDTO certificado, HttpServletRequest request, HttpSession session, Model model) {
	log.info("ModuloDatosTecnicosLocalVentaController -- editarCertificado");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    UsuarioViewDTO usuarioView = getUsuario(session);
	    Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	    certificado.setIdUnidadSupervisada(idUnidadSupervisada);
	    datosTecnicosLocalService.actualizarCertificadoConformidad(certificado, usuarioView);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);

	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/eliminarCertificado", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> eliminarCertificado(Long idCertificadoConformidad, HttpServletRequest request, HttpSession sesion, Model model) {
	log.info("ModuloDatosTecnicosLocalVentaController -- eliminarCertificado");
	Map<String, Object> map = new HashMap<String, Object>();
	try{
	    datosTecnicosLocalService.eliminarCertificadoConformidad(idCertificadoConformidad);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	}catch(Exception e){
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////

}
