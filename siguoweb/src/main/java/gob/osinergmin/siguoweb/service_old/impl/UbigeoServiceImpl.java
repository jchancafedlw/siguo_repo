package gob.osinergmin.siguoweb.service_old.impl;


import java.util.List;
import javax.inject.Inject;
import org.springframework.stereotype.Service;
//import gob.osinergmin.siguocommon.domain.dto.UbigeoDTO;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarDistritos;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarProvincias;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarUbigeo;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarUbigeosPorDistritos;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarDepartamentos;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarDistritos;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarProvincias;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarUbigeo;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarUbigeosPorDistritos;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.UbigeoEndpoint;
import gob.osinergmin.siguoweb.service_old.UbigeoService;
import gob.osinergmin.siguoweb.service_old.exception.UbigeoException;

/**
 * 
 *
 * @author Erick Ortiz Gil
 * @version 1.0 07/01/2014	
 * @see
 */
@Service("ubigeoService")
public class UbigeoServiceImpl implements UbigeoService {
	
//	@Inject
//	private UbigeoEndpoint ubigeoEndpoint;
//
//	@Override
//	public List<UbigeoDTO> obtenerListadoDepartamentos() {
//		ResponseBuscarDepartamentos response = ubigeoEndpoint.buscarDepartamentos();
//		List<UbigeoDTO> listaDepartamentos = response.getDepartamentos();
//		return listaDepartamentos;
//	}
//
//	@Override
//	public List<UbigeoDTO> obtenerListadoProvincias(String codigoDepartamento) {
//		RequestBuscarProvincias request = new RequestBuscarProvincias();
//		request.setCodigoDepartamento(codigoDepartamento);
//		
//		ResponseBuscarProvincias response = ubigeoEndpoint.buscarProvincias(request);
//		List<UbigeoDTO> listaProvincias = response.getProvincias();
//		return listaProvincias;
//	}
//
//	@Override
//	public List<UbigeoDTO> obtenerListadoDistritos(String codigoDepartamento,
//			String codigoProvincia) {
//		RequestBuscarDistritos request = new RequestBuscarDistritos();
//		request.setCodigoDepartamento(codigoDepartamento);
//		request.setCodigoProvincia(codigoProvincia);		
//		ResponseBuscarDistritos response = ubigeoEndpoint.buscarDistritos(request);
//		List<UbigeoDTO> listaDistritos = response.getDistritos();
//		return listaDistritos;
//	}
//
//	@Override
//	public UbigeoDTO obtenetUbigeoPorCodigo(String codigoDepartamento,
//			String codigoProvincia, String codigoDistrito) {
//		RequestBuscarUbigeo request = new RequestBuscarUbigeo();
//		request.setCodigoDepartamento(codigoDepartamento);
//		request.setCodigoProvincia(codigoProvincia);
//		request.setCodigoDistrito(codigoDistrito);
//		ResponseBuscarUbigeo response = ubigeoEndpoint.buscarUbigeo(request);
//		return response.getUbigeo();		
//	}
//
////	@Override
////	public Map<String, UbigeoDTO> obtenerMapDistritos(List<UbigeoDTO> listaDistritos) throws UbigeoException{
////		Map<String, UbigeoDTO> map = new HashMap<String, UbigeoDTO>();
////		RequestBuscarUbigeosPorDistritos requestUbigeo = new RequestBuscarUbigeosPorDistritos();
////		requestUbigeo.setDistritos(listaDistritos);		
////		//Se consume el webservice de busqueda de ubigeos
////		ResponseBuscarUbigeosPorDistritos responseUbigeo = ubigeoEndpoint.buscarUbigeosPorDistritos(requestUbigeo);
////		if (responseUbigeo != null && responseUbigeo.getRespuesta()!= null && Respuesta.SUCCESS.equals(responseUbigeo.getRespuesta().getResultado())){
////			List<UbigeoDTO> listaUbigeo = responseUbigeo.getUbigeos();
////			if (listaUbigeo != null && listaUbigeo.size() > 0){
////				//Se crea el map de ubigeos				
////				StringBuffer codigo = null;
////				for (UbigeoDTO ubigeo : listaUbigeo){
////					codigo = new StringBuffer();
////					codigo.append(ubigeo.getCodigoDepartamento());
////					codigo.append(ubigeo.getCodigoProvincia());
////					codigo.append(ubigeo.getCodigoDistrito());
////					map.put(codigo.toString(), ubigeo);
////				}
////			}
////		}else{
////			throw new UbigeoException(responseUbigeo!=null?responseUbigeo.getRespuesta().getMensaje():"Error al buscar lista de distritos");
////		}					
////		return map;
////	}

}
