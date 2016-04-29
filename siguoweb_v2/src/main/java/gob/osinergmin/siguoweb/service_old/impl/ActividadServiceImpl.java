
package gob.osinergmin.siguoweb.service_old.impl;

//import java.util.List;
//
//import gob.osinergmin.siguocommon.domain.dto.ModuloXActividadDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroModuloXActividad;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarModuloxActividad;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarModuloXActividad;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.ActividadEndpoint;
//import gob.osinergmin.siguoweb.service_old.ActividadService;
//import gob.osinergmin.siguoweb.service_old.exception.ActividadException;
//
//import org.springframework.beans.factory.annotation.Autowired;

//@Repository
public class ActividadServiceImpl {
//
//	@Autowired
//	private ActividadEndpoint actividadEndpoint;
//
//	@Override
//	public List<ModuloXActividadDTO> listarModulosPorActividad(Long idActividad, String tipoOperacion)
//			throws ActividadException {
//		RequestBuscarModuloxActividad request = new RequestBuscarModuloxActividad();
//		FiltroModuloXActividad filtroModulo = new FiltroModuloXActividad();
//		filtroModulo.setIdActividad(idActividad);
//		filtroModulo.setTipoOperacion(tipoOperacion);
//		request.setFiltroModuloXActividad(filtroModulo);
//		ResponseBuscarModuloXActividad response = actividadEndpoint.buscarModuloXActividad(request);
//		if(Respuesta.SUCCESS.equals(response.getRespuesta().getResultado())){
//			return response.getListaModuloXActividad();		
//		}else{
//			throw new ActividadException(response.getRespuesta().getMensaje());
//		}
////		List<ModuloXActividadDTO> lista = new ArrayList<ModuloXActividadDTO>();
////		
////		ModuloXActividadDTO mxa1 = new ModuloXActividadDTO();
////		mxa1.setRutaModulo("../modulos/modulo_datos_principales.jsp;");
////		mxa1.setDescripcionModulo("Datos Empresa Supervisada");
////		
////		ModuloXActividadDTO mxa2 = new ModuloXActividadDTO();
////		mxa2.setRutaModulo("../modulos/modulo_datos_unidad.jsp;");
////		mxa2.setDescripcionModulo("Datos Unidad Supervisada");
////		
////		if (tipoOperacion.equalsIgnoreCase("D")){
////			mxa2.setOrden(1);
////			lista.add(mxa2);
////			mxa1.setOrden(2);
////			lista.add(mxa1);
////		}else{
////			mxa1.setOrden(1);
////			lista.add(mxa1);
////			mxa2.setOrden(2);
////			lista.add(mxa2);
////		}
////		ModuloXActividadDTO mxa3 = new ModuloXActividadDTO();
////		mxa3.setRutaModulo("../modulos/modulo_datos_tecnicos_local_venta.jsp;");
////		mxa3.setOrden(3);
////		mxa3.setDescripcionModulo("Datos Técnicos");
////		lista.add(mxa3);
////		
////		ModuloXActividadDTO mxa4 = new ModuloXActividadDTO();
////		mxa4.setRutaModulo("../modulos/modulo_rho.jsp;");
////		mxa4.setOrden(4);
////		mxa4.setDescripcionModulo("Registro Hidrocarburo");
////		lista.add(mxa4);
////		
////		ModuloXActividadDTO mxa5 = new ModuloXActividadDTO();
////		mxa5.setRutaModulo("../modulos/modulo_datos_poliza.jsp;");
////		mxa5.setOrden(5);
////		mxa5.setDescripcionModulo("Pólizas");
////		lista.add(mxa5);
////		
////		ModuloXActividadDTO mxa6 = new ModuloXActividadDTO();
////		mxa6.setRutaModulo("../modulos/modulo_datos_fotos.jsp;");
////		mxa6.setOrden(6);
////		mxa6.setDescripcionModulo("Fotos");
////		lista.add(mxa6);
////		
////		ModuloXActividadDTO mxa7 = new ModuloXActividadDTO();
////		mxa7.setRutaModulo("../modulos/modulo_datos_documentos.jsp;");
////		mxa7.setOrden(7);
////		mxa7.setDescripcionModulo("Documentos");
////		lista.add(mxa7);
////		
////		ModuloXActividadDTO mxa8 = new ModuloXActividadDTO();
////		mxa8.setRutaModulo("../modulos/modulo_datos_trazabilidad.jsp;");
////		mxa8.setOrden(8);
////		mxa8.setDescripcionModulo("Trazabilidad");
////		lista.add(mxa8);
////		
////		return lista;
//	}		
    
}
