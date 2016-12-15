/**
* Resumen
* Objeto			: AlmacenamientoProcesosTanquesController.java
* Descripción		: Objeto Controller para el manejo del mantenimiento de Tanques.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernan Torres Saenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.CertificadoTanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.in.GuardarDocumentoAdjuntoInRO;
import gob.osinergmin.mdicommon.domain.out.GuardarDocumentoAdjuntoOutRO;
import gob.osinergmin.mdicommon.domain.ui.CertificadoTanqueFilter;
import gob.osinergmin.mdicommon.domain.ui.TanqueFilter;
import gob.osinergmin.siguoweb.service.DocumentoAdjuntoNeg;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.TanqueService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import java.beans.PropertyEditorSupport;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Inet4Address;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.InputStream;

import org.apache.cxf.helpers.IOUtils;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.text.ParseException;

@Controller
@RequestMapping("/tanque")
public class AlmacenamientoProcesosTanquesController {

	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoProcesosTanquesController.class);	
	@Value("${archivo.tipo.extensiones.siguo}")
	private String tipoExtensiones; 
    
    @Autowired
    private TanqueService tanqueService;
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
    private UnidadMedidaService unidadMedidaServiceNeg;
    
    @Inject
    private DocumentoAdjuntoNeg documentoServiceNeg;
    
    String mensajeError="";
    
    @RequestMapping(value = "/abrirTanque", method = RequestMethod.GET)
	public String abrirTanque(Long idUnidadSupervisada, Model model, HttpSession sesion,HttpServletRequest request) {
		//cambiar el usuario
		sesion.setAttribute(Constantes.SESION_USUARIO, Constantes.getUsuario(request));				
		log.info("procesando GET para RequestMapping /abrirTanque");
						
		try {
			model.addAttribute("idUnidadSupervisada", idUnidadSupervisada);
			
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_TANQUE;
	}
    
    @RequestMapping(value = "/abrirMantenimientoTanques", method = RequestMethod.POST)
    public String abrirMantenimientoTanques (String accion, TanqueDTO tanque, HttpSession sesion, Model model ) throws UnidadMedidaException {	
        log.info("abrirMantenimientoTanques");
        
        model.addAttribute("accionMantenimiento", accion);
        
        // Unidades de Medida x Defecto Tanque
    	List<UnidadMedidaDTO> listaUnidadesTanque = unidadMedidaServiceNeg.listarUnidadPorIdentificador(Constantes.UNIDADES_MEDIDA_TANQUES);
    	if(listaUnidadesTanque!=null && listaUnidadesTanque.size()>0){
	    	for(UnidadMedidaDTO unidad : listaUnidadesTanque){
	    		if(unidad.getNombreCorto().equals("mm")){
	    			model.addAttribute("idUMEspesorCuerpo", unidad.getIdUnidadMedida());
	    			model.addAttribute("idUMEspesorTapa", unidad.getIdUnidadMedida());
	    			
	    			model.addAttribute("idUMLongitudCilindro", unidad.getIdUnidadMedida());
	    			model.addAttribute("idUMLongitudTotal", unidad.getIdUnidadMedida());
	    			
	    			model.addAttribute("idUMDiametroInterior", unidad.getIdUnidadMedida());
	    			model.addAttribute("idUMDiametroExterior", unidad.getIdUnidadMedida());
	    		}
	    		
	    		if(unidad.getNombreCorto().equals("%")){
	    			model.addAttribute("idUMPruebaRadiografica", unidad.getIdUnidadMedida());
	    		}
	    		
	    		if(unidad.getNombreCorto().equals("PSI")){
	    			model.addAttribute("idUMPresionDisenio", unidad.getIdUnidadMedida());
	    			model.addAttribute("idUMPresionPrueba", unidad.getIdUnidadMedida());
	    		}
	    		
	    		if(unidad.getNombreCorto().equals("gal.")){
	    			model.addAttribute("idUMCapacidadNominal", unidad.getIdUnidadMedida());
	    		}
	    	}
    	}
    	
        // Tipo de Certificados
        List<MaestroColumnaDTO> listaTipoCertificado=maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CERTIFICADO_TANQUE,Constantes.APPLICACION);
        if(listaTipoCertificado!=null && listaTipoCertificado.size()>0)
        	sesion.setAttribute(Constantes.DOMINIO_TIPO_CERTIFICADO_TANQUE, listaTipoCertificado);	
		
        if(accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
        	model.addAttribute("tanque", tanque);
        }
        
        if(accion.equals(Constantes.ACCION_NUEVO)){
        	model.addAttribute("tipoTanqueInicial", Constantes.TIPO_TANQUE_INICIAL);
        	model.addAttribute("tipoInstalacionInicial", Constantes.TIPO_INSTALACION_INICIAL);
        }
        
        // Cargar combos
        model.addAttribute("listadoTipoTanque", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_TANQUE,Constantes.APPLICACION));
        
        model.addAttribute("listadoTipoInstalacion", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_INSTALACION, Constantes.APPLICACION));
        
        return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_TANQUE;
    }
    
    @RequestMapping(value = "/findTanques", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findTanques(Long idUnidadSupervisada, int rows, int page, HttpSession session,HttpServletRequest request) {
    	log.info("-- findTanques --");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			log.info("procesando GET para RequestMapping de /findTanques");
			
			List<TanqueDTO> listaTanques = new ArrayList<TanqueDTO>();
			
			if(idUnidadSupervisada != null){
				TanqueFilter tanqueDTO = new TanqueFilter();
				tanqueDTO.setIdUnidadSupervisada(new UnidadSupervisadaDTO());
				tanqueDTO.getIdUnidadSupervisada().setIdUnidadSupervisada(idUnidadSupervisada);
				listaTanques = tanqueService.listarTanques(tanqueDTO);    
			}
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaTanques.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<TanqueDTO> listaTanquePaginada = listaTanques.subList(indiceInicial > listaTanques.size() ? listaTanques.size() : indiceInicial, indiceFinal > listaTanques.size() ? listaTanques.size() : indiceFinal);
			
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaTanquePaginada);

		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/guardarTanque", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarTanque(String accion, TanqueDTO tanque, HttpServletRequest request, HttpSession session, Model model){
        log.info("procesando guardarTanque");
        Map<String, Object> salida = new HashMap<String, Object>();
        
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	
            tanque.setSerie(tanque.getSerie().toUpperCase());
        	tanque.setMaterialCuerpo(tanque.getMaterialCuerpo().toUpperCase());
        	tanque.setMaterialTapas(tanque.getMaterialTapas().toUpperCase());
        	
            if(accion.equals(Constantes.ACCION_MODIFICAR)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
            	
        		salida=tanqueService.actualizarTanque(tanque, usuarioDTO);
            }else if(accion.equals(Constantes.ACCION_NUEVO)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
            	
            	TanqueFilter filtro=new TanqueFilter();
            	filtro.setIdUnidadSupervisada(tanque.getIdUnidadSupervisada());
            	List<TanqueDTO> tanqueList=tanqueService.listarTanques(filtro);
            	if(tanqueList!=null){
            		tanque.setNumeroTanque(new Long(tanqueList.size()+1));
            	} else {
            		tanque.setNumeroTanque(1L);
            	}
            	
            	tanque.setEstado(Constantes.CONSTANTE_ACTIVO);
            	salida=tanqueService.guardarTanque(tanque, usuarioDTO);
            }
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarTanque,",e);
        }
        return salida;
    }
    
    @RequestMapping(value = "/eliminarTanque", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarTanque(Long idTanque, boolean eliminarCertificado, HttpServletRequest request){
        log.info("procesando eliminarTanque");
        Map<String,Object> retorno = new HashMap<String,Object>();
        try{
        	TanqueDTO tanque = new TanqueDTO();
        	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            // Verifica existencia de Certificados.
            CertificadoTanqueFilter certificadoTanque = new CertificadoTanqueFilter();
            
            certificadoTanque.setIdTanque(idTanque);
            List<CertificadoTanqueDTO> listaCertificadosTanque = tanqueService.listarCertificadosTanque(certificadoTanque);   
			
            if(listaCertificadosTanque!=null && listaCertificadosTanque.size()>0 && !eliminarCertificado){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_CERTIFICADO);
            }else{
	            
	            tanque = tanqueService.eliminarTanque(idTanque, Constantes.CONSTANTE_INACTIVO, usuarioDTO,eliminarCertificado);
	        	if(tanque!=null){
	        		retorno.put("Tanque",tanque);
	            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
	        	}else{
	        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
	        	}
	        	
            }
        }catch(Exception ex){
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error en eliminarTanque: "+ex.getMessage());
        }
        return retorno;
    }
    
    @RequestMapping(value = "/abrirMantenimientoCertificadosTanque", method = RequestMethod.POST)
    public String abrirMantenimientoCertificadosTanque (String accion, String tipoCertificado, CertificadoTanqueDTO certificadoTanqueDTO, HttpSession sesion, Model model ) throws UnidadMedidaException {	
        log.info("abrirMantenimientoCertificadosTanque");
        
        log.info("-------->"+certificadoTanqueDTO.getFechaEmision());
        
        // Unidades de Medida x Defecto Certificado
    	List<UnidadMedidaDTO> listaUnidadesCertificado = unidadMedidaServiceNeg.listarUnidadPorIdentificador(Constantes.UNIDADES_MEDIDA_CERTIFICADOS);
    	if(listaUnidadesCertificado!=null && listaUnidadesCertificado.size()>0)
    		model.addAttribute("idUMVidaUtil", listaUnidadesCertificado.get(0).getIdUnidadMedida());
        
        tipoCertificado=tipoCertificado.replace(" ","");
        model.addAttribute("tipoCertificadoTanque",tipoCertificado);
        model.addAttribute("accionCertificado", accion);
        
        if(accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
        	
        	model.addAttribute("certificado", certificadoTanqueDTO);
        }
        
        // Cargar combos
        if(tipoCertificado.equals(Constantes.DOMINIO_TIPO_CERTIFICADO_CONFORMIDAD))
        	model.addAttribute("listadoEntidadCertificadora", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_ENTIDAD_CERTIFICADORA_CONFORMIDAD,Constantes.APPLICACION));
        else if(tipoCertificado.equals(Constantes.DOMINIO_TIPO_CERTIFICADO_INSPECCION))
        	model.addAttribute("listadoEntidadCertificadora", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_ENTIDAD_CERTIFICADORA_INSPECCION,Constantes.APPLICACION));
        
        return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_CERTIFICADO_TANQUE;
    }
    
    @RequestMapping(value = "/findCertificadosTanque", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findCertificadosTanque(Long idTanque, String codigoCertificado, int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	log.info("-- findCertificadosTanque --");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			
			log.info("procesando GET para RequestMapping de /findCertificadosTanque");
			Long idTipoCertificado=0L;
			List<MaestroColumnaDTO> tipoCertificados=(List<MaestroColumnaDTO>)sesion.getAttribute(Constantes.DOMINIO_TIPO_CERTIFICADO_TANQUE);
			if(tipoCertificados!=null){
				for(MaestroColumnaDTO maestro : tipoCertificados){
					if(maestro.getCodigo().equals(codigoCertificado)){
						idTipoCertificado=maestro.getIdMaestroColumna();
						break;
	        		}
				}
			}
			
			List<CertificadoTanqueDTO> listaCertificadosTanque = new ArrayList<CertificadoTanqueDTO>();
			
			if(idTanque != null){
				CertificadoTanqueFilter certificadoTanque = new CertificadoTanqueFilter();
				certificadoTanque.setIdTanque(idTanque);
				certificadoTanque.setIdTipoCertificadoTanque(idTipoCertificado);
				listaCertificadosTanque = tanqueService.listarCertificadosTanque(certificadoTanque);    
			}
			
			// Número de Certificados Conformidad 1 solo
			if(codigoCertificado.equals(Constantes.CODIGO_CERTIFICADO_TANQUE_CONFORMIDAD) && 
					listaCertificadosTanque!=null && listaCertificadosTanque.size()>=1){
				int n=0;
				for(CertificadoTanqueDTO certificado:listaCertificadosTanque){
					if(n==0){
						certificado.setEstadoVigencia(Constantes.ESTADO_VIGENTE);
						n++;
					}else{
						certificado.setEstadoVigencia(Constantes.ESTADO_NO_VIGENTE);
					}
				}
				
			}
			
			if(codigoCertificado.equals(Constantes.CODIGO_CERTIFICADO_TANQUE_INSPECCION) && 
					listaCertificadosTanque!=null && listaCertificadosTanque.size()>=1){
				int n=0;
				for(CertificadoTanqueDTO certificado:listaCertificadosTanque){
					if(n==0){
						certificado.setEstadoVigencia(Constantes.ESTADO_VIGENTE);
						n++;
					}else{
						certificado.setEstadoVigencia(Constantes.ESTADO_NO_VIGENTE);
					}
				}
			}
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaCertificadosTanque.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<CertificadoTanqueDTO> listaCertificadosTanquePaginada = listaCertificadosTanque.subList(indiceInicial > listaCertificadosTanque.size() ? listaCertificadosTanque.size() : indiceInicial, indiceFinal > listaCertificadosTanque.size() ? listaCertificadosTanque.size() : indiceFinal);
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaCertificadosTanquePaginada);

		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/guardarCertificadoTanque", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarCertificadoTanque(String accion, String tipoCertificado, CertificadoTanqueDTO certificadoTanque, HttpServletRequest request, HttpSession sesion, Model model){
        log.info("procesando guardarCertificadoTanque");
        Map<String, Object> salida = new HashMap<String, Object>();
        
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	
            certificadoTanque.setNumeroCertificado(certificadoTanque.getNumeroCertificado().toUpperCase());
        	            
            // Inicio - Validacion y envio al Alfresco :  Documento Adjunto.
            GuardarDocumentoAdjuntoOutRO outFileAlfresco=null;
            log.info("-->SI se sube archivo alfresco");
            DocumentoAdjuntoDTO documentoAdjunto = (DocumentoAdjuntoDTO) request.getSession().getAttribute("documentoAdjuntoCertificado");
            log.info("Documento sesion-->"+documentoAdjunto);
            if (documentoAdjunto != null) {
            	
            	//Si no se cargo Documento Adjunto.
            	if(accion.equals(Constantes.ACCION_MODIFICAR)){
                	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
            		salida=tanqueService.actualizarCertificado(certificadoTanque, usuarioDTO, tipoCertificado);
                }            	
            	
                DocumentoAdjuntoDTO documento =new DocumentoAdjuntoDTO(); 
                //genera nombre alfresco=rutaAlfrescoBD
                int lastIndexOf = documentoAdjunto.getNombreArchivo().lastIndexOf(".");
                //String formato = documentoAdjunto.getNombreArchivo().substring(lastIndexOf);
                
                Date today = new Date();
				
                SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("ddMMyyyyhhmmss");
	    		String prefix = DATE_FORMAT.format(today);
	    		String nombre=documentoAdjunto.getNombreArchivo().replace(" ", "_");
	    		String rutaAlfrescoBD="SIGUO"+prefix+"_"+nombre.replace("Ñ", "NH");
	    		
                File someFile = new File(rutaAlfrescoBD);
                FileOutputStream fos = new FileOutputStream(someFile);
                fos.write(documentoAdjunto.getRutaAlfrescoTmp());
                fos.flush();
                fos.close();
                
                documento.setNombreArchivo(documentoAdjunto.getNombreArchivo());   
                documento.setAplicacionSpace(Constantes.APPLICACION_SPACE_SIGUO);
                
                outFileAlfresco=documentoServiceNeg.enviarDatosAlfresco(documento, someFile);
                if (outFileAlfresco!=null && outFileAlfresco.getMensaje().equalsIgnoreCase("ok")){
                	//Si se enviarDatosAlfresco con exito
                    if(accion.equals(Constantes.ACCION_NUEVO)){
                    	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
                    	certificadoTanque.setEstado(Constantes.CONSTANTE_ACTIVO);
                    	
                    	List<MaestroColumnaDTO> listaTipos=(List<MaestroColumnaDTO>)sesion.getAttribute(Constantes.DOMINIO_TIPO_CERTIFICADO_TANQUE);
                    	if(listaTipos != null && listaTipos.size()>0){
                    		for(MaestroColumnaDTO maestro : listaTipos){
                        		if(maestro.getCodigo().equals(tipoCertificado)){
                        			certificadoTanque.setIdTipoCertificadoTanque(maestro.getIdMaestroColumna());
                        		}
                        	}
                    	}
                    	
                    	salida=tanqueService.guardarCertificado(certificadoTanque, usuarioDTO, tipoCertificado);
                    }
                	
                	GuardarDocumentoAdjuntoOutRO saveDoc=null;
                	GuardarDocumentoAdjuntoInRO registrarDocumento=new GuardarDocumentoAdjuntoInRO();
                    documento.setRutaAlfresco(rutaAlfrescoBD);
                    documento.setIdDocumentoAdjunto(null);
                    documento.setEstado(Constantes.CONSTANTE_ACTIVO);
                    documento.setIdCertificadoTanque(((CertificadoTanqueDTO) salida.get("CertificadoTanque")).getIdCertificadoTanque());
                    registrarDocumento.setDocumentoAdjunto(documento);
                    registrarDocumento.setUsuario(usuarioDTO);
                    if(certificadoTanque.getIdDocumentoAdjunto().getIdDocumentoAdjunto()!=null){
                    	registrarDocumento.getDocumentoAdjunto().setIdDocumentoAdjunto(certificadoTanque.getIdDocumentoAdjunto().getIdDocumentoAdjunto());
                    	saveDoc =documentoServiceNeg.actualizarDocumentoAdjunto(registrarDocumento);
                    }else{
                    	saveDoc =documentoServiceNeg.registrarDocumentoAdjunto(registrarDocumento);
                    }
                    
                    
                    if(saveDoc.getCodigoResultado()!=BaseConstantesOutBean.ERROR){
                    	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
                    	salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CARGAR_DOCUMENTO);
                    	request.getSession().removeAttribute("documentoAdjuntoCertificado");
                    }else{
                    	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                    	salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CARGAR_DOCUMENTO);
                    }
                }else{
                	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);  
                	salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CARGAR_DOCUMENTO);
                    //request.getSession().removeAttribute("documentoAdjuntoCertificado");
                }
            } else {
            	//Si no se cargo Documento Adjunto.
            	if(accion.equals(Constantes.ACCION_MODIFICAR)){
                	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
            		salida=tanqueService.actualizarCertificado(certificadoTanque, usuarioDTO, tipoCertificado);
                }
                            
                if(accion.equals(Constantes.ACCION_NUEVO)){
                	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
                	certificadoTanque.setEstado(Constantes.CONSTANTE_ACTIVO);
                	
                	List<MaestroColumnaDTO> listaTipos=(List<MaestroColumnaDTO>)sesion.getAttribute(Constantes.DOMINIO_TIPO_CERTIFICADO_TANQUE);
                	if(listaTipos != null && listaTipos.size()>0){
                		for(MaestroColumnaDTO maestro : listaTipos){
                    		if(maestro.getCodigo().equals(tipoCertificado)){
                    			certificadoTanque.setIdTipoCertificadoTanque(maestro.getIdMaestroColumna());
                    		}
                    	}
                	}
                	
                	salida=tanqueService.guardarCertificado(certificadoTanque, usuarioDTO, tipoCertificado);
                }
            }
            // Fin - Validacion y envio al Alfresco :  Documento Adjunto.
            
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarCertificadoTanque,",e);
        }
        return salida;
    }
    
    @RequestMapping(value = "/eliminarCertificadoTanque", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarCertificadoTanque(Long idCertificadoTanque,HttpServletRequest request){
        log.info("procesando eliminarCertificadoTanque");
        Map<String,Object> retorno = new HashMap<String,Object>();
        try{
        	CertificadoTanqueDTO certificadoTanque = new CertificadoTanqueDTO();
        	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            certificadoTanque = tanqueService.eliminarCertificado(idCertificadoTanque, Constantes.CONSTANTE_INACTIVO, usuarioDTO);
        	if(certificadoTanque!=null){
        		retorno.put("certificado",certificadoTanque);
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        	}else{
        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
        	}
            
        }catch(Exception ex){
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error en eliminarCertificadoTanque: "+ex.getMessage());
        }
        return retorno;
    }
    
    @RequestMapping(value="/descargaArchivoAlfresco",method= {RequestMethod.GET,RequestMethod.POST})
    public void descargaArchivoAlfresco( DocumentoAdjuntoDTO filtro, HttpServletResponse response) {
        log.info("procesando descargaArchivoAlfresco--->"+filtro.getNombreArchivo());        
        log.info("procesando descargaArchivoAlfresco--->"+filtro.getRutaAlfresco());        
        InputStream is =documentoServiceNeg.descargarDatosAlfresco(filtro);
        
        try {        	
    		 if(is==null){
    	        response.getWriter()
    			.write("ERROR: AL DESCARGAR ARCHIVO..!!");
    		    return;
    		 }       	
        	String nombreFichero = filtro.getNombreArchivo();        	
            response.setHeader("Content-Disposition", "attachment; filename=\""
                        + nombreFichero+ "\"");
            IOUtils.copy(is, response.getOutputStream());
            response.flushBuffer();

        }catch (Exception ex) {
            log.info("--->"+ex.getMessage());
            log.info("Error writing file to output stream. Filename was '" + filtro.getNombreArchivo() + "'");
            throw new RuntimeException("IOError writing file to output stream");
        }
    }
    
    public boolean validaFormatoPermitido(String[] extenciones, String nombre){
        boolean permitida = false;
        int lastIndexOf = nombre.lastIndexOf(".");
        String formato = nombre.substring(lastIndexOf);

        for (int i = 0; i < extenciones.length; i++) {
            if (formato.equalsIgnoreCase(extenciones[i])) {
                permitida = true;
                break;
            }
        }
        return permitida;
    }
    
    @RequestMapping(value = "/subirDocumentoCertificado", method = RequestMethod.POST)
    public void subirDocumentoCertificado (@RequestParam("archivos[0]") MultipartFile file, String nombreArchivo,HttpServletRequest request, HttpServletResponse response, HttpSession session) throws IOException {	
		log.info("subirArchivoBaseLegal");
		log.info("nombre = " + file.getOriginalFilename().toUpperCase());
		
		Map<String,Object> retorno = new HashMap<String,Object>();
	
		request.getSession().removeAttribute("documentoAdjuntoCertificado");
        
        response.setContentType("text/html;charset=utf-8");
        try {
            log.info("formatos permitidos: "+tipoExtensiones);
            log.info("tamaño file="+file.getSize());
            String[] extensiones = tipoExtensiones.split("\\|");
            String strExtensiones = "";
            for (int i = 0; i < extensiones.length; i++) {
            	strExtensiones += extensiones[i] + ", ";
            }
            if(!strExtensiones.isEmpty()){
            	strExtensiones = strExtensiones.substring(0,strExtensiones.length()-2);
            }
            if(file.getOriginalFilename().toUpperCase().equals(nombreArchivo)){            	
            	response.getWriter().write("{\"error\":true,\"mensaje\":\"Se debe subir documentos con nombre diferente al actual. \"}");
            	return;
            }
            if (!validaFormatoPermitido(extensiones,file.getOriginalFilename())) {            	
                response.getWriter().write("{\"error\":\"true\",\"mensaje\":\"Formato no permitido. ( Extenciones permitidas: "+strExtensiones+") \"}");
                return;
            } else if(file.getSize()>new Long(Constantes.CAPACIDAD_ARCHIVO_CERTIFICADO_BYTE)){
                response.getWriter().write("{\"error\":true,\"mensaje\":\"Tamaño maximo permitido " + Constantes.CAPACIDAD_ARCHIVO_CERTIFICADO_MB + ".\"}");
                return;
            } else{
	            
	            DocumentoAdjuntoDTO archivoDTO = new DocumentoAdjuntoDTO();
	            archivoDTO.setNombreArchivo(file.getOriginalFilename().toUpperCase());
	            archivoDTO.setRutaAlfrescoTmp(file.getBytes());
	            
	            request.getSession().setAttribute("documentoAdjuntoCertificado", archivoDTO);
	            log.info("archivos recien setteado a sesion: " + archivoDTO);
	        	
	            response.getWriter().write("{\"error\":\"false\",\"mensaje\":\"Se subio el documento\"}");
	            return;
            }
        } catch (Exception e) {
    		response.getWriter().write("{\"error\":true,\"mensaje\":\"Error al subir documento.\"}");
        	
        	log.error("Error subiendo documento Certificado", e);
        }
    }
    
    @InitBinder
    public void binder(WebDataBinder binder) {
        binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
        public void setAsText(String value) {
            try {
                setValue(new SimpleDateFormat("dd/MM/yyyy").parse(value));
            } catch (ParseException e) {
                setValue(null);
            }
        }   

        public String getAsText() {
            return new SimpleDateFormat("dd/MM/yyyy")
                    .format((Date) getValue());
        }

        });
    }
}
