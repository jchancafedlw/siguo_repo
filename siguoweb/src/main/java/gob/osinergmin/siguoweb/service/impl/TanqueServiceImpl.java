/**
* Resumen
* Objeto			: TanqueServiceImpl.java
* Descripción		: Objeto con las implementaciones del service de Tanques y sus Certificados.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
	
package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.dto.CertificadoTanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.CertificadoTanqueFilter;
import gob.osinergmin.mdicommon.domain.ui.TanqueFilter;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghCertificadoTanque;
import gob.osinergmin.siguoweb.domain.PghTanque;
import gob.osinergmin.siguoweb.domain.builder.CertificadoTanqueBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.TanqueService;
import gob.osinergmin.siguoweb.service.exception.TanqueException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("tanqueService")
public class TanqueServiceImpl implements TanqueService {

	private static final Logger LOG = LoggerFactory.getLogger(TanqueServiceImpl.class);
	
	@Inject
	private CrudService crud;

	@Override
	@Transactional
	public List<TanqueDTO> listarTanques(TanqueFilter tanque) throws TanqueException{
		LOG.info("listarTanques");
        List<TanqueDTO> listado=null;
        try{
        	Query query = getFindQuery(tanque);
            
        	listado= TanqueBuilder.toListTanqueDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarTanques",e);
        }
        return listado;
	}
	
	private Query getFindQuery(TanqueFilter filtro){
		LOG.info("getFindQuery");
        Query query=null;        
		try{
			if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null && !filtro.getIdUnidadSupervisada().getIdUnidadSupervisada().equals("")){
                query = crud.getEm().createNamedQuery("PghTanque.findByUnidadSupervisada");
            }			
			if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
	        	query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada().getIdUnidadSupervisada());
	        }			
		}catch(Exception e){
			LOG.error("Error getFindQuery: "+e.getMessage());
		}		
		return query;
	}
	
	@Override
	@Transactional
	public Map<String, Object> guardarTanque(TanqueDTO tanque, UsuarioDTO usuario){
		LOG.info("Neg guardarActividad");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghTanque registro = TanqueBuilder.getPghTanque(tanque);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
            crud.create(registro);
			retorno.put("Tanque",TanqueBuilder.toTanqueDto(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("",ex);
        }
		return retorno;
	}

	@Override
	@Transactional
	public Map<String, Object> actualizarTanque(TanqueDTO tanque, UsuarioDTO usuario) {
		LOG.info("Neg actualizarTanque");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghTanque registro = crud.find(tanque.getIdTanque(), PghTanque.class);
        	registro.setDatosAuditoria(usuario);

        	registro.setSerie(tanque.getSerie());
        	registro.setCapacidadNominal(tanque.getCapacidadNominal());
        	if(tanque.getNumeroTanque()!=null)
        		registro.setNumero(tanque.getNumeroTanque());

            if(tanque.getIdTipoInstalacion()!=null){
                MdiMaestroColumna maestroInstalacion=new MdiMaestroColumna();
                maestroInstalacion.setIdMaestroColumna(tanque.getIdTipoInstalacion().getIdMaestroColumna());
                registro.setIdTipoInstalacion(maestroInstalacion);
            }
            
            registro.setAnioFabricacion(tanque.getAnioFabricacion());
            registro.setPresionDisenio(tanque.getPresionDisenio());
            registro.setPresionPrueba(tanque.getPresionPrueba());
            registro.setPruebaRadiografica(tanque.getPruebaRadiografica());
            registro.setDiametroInterior(tanque.getDiametroInterior());
            registro.setDiametroExterior(tanque.getDiametroExterior());
            
            registro.setLongitudCilindro(tanque.getLongitudCilindro());
            registro.setLongitudTotal(tanque.getLongitudTotal());
            registro.setEspesorTapas(tanque.getEspesorTapas());
            registro.setEspesorCuerpo(tanque.getEspesorCuerpo());
            registro.setMaterialTapas(tanque.getMaterialTapas());
            registro.setMaterialCuerpo(tanque.getMaterialCuerpo());
            
            if(tanque.getIdTipoTanque()!=null){
            	MdiMaestroColumna maestroTanque=new MdiMaestroColumna();
                maestroTanque.setIdMaestroColumna(tanque.getIdTipoTanque().getIdMaestroColumna());
                registro.setIdTipoTanque(maestroTanque);
            }
            
            if(tanque.getIdUnidadSupervisada()!=null){
                MdiUnidadSupervisada maestroUnidad=new MdiUnidadSupervisada();
                maestroUnidad.setIdUnidadSupervisada(tanque.getIdUnidadSupervisada().getIdUnidadSupervisada());
                registro.setIdUnidadSupervisada(maestroUnidad);
            }

            crud.update(registro);
			retorno.put("Tanque",TanqueBuilder.toTanqueDto(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("",ex);
        }
		return retorno;
	}

	@Override
	@Transactional
	public TanqueDTO eliminarTanque(Long idTanque, String estado, UsuarioDTO usuario, boolean eliminarCertificado) {
		TanqueDTO retorno = null;
        try{
        	PghTanque registro = crud.find(idTanque, PghTanque.class);
            registro.setEstado(estado);
            registro.setDatosAuditoria(usuario);
            crud.update(registro);
            retorno = TanqueBuilder.toTanqueDto(registro);
            
            if(eliminarCertificado){
            	CertificadoTanqueFilter filtro = new CertificadoTanqueFilter();
            	filtro.setIdTanque(idTanque);
            	for(CertificadoTanqueDTO certificado : listarCertificadosTanque(filtro)){
                    eliminarCertificado(certificado.getIdCertificadoTanque(), Constantes.CONSTANTE_INACTIVO, usuario);
            	}            	
            }
            
            reordenarTanque(registro, usuario);
            
        }catch(Exception ex){
            LOG.error("error eliminarTanque",ex);
        }
        return retorno;
	}
	
	public void reordenarTanque(PghTanque pghTanque, UsuarioDTO usuario) throws TanqueException{
		
		TanqueFilter filtro=new TanqueFilter();
		UnidadSupervisadaDTO unidadSupervisadaDTO=new UnidadSupervisadaDTO();
		if(pghTanque.getIdUnidadSupervisada()!=null && pghTanque.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
			unidadSupervisadaDTO.setIdUnidadSupervisada(pghTanque.getIdUnidadSupervisada().getIdUnidadSupervisada());
	    	filtro.setIdUnidadSupervisada(unidadSupervisadaDTO);
	    	
	    	List<TanqueDTO> tanqueList=this.listarTanques(filtro);
	    	
	    	if(tanqueList!=null){
	    		for(TanqueDTO tanque:tanqueList){
	    			if(pghTanque.getNumero()!=null && tanque.getNumeroTanque()!=null && pghTanque.getNumero()<tanque.getNumeroTanque()){
	    				tanque.setNumeroTanque(tanque.getNumeroTanque()-1);
	    				this.actualizarTanque(tanque, usuario);
	    			}
	    		}
	    	}
		}
	}

	@Override
	@Transactional
	public List<CertificadoTanqueDTO> listarCertificadosTanque(CertificadoTanqueFilter filtro) {
		List<CertificadoTanqueDTO> retornoListado=null;
		LOG.info("listarCertificadosTanque");
		try{
			StringBuilder jpql = new StringBuilder();
			jpql.append("SELECT new PghCertificadoTanque "
					+ "("
					+ "ct.idCertificadoTanque,ct.idTanque,ct.idTipoCertificadoTanque, "
					+ "ct.numeroCertificado,mc.idMaestroColumna,mc.descripcion,ct.fechaEmision, "
					+ "ct.vidaUtil,ct.idUnidadMedidaVidaUtil,ct.estado, "
					+ "ct.fechaUltimaInspeccion,ct.fechaProximaInspeccion,"
					+ "da.idDocumentoAdjunto,da.nombreArchivo,da.rutaAlfresco,ct.espesorTapaActual,ct.espesorCuerpoActual "
					+ ") "
					+ "FROM PghCertificadoTanque ct "
					+ "LEFT JOIN ct.mdiDocumentoAdjuntoList da "
					+ "LEFT JOIN ct.idEntidadCertificadora mc "
					+ "WHERE ct.estado = 1 ");
			if(filtro.getIdTanque()!=null && !filtro.getIdTanque().equals("")){
				jpql.append("and ct.idTanque=:idTanque ");
			}
			if(filtro.getIdTipoCertificadoTanque()!=null && !filtro.getIdTipoCertificadoTanque().equals("")){
				jpql.append("and ct.idTipoCertificadoTanque=:idTipoCertificadoTanque ");
			}
			
			jpql.append("order by ct.fechaCreacion desc ");
			Query query = this.crud.getEm().createQuery(jpql.toString());
			
			LOG.info(jpql.toString());
			if(filtro.getIdTanque()!=null && !filtro.getIdTanque().equals("")){
	        	query.setParameter("idTanque",filtro.getIdTanque());
	        }        
	        if(filtro.getIdTipoCertificadoTanque()!= null && !filtro.getIdTipoCertificadoTanque().equals("")){
	        	query.setParameter("idTipoCertificadoTanque",filtro.getIdTipoCertificadoTanque());
	        }
	        
	        retornoListado = CertificadoTanqueBuilder.toListCertificadoTanqueDto(query.getResultList());
        }catch(Exception ex){
            LOG.error("error listarCertificadosTanque",ex);
        }
		return retornoListado;
	}

	@Override
	@Transactional
	public Map<String, Object> guardarCertificado(CertificadoTanqueDTO certificadoTanque, UsuarioDTO usuario,String tipoCertificado) {
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghCertificadoTanque registro = CertificadoTanqueBuilder.getPghCertificadoTanque(certificadoTanque);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
            crud.create(registro);
            CertificadoTanqueDTO certificado = CertificadoTanqueBuilder.toCertificadoTanqueDto(registro);
			retorno.put("CertificadoTanque",certificado);
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("",ex);
        }
		return retorno;
	}

	@Override
	@Transactional
	public Map<String, Object> actualizarCertificado(CertificadoTanqueDTO certificadoTanque, UsuarioDTO usuario,String tipoCertificado) {
		LOG.info("Neg actualizarTanque");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghCertificadoTanque registro = crud.find(certificadoTanque.getIdCertificadoTanque(), PghCertificadoTanque.class);
        	registro.setDatosAuditoria(usuario);

        	registro.setNumeroCertificado(certificadoTanque.getNumeroCertificado());
            
            if(certificadoTanque.getIdEntidadCertificadora()!=null && certificadoTanque.getIdEntidadCertificadora().getIdMaestroColumna()!=null){
                MdiMaestroColumna maestroEntidad=new MdiMaestroColumna();
                maestroEntidad.setIdMaestroColumna(certificadoTanque.getIdEntidadCertificadora().getIdMaestroColumna());
                registro.setIdEntidadCertificadora(maestroEntidad);
            }else{
            	registro.setIdEntidadCertificadora(null);
            }
            
            registro.setFechaEmision(certificadoTanque.getFechaEmision());
            registro.setFechaUltimaInspeccion(certificadoTanque.getFechaUltimaInspeccion());
            registro.setFechaProximaInspeccion(certificadoTanque.getFechaProximaInspeccion());
            registro.setVidaUtil(certificadoTanque.getVidaUtil());
            registro.setIdUnidadMedidaVidaUtil(certificadoTanque.getIdUnidadMedidaVidaUtil());
            registro.setEspesorTapaActual(certificadoTanque.getEspesorTapaActual());
            registro.setEspesorCuerpActual(certificadoTanque.getEspesorCuerpoActual());

            crud.update(registro);
			retorno.put("CertificadoTanque",CertificadoTanqueBuilder.toCertificadoTanqueDto(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("",ex);
        }
		return retorno;
	}

	@Override
	@Transactional
	public CertificadoTanqueDTO eliminarCertificado(Long idCertificado, String estado, UsuarioDTO usuario) {
		CertificadoTanqueDTO retorno = null;
        try{
        	PghCertificadoTanque registro = crud.find(idCertificado, PghCertificadoTanque.class);
            registro.setEstado(estado);
            registro.setDatosAuditoria(usuario);
            crud.update(registro);
            retorno = CertificadoTanqueBuilder.toCertificadoTanqueDto(registro);
        }catch(Exception ex){
            LOG.error("error eliminarTanque",ex);
        }
        return retorno;
		
	}
}
