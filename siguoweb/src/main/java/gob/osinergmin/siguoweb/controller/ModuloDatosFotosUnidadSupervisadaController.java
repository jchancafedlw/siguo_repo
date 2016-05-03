package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroDocUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.service.DocumentoAdjuntoUnidadSupService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/unidadSupervisada/moduloFotosUnidadSupervisada")
public class ModuloDatosFotosUnidadSupervisadaController {

    private static final Logger log = LoggerFactory.getLogger(ModuloDatosFotosUnidadSupervisadaController.class);

    @Autowired
    private DocumentoAdjuntoUnidadSupService documentoAdjuntoUnidadSupService;

    @Autowired
    private MaestroColumnaService maestroColumnaService;

    @Value("${unidad.supervisada.archivo.tipo.extenciones}")
    private String tipoExtencionesArchivo;

    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 406L;
//	}
	return idUnidadSupervisada;
    }

    @RequestMapping(value = "/findTiposProceso", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> obtenerListadoTiposMoneda() {

	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    List<MaestroColumnaViewDTO> listaTipoCargaFotos = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_PROCESO);
	    map.put("lista", listaTipoCargaFotos);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put("error", e.getMessage());
	}
	return map;
    }

    @RequestMapping(value = "/find", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> list(FiltroDocUnidadSupervisadaViewDTO filtro, int rows,
	    int page, HttpSession session, Model model) {

	Map<String, Object> listaResultado = new HashMap<String, Object>();
	List<DocumentoAdjuntoViewDTO> listaDocumentoAdjunto = new ArrayList<DocumentoAdjuntoViewDTO>();
	List<DocumentoAdjuntoViewDTO> listaDocumentoViewAdjunto = new ArrayList<DocumentoAdjuntoViewDTO>();
	try {
	    log.info("Busqueda list");

	    UnidadSupervisadaDTO unidadDTO = new UnidadSupervisadaDTO();
	    // /////////////////////////////////////////////////////////
	   //session.setAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, new Long(4));
	    // /////////////////////////////////////////////////////////
	    Long idUnidadSupervisada = null;
	    log.info("session unidad supervisada : --> "+getIdUnidadSupervisada(session));
	    if(getIdUnidadSupervisada(session)!=null){
	    	idUnidadSupervisada = getIdUnidadSupervisada(session);
	    	
	    	unidadDTO.setIdUnidadSupervisada(new Long(idUnidadSupervisada));
		    filtro.setIdUnidadSupervisada(unidadDTO.getIdUnidadSupervisada());
		    filtro.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);	   
		    listaDocumentoAdjunto = documentoAdjuntoUnidadSupService.listarDocumentoAdjuntoUnidadesSup(filtro);
		    
		    List<MaestroColumnaViewDTO> listaTipoCargaFotos = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_PROCESO);
		    listaDocumentoViewAdjunto= documentoAdjuntoUnidadSupService.obtenerListaDocumentoAdjunto(listaTipoCargaFotos, listaDocumentoAdjunto);
		    
		    setListDocumentoAdjuntoViewDTO(session, listaDocumentoViewAdjunto);
		    Long contador = new Long(listaDocumentoViewAdjunto.size());
		    int indiceInicial = (page - 1) * rows;
		    int indiceFinal = indiceInicial + rows;

		    List<DocumentoAdjuntoViewDTO> listaDocumentoAdjuntoPaginada = listaDocumentoViewAdjunto
			    .subList(
				    indiceInicial,
				    indiceFinal > listaDocumentoViewAdjunto
					    .size() ? listaDocumentoViewAdjunto
					    .size() : indiceFinal);

		    Long numeroFilas = (contador / rows);
		    if ((contador % rows) > 0) {
			numeroFilas = numeroFilas + 1L;
		    }
		    listaResultado.put("total", numeroFilas);
		    listaResultado.put("pagina", page);
		    listaResultado.put("registros", contador);
		    listaResultado.put("filas", listaDocumentoAdjuntoPaginada);
	    }
	    
	    

	} catch (Exception e) {
	    e.printStackTrace();
	}
	return listaResultado;
    }

    @RequestMapping(value = "/guardarFotosUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> guardarFotosUnidad(DocumentoAdjuntoViewDTO documentoAdjunto, HttpServletRequest request, HttpServletResponse response,
	    Model model, HttpSession sesion) {
	log.info("ModuloFotosUnidadSupervisadaController - unidadSupervisada - guardarFotosUnidad");
	Map<String, Object> map = new HashMap<String, Object>();
	try {

	    UsuarioViewDTO usuarioView = (UsuarioViewDTO) sesion.getAttribute(Constantes.SESION_USUARIO);

	    UnidadSupervisadaDTO unidadDTO = new UnidadSupervisadaDTO();
	    Long idUnidadSupervisada = getIdUnidadSupervisada(sesion);
	    unidadDTO.setIdUnidadSupervisada(new Long(idUnidadSupervisada));
	    documentoAdjunto.setIdUnidadSupervisada(unidadDTO.getIdUnidadSupervisada());
	    documentoAdjunto.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);

	    MaestroColumnaViewDTO maestroColumnaView1 = maestroColumnaService.buscarCodigo(Constantes.DOMINIO_TIPO_FOTO,
		    Constantes.CONSTANTE_DOMINIO_TIPO_FOTO);

	    MaestroColumnaDTO maestroColumna = new MaestroColumnaDTO();
	    maestroColumna.setIdMaestroColumna(maestroColumnaView1.getIdMaestroColumna());
	    documentoAdjunto.setTipoDocumentoCarga(maestroColumna.getIdMaestroColumna());

	    // lista de Archivos
	    List<DocumentoAdjuntoViewDTO> listaArchivos = ((List<DocumentoAdjuntoViewDTO>) request.getSession().getAttribute("listaArchivos"));
	    if (listaArchivos == null) {
		listaArchivos = new ArrayList<DocumentoAdjuntoViewDTO>();
	    }
	    List<File> files = new ArrayList<File>();
	    //int i = 1;
	    for (DocumentoAdjuntoViewDTO a : listaArchivos) {
		documentoAdjunto.setNombreArchivo(a.getNombreArchivo());
		files.add(new File(a.getNombreArchivo()));
		
		   File someFile = new File(a.getNombreArchivo());
		     FileOutputStream fos = new FileOutputStream(someFile);
		     fos.write( a.getRutaAlfresco());
		     fos.flush();
		     fos.close();
	    }
	    documentoAdjuntoUnidadSupService.guardarDocumentoAdjuntoUnidadSup(documentoAdjunto, files.get(0) , usuarioView);

	    map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    e.printStackTrace();
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    map.put("error", "No se puedo guardar la Foto de la Unidad Supervisada");
	}

	return map;

    }

    @RequestMapping(value = "/subirArchivo", method = RequestMethod.POST)
    public void subirArchivo(@RequestParam("archivos[0]") MultipartFile file, HttpServletRequest request, HttpServletResponse response) {
	log.info("ModuloFotosUnidadSupervisadaController -  subirArchivo");

	log.info("subirArchivo " + file.getOriginalFilename().toUpperCase());
	String nombre = file.getOriginalFilename();

	response.setContentType("text/html;charset=utf-8");
	List<DocumentoAdjuntoViewDTO> files = (List<DocumentoAdjuntoViewDTO>) request.getSession().getAttribute("listaArchivos");
	log.info("archivos en sesion: " + files);
	Long ultimoIdArchivo = (long) -1;
	String[] extenciones = tipoExtencionesArchivo.split("\\|");
	

	if (files == null) {
	    files = new ArrayList<DocumentoAdjuntoViewDTO>();
	}
	if (!file.isEmpty()) {
	    try {

		boolean permitida = false;
		int lastIndexOf = nombre.lastIndexOf(".");
		String formato = nombre.substring(lastIndexOf);

		for (int i = 0; i < extenciones.length; i++) {
		    if (formato.equalsIgnoreCase(extenciones[i])) {
			permitida = true;
			break;
		    }
		}

		if (!permitida) {
		    response.getWriter()
			    .write("{\"error\":true,\"mensaje\":\"Formato no Permitido\"}");
		    return;
		}

		DocumentoAdjuntoViewDTO archivoDTO = new DocumentoAdjuntoViewDTO();

		archivoDTO.setNombreArchivo(file.getOriginalFilename().toUpperCase());
		archivoDTO.setRutaAlfresco(file.getBytes());
		files.add(archivoDTO);
		request.getSession().setAttribute("listaArchivos", files);
		response.getWriter()
			.write("{\"error\":false,\"mensaje\":\"Se cargo el archivo\"}");
		return;

	    } catch (Exception e) {
		log.error("Error subiendo archivo", e);
		try {
		    response.getWriter()
			    .write("{\"error\":true,\"mensaje\":\"Error al subir archivo\"}");
		} catch (IOException ex) {
		    log.debug("error al escribir en response", ex);
		    ex.printStackTrace();
		}

		return;
	    }
	} else {
	    try {
		response.getWriter().write(
			"{\"error\":true,\"mensaje\":\"Ingrese un archivo\"}");

	    } catch (IOException ex) {
		log.debug("error al escribir en response", ex);
		ex.printStackTrace();
	    }
	    return;
	}

    }
    
    
    @SuppressWarnings("unused")
    @RequestMapping(value = "/subirArchivoEdit", method = RequestMethod.POST)
    public void subirArchivoEdit(@RequestParam("edt_archivos[0]") MultipartFile file, HttpServletRequest request, HttpServletResponse response)  {
	log.info("ModuloFotosUnidadSupervisadaController -  uploadFotosUnidad");

	log.info("subirArchivo Edit" + file.getOriginalFilename().toUpperCase());
	String nombre = file.getOriginalFilename();

	response.setContentType("text/html;charset=utf-8");
	List<DocumentoAdjuntoViewDTO> files = (List<DocumentoAdjuntoViewDTO>) request.getSession().getAttribute("listaArchivosEdit");
	//log.info("archivos en sesion: " + files);
	Long ultimoIdArchivo = (long) -1;
	String[] extenciones = tipoExtencionesArchivo.split("\\|");
	files = new ArrayList<DocumentoAdjuntoViewDTO>();

	if (nombre == "") {
	   
	    try {
		response.getWriter()
		.write("{\"error\":false,\"mensaje\":\"\"}");
	    } catch (IOException e) {
		e.printStackTrace();
	    }
	    return;
	}
	if (!file.isEmpty()) {
	    try {
		boolean permitida = false;
		int lastIndexOf = nombre.lastIndexOf(".");
		String formato = nombre.substring(lastIndexOf);

		for (int i = 0; i < extenciones.length; i++) {
		    if (formato.equalsIgnoreCase(extenciones[i])) {
			permitida = true;
			break;
		    }
		}

		if (!permitida) {
		    response.getWriter()
			    .write("{\"error\":true,\"mensaje\":\"Formato no Permitido\"}");
		    return;
		}

		DocumentoAdjuntoViewDTO archivoDTO = new DocumentoAdjuntoViewDTO();
		archivoDTO.setNombreArchivo(file.getOriginalFilename().toUpperCase());
		archivoDTO.setRutaAlfresco(file.getBytes());
	
		files.add(archivoDTO);
		request.getSession().setAttribute("listaArchivosEdit", files);
		response.getWriter()
			.write("{\"error\":false,\"mensaje\":\"Se cargo el archivo\"}");
		return;

	    } catch (Exception e) {
		log.error("Error subiendo archivo", e);
		try {
		    response.getWriter()
			    .write("{\"error\":true,\"mensaje\":\"Error al subir archivo\"}");
		} catch (IOException ex) {
		    log.debug("error al escribir en response", ex);
		    ex.printStackTrace();
		}

		return;
	    }
	} 
    }

    @RequestMapping(value = "/mostrar", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> mostrar(Long idDocumentoAdjunto, HttpSession sesion, Model model, final RedirectAttributes redirectAttributes) {

	Map<String, Object> map = new HashMap<String, Object>();
	try {

	    log.info("Busqueda mostrarFotosxUnidadSupervisada");

	    DocumentoAdjuntoViewDTO documentoViewDTO = getDocumentoAdjunto(sesion, idDocumentoAdjunto);

	    // redirectAttributes.addFlashAttribute(Constantes.SESION_DOC_ADJUNTO, documentoViewDTO);
	    map.put("idDocumentoAdjunto", documentoViewDTO.getIdDocumentoAdjunto());
	    map.put("titulo", documentoViewDTO.getTitulo());
	    map.put("nombreArchivo", documentoViewDTO.getNombreArchivo());
	    map.put("nroDocumento", documentoViewDTO.getNroDocumento());
	    map.put("descripcion", documentoViewDTO.getComentario());
	    map.put("fechaCaptura", documentoViewDTO.getFechaCaptura());
	    map.put("idProceso", documentoViewDTO.getTipoProceso());
	    map.put("fotoPrincipal", documentoViewDTO.getFotoPrincipal());
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);

	} catch (Exception e) {
	    e.printStackTrace();
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    @SuppressWarnings("unchecked")
    private List<DocumentoAdjuntoViewDTO> getListDocumentoAdjuntoViewDTO(HttpSession sesion) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - getListDireccionUnidadSupDTOView --");
	return (List<DocumentoAdjuntoViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_DOCUMENTO_ADJUNTO_UNIDAD_SUPERVISADA);
    }

    @SuppressWarnings("unused")
    private void setListDocumentoAdjuntoViewDTO(HttpSession sesion, List<DocumentoAdjuntoViewDTO> listaDdocumentoAdjunto) {
	sesion.setAttribute(Constantes.SESION_LISTA_DOCUMENTO_ADJUNTO_UNIDAD_SUPERVISADA, listaDdocumentoAdjunto);
    }

    private DocumentoAdjuntoViewDTO getDocumentoAdjunto(HttpSession sesion, Long idDocumentoAdjunto) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - getDireccionUnidadSup --");
	DocumentoAdjuntoViewDTO documentoAdjuntoViewDTO = null;
	List<DocumentoAdjuntoViewDTO> listaDocumentoAdjunto = getListDocumentoAdjuntoViewDTO(sesion);
	if (listaDocumentoAdjunto != null) {
	    for (DocumentoAdjuntoViewDTO documentoDTO : listaDocumentoAdjunto) {
		if (documentoDTO.getIdDocumentoAdjunto().equals(idDocumentoAdjunto)) {
		    documentoAdjuntoViewDTO = documentoDTO;
		}
	    }
	}
	return documentoAdjuntoViewDTO;
    }

    @RequestMapping(value = "/eliminarFotoUnidad", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> eliminarFotoUnidad(Long idDocumentoAdjunto, HttpSession sesion, Model model, HttpSession session) {
	log.info("procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - eliminarDireccionUnidad");
	boolean resultado = false;
	Map<String, Object> map = new HashMap<String, Object>();
	try {

	    UsuarioViewDTO usuarioView = (UsuarioViewDTO) sesion.getAttribute(Constantes.SESION_USUARIO);

	    FiltroDocUnidadSupervisadaViewDTO filtro = new FiltroDocUnidadSupervisadaViewDTO();
	    filtro.setIdDocumentoAdjunto(idDocumentoAdjunto);

	    documentoAdjuntoUnidadSupService.eliminarDocumentoAdjuntoUnidadSup(filtro, usuarioView);
	    map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    e.printStackTrace();
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    map.put("error", "No se puedo eliminar la Foto de la Unidad Supervisada");
	}

	return map;
    }

    @RequestMapping(value = "/actualizarFotosUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> actualizarFotosUnidad(DocumentoAdjuntoViewDTO documentoAdjunto, HttpServletRequest request, HttpSession sesion, Model model, HttpSession session) {
	log.info("procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - eliminarDireccionUnidad");
	boolean resultado = false;
	Map<String, Object> map = new HashMap<String, Object>();
	try {

	    UsuarioViewDTO usuarioView = (UsuarioViewDTO) sesion.getAttribute(Constantes.SESION_USUARIO);
	    UnidadSupervisadaDTO unidadDTO = new UnidadSupervisadaDTO();
	    Long idUnidadSupervisada = getIdUnidadSupervisada(sesion);
	    unidadDTO.setIdUnidadSupervisada(new Long(idUnidadSupervisada));
	    documentoAdjunto.setIdUnidadSupervisada(unidadDTO.getIdUnidadSupervisada());

	    MaestroColumnaViewDTO maestroColumnaView1 = maestroColumnaService.buscarCodigo(Constantes.DOMINIO_TIPO_FOTO,
		    Constantes.CONSTANTE_DOMINIO_TIPO_FOTO);

	    MaestroColumnaDTO maestroColumna = new MaestroColumnaDTO();
	    maestroColumna.setIdMaestroColumna(maestroColumnaView1.getIdMaestroColumna());
	    documentoAdjunto.setTipoDocumentoCarga(maestroColumna.getIdMaestroColumna());
	    
	    // lista de Archivos
	    List<DocumentoAdjuntoViewDTO> listaArchivos = ((List<DocumentoAdjuntoViewDTO>) request.getSession().getAttribute("listaArchivosEdit"));
	    File archivo =null;
	    if (listaArchivos == null) {
		listaArchivos = new ArrayList<DocumentoAdjuntoViewDTO>();
		
	    }
	    List<File> files = new ArrayList<File>();
	    int i = 1;
	    for (DocumentoAdjuntoViewDTO a : listaArchivos) {
		documentoAdjunto.setNombreArchivo(a.getNombreArchivo());
		files.add(new File(a.getNombreArchivo()));
		 archivo = files.get(0);
		   File someFile = new File(a.getNombreArchivo());
		     FileOutputStream fos = new FileOutputStream(someFile);
		     fos.write( a.getRutaAlfresco());
		     fos.flush();
		     fos.close();
	    }

	    documentoAdjuntoUnidadSupService.actualizarDocumentoAdjuntoUnidadSup(documentoAdjunto,archivo ,usuarioView);
	    map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    e.printStackTrace();
	    map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
	    map.put("error", "No se puedo actualizar la Foto de la Unidad Supervisada");
	}

	return map;
    }

}
