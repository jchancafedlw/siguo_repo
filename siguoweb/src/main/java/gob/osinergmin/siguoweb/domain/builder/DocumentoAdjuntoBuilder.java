/**
* Resumen
* Objeto			: DocumentoAdjuntoBuilder.java
* Descripción		: Objeto que transmite datos del domain al DTO.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: GMD.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.domain.MdiDocumentoAdjunto;
import gob.osinergmin.siguoweb.domain.PghCertificadoTanque;
import gob.osinergmin.siguoweb.domain.PghDocumentoAdjunto;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;

public class DocumentoAdjuntoBuilder {
    
	public static List<DocumentoAdjuntoDTO> toListDocumentoAdjuntoDto(List<MdiDocumentoAdjunto> lista) {
       DocumentoAdjuntoDTO registroDTO;
        List<DocumentoAdjuntoDTO> listaDTO = new ArrayList<DocumentoAdjuntoDTO>();
        if (lista != null) {
            for (MdiDocumentoAdjunto maestro : lista) {
                registroDTO = toDocumentoAdjuntoDto(maestro);
                listaDTO.add(registroDTO);
            }
        }
        return listaDTO;
    } 
    
	public static MdiDocumentoAdjunto getDocumentoAdjunto(DocumentoAdjuntoDTO registroDTO) throws UnsupportedEncodingException {
        MdiDocumentoAdjunto registro = null;
        if(registroDTO!=null){
            registro = new MdiDocumentoAdjunto();
            
            registro.setIdDocumentoAdjunto(registroDTO.getIdDocumentoAdjunto());
            registro.setNombreArchivo(registroDTO.getNombreArchivo());
            registro.setRutaAlfresco(registroDTO.getRutaAlfresco());
            registro.setTitulo(registroDTO.getTitulo());
            registro.setComentario(registroDTO.getComentario());
            registro.setFechaDocumento(registroDTO.getFechaDocumento());
            registro.setFechaCarga(registroDTO.getFechaCarga());
            registro.setFechaCaptura(registroDTO.getFechaCaptura());
            registro.setEstado(registroDTO.getEstado());
            registro.setNroDocumento(registroDTO.getNroDocumento());
            /* OSINE_SFS-598 - RSIS 18 - Inicio */
            PghCertificadoTanque certificado = new PghCertificadoTanque();
            certificado.setIdCertificadoTanque(registroDTO.getIdCertificadoTanque());
            registro.setIdCertificadoTanque(certificado);
            /* OSINE_SFS-598 - RSIS 18 - Fin */
            //registro.setIdConcurso(registroDTO.getIdConcurso());
        }
                
        return registro;
    }
    
    public static DocumentoAdjuntoDTO toDocumentoAdjuntoDto(MdiDocumentoAdjunto registro) {
        DocumentoAdjuntoDTO registroDTO = new DocumentoAdjuntoDTO();
        
        registroDTO.setIdDocumentoAdjunto(registro.getIdDocumentoAdjunto());
        registroDTO.setNombreArchivo(registro.getNombreArchivo());
        registroDTO.setRutaAlfresco(registro.getRutaAlfresco());
        registroDTO.setTitulo(registro.getTitulo());
        registroDTO.setComentario(registro.getComentario());
        registroDTO.setFechaDocumento(registro.getFechaDocumento());
        registroDTO.setFechaCarga(registro.getFechaCarga());
        registroDTO.setFechaCaptura(registro.getFechaCaptura());
        registroDTO.setEstado(registro.getEstado());
        //registroDTO.setIdConcurso(registro.getIdConcurso());
                
        return  registroDTO;
    }
    
	public static PghDocumentoAdjunto getDominio(gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO dto){
		PghDocumentoAdjunto domain = new PghDocumentoAdjunto();
		BeanUtils.copyProperties(dto, domain);
		return domain;
	}
	
	public static gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO getDto(PghDocumentoAdjunto domain){
		gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO dto = new gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO();
		BeanUtils.copyProperties(domain, dto);
		return dto;
	}

}
