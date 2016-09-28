package gob.osinergmin.siguoweb.service.impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.mdicommon.domain.dto.BalonesGLPDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaActuacionDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.PghBalon;
import gob.osinergmin.siguoweb.domain.PghTanque;
import gob.osinergmin.siguoweb.domain.PghValvulaActuacion;
import gob.osinergmin.siguoweb.domain.builder.BalonGLPBuilder;
import gob.osinergmin.siguoweb.domain.builder.ProductoBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueBuilder;
import gob.osinergmin.siguoweb.domain.builder.ValvulaActuacionBuilder;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.BalonesGLPService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

@Service//("BalonesGLPService")
public class BalonesGLPServiceImpl implements BalonesGLPService{
	
	
	private static final Logger log = LoggerFactory.getLogger(BalonesGLPServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	

	@Override
	@SuppressWarnings("unchecked")
	@Transactional	
	public List<BalonesGLPDTO> listar(Long idUnidadSupervisada){

		List<BalonesGLPDTO> listarDTO= new ArrayList<BalonesGLPDTO>();
		try{
			log.info("Entrando al listar la tabla PGH_BALON Imple.....");
			
			Map<String, Object> parameters = new HashMap<String, Object>();
	        parameters.put("idUnidadSupervisada",idUnidadSupervisada);
	        parameters.put("estado", Constantes.ESTADO_ACTIVO);
			List<PghBalon> listaPghBalon = new ArrayList<PghBalon>();
			listaPghBalon = crudService.findByNamedQuery("PghBalon.findBalonesProducto", parameters);				
			
			listarDTO = BalonGLPBuilder.getListAlmacenamientoBalonesGLPDTO(listaPghBalon);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		log.info("Se listó correctamente la tabla PGH_BALON.....");
		return listarDTO;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	@Transactional
	
	public List<ProductoDTO> getTipoCilindro(){
		
		List<ProductoDTO> retorno = null;
		
		Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("estado", Constantes.ESTADO_ACTIVO);
        
		List<MdiProducto> listMdi = crudService.findByNamedQuery("MdiProducto.findByEstadoCilindro", parameters);
		
		retorno= ProductoBuilder.listMdiProducto(listMdi);
		return retorno;
	}

	@Override
	@SuppressWarnings("unchecked")
	@Transactional
	
	public Map<String, Object> guardarBalonGLP(BalonesGLPDTO balonGLPDTO,
			UsuarioDTO usuario) {
		log.info("Neg guardarBalonGLP");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghBalon registro = BalonGLPBuilder.getPghBalon(balonGLPDTO);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
        	crudService.create(registro);
			retorno.put("BalonGLP",BalonGLPBuilder.getBalonGLPDTO(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
        	log.error("",ex);
        }
		return retorno;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	@Transactional
	
	public Map<String, Object> actualizarBalonGLP(BalonesGLPDTO balonGLPDTO,
			UsuarioDTO usuario) {
		log.info("Neg guardarBalonGLP");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghBalon registro = BalonGLPBuilder.getPghBalon(balonGLPDTO);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
        	crudService.update(registro);
			retorno.put("BalonGLP",BalonGLPBuilder.getBalonGLPDTO(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
        	log.error("",ex);
        }
		return retorno;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	@Transactional
	
	public Map<String, Object> eliminarBalonGLP(Long idBalon,
			UsuarioDTO usuario) {
		log.info("Neg eliminarBalonGLP");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghBalon registro = crudService.find(idBalon, PghBalon.class);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_INACTIVO);
        	crudService.update(registro);
			retorno.put("BalonGLP",BalonGLPBuilder.getBalonGLPDTO(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
        	log.error("",ex);
        }
		return retorno;
	}



	
}
	

