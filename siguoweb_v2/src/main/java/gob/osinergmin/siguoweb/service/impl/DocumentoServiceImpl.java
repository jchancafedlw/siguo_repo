package gob.osinergmin.siguoweb.service.impl;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.PghDocuUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DocumentoService;
import gob.osinergmin.siguoweb.service.builderWS.DocuUnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.DocumentoException;
import gob.osinergmin.siguoweb.service.exception.EmpresaSupervisadaException;

/**
 * Implementacion de servicio local
 * @author eortiz
 *
 */
@Service
public class DocumentoServiceImpl implements DocumentoService{

	private static final Logger LOG = LoggerFactory.getLogger(DocumentoServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Override
	@Transactional(rollbackFor=DocumentoException.class)
	public Long guardarDocumento(DocuUnidadSupervisadaViewDTO documento,
			UsuarioViewDTO usuario) throws DocumentoException {
		LOG.info("inicio guardarDocumento");
		Long idDocumento = null;
		try{
			PghDocuUnidadSupervisada mdiDocumento = DocuUnidadSupervisadaWSBuilder.getPghDocuUnidadSupervisada(documento);
			mdiDocumento.setEstado("1");
			mdiDocumento.setDatosAuditoria(usuario);
			mdiDocumento = crudService.create(mdiDocumento);
			idDocumento = mdiDocumento.getIdDocuUnidadSup();
			LOG.info("fin guardarDocumento");
		}catch(Exception ex){
			LOG.error("error guardarDocumento", ex);
			throw new DocumentoException(ex);
		}
		return idDocumento;
	}

	@Override
	@Transactional(rollbackFor=DocumentoException.class)
	public Long editarDocumento(DocuUnidadSupervisadaViewDTO documento,
			UsuarioViewDTO usuario) throws DocumentoException {
		LOG.info("inicio editarDocumento");
		Long idDocumento = null;
		try{
			PghDocuUnidadSupervisada mdiDocumento = DocuUnidadSupervisadaWSBuilder.getPghDocuUnidadSupervisada(documento);			
			mdiDocumento.setDatosAuditoria(usuario);
			mdiDocumento = crudService.update(mdiDocumento);
			idDocumento = mdiDocumento.getIdDocuUnidadSup();
			LOG.info("fin editarDocumento");
		}catch(Exception ex){
			LOG.error("error guardarDocumento", ex);
			throw new DocumentoException(ex);
		}
		return idDocumento;
	}
//  //eliminar logico
//	@Override
//	@Transactional(rollbackFor=DocumentoException.class)
//	public Long elminarDocumento(Long idDocumento, UsuarioViewDTO usuario) throws DocumentoException {
//		LOG.info("inicio elminarDocumento");
//		try{
//			PghDocuUnidadSupervisada mdiDocumento = crudService.find(idDocumento, PghDocuUnidadSupervisada.class);
//			if(mdiDocumento!=null){
//				mdiDocumento.setEstado("0");				
//				mdiDocumento.setDatosAuditoria(usuario);
//				mdiDocumento = crudService.update(mdiDocumento);
//				idDocumento = mdiDocumento.getIdDocuUnidadSup();
//			}else{
//				throw new DocumentoException("id documento no encontrado");
//			}		
//			LOG.info("fin elminarDocumento");
//		}catch(DocumentoException ex){
//			LOG.error("error elminarDocumento", ex);
//			throw ex;
//		}catch(Exception ex){
//			LOG.error("error elminarDocumento", ex);
//			throw new DocumentoException(ex);
//		}
//		return idDocumento;
//	}
	
	@Override
	@Transactional(rollbackFor=DocumentoException.class)
	public Long eliminarDocumento(Long idDocumento, UsuarioViewDTO usuario) throws DocumentoException {
		LOG.info("inicio elminarDocumento");
		try{
			PghDocuUnidadSupervisada mdiDocumento = crudService.find(idDocumento, PghDocuUnidadSupervisada.class);
			if(mdiDocumento!=null){
				crudService.delete(mdiDocumento);
//				mdiDocumento.setEstado("0");				
//				mdiDocumento.setDatosAuditoria(usuario);
//				mdiDocumento = crudService.update(mdiDocumento);
//				idDocumento = mdiDocumento.getIdDocuUnidadSup();
			}else{
				throw new DocumentoException("id documento no encontrado");
			}		
			LOG.info("fin elminarDocumento");
		}catch(DocumentoException ex){
			LOG.error("error elminarDocumento", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error elminarDocumento", ex);
			throw new DocumentoException(ex);
		}
		return idDocumento;
	}

}
