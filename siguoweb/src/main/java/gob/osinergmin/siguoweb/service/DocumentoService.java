package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.DocumentoException;

/**
 * Clase de servicio local para documentos
 * @author eortiz
 *
 */
public interface DocumentoService {
	/**
	 * Guarda un documento en el esquema pgh
	 * @param documento documento a guardar
	 * @param usuario operador
	 * @return id documento gfuardado
	 * @throws DocumentoException
	 */
	public Long guardarDocumento(DocuUnidadSupervisadaViewDTO documento, UsuarioViewDTO usuario) throws DocumentoException;
	
	/**
	 * Edita un documento en el esquema pgh
	 * @param documento documento a editar
	 * @param usuario operador
	 * @returnid de documento editado
	 * @throws DocumentoException
	 */
	public Long editarDocumento(DocuUnidadSupervisadaViewDTO documento, UsuarioViewDTO usuario) throws DocumentoException;
	
	/**
	 * Eliminar logicamente un documento en el esquema pgh
	 * @param idDocumento documento a elminar
	 * @param usuario operador
	 * @return id de docuymento eliminado
	 * @throws DocumentoException
	 */	
	public Long eliminarDocumento(Long idDocumento, UsuarioViewDTO usuario) throws DocumentoException;
		
}
