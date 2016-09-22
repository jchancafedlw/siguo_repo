/**
* Resumen		
* Objeto			: DocumentoAdjuntoNeg.java
* Descripción		: Clase con la implementación de la interface para la gestión de documentos.
* Fecha de Creación	: 10/08/2016
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.alfresco.remote.rest.ro.out.AlfrescoOutRO;
import gob.osinergmin.alfresco.remote.rest.ro.out.list.ListAlfrescoOutRO;
import gob.osinergmin.alfresco.rest.util.AlfrescoInvoker;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.mdicommon.domain.in.GuardarDocumentoAdjuntoInRO;
import gob.osinergmin.mdicommon.domain.out.GuardarDocumentoAdjuntoOutRO;
import gob.osinergmin.siged.remote.enums.InvocationResult;
import gob.osinergmin.siguoweb.domain.MdiDocumentoAdjunto;
import gob.osinergmin.siguoweb.domain.builder.DocumentoAdjuntoBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DocumentoAdjuntoNeg;
import gob.osinergmin.siguoweb.util.Constantes;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("DocumentoAdjuntoNeg")
public class DocumentoAdjuntoNegImpl implements  DocumentoAdjuntoNeg{
    private static final Logger LOG = LoggerFactory.getLogger(DocumentoAdjuntoNegImpl.class);
    
    @Value("${alfresco.host}")
    private String HOST;
    @Value("${alfresco.download.dir}")
    private String ALFRESCO_DOWNLOAD;
    @Value("${alfresco.upload.dir}")
    private String ALFRESCO_UPLOAD;
    @Value("${alfresco.user}")
    private String ALFRESCO_USER;
    @Value("${alfresco.base}")
    private String ALFRESCO_BASE;
    @Value("${alfresco.space.dir.siguo}")
    private String ALFRESCO_SPACE_SIGUO;
         
    @Inject
	private CrudService crud;
    
    @Override
    public InputStream descargarDatosAlfresco(DocumentoAdjuntoDTO archivo){
        InputStream in =null;
        try{
            //valida SPACE
            String alfrescoSpace="";
            if(archivo.getAplicacionSpace().equals(Constantes.APPLICACION_SPACE_SIGUO)){
                alfrescoSpace=ALFRESCO_SPACE_SIGUO;
            }
            
            String URL_ALFRESCO_DOWNLOAD = HOST+ALFRESCO_DOWNLOAD;
            in = AlfrescoInvoker.download(URL_ALFRESCO_DOWNLOAD, ALFRESCO_USER, ALFRESCO_BASE, null, null, null, alfrescoSpace,archivo.getRutaAlfresco() );
        }catch(Exception ex){
            ex.printStackTrace();
            LOG.error("error",ex.getMessage());	 
        }
        return in;
    }
    
    @Override
    public GuardarDocumentoAdjuntoOutRO enviarDatosAlfresco(DocumentoAdjuntoDTO archivo,File file){
        GuardarDocumentoAdjuntoOutRO retorno=new GuardarDocumentoAdjuntoOutRO();
                
        try{
        	String URL_ALFRESCO_UPLOAD = HOST+ALFRESCO_UPLOAD;
            ListAlfrescoOutRO listAlfrescoOutRO;
            List<File> files = new ArrayList<File>();
            DocumentoAdjuntoDTO retornoAlfresco = new DocumentoAdjuntoDTO();
            
            files.add(file);    
            LOG.info("-------->"+URL_ALFRESCO_UPLOAD);
            //valida Space
            String alfrescoSpace="";
            if(archivo.getAplicacionSpace().equals(Constantes.APPLICACION_SPACE_SIGUO)){
                alfrescoSpace=ALFRESCO_SPACE_SIGUO;
            }
            
            listAlfrescoOutRO = AlfrescoInvoker.upload(URL_ALFRESCO_UPLOAD, ALFRESCO_USER, ALFRESCO_BASE, null, null, null, alfrescoSpace, files);
            
            if (listAlfrescoOutRO.getResultCode().equals(InvocationResult.SUCCESS.getCode())) {
            	LOG.info("Archivos subidos exitosamente: ");
            	
            	if (listAlfrescoOutRO.getFiles() != null) {
                  for (Iterator<AlfrescoOutRO> iterator = listAlfrescoOutRO.getFiles().iterator(); iterator.hasNext();) {
                	 LOG.info("------------------------------------------");
                     AlfrescoOutRO a = iterator.next();
                     LOG.info("FullFilePath: " + a.getFullFilePath());
                     retornoAlfresco.setRutaAlfresco(a.getFullFilePath());
                     LOG.info("------------------------------------------");
                  }
               }
            } else {
               LOG.error("Error message: " + listAlfrescoOutRO.getMessage());
               LOG.error("Error errorcode: " + listAlfrescoOutRO.getErrorCode());
               LOG.error("Error resultcode: " + listAlfrescoOutRO.getResultCode());
            }
        	  
            if(retornoAlfresco.getRutaAlfresco()!=null){
	            retorno.setMensaje("ok");
	            retorno.setCodigoResultado(BaseConstantesOutBean.SUCCESS);
	            archivo.setRutaAlfresco(retornoAlfresco.getRutaAlfresco());
	            retorno.setDocumento(archivo);
            }else {
            	retorno.setMensaje("error");
            }
        }catch(Exception ex){

            LOG.error("error",ex.getMessage());

        }
        return retorno;
    }
    
	@Override
	@Transactional
	public GuardarDocumentoAdjuntoOutRO registrarDocumentoAdjunto(GuardarDocumentoAdjuntoInRO adjunto) {
		GuardarDocumentoAdjuntoOutRO retorno = new GuardarDocumentoAdjuntoOutRO();
		try {
			DocumentoAdjuntoDTO registro= new DocumentoAdjuntoDTO();

            MdiDocumentoAdjunto documentoDAO= DocumentoAdjuntoBuilder.getDocumentoAdjunto(adjunto.getDocumentoAdjunto());
            documentoDAO.setDatosAuditoria(adjunto.getUsuario());
            crud.create(documentoDAO);
            registro = DocumentoAdjuntoBuilder.toDocumentoAdjuntoDto(documentoDAO);
            
			retorno.setDocumento(registro);
			retorno.setMensaje("ok");
			retorno.setCodigoResultado(BaseConstantesOutBean.SUCCESS);
		} catch (Exception ex) {
			LOG.error("error registrarDocumentoAdjunto", ex);
			retorno.setMensaje("error");
			retorno.setCodigoResultado(BaseConstantesOutBean.ERROR);
		}
		return retorno;
	}
	 
    @Override 
    @Transactional
    public GuardarDocumentoAdjuntoOutRO actualizarDocumentoAdjunto(GuardarDocumentoAdjuntoInRO documento){
        GuardarDocumentoAdjuntoOutRO retorno=new GuardarDocumentoAdjuntoOutRO();
        try{   
        	MdiDocumentoAdjunto registro = crud.find(documento.getDocumentoAdjunto().getIdDocumentoAdjunto(), MdiDocumentoAdjunto.class);
        	registro.setDatosAuditoria(documento.getUsuario()); 
            registro.setNombreArchivo(documento.getDocumentoAdjunto().getNombreArchivo());
            registro.setRutaAlfresco(documento.getDocumentoAdjunto().getRutaAlfresco());
            crud.update(registro);
        	
        	retorno.setDocumento(DocumentoAdjuntoBuilder.toDocumentoAdjuntoDto(registro));
            retorno.setMensaje("ok");
            retorno.setCodigoResultado(BaseConstantesOutBean.SUCCESS);
        }catch(Exception ex){
            LOG.error("error actualizarDocumentoAdjunto", ex);
            retorno.setMensaje("error");
            retorno.setCodigoResultado(BaseConstantesOutBean.ERROR);  
        }

        return retorno;
    }
    
}