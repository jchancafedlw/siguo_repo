package gob.osinergmin.siguoweb.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import gob.osinergmin.siged.remote.enums.InvocationResult;
import gob.osinergmin.siged.remote.rest.ro.out.ArchivoOutRO;
import gob.osinergmin.siged.remote.rest.ro.out.list.ListArchivoOutRO;
import gob.osinergmin.siged.remote.rest.ro.out.list.ListDocumentoOutRO;
import gob.osinergmin.siged.remote.rest.ro.out.query.DocumentoConsultaOutRO;
import gob.osinergmin.siged.remote.rest.ro.out.query.ExpedienteConsultaOutRO;
import gob.osinergmin.siged.rest.util.ExpedienteInvoker;
import gob.osinergmin.siguoweb.dto.ArchivoDocumentoViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoViewDTO;
import gob.osinergmin.siguoweb.service.SigedService;
import gob.osinergmin.siguoweb.service.exception.DocumentoException;

@Service
public class SigedServiceImpl implements SigedService {
	
	private static final Logger LOG = LoggerFactory.getLogger(SigedServiceImpl.class);
	
	@Value("${ruta.siged.busqueda.documento.por.expediente}")
	private String rutaBusquedaDocumentos;
	
	@Value("${ruta.siged.busqueda.expediente.por.numero}")
	private String rutaBusquedaExpediente;

	@Override
	public List<DocumentoViewDTO> listarDocumentosPorExpediente(
			String nroExpediente) throws DocumentoException {
		LOG.info("inicio listarDocumentosPorExpediente");
		List<DocumentoViewDTO> listaDocumentosReturn = null;
		try {
			DocumentoViewDTO documentoView = null;
			List<ArchivoDocumentoViewDTO> listaArchivos = null;
			ArchivoDocumentoViewDTO archivoView = null;
			ListDocumentoOutRO listDocumentoOutRO = ExpedienteInvoker.documentos(rutaBusquedaDocumentos,nroExpediente, true);
			if (listDocumentoOutRO.getResultCode().equals(
					InvocationResult.SUCCESS.getCode())) {
				listaDocumentosReturn = new ArrayList<DocumentoViewDTO>();
				List<DocumentoConsultaOutRO> listaDocumentos = listDocumentoOutRO.getDocumento();
				if ((listaDocumentos != null) && (!listaDocumentos.isEmpty()))
					for (DocumentoConsultaOutRO documento : listaDocumentos) {						
						documentoView = new DocumentoViewDTO();
						documentoView.setIdDocumento(documento.getIdDocumento());
						documentoView.setFechaCrecion(documento.getFechaCreacion());
						documentoView.setTipoDocumento(documento.getNombreTipoDocumento());
						documentoView.setNumeroDocumento(documento.getNroDocumento());
						ListArchivoOutRO archivosList = documento.getArchivos();
						if (archivosList != null) {
							List<ArchivoOutRO> archivos = archivosList.getArchivo();
							if ((archivos != null) && (!archivos.isEmpty())) {
								listaArchivos = new ArrayList<ArchivoDocumentoViewDTO>();
								for (ArchivoOutRO archivo : archivos) {
									archivoView = new ArchivoDocumentoViewDTO();
									archivoView.setIdArchivo(archivo.getIdArchivo());
									archivoView.setFechaCreacion(archivo.getFechaCreacion());
									archivoView.setNombre(archivo.getNombre());
									archivoView.setRutaAlfresco(archivo.getRutaAlfresco());
									listaArchivos.add(archivoView);
								}
								documentoView.setListaArchivos(listaArchivos);
							}
						}
						listaDocumentosReturn.add(documentoView);
					}
			} else {
				throw new DocumentoException("Error: "
						+ listDocumentoOutRO.getMessage());
			}
		} catch (DocumentoException ex) {
			LOG.error("error listarDocumentosPorExpediente", ex);
			throw ex;
		} catch (Exception ex) {
			LOG.error("error listarDocumentosPorExpediente", ex);
			throw new DocumentoException(ex);
		}
		return listaDocumentosReturn;
	}

	@Override
	public boolean validarExpediente(String nroExpediente)
			throws DocumentoException {
		boolean valido = false;
		try {
			ExpedienteConsultaOutRO expedienteConsultaOutRO = ExpedienteInvoker.buscar(rutaBusquedaExpediente, nroExpediente);
			if (expedienteConsultaOutRO.getResultCode().equals(InvocationResult.SUCCESS.getCode()))
				valido = true;
			else {
				throw new DocumentoException("Error : "+expedienteConsultaOutRO.getMessage());				
			}			
		} catch (DocumentoException ex) {
			LOG.error("error validarExpediente", ex);
			throw ex;
		} catch (Exception ex) {
			LOG.error("error validarExpediente", ex);
			throw new DocumentoException(ex);
		}
		return valido;
	}
	
	

}
