package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamiento;
import gob.osinergmin.siguoweb.domain.PghTanqueGnl;
import gob.osinergmin.siguoweb.domain.builder.TanqueGnlBuilder;
import gob.osinergmin.siguoweb.dto.TanqueGnlDTO;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.TanqueGnlService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.UtilComunes;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TanqueGnlServiceImpl implements TanqueGnlService{
	
	private static final Logger LOG = LoggerFactory.getLogger(TanqueGnlServiceImpl.class);
	
	@Inject
	private CrudService crudService;

	@Override
	@Transactional(readOnly = true)
	public List<TanqueGnlDTO> listarTanquesGnl(TanqueGnlDTO criteria) {
		List<TanqueGnlDTO> result = new ArrayList<TanqueGnlDTO>();
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("idUnidadSupervisada", criteria.getIdUnidadSupervisada());
		parametros.put("tipoTanque", criteria.getTipoTanque());
		parametros.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		List<PghTanqueGnl> domains = crudService.findByNamedQuery("PghTanqueGnl.findByUnidadSupervisada", parametros);
		for( PghTanqueGnl domain: domains ){
			TanqueGnlDTO dto = TanqueGnlBuilder.getDtoTanqueGnl(domain);
			dto.setMesFabricacion(getDescripcionMaestroColumna(domain.getIdMesFabricacion()));
			dto.setSubtipoTanque(getDescripcionMaestroColumna(domain.getIdSubtipoTanque()));
			result.add(dto);
		}
		return result;
	}

	@Override
	@Transactional(readOnly = false)
	public void guardarTanqueGnl(TanqueGnlDTO dto) {
		LOG.info("TanqueGnlServiceImpl - guardarTanqueGnl - Inicio");
		
		PghTanqueGnl domain = TanqueGnlBuilder.getDominioTanqueGnl(dto);
		boolean update = domain.getIdTanqueGnl() != null;
		if( !update ){
			Integer numero = obtenerNuevoNumeroTanqueGnl(dto.getIdUnidadSupervisada(), dto.getTipoTanque());
			domain.setNumero(numero);
			
			crudService.create(domain);
			dto.setIdTanqueGnl(domain.getIdTanqueGnl());
		}else{
			crudService.update(domain);
			eliminarEquipamientoTanqueGnl(domain.getIdTanqueGnl());
		}
	
		if( !UtilComunes.isEmptyCollection(dto.getEquipamientoTanqueEstacionario()) ){
			List<PghTanqueEquipamiento> equipamiento = TanqueGnlBuilder.getDominioTanqueEquipamiento(domain, update, Constantes.DOMINIO_EQUIP_TANQUE_EST_GNL, dto.getEquipamientoTanqueEstacionario());
			crudService.create(equipamiento);
		}
		
		if( !UtilComunes.isEmptyCollection(dto.getEquipamientoTanqueMovil()) ){
			List<PghTanqueEquipamiento> equipamiento = TanqueGnlBuilder.getDominioTanqueEquipamiento(domain, update, Constantes.DOMINIO_EQUIP_TANQUE_MOV_GNL, dto.getEquipamientoTanqueMovil());
			crudService.create(equipamiento);
		}
		
		LOG.info("TanqueGnlServiceImpl - guardarTanqueGnl - Fin");
	}

	@Override
	@Transactional(readOnly = false)
	public void eliminarTanqueGnl(Long id, UsuarioDTO usuarioDto) {
		PghTanqueGnl domain = crudService.find(id, PghTanqueGnl.class);
		domain.setUsuarioActualizacion(usuarioDto.getCodigo());
		domain.setIpActualizacion(usuarioDto.getTerminal());
		domain.setFechaActualizacion(new Date());
		domain.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
        crudService.update(domain);
	}
	
	@Override
	@Transactional(readOnly = true)
	public TanqueGnlDTO obtenerTanqueGnlById(TanqueGnlDTO dto) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("idTanqueGnl", dto.getIdTanqueGnl());
		
		List<PghTanqueGnl> domains = crudService.findByNamedQuery("PghTanqueGnl.findById", parametros);
		if( UtilComunes.isEmptyCollection(domains) ){
			throw new BusinessException("El Tanque de GNL no existe");
		}
		
		TanqueGnlDTO result = TanqueGnlBuilder.getDtoTanqueGnl(domains.get(0));
		
		List<PghTanqueEquipamiento> equipamientoEstacionario = obtenerEquipamientosByTanqueGnlAndTipo(result.getIdTanqueGnl(), Constantes.DOMINIO_EQUIP_TANQUE_EST_GNL);
		for(PghTanqueEquipamiento e: equipamientoEstacionario){
			result.getEquipamientoTanqueEstacionario().add(e.getIdEquipamiento().toString());
		}
		
		List<PghTanqueEquipamiento> equipamientoMovil = obtenerEquipamientosByTanqueGnlAndTipo(result.getIdTanqueGnl(), Constantes.DOMINIO_EQUIP_TANQUE_MOV_GNL);
		for(PghTanqueEquipamiento e: equipamientoMovil){
			result.getEquipamientoTanqueMovil().add(e.getIdEquipamiento().toString());
		}
		return result;
	}
	
	@Override
	@Transactional(readOnly = true)
	public Integer obtenerNuevoNumeroTanqueGnl(Long idUnidadSupervisada, String tipoTanque) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idUnidadSupervisada", idUnidadSupervisada);
		parameters.put("tipoTanque", tipoTanque);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		return (Integer) crudService.findByNamedQuerySingleResult("PghTanqueGnl.getNuevoNumero", parameters);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Long> obtenerUnidadesSupervisadasTanquesGnl() {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		return crudService.findByNamedQuery("PghTanqueGnl.findUnidadesSupervisadas", parameters);
	}
	
	private void eliminarEquipamientoTanqueGnl(Long idTanqueGnl) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGnl", idTanqueGnl);
		
		crudService.actualizarByNamedQuery("PghTanqueEquipamiento.deleteByTanqueGnl", parameters);
	}
	
	private List<PghTanqueEquipamiento> obtenerEquipamientosByTanqueGnlAndTipo(Long idTanqueGnl, String tipo) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGnl", idTanqueGnl);
		parameters.put("tipoEquipamiento", tipo);
		
		return crudService.findByNamedQuery("PghTanqueEquipamiento.findByTanqueGnl", parameters);
	}

	private String getDescripcionMaestroColumna(Long id){
		if( id == null ){
			return null;
		}

		MdiMaestroColumna domain = (MdiMaestroColumna) crudService.find(id, MdiMaestroColumna.class);
		if( domain == null ){
			return null;
		}
		return domain.getDescripcion();
	}

}
