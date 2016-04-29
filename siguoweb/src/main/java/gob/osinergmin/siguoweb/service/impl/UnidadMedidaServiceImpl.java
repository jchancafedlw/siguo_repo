package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadMedidaInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadMedidaOutRO;
import gob.osinergmin.mdicommon.remote.UnidadMedidaEndpoint;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UnidadMedidaWSBuilder;
import gob.osinergmin.siguoweb.service.exception.EmpresaSupervisadaException;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;

@Service
public class UnidadMedidaServiceImpl implements UnidadMedidaService{
	private static final Logger LOG = LoggerFactory.getLogger(UnidadMedidaServiceImpl.class);
	
	@Inject
	private UnidadMedidaEndpoint unidadMedidaEndpoint;
	
	@Override
	public UnidadMedidaViewDTO buscarUnidadMedidaPorAbbr(String abbr) throws UnidadMedidaException {
		UnidadMedidaViewDTO umView = null;
		try{
			ObtenerUnidadMedidaInRO request = new ObtenerUnidadMedidaInRO();
			ObtenerUnidadMedidaOutRO response = null;	
			request.setActivo("1");
			request.setNombreCorto(abbr);
			response = unidadMedidaEndpoint.obtenerUnidadMedida(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				if(!CollectionUtils.isEmpty(response.getListaUnidadMedida())){
					//devolver el primero
					umView = UnidadMedidaWSBuilder.getUnidadMedidaView(response.getListaUnidadMedida().get(0));
				}else{
					throw new UnidadMedidaException("No se encontraron unidades de medida para abbr="+abbr+" "+response.getMensaje());
				}								
			}else{
				throw new UnidadMedidaException("Error al consumir web service obtenerEmpresasSupervisadas "+response.getMensaje());
			}
		}catch(UnidadMedidaException ex){
			LOG.error("error buscarUnidadMedidaPorAbbr", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarUnidadMedidaPorAbbr", ex);
			throw new UnidadMedidaException(ex);
		}
		return umView;
	}

	@Override
	public List<UnidadMedidaViewDTO> buscarUnidadMedidaPorIds(List<Long> listaIds)
			throws UnidadMedidaException {
		List<UnidadMedidaViewDTO> umView = null;
		try{
			ObtenerUnidadMedidaInRO request = new ObtenerUnidadMedidaInRO();
			ObtenerUnidadMedidaOutRO response = null;	
			request.setActivo("1");
			request.setListaIds(listaIds);
			response = unidadMedidaEndpoint.obtenerUnidadMedida(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				umView = UnidadMedidaWSBuilder.getListaUnidadMedidaView(response.getListaUnidadMedida());							
			}else{
				throw new UnidadMedidaException("Error al consumir web service obtenerEmpresasSupervisadas "+response.getMensaje());
			}
		}catch(UnidadMedidaException ex){
			LOG.error("error buscarUnidadMedidaPorAbbr", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarUnidadMedidaPorAbbr", ex);
			throw new UnidadMedidaException(ex);
		}
		return umView;
	}
	
}
