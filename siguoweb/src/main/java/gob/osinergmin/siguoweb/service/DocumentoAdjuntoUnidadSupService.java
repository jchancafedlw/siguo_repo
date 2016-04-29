package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroDocUnidadSupervisadaViewDTO;

import java.io.File;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface DocumentoAdjuntoUnidadSupService {
    
    public List<DocumentoAdjuntoViewDTO> listarDocumentoAdjuntoUnidadesSup( FiltroDocUnidadSupervisadaViewDTO filtro);
    public DocumentoAdjuntoViewDTO guardarDocumentoAdjuntoUnidadSup(DocumentoAdjuntoViewDTO docAdjunto,File archivo, UsuarioViewDTO usuario);
    public DocumentoAdjuntoViewDTO actualizarDocumentoAdjuntoUnidadSup(DocumentoAdjuntoViewDTO docAdjunto,File archivo , UsuarioViewDTO usuario);
    public DocumentoAdjuntoViewDTO mostrarDocumentoAdjuntoUnidadSup(FiltroDocUnidadSupervisadaViewDTO filtro);
    public DocumentoAdjuntoViewDTO eliminarDocumentoAdjuntoUnidadSup(FiltroDocUnidadSupervisadaViewDTO filtro, UsuarioViewDTO usuario);
    public List<DocumentoAdjuntoViewDTO> obtenerListaDocumentoAdjunto(List<MaestroColumnaViewDTO> listaTipoCargaFotos,List<DocumentoAdjuntoViewDTO> listaDocumentoAdjunto);
}
