package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.DocumentoViewDTO;
import gob.osinergmin.siguoweb.service.exception.DocumentoException;

import java.util.List;

public interface SigedService {
//	public List<DocumentoViewDTO> listarArchivosPorExpediente(String nroExpediente) throws DocumentoException;
	/**
	 * Busca los documentos por expediente y sus archivos
	 * @param nroExpediente nro de expediente a buscar
	 * @return Lista de documentos enocontrados
	 * @throws DocumentoException
	 */
	public List<DocumentoViewDTO> listarDocumentosPorExpediente(String nroExpediente) throws DocumentoException;
	
	/**
	 * Valida si un nuero de expediente existe
	 * @param nroExpediente numero de expediente a buscar
	 * @return true si es numero valido, false caso contrario
	 * @throws DocumentoException
	 */
	public boolean validarExpediente(String nroExpediente) throws DocumentoException;
}
