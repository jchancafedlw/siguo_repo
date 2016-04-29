package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class DocumentoAdjuntoUnidadSupBuilder {

    public static List<DocumentoAdjuntoViewDTO> getDocumentoAdjuntoUnidadSupervisada(List<DocumentoAdjuntoDTO> listaDocAdjunto) {
	List<DocumentoAdjuntoViewDTO> listaDocAdjuntoViewDTO = new ArrayList<DocumentoAdjuntoViewDTO>();
	if (!CollectionUtils.isEmpty(listaDocAdjunto)) {

	    for (DocumentoAdjuntoDTO documento : listaDocAdjunto) {
		DocumentoAdjuntoViewDTO documentoDTO = new DocumentoAdjuntoViewDTO();
		documentoDTO.setIdDocumentoAdjunto(documento.getIdDocumentoAdjunto());
		documentoDTO.setEstado(documento.getEstado());
		documentoDTO.setFechaCarga(documento.getFechaCarga());
		documentoDTO.setNombreArchivo(documento.getNombreArchivo());
		documentoDTO.setFechaCaptura(documento.getFechaCaptura());
		documentoDTO.setComentario(documento.getComentario());
		documentoDTO.setFotoPrincipal(documento.getFotoPrincipal());
		documentoDTO.setNroDocumento(documento.getNroDocumento());
		if (documento.getRutaAlfresco() != null) {
		    documentoDTO.setRutaAlfresco(documento.getRutaAlfresco().getBytes());
		}
		UnidadSupervisadaDTO unidad = new UnidadSupervisadaDTO();
		unidad.setIdUnidadSupervisada(documento.getIdUnidadSupervisada().getIdUnidadSupervisada());
		documentoDTO.setIdUnidadSupervisada(unidad.getIdUnidadSupervisada());
		documentoDTO.setTitulo(documento.getTitulo());

		MaestroColumnaDTO maestroColumna = new MaestroColumnaDTO();
		maestroColumna.setIdMaestroColumna(documento.getTipoDocumentoCarga().getIdMaestroColumna());
		documentoDTO.setTipoDocumentoCarga(maestroColumna.getIdMaestroColumna());

		documentoDTO.setTipoProceso(documento.getTipoProceso().getIdMaestroColumna());
		documentoDTO.setDescripcionTipoProceso(documento.getTipoProceso().getDescripcion());

		listaDocAdjuntoViewDTO.add(documentoDTO);
	    }
	}
	return listaDocAdjuntoViewDTO;

    }

    public static DocumentoAdjuntoViewDTO getDocumentoAdjuntoUnidadSupervisadaViewDTO(DocumentoAdjuntoDTO docAdjDTO) {
	DocumentoAdjuntoViewDTO documentoDTO = new DocumentoAdjuntoViewDTO();
	documentoDTO.setIdDocumentoAdjunto(docAdjDTO.getIdDocumentoAdjunto());

	UnidadSupervisadaDTO unidad = new UnidadSupervisadaDTO();
	unidad.setIdUnidadSupervisada(docAdjDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
	documentoDTO.setIdUnidadSupervisada(unidad.getIdUnidadSupervisada());

	documentoDTO.setFechaCarga(docAdjDTO.getFechaCarga());
	documentoDTO.setNombreArchivo(docAdjDTO.getNombreArchivo());
	documentoDTO.setEstado(docAdjDTO.getEstado());
	documentoDTO.setFechaCaptura(docAdjDTO.getFechaCaptura());
	documentoDTO.setComentario(docAdjDTO.getComentario());
	documentoDTO.setFotoPrincipal(docAdjDTO.getFotoPrincipal());

	MaestroColumnaDTO maestroColumna = new MaestroColumnaDTO();
	maestroColumna.setIdMaestroColumna(docAdjDTO.getTipoDocumentoCarga().getIdMaestroColumna());
	documentoDTO.setTipoDocumentoCarga(maestroColumna.getIdMaestroColumna());

	MaestroColumnaDTO maestroColumna2 = new MaestroColumnaDTO();
	maestroColumna2.setIdMaestroColumna(docAdjDTO.getTipoProceso().getIdMaestroColumna());
	documentoDTO.setTipoProceso(maestroColumna2.getIdMaestroColumna());

	return documentoDTO;

    }

    public static DocumentoAdjuntoDTO getDocumentoAdjuntoUnidadSupervisadaDTO(DocumentoAdjuntoViewDTO docAdjDTO) {
	DocumentoAdjuntoDTO documentoDTO = new DocumentoAdjuntoDTO();
	documentoDTO.setIdDocumentoAdjunto(docAdjDTO.getIdDocumentoAdjunto());

	UnidadSupervisadaDTO unidad = new UnidadSupervisadaDTO();
	unidad.setIdUnidadSupervisada(docAdjDTO.getIdUnidadSupervisada());
	documentoDTO.setIdUnidadSupervisada(unidad);

	documentoDTO.setNombreArchivo(docAdjDTO.getNombreArchivo());
	documentoDTO.setTitulo(docAdjDTO.getTitulo());
	documentoDTO.setComentario(docAdjDTO.getComentario());
	documentoDTO.setFotoPrincipal(docAdjDTO.getFotoPrincipal());
	documentoDTO.setNroDocumento(docAdjDTO.getNroDocumento());
	documentoDTO.setFechaCarga(docAdjDTO.getFechaCarga());
	documentoDTO.setFechaCaptura(docAdjDTO.getFechaCaptura());
	documentoDTO.setEstado(docAdjDTO.getEstado());

	MaestroColumnaDTO maestroColumna = new MaestroColumnaDTO();
	maestroColumna.setIdMaestroColumna(docAdjDTO.getTipoDocumentoCarga());
	documentoDTO.setTipoDocumentoCarga(maestroColumna);

	MaestroColumnaDTO maestroColumna2 = new MaestroColumnaDTO();
	maestroColumna2.setIdMaestroColumna(docAdjDTO.getTipoProceso());
	documentoDTO.setTipoProceso(maestroColumna2);

	return documentoDTO;

    }

}
