
package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.DatosTecnicosTransporteService;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.beans.PropertyEditorSupport;
import java.io.File;
import java.io.FileOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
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
import org.springframework.web.multipart.MultipartFile;

@Controller("moduloDatosTecnicosTransporteController")
@RequestMapping("/unidadSupervisada/moduloDatosTecnicosTransporte")
public class ModuloDatosTecnicosTransporteController {

    private static final Logger log = LoggerFactory.getLogger(ModuloDatosTecnicosTransporteController.class);

    @SuppressWarnings("unchecked")
    private List<DetalleUnidadSupervisadaDTO> getListInformeTecnicoTransporte(HttpSession sesion) {
	return (List<DetalleUnidadSupervisadaDTO>) sesion.getAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS);
    }
    	
    private void setListInformeTecnicoTransporte(HttpSession sesion, List<DetalleUnidadSupervisadaDTO> listaInformeTecnicoTransporte) {
	sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, listaInformeTecnicoTransporte);
    }
    
    @Autowired
    private DatosTecnicosTransporteService datosTecnicosTransporteService;

    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 1L;
//	}
	return idUnidadSupervisada;
    }
    
    private DetalleUnidadSupervisadaDTO getInformeTecnicoTransporte(HttpSession sesion, Long idInformeTecnicoTransporte) {
	log.info("-- getInformeTecnicoTransporte --");
	DetalleUnidadSupervisadaDTO informeTecnicoTransporte = new DetalleUnidadSupervisadaDTO();
	List<DetalleUnidadSupervisadaDTO> listaInformeTecnicoTransporte = getListInformeTecnicoTransporte(sesion);
	if (listaInformeTecnicoTransporte != null) {
	    for (DetalleUnidadSupervisadaDTO informeTecnicoTransporteDTO : listaInformeTecnicoTransporte) {
		if (informeTecnicoTransporteDTO.getIdDetalleUnidadSupervisada().equals(idInformeTecnicoTransporte)) {
		    informeTecnicoTransporte = informeTecnicoTransporteDTO;
		}
	    }
	}
	return informeTecnicoTransporte;
    }
    
    private Long getIdActividad(HttpSession sesion) {
	Long idActividad = (Long) sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD);
	return idActividad;
    }
    
    private UsuarioViewDTO getUsuario(HttpSession sesion) {
	UsuarioViewDTO usuarioView = (UsuarioViewDTO) sesion.getAttribute(Constantes.SESION_USUARIO);
	return usuarioView;
    }
    
    @RequestMapping(value = "/obtenerUnidadMedida", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> obtenerUnidadMedida(HttpServletRequest request, HttpSession session, Model model) {
	log.info("ModuloDatosTecnicosTransporteController -- obtenerUnidadMedida");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    Long idActividad = getIdActividad(session);
	    log.info("Id Actividad(Obtener Unidad Medida) : --> "+idActividad);
	    UnidadMedidaViewDTO unidadMedida = datosTecnicosTransporteService.obtenerUnidadMedida(idActividad);
	    map.put("unidadMedida", unidadMedida);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    @RequestMapping(value = "/findInformeTecnicoTransporte", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findInformeTecnico(int rows, int page, String sidx, String sord, HttpSession session) {
	log.info("-- findInformeTecnicoTransporte --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findInformeTecnicoTransporte");
		log.info("buscando polizas con filtros: " + "rows = " + rows
			+ ", " + "page = " + page + ", " + "sidx = " + sidx
			+ ", " + "sord = " + sord);

		List<DetalleUnidadSupervisadaDTO> listaInformeTecnicoTransporte = new ArrayList<DetalleUnidadSupervisadaDTO>();
		Long idUnidadSupervisada = getIdUnidadSupervisada(session);
		Long idActividad = getIdActividad(session);

		if(idUnidadSupervisada != null){
		    listaInformeTecnicoTransporte = datosTecnicosTransporteService.obtenerInformesTecnicos(idUnidadSupervisada, idActividad);    
		}
		setListInformeTecnicoTransporte(session, listaInformeTecnicoTransporte);
		
		Long contador = new Long(listaInformeTecnicoTransporte.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<DetalleUnidadSupervisadaDTO> listaInformeTecnicoTransportePaginada = listaInformeTecnicoTransporte
			.subList(
				indiceInicial,
				indiceFinal > listaInformeTecnicoTransporte
					.size() ? listaInformeTecnicoTransporte
					.size() : indiceFinal);
		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaInformeTecnicoTransportePaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/getInformeTecnicoTransporte", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> getInformeTecnicoTransporte(Long idInformeTecnicoTransporte, HttpSession session) {
	log.info("-- getInformeTecnicoTransporte --");
	Map<String, Object> map = new HashMap<String, Object>();
	/* UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg"); */
	try {
	    DetalleUnidadSupervisadaDTO informeTecnicoTransporte = getInformeTecnicoTransporte(session, idInformeTecnicoTransporte);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	    map.put("informeTecnicoTransporte", informeTecnicoTransporte);

	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/addInformeTecnicoTransporte", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> addInformeTecnicoTransporte(DetalleUnidadSupervisadaDTO informeTecnicoTransporte, HttpServletRequest request, HttpSession sesion,
	    Model model) {
	log.info("-- addInformeTecnicoTransporte --");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    Long idUnidadSupervisada = getIdUnidadSupervisada(sesion);
	    UsuarioViewDTO usuarioView = getUsuario(sesion);
	    informeTecnicoTransporte.setIdUnidadSupervisada(idUnidadSupervisada);
	    datosTecnicosTransporteService.guardarDetalleUnidadSupervisada(informeTecnicoTransporte, usuarioView);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/updateInformeTecnicoTransporte", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> updateInformeTecnicoTransporte(DetalleUnidadSupervisadaDTO informeTecnicoTransporte, HttpServletRequest request, HttpSession sesion,
	    Model model) {
	log.info("-- updateInformeTecnicoTransporte --");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    Long idUnidadSupervisada = getIdUnidadSupervisada(sesion);
	    UsuarioViewDTO usuarioView = getUsuario(sesion);
	    informeTecnicoTransporte.setIdUnidadSupervisada(idUnidadSupervisada);
	    datosTecnicosTransporteService.actualizarDetalleUnidadSupervisada(informeTecnicoTransporte, usuarioView);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/eliminarInformeTecnicoTransporte", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> eliminarInformeTecnicoTransporte(Long idDetalleUnidadSupervisada, HttpServletRequest request, HttpSession sesion, Model model) {
	log.info("-- eliminarInformeTecnicoTransporte --");
	Map<String, Object> map = new HashMap<String, Object>();
	try{
	    datosTecnicosTransporteService.eliminarDetalleUnidadSupervisada(idDetalleUnidadSupervisada);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	}catch(Exception e){
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    private void createFile() {
	try {
	    MultipartFile file = null;
	    
	    File someFile = new File("nombre_archivo");
	    FileOutputStream fos = new FileOutputStream(someFile);
	    fos.write( file.getBytes());
	    fos.flush();
	    fos.close();
	    
//	    File f = File.
	    
//	    InputStream inputStream = file.getInputStream();
//	    BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
//	    StringBuilder sb = new StringBuilder();
//
//	    String line;
//	    while ((line = br.readLine()) != null) {
//		sb.append(line);
//	    }
	    
//	    FileOutputStream stream = new FileOutputStream("archivo");
//	    stream.write(file.getBytes());
	    
//	    byte data[] = file.getBytes();
//
//	    try (OutputStream out = new BufferedOutputStream(Files.newOutputStream(CREATE, APPEND))) {
//	        out.write(data, 0, data.length);
//	    } catch (IOException x) {
//	        System.err.println(x);
//	    }
	} catch (Exception e) {
	    e.printStackTrace();
	}

    }

}
