package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.in.GuardarDocumentoAdjuntoInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerDocumentosUnidadSupInRO;
import gob.osinergmin.mdicommon.domain.out.GuardarDocumentoAdjuntoOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerDocumentosAdjuntosOutRO;
import gob.osinergmin.mdicommon.domain.ui.DocumentoAdjuntoUnidadSupFilter;
import gob.osinergmin.mdicommon.remote.DocumentoAdjuntoEndpoint;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroDocUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.service.DocumentoAdjuntoUnidadSupService;
import gob.osinergmin.siguoweb.service.builderWS.DocumentoAdjuntoUnidadSupBuilder;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;

import org.apache.cxf.helpers.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DocumentoAdjuntoUnidadSupServiceImpl implements DocumentoAdjuntoUnidadSupService{

    @Autowired
    private DocumentoAdjuntoEndpoint documentoAdjuntoEndpoint; 
    
    private static final Logger log = LoggerFactory.getLogger(DocumentoAdjuntoUnidadSupServiceImpl.class);
    
    @Override
    public List<DocumentoAdjuntoViewDTO> listarDocumentoAdjuntoUnidadesSup(FiltroDocUnidadSupervisadaViewDTO filtro) {
	ObtenerDocumentosUnidadSupInRO peticion = new ObtenerDocumentosUnidadSupInRO();
	List<DocumentoAdjuntoViewDTO> listaDocAdjuntoViewDTO= new ArrayList<DocumentoAdjuntoViewDTO>();
	DocumentoAdjuntoUnidadSupFilter filtroWS = new DocumentoAdjuntoUnidadSupFilter();
	filtroWS.setIdUnidadSupervisada(filtro.getIdUnidadSupervisada());
	filtroWS.setEstado(filtro.getEstado());
	peticion.setFiltro(filtroWS);
	ObtenerDocumentosAdjuntosOutRO response = new ObtenerDocumentosAdjuntosOutRO();
	response= documentoAdjuntoEndpoint.listarDocUnidadSupervisada(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
	    List<DocumentoAdjuntoDTO> listaDocAdjuntoUnidadSup =response.getListado();
	    listaDocAdjuntoViewDTO=DocumentoAdjuntoUnidadSupBuilder.getDocumentoAdjuntoUnidadSupervisada(listaDocAdjuntoUnidadSup);
	}
	
	return listaDocAdjuntoViewDTO;
    }

    @Override
    public DocumentoAdjuntoViewDTO guardarDocumentoAdjuntoUnidadSup(DocumentoAdjuntoViewDTO docAdjunto,File archivo, UsuarioViewDTO usuario) {
	DocumentoAdjuntoViewDTO documentoViewDTO =new DocumentoAdjuntoViewDTO();
	
	GuardarDocumentoAdjuntoInRO peticion = new GuardarDocumentoAdjuntoInRO();
	DocumentoAdjuntoDTO documentoDTO= new DocumentoAdjuntoDTO();
	documentoDTO= DocumentoAdjuntoUnidadSupBuilder.getDocumentoAdjuntoUnidadSupervisadaDTO(docAdjunto);	
	peticion.setDocumentoAdjunto(documentoDTO);
	
	
	UsuarioDTO usuarioWeb=new UsuarioDTO();
	usuarioWeb.setCodigo(usuario.getCodigo());
	usuarioWeb.setTerminal(usuario.getTerminal());
	
	peticion.setUsuario(usuarioWeb);	
	//Usuario y Password de Alfresco
	peticion.setUser("admin");
	peticion.setPassword("admin");
	
	peticion.setArchivo(archivo);
	
	GuardarDocumentoAdjuntoOutRO response2 = new GuardarDocumentoAdjuntoOutRO();
	response2=documentoAdjuntoEndpoint.enviarArchivoAlfresco(peticion);	
	documentoDTO.setRutaAlfresco(response2.getRutaAlfresco());
	
	
	peticion.setDocumentoAdjunto(documentoDTO);
	
	if (BaseConstantesOutBean.SUCCESS.equals(response2.getCodigoResultado())){
	GuardarDocumentoAdjuntoOutRO response = new GuardarDocumentoAdjuntoOutRO();
	response= documentoAdjuntoEndpoint.guardarDocumentoAdjuntoUnidadSupervisada(peticion);
	
	
        	if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
        	    documentoDTO.setIdDocumentoAdjunto( response.getIdDocumentoAdjunto());
        	    documentoViewDTO= DocumentoAdjuntoUnidadSupBuilder.getDocumentoAdjuntoUnidadSupervisadaViewDTO(documentoDTO);
        	    
        	}
	}else{
	    log.info("Error al subir el archivo");
	}
	return documentoViewDTO;
    }

    @Override
    public DocumentoAdjuntoViewDTO actualizarDocumentoAdjuntoUnidadSup(DocumentoAdjuntoViewDTO docAdjunto, File archivo,UsuarioViewDTO usuario) {
	DocumentoAdjuntoViewDTO documentoViewDTO =new DocumentoAdjuntoViewDTO();
	
	GuardarDocumentoAdjuntoInRO peticion = new GuardarDocumentoAdjuntoInRO();
	DocumentoAdjuntoDTO documentoDTO= new DocumentoAdjuntoDTO();
	documentoDTO= DocumentoAdjuntoUnidadSupBuilder.getDocumentoAdjuntoUnidadSupervisadaDTO(docAdjunto);
	peticion.setDocumentoAdjunto(documentoDTO);
	
	UsuarioDTO usuarioWeb=new UsuarioDTO();
	usuarioWeb.setCodigo(usuario.getCodigo());
	usuarioWeb.setTerminal(usuario.getTerminal());
	peticion.setUsuario(usuarioWeb);
	
	GuardarDocumentoAdjuntoOutRO response2 = new GuardarDocumentoAdjuntoOutRO();
	response2=documentoAdjuntoEndpoint.enviarArchivoAlfresco(peticion);	
	documentoDTO.setRutaAlfresco(response2.getRutaAlfresco());
	peticion.setDocumentoAdjunto(documentoDTO);
	if (BaseConstantesOutBean.SUCCESS.equals(response2.getCodigoResultado())){
	
        	GuardarDocumentoAdjuntoOutRO response = new GuardarDocumentoAdjuntoOutRO();
        	response= documentoAdjuntoEndpoint.editarDocumentoAdjunto(peticion);
        	if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
        	    documentoViewDTO= DocumentoAdjuntoUnidadSupBuilder.getDocumentoAdjuntoUnidadSupervisadaViewDTO(documentoDTO);
        	}
	}
	return documentoViewDTO;
    }

    @Override
    public DocumentoAdjuntoViewDTO mostrarDocumentoAdjuntoUnidadSup(FiltroDocUnidadSupervisadaViewDTO filtro) {
	DocumentoAdjuntoViewDTO documentoViewDTO =new DocumentoAdjuntoViewDTO();
	
	DocumentoAdjuntoUnidadSupFilter filtroDocumentoDTO= new DocumentoAdjuntoUnidadSupFilter();
	filtroDocumentoDTO.setIdDocumentoAdjunto(filtro.getIdDocumentoAdjunto());
	ObtenerDocumentosUnidadSupInRO peticion = new ObtenerDocumentosUnidadSupInRO();
	peticion.setFiltro(filtroDocumentoDTO);
	ObtenerDocumentosAdjuntosOutRO response = new ObtenerDocumentosAdjuntosOutRO();
	response= documentoAdjuntoEndpoint.mostrarDocumentoAdjunto(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
	    documentoViewDTO= DocumentoAdjuntoUnidadSupBuilder.getDocumentoAdjuntoUnidadSupervisadaViewDTO(response.getDocumento());
	    
	}
	return documentoViewDTO;
    }

    @Override
    public DocumentoAdjuntoViewDTO eliminarDocumentoAdjuntoUnidadSup(FiltroDocUnidadSupervisadaViewDTO filtro , UsuarioViewDTO usuario) {
	DocumentoAdjuntoViewDTO documentoViewDTO =new DocumentoAdjuntoViewDTO();
	
	GuardarDocumentoAdjuntoInRO peticion = new GuardarDocumentoAdjuntoInRO();
	DocumentoAdjuntoDTO documentoDTO= new DocumentoAdjuntoDTO();
	documentoDTO.setIdDocumentoAdjunto(filtro.getIdDocumentoAdjunto());
	peticion.setDocumentoAdjunto(documentoDTO);
	
	UsuarioDTO usuarioWeb=new UsuarioDTO();
	usuarioWeb.setCodigo(usuario.getCodigo());
	usuarioWeb.setTerminal(usuario.getTerminal());
	peticion.setUsuario(usuarioWeb);	
	
	GuardarDocumentoAdjuntoOutRO response = new GuardarDocumentoAdjuntoOutRO();
	response= documentoAdjuntoEndpoint.eliminarDocumentoAdjunto(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
	    documentoDTO.setIdDocumentoAdjunto(response.getIdDocumentoAdjunto());
	}
	return documentoViewDTO;
    }
    
    @Override
    public List<DocumentoAdjuntoViewDTO> obtenerListaDocumentoAdjunto(List<MaestroColumnaViewDTO> listaTipoCargaFotos,List<DocumentoAdjuntoViewDTO> listaDocumentoAdjunto){
	List<DocumentoAdjuntoViewDTO> listaDocumentoViewAdjunto = new ArrayList<DocumentoAdjuntoViewDTO>(); 
	
	Hashtable<Long, String> mapTipoProceso = new Hashtable<Long, String>();
		   for(MaestroColumnaViewDTO maestro :listaTipoCargaFotos ){
		    mapTipoProceso.put(maestro.getIdMaestroColumna(), maestro.getDescripcion());
		    }
		    
		    for( DocumentoAdjuntoViewDTO documentoViewDTO :listaDocumentoAdjunto){
			DocumentoAdjuntoViewDTO documentoDTO= new DocumentoAdjuntoViewDTO();
			documentoDTO.setIdDocumentoAdjunto(documentoViewDTO.getIdDocumentoAdjunto());
			documentoDTO.setNombreArchivo(documentoViewDTO.getNombreArchivo());
			documentoDTO.setFechaCaptura(documentoViewDTO.getFechaCaptura());
			documentoDTO.setNroDocumento(documentoViewDTO.getNroDocumento());
			documentoDTO.setTitulo(documentoViewDTO.getTitulo());
			documentoDTO.setFotoPrincipal(documentoViewDTO.getFotoPrincipal());
			documentoDTO.setTipoProceso(documentoViewDTO.getTipoProceso());
			documentoDTO.setComentario(documentoViewDTO.getComentario());
			
			if(documentoViewDTO.getRutaAlfresco()!=null){
			
			// Obtener datos del archivo
			Date today = new Date();
			SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("ddmmyyyyhhmmss");
			String prefix = DATE_FORMAT.format(today);
                        String suffix = ".jpg";
                        
                        File filetmp;
			try {
			filetmp = FileUtils.createTempFile(prefix, suffix);			
                        OutputStream out = new FileOutputStream(filetmp.getAbsolutePath());
                        out.write(documentoViewDTO.getRutaAlfresco());
                        out.close();
                        String inputFilename = filetmp.getPath();
                        
                        documentoDTO.setArchivo(inputFilename);
			} catch (IOException e) {
			    // TODO Auto-generated catch block
			    e.printStackTrace();
			}
			}
			
			
			 if (mapTipoProceso.get(documentoViewDTO.getTipoProceso()) != null) {
			 String descTipoProceso =mapTipoProceso.get(documentoViewDTO.getTipoProceso());
			 documentoDTO.setDescTipoProceso(descTipoProceso);
			 }
			 listaDocumentoViewAdjunto.add(documentoDTO);
			
		    }
	return listaDocumentoViewAdjunto;
	
    }

    
}
