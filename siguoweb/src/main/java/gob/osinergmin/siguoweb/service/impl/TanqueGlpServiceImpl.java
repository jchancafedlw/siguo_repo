package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.dto.TanqueGlpDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.PghTanqueGlp;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.TanqueGlpService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TanqueGlpServiceImpl implements TanqueGlpService{
	
	private static final Logger LOG = LoggerFactory.getLogger(TanqueGlpServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Override
	@Transactional
	public List<TanqueGlpDTO> listarTanquesGlp(TanqueGlpDTO tanqueGlpDTO) {
		List<TanqueGlpDTO> tanqueGlpDTOLst = null;
		try {
			LOG.info("BMC - listarTanquesGlp - Inicio");
			List<PghTanqueGlp> pghTanqueGlpLst = getFindQueryTanqueGlp(tanqueGlpDTO);
			tanqueGlpDTOLst = TanqueGlpBuilder.getTanqueGlpDTOLst(pghTanqueGlpLst);
		}catch(Exception e){
			LOG.error("Error listarTanquesGlp: "+e.getMessage());
		}
		return tanqueGlpDTOLst;
	}
	
	private List<PghTanqueGlp> getFindQueryTanqueGlp(TanqueGlpDTO tanqueGlpDTO) {
		List<PghTanqueGlp> pghTanqueGlpLst = new ArrayList<PghTanqueGlp>();
		try {
			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put("idUnidadSupervisada", tanqueGlpDTO.getIdUnidadSupervisada());
			parametros.put("estado", tanqueGlpDTO.getEstado());
			pghTanqueGlpLst = crudService.findByNamedQuery("PghTanqueGlp.findByUnidad", parametros);
		}catch(Exception e){
			LOG.error("Error getFindQueryTanqueGlp: "+e.getMessage());
		}
		return pghTanqueGlpLst;
	}
	
	@Override
	@Transactional
	public TanqueGlpDTO getTanqueGlpById(TanqueGlpDTO tanqueGlpDto) {
		TanqueGlpDTO tanqueGlpDtoResult = new TanqueGlpDTO();
		List<PghTanqueGlp> pghTanqueGlpLst = new ArrayList<PghTanqueGlp>();
		try {
			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put("idTanqueGlp", tanqueGlpDto.getIdTanqueGlp());
			pghTanqueGlpLst = crudService.findByNamedQuery("PghTanqueGlp.findByIdTanqueGlp", parametros);
			tanqueGlpDtoResult = TanqueGlpBuilder.getTanqueGlpDTO(pghTanqueGlpLst.get(0));
		}catch(Exception e){
			LOG.error("Error getTanqueGlpById: "+e.getMessage());
		}
		return tanqueGlpDtoResult;
	}
	
	@Override
	@Transactional
	public Map<String, Object> guardarTanqueGlp(TanqueGlpDTO tanqueGlpDTO, UsuarioDTO usuarioDTO){
		LOG.info("BMC - TanquesGLPServiceImpl.java - guardarTanqueGlp - Inicio");
		
		Map<String, Object> retorno = new HashMap<String, Object>();
		
		try{
			PghTanqueGlp registro = TanqueGlpBuilder.getPghTanqueGlp(tanqueGlpDTO);
			registro.setDatosAuditoria(usuarioDTO);
			registro.setEstado(ConstantesWeb.ESTADO_ACTIVO);
			crudService.create(registro);
			retorno.put("TanqueGlp",TanqueGlpBuilder.getTanqueGlpDTO(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("Error guardarTanqueGlp",ex);
        }
		return retorno;
	}
	
	@Override
	@Transactional
	public Map<String, Object> updateTanqueGlp(TanqueGlpDTO tanqueGlpDto, UsuarioDTO usuarioDto){
		Map<String, Object> resultado = new HashMap<String, Object>();
		try{
			PghTanqueGlp pghTanqueGlp = TanqueGlpBuilder.getPghTanqueGlp(tanqueGlpDto);
			pghTanqueGlp.setDatosAuditoria(usuarioDto);
			pghTanqueGlp.setEstado(Constantes.CONSTANTE_ACTIVO);
			crudService.update(pghTanqueGlp);
			resultado.put("TanqueGlp",TanqueGlpBuilder.getTanqueGlpDTO(pghTanqueGlp));
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
		}catch(Exception ex){
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("Error updateTanqueGlp",ex);
        }
		return resultado;
	}
	
	@Override
	@Transactional
	public TanqueGlpDTO deleteTanqueGlp(Long idTanqueGlp, String estado, UsuarioDTO usuarioDto) {
		TanqueGlpDTO resultado = null;
		try{
			PghTanqueGlp pghTanqueGlp = crudService.find(idTanqueGlp, PghTanqueGlp.class);
			pghTanqueGlp.setDatosAuditoria(usuarioDto);
			pghTanqueGlp.setEstado(estado);
            crudService.update(pghTanqueGlp);
            resultado = TanqueGlpBuilder.getTanqueGlpDTO(pghTanqueGlp);
		}catch(Exception ex){
			LOG.error("Error deleteTanqueGlp",ex);
        }
		return resultado;
	}
}
