package gob.osinergmin.siguoweb.service_old.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
//import gob.osinergmin.siguocommon.domain.dto.EmpresaSupervisadaDTO;
//import gob.osinergmin.siguocommon.domain.dto.MaestroColumnaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UbigeoDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroEmpresaSupervisada;
//import gob.osinergmin.siguocommon.domain.ui.FiltroMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarEmpresaSupervisada;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarEmpresaSupervisadaCompleto;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarUbigeosPorDistritosMap;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarEmpresaSupervisada;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarEmpresaSupervisadaCompleto;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarUbigeosPorDistritosMap;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.EmpresaSupervisadaEndpoint;
//import gob.osinergmin.siguocommon.remote.MaestroColumnaEndpoint;
//import gob.osinergmin.siguocommon.remote.UbigeoEndpoint;
//import gob.osinergmin.siguoweb.domain_old.dto.DireccionEmpresaSupDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.EmpresaSupervisadaDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.RepresentanteLegalDTOView;
import gob.osinergmin.siguoweb.service_old.EmpresaSupervisadaService;
import gob.osinergmin.siguoweb.service.exception.EmpresaSupervisadaException;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

//@Service("empresaSupervisadaService")
public class EmpresaSupervisadaServiceImpl implements EmpresaSupervisadaService{
//    
//    @Inject
//    private EmpresaSupervisadaEndpoint empresaSupervisadaEndpoint;
//    @Inject
//    private MaestroColumnaEndpoint maestroColumnaEndpoint;
//    @Inject
//    private UbigeoEndpoint ubigeoEndpoint;
        
//    @Override
//	public Map<String, Object> crearEmpresaSupervisada(EmpresaSupervisadaDTO_old empresaSupervisada, UsuarioDTO usuario,
//			MaestroColumnaDTO maestroColumna, DireccionEmpresaSupDTO direccionEmpresaSup) {
//		Map<String, Object> salida = new HashMap<String, Object>();
            
//        RequestCrearEmpresaSupervisada requestEmpresaSupervisada = new RequestCrearEmpresaSupervisada();
//		requestEmpresaSupervisada.setEmpresaSupervisada(empresaSupervisada);
//		requestEmpresaSupervisada.setUsuario(usuario);
//		requestEmpresaSupervisada.setMaestroColumna(maestroColumna);
//		requestEmpresaSupervisada.setDireccionEmpresaSup(direccionEmpresaSup);
//        		
//		ResponseCrearEmpresaSupervisada responseEmpresaSupervisada = empresaSupervisadaEndpoint.crearEmpresaSupervisada(requestEmpresaSupervisada);
//        if(!responseEmpresaSupervisada.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//            salida.put(ConstantesWeb.VV_MENSAJE,responseEmpresaSupervisada.getRespuesta().getMensaje());
//             return salida;
//        }
//                  
//        salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//        return salida;
//    }
//    
//    @Override
//    public Map<String, Object> buscarEmpresaSupervisada(FiltroEmpresaSupervisada filtro) throws EmpresaSupervisadaException{
//		Map<String, Object> salida = new HashMap<String, Object>();
//		List<EmpresaSupervisadaDTOView> listaEmpresas = null;
//		Long contador = 0L;
//		Map<Long, MaestroColumnaDTO> mapTipoPersona = null;
//		Map<Long, MaestroColumnaDTO> mapTipoIdentificacion = null;
//		try{
//			mapTipoPersona = getMaestroColumnaMap(Constantes.DOMINIO_TIPO_PERSONA);
//			mapTipoIdentificacion = getMaestroColumnaMap(Constantes.DOMINIO_TIPO_IDENTIFICACION);
//		}catch(Exception e){
//			throw new EmpresaSupervisadaException(e);
//		}	
////		ResponseBuscarMaestroColumna responseMaestro = null;
////		RequestBuscarMaestroColumna requestMaestro = null;
////		FiltroMaestroColumna filtroMaestro = null;						
////		Map<Long, MaestroColumnaDTO> mapTipoPersona = null;
////		Map<Long, MaestroColumnaDTO> mapTipoIdentificacion = null;
////		//buscar Tipos persona		
////		filtroMaestro = new FiltroMaestroColumna();
////		filtroMaestro.setDominio(Constantes.CODIGO_TIPO_PERSONA);
////		requestMaestro = new RequestBuscarMaestroColumna();
////		requestMaestro.setFiltro(filtroMaestro);				
////		responseMaestro = maestroColumnaEndpoint.buscarMaestroColumna(requestMaestro);
////		if(responseMaestro.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
////			mapTipoPersona = maestroListtoMap(responseMaestro.getListado());
////		}
////		//buscar Tipos identificacion		
////		filtroMaestro = new FiltroMaestroColumna();
////		filtroMaestro.setDominio(Constantes.CODIGO_TIPO_IDENTIFICACION);
////		requestMaestro = new RequestBuscarMaestroColumna();
////		requestMaestro.setFiltro(filtroMaestro);				
////		responseMaestro = maestroColumnaEndpoint.buscarMaestroColumna(requestMaestro);
////		if(responseMaestro.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
////			mapTipoIdentificacion = maestroListtoMap(responseMaestro.getListado());
////		}										
//		RequestBuscarEmpresaSupervisada requestBuscarEmpresaSupervisada = new RequestBuscarEmpresaSupervisada();
//		requestBuscarEmpresaSupervisada.setFiltroEmpresaSupervisada(filtro);
//		ResponseBuscarEmpresaSupervisada responseEmpresaSupervisada;
//		responseEmpresaSupervisada = empresaSupervisadaEndpoint.buscarEmpresaSupervisada(requestBuscarEmpresaSupervisada);
//		
//		if (responseEmpresaSupervisada!=null && responseEmpresaSupervisada.getRespuesta()!=null && Respuesta.SUCCESS.equals(responseEmpresaSupervisada.getRespuesta().getResultado())){
//			contador = responseEmpresaSupervisada.getContador();
//			listaEmpresas = new ArrayList<EmpresaSupervisadaDTOView>(); 		//responseUnidad.getListUnidadMedida();
//			MaestroColumnaDTO columna = null;
//			for(EmpresaSupervisadaDTO empresaDTO : responseEmpresaSupervisada.getListado()){
//				EmpresaSupervisadaDTOView empresaDtoView = new EmpresaSupervisadaDTOView(empresaDTO);
//				//tipo persona
//				columna = mapTipoPersona.get(empresaDTO.getTipoEmpresa());
//				if(columna!=null){
//					empresaDtoView.setCodigoTipoEmpresa(columna.getCodigo());
//					empresaDtoView.setDescripcionTipoEmpresa(columna.getDescripcion());
//				}
//				//tipo identificacion
//				columna = mapTipoIdentificacion.get(empresaDTO.getTipoIdentificacion());
//				if(columna!=null){
//					empresaDtoView.setCodigoTipoIdentificacion(columna.getCodigo());
//					empresaDtoView.setDescripcionTipoIdentificacion(columna.getDescripcion());
//				}
//				listaEmpresas.add(empresaDtoView);
//			}
//		}else{
//			String mensaje = responseEmpresaSupervisada!=null?responseEmpresaSupervisada.getRespuesta().getMensaje():"Error al buscar empresas supervisadas";
//			throw new EmpresaSupervisadaException(mensaje);
//		}	
//		salida.put(ConstantesWeb.VV_LISTADO, listaEmpresas);
//		salida.put(ConstantesWeb.VV_CUENTA, contador);		
//		return salida;
//    }
//    
//    private Map<Long, MaestroColumnaDTO> maestroListtoMap(List<MaestroColumnaDTO> listaMaestro){
//    	Map<Long, MaestroColumnaDTO> map = new HashMap<Long, MaestroColumnaDTO>();
//    	for(MaestroColumnaDTO col : listaMaestro){
//    		map.put(col.getIdMaestroColumna(), col);
//    	}
//    	return map;
//    }
//    
//    private Map<Long, MaestroColumnaDTO> getMaestroColumnaMap(String dominio) throws Exception{
//    	Map<Long, MaestroColumnaDTO> map = null;
//    	ResponseBuscarMaestroColumna responseMaestro = null;
//		RequestBuscarMaestroColumna requestMaestro = null;
//		FiltroMaestroColumna filtroMaestro = null;	
//		filtroMaestro = new FiltroMaestroColumna();
//		filtroMaestro.setDominio(dominio);
//		requestMaestro = new RequestBuscarMaestroColumna();
//		requestMaestro.setFiltro(filtroMaestro);
//		responseMaestro = maestroColumnaEndpoint.buscarMaestroColumna(requestMaestro);
//		if(responseMaestro.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			map = maestroListtoMap(responseMaestro.getListado());
//		}else{
//			throw new Exception(responseMaestro.getRespuesta().getMensaje());
//		}		
//    	return map;
//    }
//
//	@Override
//	public Map<String, Object> obtenerEmpresaSupervisadaPorId(Long idEmpresaSupervisada) throws EmpresaSupervisadaException{
//		
//		Map<String, Object> salida = new HashMap<String, Object>();
//		EmpresaSupervisadaDTO empresaDTO = null;
//		Map<Long, MaestroColumnaDTO> mapTipoPersona = null;
//		Map<Long, MaestroColumnaDTO> mapTipoIdentificacion = null;
//		Map<Long, MaestroColumnaDTO> mapTipoVia = null;
//		Map<Long, MaestroColumnaDTO> mapTipoDireccion = null;
//		Map<String, UbigeoDTO> mapUbigeos = null;
//		MaestroColumnaDTO columna = null;
//				
//		
//		//Se crea el filtro de busqueda de empresas						
//		RequestBuscarEmpresaSupervisadaCompleto requestBuscarEmpresaSupervisadaCompleto = new RequestBuscarEmpresaSupervisadaCompleto();
//		requestBuscarEmpresaSupervisadaCompleto.setIdEmpresaSupervisada(idEmpresaSupervisada);
//		
//		//Se consume el webservice de busqueda de empresas
//		ResponseBuscarEmpresaSupervisadaCompleto responseEmpresaSupervisadaCompleto = empresaSupervisadaEndpoint.buscarEmpresaSupervisadaCompleto(requestBuscarEmpresaSupervisadaCompleto);		
//		if (responseEmpresaSupervisadaCompleto != null && 
//			responseEmpresaSupervisadaCompleto.getRespuesta() != null &&
//			responseEmpresaSupervisadaCompleto.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			
//			try{
//				mapTipoPersona = getMaestroColumnaMap(Constantes.DOMINIO_TIPO_PERSONA);
//				mapTipoIdentificacion = getMaestroColumnaMap(Constantes.DOMINIO_TIPO_IDENTIFICACION);
//				mapTipoVia = getMaestroColumnaMap(Constantes.DOMINIO_TIPO_VIA);
//				mapTipoDireccion = getMaestroColumnaMap(Constantes.DOMINIO_TIPO_DIRECCION);
//			}catch(Exception e){
//				throw new EmpresaSupervisadaException(e);
//			}	
//			
//			EmpresaSupervisadaDTOView empresaView = null;
//			List<DireccionEmpresaSupDTOView> listaDireccionesView = null;
//			List<RepresentanteLegalDTOView> listaRepresentantesView = null;
//						
//			//FIXEANDO empresa supervisada
//			//Se obtiene la empresa
//			empresaView = new EmpresaSupervisadaDTOView();
//			empresaDTO = responseEmpresaSupervisadaCompleto.getEmpresaSupervisada();			
//			empresaView.setEmpresa(empresaDTO);
//			columna = mapTipoPersona.get(empresaDTO.getTipoEmpresa());
//			
//			if(columna!=null){
//				empresaView.setCodigoTipoEmpresa(columna.getCodigo());
//				empresaView.setDescripcionTipoEmpresa(columna.getDescripcion());
//			}
//			
//			//tipo identificacion
//			columna = mapTipoIdentificacion.get(empresaDTO.getTipoIdentificacion());
//			if(columna!=null){
//				empresaView.setCodigoTipoIdentificacion(columna.getCodigo());
//				empresaView.setDescripcionTipoIdentificacion(columna.getDescripcion());
//			}		
//			
//			//FIXEANDO lista de direccionDTO
//			listaDireccionesView = DireccionEmpresaSupDTOView.toDireccionViewList(responseEmpresaSupervisadaCompleto.getListaDirecciones());
//			
//			//creando listado de codigos de distritos
//			List<UbigeoDTO> listadoDistritos = new ArrayList<UbigeoDTO>();
//			
//			if(!CollectionUtils.isEmpty(listaDireccionesView)){
//				for(DireccionEmpresaSupDTOView direccionView : listaDireccionesView){
//					UbigeoDTO distrito = direccionView.getCodigoUbigeoDTO();
//					if(distrito!=null){
//						listadoDistritos.add(distrito);
//					}			
//				}
//				
//				if(!CollectionUtils.isEmpty(listadoDistritos)){
//					RequestBuscarUbigeosPorDistritosMap peticion = new RequestBuscarUbigeosPorDistritosMap();
//					peticion.setDistritos(listadoDistritos);
//					ResponseBuscarUbigeosPorDistritosMap response = ubigeoEndpoint.buscarUbigeosPorDistritosMap(peticion);				
//					if(	response!=null && 
//						response.getRespuesta()!=null&&
//						Respuesta.SUCCESS.equals(response.getRespuesta().getResultado())){
//						mapUbigeos = response.getUbigeos();
//						StringBuffer codigo = null;					
//						for(DireccionEmpresaSupDTOView direccionView : listaDireccionesView){
//							
//							UbigeoDTO distrito = direccionView.getCodigoUbigeoDTO();
//							UbigeoDTO ubigeo = null;
//							
//							if(distrito!=null){
//								
//								//Se obtiene el departamento
//								codigo = new StringBuffer();
//								codigo.append(distrito.getCodigoDepartamento());
//								codigo.append("0000");
//								ubigeo = mapUbigeos.get(codigo.toString());
//								direccionView.setNombreDepartamento(ubigeo.getDescripcion());
//																					
//								//Se obtiene la provincia
//								codigo = new StringBuffer();
//								codigo.append(distrito.getCodigoDepartamento());
//								codigo.append(distrito.getCodigoProvincia());
//								codigo.append("00");
//								ubigeo = mapUbigeos.get(codigo.toString());
//								direccionView.setNombreProvincia(ubigeo.getDescripcion());
//								
//								//Se obtiene el distrito
//								codigo = new StringBuffer();
//								codigo.append(distrito.getCodigoDepartamento());
//								codigo.append(distrito.getCodigoProvincia());
//								codigo.append(distrito.getCodigoDistrito());
//								ubigeo = mapUbigeos.get(codigo.toString());
//								direccionView.setNombreDistrito(ubigeo.getDescripcion());
//								
//							}							
//						}
//					}else{
//						throw new EmpresaSupervisadaException(response!=null?response.getRespuesta().getMensaje():"Error al traer lista de direcciones");
//					}
//				}
//								
//				
//				for(DireccionEmpresaSupDTOView direccionView : listaDireccionesView){
//					columna = mapTipoDireccion.get(direccionView.getDireccion().getTipoDireccion());
//					if(columna!=null){
//						direccionView.setCodigoTipoDireccion(columna.getCodigo());
//						direccionView.setDescripcionTipoDireccion(columna.getDescripcion());					
//					}
//					columna = mapTipoVia.get(direccionView.getDireccion().getTipoVia());
//					if(columna!=null){
//						direccionView.setCodigoTipoVia(columna.getCodigo());
//						direccionView.setDescripcionTipoVia(columna.getDescripcion());					
//					}							
//				}	
//			}
//			
//					
//			
//			//Fixeando Representates legales
//			listaRepresentantesView = RepresentanteLegalDTOView.toDireccionViewList(responseEmpresaSupervisadaCompleto.getListaRepresentantes());
//			
//			if(!CollectionUtils.isEmpty(listaRepresentantesView)){
//				for(RepresentanteLegalDTOView representanteView : listaRepresentantesView){				
//					columna = mapTipoIdentificacion.get(representanteView.getRepresentante().getTipoIdentificacion());				
//					if(columna!=null){
//						representanteView.setCodigoTipoIdentificacion(columna.getCodigo());
//						representanteView.setDescripcionTipoIdentificacion(columna.getDescripcion());					
//					}
//				}
//			}
//								
//			salida.put("empresa", empresaView);						
//			salida.put("direcciones", listaDireccionesView);												
//			salida.put("representantes", listaRepresentantesView);						
//		}else{
//			throw new EmpresaSupervisadaException("Error al buscar empresa supervisada");
//		}				
//		return salida;
//	}

}
