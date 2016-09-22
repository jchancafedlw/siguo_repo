/**
* Resumen
* Objeto			: AreaProcesoServiceImpl.java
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

import gob.osinergmin.mdicommon.domain.dto.AreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.CertificadoTanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.CilindroAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.ElementoAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.SistemaEnvaseAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.PghAreaProceso;
import gob.osinergmin.siguoweb.domain.PghCertificadoTanque;
import gob.osinergmin.siguoweb.domain.PghCilindroAreaProc;
import gob.osinergmin.siguoweb.domain.PghElemAreaProc;
import gob.osinergmin.siguoweb.domain.PghSistEnvaAreaProc;
import gob.osinergmin.siguoweb.domain.builder.AreaProcesoBuilder;
import gob.osinergmin.siguoweb.domain.builder.CertificadoTanqueBuilder;
import gob.osinergmin.siguoweb.domain.builder.CilindroAreaProcesoBuilder;
import gob.osinergmin.siguoweb.domain.builder.ElementoAreaProcesoBuilder;
import gob.osinergmin.siguoweb.domain.builder.SistemaEnvaseAreaProcesoBuilder;
import gob.osinergmin.siguoweb.service.AreaProcesoService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.exception.ElementoAreaProcesoException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("areaProcesoService")
public class AreaProcesoServiceImpl implements AreaProcesoService {

	private static final Logger LOG = LoggerFactory.getLogger(AreaProcesoServiceImpl.class);
	
	@Inject
	private CrudService crud;

	@Override
	@Transactional
	public List<ElementoAreaProcesoDTO> listarElementos(ElementoAreaProcesoDTO elemento) throws ElementoAreaProcesoException{
		LOG.info("listarTanques");
        List<ElementoAreaProcesoDTO> listado=null;
        try{
        	Query query = getFindQueryElemento(elemento);
            
        	listado= ElementoAreaProcesoBuilder.toListElementoAreaProcesoDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarTanques",e);
        }
        return listado;
	}
	
	private Query getFindQueryElemento(ElementoAreaProcesoDTO filtro){
		LOG.info("getFindQueryElemento");
        Query query=null;
        
		try{
			if((filtro.getIdAreaProceso().getIdAreaProceso()!=null && !filtro.getIdAreaProceso().getIdAreaProceso().equals("")) && 
				(filtro.getIdTipoElementoAreaProceso().getIdMaestroColumna()!=null && !filtro.getIdTipoElementoAreaProceso().getIdMaestroColumna().equals(""))){
                query = crud.getEm().createNamedQuery("PghElemAreaProc.findByAreaProcesoTipoElemento");
            }
			
			if((filtro.getIdAreaProceso().getIdAreaProceso()!=null && !filtro.getIdAreaProceso().getIdAreaProceso().equals("")) && 
				(filtro.getIdTipoElementoAreaProceso().getIdMaestroColumna()!=null && !filtro.getIdTipoElementoAreaProceso().getIdMaestroColumna().equals(""))){
				
	        	query.setParameter("idAreaProceso",filtro.getIdAreaProceso().getIdAreaProceso());
	        	query.setParameter("idTipoElementoAreaProceso",filtro.getIdTipoElementoAreaProceso().getIdMaestroColumna());
	        	
	        }
			
		}catch(Exception e){
			LOG.error("Error getFindQueryElemento: "+e.getMessage());
		}
		
		return query;
	}
	
	@Override
	@Transactional
	public List<AreaProcesoDTO> listarAreasProceso(AreaProcesoDTO areaProceso){
		LOG.info("listarTanques");
        List<AreaProcesoDTO> listado=null;
        try{
        	Query query = getFindQueryArea(areaProceso);
            
        	listado= AreaProcesoBuilder.toListAreaProcesoDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarTanques",e);
        }
        return listado;
	}
	
	private Query getFindQueryArea(AreaProcesoDTO filtro){
		LOG.info("getFindQueryArea");
        Query query=null;
		try{
			if(filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null && 
					!filtro.getIdUnidadSupervisada().getIdUnidadSupervisada().equals("")){
                query = crud.getEm().createNamedQuery("PghAreaProceso.findByUnidadSupervisada");
            }
			
			if(filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null && 
					!filtro.getIdUnidadSupervisada().getIdUnidadSupervisada().equals("")){
	        	query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada().getIdUnidadSupervisada());
	        }
			
		}catch(Exception e){
			LOG.error("Error getFindQueryArea: "+e.getMessage());
		}
		return query;
	}
	
	@Override
	@Transactional
	public Map<String, Object> guardarElemento(ElementoAreaProcesoDTO elemento, UsuarioDTO usuario) {
		LOG.info("Neg guardarElemento");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghElemAreaProc registro = ElementoAreaProcesoBuilder.getPghAreaProceso(elemento);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
            crud.create(registro);
			retorno.put("ElementoAreaProceso",ElementoAreaProcesoBuilder.toElementoAreaProcesoDto(registro));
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
	public Map<String, Object> actualizarElemento(ElementoAreaProcesoDTO elemento, UsuarioDTO usuario) {
		LOG.info("Neg actualizarElemento");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghElemAreaProc registro = crud.find(elemento.getIdElementoAreaProceso(), PghElemAreaProc.class);
        	registro.setDatosAuditoria(usuario);

        	registro.setMarca(elemento.getMarca());
        	registro.setModelo(elemento.getModelo());
        	registro.setSerie(elemento.getSerie());

            crud.update(registro);
			retorno.put("ElementoAreaProceso",ElementoAreaProcesoBuilder.toElementoAreaProcesoDto(registro));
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
	public ElementoAreaProcesoDTO eliminarElemento(Long idElemento, String estado, UsuarioDTO usuario) {
		ElementoAreaProcesoDTO retorno = null;
        try{
        	PghElemAreaProc registro = crud.find(idElemento, PghElemAreaProc.class);
            registro.setEstado(estado);
            registro.setDatosAuditoria(usuario);
            crud.update(registro);
            retorno = ElementoAreaProcesoBuilder.toElementoAreaProcesoDto(registro);
            
        }catch(Exception ex){
            LOG.error("error eliminarTanque",ex);
        }
        return retorno;
		
	}

	@Override
	@Transactional
	public Map<String, Object> guardarAreaProceso(AreaProcesoDTO areaProceso, UsuarioDTO usuario) {
		LOG.info("Neg guardarAreaProceso");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghAreaProceso registro = AreaProcesoBuilder.getPghAreaProceso(areaProceso);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
            crud.create(registro);
            AreaProcesoDTO area = AreaProcesoBuilder.toAreaProcesoDto(registro);            
			retorno.put("AreaProceso",area);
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
	public Map<String, Object> actualizarAreaProceso(AreaProcesoDTO areaProceso, UsuarioDTO usuario) {
		LOG.info("Neg actualizarAreaProceso");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghAreaProceso registro = crud.find(areaProceso.getIdAreaProceso(), PghAreaProceso.class);
        	registro.setDatosAuditoria(usuario);
        	
        	registro.setAreaNoPlataforma(areaProceso.getAreaNoPlataforma());
        	registro.setAreaPlataforma(areaProceso.getAreaPlataforma());
        	registro.setCantCilindrosNoPlataforma(areaProceso.getCantCilindrosNoPlataforma());
        	registro.setCantCilindrosPlataforma(areaProceso.getCantCilindrosPlataforma());
        	registro.setCantidadZonasGlp(areaProceso.getCantidadZonasGlp());
        	registro.setIdUnidadMedidaAreaNoPlat(areaProceso.getIdUnidadMedidaAreaNoPlataforma());
        	registro.setIdUnidadMedidaAreaPlat(areaProceso.getIdUnidadMedidaAreaPlataforma());
        	
        	crud.update(registro);
			
        	// Listas Envase y Cilindros.
        	List<SistemaEnvaseAreaProcesoDTO> listaSistemaEnvaseActualizar= new ArrayList<SistemaEnvaseAreaProcesoDTO>();
        	if(areaProceso.getSistemaEnvaseAreaProcesoDTOList()!=null && areaProceso.getSistemaEnvaseAreaProcesoDTOList().size()>0){
	        	
	        	for (SistemaEnvaseAreaProcesoDTO sistema : areaProceso.getSistemaEnvaseAreaProcesoDTOList()){
	        		if(sistema.getIdSistemaEnvasado()!=null){
	        			if(sistema.getCantidadBalanzas()==null){
	        				sistema.setCantidadBalanzas(0);
	        			}
	        			listaSistemaEnvaseActualizar.add(sistema);
	        		}
	        	}
	        	gestionarEnvases(new ArrayList<SistemaEnvaseAreaProcesoDTO>(), listaSistemaEnvaseActualizar, usuario);
        	}
        	
        	List<CilindroAreaProcesoDTO> listaCilindroCapacidadActualizar= new ArrayList<CilindroAreaProcesoDTO>();
        	if(areaProceso.getCilindroAreaProcesoDTOList()!=null && areaProceso.getCilindroAreaProcesoDTOList().size()>0){
	        	
	        	for (CilindroAreaProcesoDTO cilindro : areaProceso.getCilindroAreaProcesoDTOList()){
	        		if(cilindro.getIdCilindroAreaProceso()!=null)
	        			listaCilindroCapacidadActualizar.add(cilindro);
	        	}
	        	gestionarCilindros(new ArrayList<CilindroAreaProcesoDTO>(), listaCilindroCapacidadActualizar, usuario);
        	}
        	retorno.put("CertificadoTanque",AreaProcesoBuilder.toAreaProcesoDto(registro));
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
	public List<SistemaEnvaseAreaProcesoDTO> listarSistemasEnvasado(SistemaEnvaseAreaProcesoDTO sistema) {
		LOG.info("listarSistemasEnvasado");
        List<SistemaEnvaseAreaProcesoDTO> listado=null;
        try{
        	Query query = getFindQuerySistemaEnvasado(sistema);
            
        	listado= SistemaEnvaseAreaProcesoBuilder.toListSistemaEnvaseAreaProcesoDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarSistemasEnvasado",e);
        }
        return listado;
	}
	
	private Query getFindQuerySistemaEnvasado(SistemaEnvaseAreaProcesoDTO filtro){
		LOG.info("getFindQuerySistemaEnvasado");
        Query query=null;
		try{
			if(filtro.getIdAreaProceso().getIdAreaProceso()!=null && !filtro.getIdAreaProceso().getIdAreaProceso().equals("")){
                query = crud.getEm().createNamedQuery("PghSistEnvaAreaProc.findByAreaProceso");
            }
			
			if(filtro.getIdAreaProceso().getIdAreaProceso()!=null && !filtro.getIdAreaProceso().getIdAreaProceso().equals("")){
				
	        	query.setParameter("idAreaProceso",filtro.getIdAreaProceso().getIdAreaProceso());
	        }
		}catch(Exception e){
			LOG.error("Error getFindQuerySistemaEnvasado: "+e.getMessage());
		}
		
		return query;
	}

	@Override
	@Transactional
	public Map<String, Object> gestionarEnvases (List<SistemaEnvaseAreaProcesoDTO> listaSistemasInsertar, 
    		List<SistemaEnvaseAreaProcesoDTO> listaSistemasActualizar, UsuarioDTO usuario) {
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			if(listaSistemasInsertar!=null && listaSistemasInsertar.size()>0){
				for(SistemaEnvaseAreaProcesoDTO sistemaEnvasado : listaSistemasInsertar ){
					PghSistEnvaAreaProc registro = SistemaEnvaseAreaProcesoBuilder.getPghSistemaEvaseAreaProceso(sistemaEnvasado);
		        	registro.setDatosAuditoria(usuario);
		        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
		            crud.create(registro);
				}
			}
			
			if(listaSistemasActualizar!=null && listaSistemasActualizar.size()>0){
				for(SistemaEnvaseAreaProcesoDTO sistemaEnvasectualizar : listaSistemasActualizar ){
	        		PghSistEnvaAreaProc registro = crud.find(sistemaEnvasectualizar.getIdSistemaEnvasado(), PghSistEnvaAreaProc.class);
		            registro.setEstado(sistemaEnvasectualizar.getEstado());
		            if(sistemaEnvasectualizar.getCantidadBalanzas()!=null){
		            	registro.setCantidadBalanzas(sistemaEnvasectualizar.getCantidadBalanzas());
		            }
		            registro.setDatosAuditoria(usuario);
		            crud.update(registro);
	        	}
			}
			
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE_UPDATE_LISTA_ENVASADO);
            LOG.error("",ex);
        }
		return retorno;
	}
	

	@Override
	@Transactional
	public List<CilindroAreaProcesoDTO> listarCilindros(CilindroAreaProcesoDTO cilindro) {
		LOG.info("listarCilindros");
        List<CilindroAreaProcesoDTO> listado=null;
        try{
        	Query query = getFindQueryCilindro(cilindro);
            
        	listado= CilindroAreaProcesoBuilder.toListCilindroAreaProcesoDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarCilindros",e);
        }
        return listado;
	}
	
	private Query getFindQueryCilindro(CilindroAreaProcesoDTO filtro){
		LOG.info("getFindQueryCilindro");
        Query query=null;
		try{
			if(filtro.getIdAreaProceso().getIdAreaProceso()!=null && !filtro.getIdAreaProceso().getIdAreaProceso().equals("")){
                query = crud.getEm().createNamedQuery("PghCilindroAreaProc.findByAreaProceso");
            }
			
			if(filtro.getIdAreaProceso().getIdAreaProceso()!=null && !filtro.getIdAreaProceso().getIdAreaProceso().equals("")){
				
	        	query.setParameter("idAreaProceso",filtro.getIdAreaProceso().getIdAreaProceso());
	        }
		}catch(Exception e){
			LOG.error("Error getFindQueryCilindro: "+e.getMessage());
		}
		
		return query;
	}

	@Override
	@Transactional
	public Map<String, Object> gestionarCilindros(List<CilindroAreaProcesoDTO> listaCilindrosInsertar, 
			List<CilindroAreaProcesoDTO> listaCilindrosActualizar, UsuarioDTO usuario) {
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			if(listaCilindrosInsertar!=null && listaCilindrosInsertar.size()>0){
				for(CilindroAreaProcesoDTO cilindroInsertar : listaCilindrosInsertar ){
					PghCilindroAreaProc registro = CilindroAreaProcesoBuilder.getPghCilindroAreaProceso(cilindroInsertar);
		        	registro.setDatosAuditoria(usuario);
		            crud.create(registro);
				}
			}
			if(listaCilindrosActualizar!=null && listaCilindrosActualizar.size()>0){
				for(CilindroAreaProcesoDTO cilindroActualizar : listaCilindrosActualizar ){
		        	PghCilindroAreaProc registro = crud.find(cilindroActualizar.getIdCilindroAreaProceso(), PghCilindroAreaProc.class);
		            registro.setEstado(cilindroActualizar.getEstado());
		            if(cilindroActualizar.getSeleccionado()!=null){
		            	registro.setSeleccionado(cilindroActualizar.getSeleccionado());
		            }
		            registro.setDatosAuditoria(usuario);
		            crud.update(registro);
	        	}
			}
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE_UPDATE_LISTA_CILINDRO);
            LOG.error("",ex);
        }
		return retorno;
	}
	
}
