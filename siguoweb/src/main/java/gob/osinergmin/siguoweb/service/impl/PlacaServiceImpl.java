package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.siguoweb.domain.PghPlaca;
import gob.osinergmin.siguoweb.domain.builder.PlacaBuilder;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.PlacaService;
import gob.osinergmin.siguoweb.service.exception.PlacaException;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementacion de servicio local
 * @author eortiz
 *
 */
@Service
public class PlacaServiceImpl implements PlacaService{
	
	private static final Logger LOG = LoggerFactory.getLogger(PlacaServiceImpl.class);
	
	@Inject
	private CrudService crudService;

	@Override
	@Transactional(rollbackFor=PlacaException.class)
	public Long crearPlaca(PlacaViewDTO placa, UsuarioViewDTO usuario)
			throws PlacaException {
		LOG.info("inicio crearPlaca");		
		Long idPlaca = null;
		try{
			//si es principal cambiar principal a cero para las otras placas
			if(placa.getPrincipal().equals(Constantes.CONSTANTE_BOOLEANO_TRUE)){
				Map<String, Object> parameters = new HashMap<String, Object>();
				parameters.put("idUnidadSupervisada", placa.getIdUnidadSupervisada());
				parameters.put("estado", Constantes.CONSTANTE_BOOLEANO_TRUE);
				List<PghPlaca> listaPlacas = crudService.findByNamedQuery("PghPlaca.findByUnidad", parameters);
				for(PghPlaca placaItem : listaPlacas){
					placaItem.setPrincipal("0");
					placaItem.setDatosAuditoria(usuario);
					crudService.update(placaItem);
				}
			}
			PghPlaca mdiPlaca = PlacaBuilder.getPghPlaca(placa);
			mdiPlaca.setNombre(mdiPlaca.getNumeroPlaca());
			mdiPlaca.setEstado("1");
			mdiPlaca.setDatosAuditoria(usuario);
			mdiPlaca = crudService.create(mdiPlaca);
//			placaView = PlacaWSBuilder.getPlacaViewDTO(mdiPlaca);
//			placaView.setTipoPlaca(placa.getTipoPlaca());
			idPlaca = mdiPlaca.getIdPlaca();
			LOG.info("fin crearPlaca");
		}catch(Exception ex){
			LOG.error("error crearPlaca", ex);
			throw new PlacaException(ex);
		}	
		return idPlaca;
	}

	@Override
	@Transactional(rollbackFor=PlacaException.class)
	public Long editarPlaca(PlacaViewDTO placa, UsuarioViewDTO usuario)
			throws PlacaException {
		LOG.info("inicio editarPlaca");
		Long idPlaca = null;	
		try{
			if(placa.getPrincipal().equals(Constantes.CONSTANTE_BOOLEANO_TRUE)){
				Map<String, Object> parameters = new HashMap<String, Object>();
				parameters.put("idUnidadSupervisada", placa.getIdUnidadSupervisada());
				parameters.put("estado", Constantes.CONSTANTE_BOOLEANO_TRUE);
				List<PghPlaca> listaPlacas = crudService.findByNamedQuery("PghPlaca.findByUnidad", parameters);
				for(PghPlaca placaItem : listaPlacas){
					placaItem.setPrincipal(Constantes.CONSTANTE_BOOLEANO_FALSE);
					placaItem.setDatosAuditoria(usuario);
					crudService.update(placaItem);
				}
			}
			PghPlaca mdiPlaca = PlacaBuilder.getPghPlaca(placa);
			mdiPlaca.setNombre(mdiPlaca.getNumeroPlaca());
			mdiPlaca.setDatosAuditoria(usuario);
			mdiPlaca = crudService.update(mdiPlaca);
			idPlaca = mdiPlaca.getIdPlaca();
			LOG.info("fin editarPlaca");
		}catch(Exception ex){
			LOG.error("error editarPlaca", ex);
			throw new PlacaException(ex);
		}
		return idPlaca;
	}

//	@Override
//	@Transactional(rollbackFor=PlacaException.class)
//	public Long eliminarPlaca(Long idPlaca, UsuarioViewDTO usuario)
//			throws PlacaException {
//		LOG.info("inicio eliminarPlaca");
//		try{
//			PghPlaca mdiPlaca = crudService.find(idPlaca, PghPlaca.class);
//			if(mdiPlaca!=null){
//				mdiPlaca.setEstado("0");
//				mdiPlaca.setDatosAuditoria(usuario);
//				mdiPlaca = crudService.update(mdiPlaca);
//				idPlaca = mdiPlaca.getIdPlaca();
//			}else{
//				throw new PlacaException("id placa no encontrado");
//			}
//		}catch(PlacaException ex){
//			LOG.error("error eliminarPlaca", ex);
//			throw ex;
//		}catch(Exception ex){
//			LOG.error("error eliminarPlaca", ex);
//			throw new PlacaException(ex);
//		}
//		return idPlaca;
//	}
	
	@Override
	@Transactional(rollbackFor=PlacaException.class)
	public Long eliminarPlaca(Long idPlaca, UsuarioViewDTO usuario)
			throws PlacaException {
		LOG.info("inicio eliminarPlaca");
		try{
			PghPlaca mdiPlaca = crudService.find(idPlaca, PghPlaca.class);
			if(mdiPlaca!=null){
				crudService.delete(mdiPlaca);
//				mdiPlaca.setEstado("0");
//				mdiPlaca.setDatosAuditoria(usuario);
//				mdiPlaca = crudService.update(mdiPlaca);
//				idPlaca = mdiPlaca.getIdPlaca();
			}else{
				throw new PlacaException("id placa no encontrado");
			}
		}catch(PlacaException ex){
			LOG.error("error eliminarPlaca", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error eliminarPlaca", ex);
			throw new PlacaException(ex);
		}
		return idPlaca;
	}	
		
	
}
