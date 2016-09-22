package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.StringUtil;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.PlantaEnvasadoraDTO;
import gob.osinergmin.mdicommon.domain.dto.PolizaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerDocumentosUnidadSupInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerEmpresaSupervisadaCompletoInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerMaestrosColumnaInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerPlantaEnvasadoraInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerPolizasInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerProductosInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerRegistroHidrocarburosInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadMedidaInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerDocumentosAdjuntosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerEmpresaSupervisadaCompletoOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerMaestrosColumnaOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerPlantaEnvasadoraOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerPolizasOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerProductosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerRegistroHidrocarburosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadMedidaOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.Respuesta;
import gob.osinergmin.mdicommon.domain.ui.DocumentoAdjuntoUnidadSupFilter;
import gob.osinergmin.mdicommon.domain.ui.PlantaEnvasadoraFilter;
import gob.osinergmin.mdicommon.domain.ui.PolizaFilter;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.RegistroHidrocarburoFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.mdicommon.remote.DocumentoAdjuntoEndpoint;
import gob.osinergmin.mdicommon.remote.EmpresaSupervisadaEndpoint;
import gob.osinergmin.mdicommon.remote.MaestroColumnaEndpoint;
import gob.osinergmin.mdicommon.remote.PolizaEndpoint;
import gob.osinergmin.mdicommon.remote.ProductoEndpoint;
import gob.osinergmin.mdicommon.remote.RegistroHidrocarburoEndpoint;
import gob.osinergmin.mdicommon.remote.UnidadMedidaEndpoint;
import gob.osinergmin.mdicommon.remote.UnidadSupervisadaEndpoint;
import gob.osinergmin.siguoweb.domain.AudTrazabilidad;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.domain.PghBombaIncendio;
import gob.osinergmin.siguoweb.domain.PghCertificadoConformidad;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghConfiguracion;
import gob.osinergmin.siguoweb.domain.PghDetalleUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghDocuUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghPlaca;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXUnidadSup;
import gob.osinergmin.siguoweb.domain.builder.AlmacenamientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.AudTrazabilidadBuilder;
import gob.osinergmin.siguoweb.domain.builder.BombaIncendioBuilder;
import gob.osinergmin.siguoweb.domain.builder.CertificadoConformidadBuilder;
import gob.osinergmin.siguoweb.domain.builder.CompartimientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.DetalleUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.domain.builder.DocuUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.domain.builder.PlacaBuilder;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.PlantaEnvasadoraViewDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoComercializacionDTO;
import gob.osinergmin.siguoweb.dto.ProductoCompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.TrazabilidadService;
import gob.osinergmin.siguoweb.service.builderWS.BusquedaUnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.DireccionEmpSupWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.DocumentoAdjuntoUnidadSupBuilder;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaContactoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.MaestroColumnaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.PolizaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.ProductoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.RhoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UnidadMedidaWSBuilder;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

@Service
public class TrazabilidadServiceImpl implements TrazabilidadService {

    private static final Logger log = LoggerFactory.getLogger(TrazabilidadServiceImpl.class);

    @Inject
    private CrudService crudService;
    
    @Inject
    private PolizaEndpoint polizaEndpoint;
    
    @Inject
    private ProductoEndpoint productoEndpoint;
    
    @Inject
    private UnidadSupervisadaEndpoint unidadSupervisadaEndpoint;

    @Inject
    private RegistroHidrocarburoEndpoint rhoEndpoint;
    
    @Inject
    private MaestroColumnaEndpoint maestroColumnaEndpoint;
    
    @Inject
    private DocumentoAdjuntoEndpoint documentoAdjuntoEndpoint;
    
    @Inject
    private EmpresaSupervisadaEndpoint empresaSupervisadaEndpoint;
    
    @Autowired
    private UnidadMedidaEndpoint unidadMedidaEndpoint;
    
    ///////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Poliza
    ////////////////////////////////////////////////////////////////////////////////////////
    public List<PolizaViewDTO> obtenerPolizas(Long idUnidadSupervisada){
	List<PolizaViewDTO> listaPolizaView = new ArrayList<PolizaViewDTO>();
	
	ObtenerPolizasInRO peticion = new ObtenerPolizasInRO();
	PolizaFilter filtro = new PolizaFilter();
	filtro.setIdUnidadSupervisada(idUnidadSupervisada);
	peticion.setFiltro(filtro);
	ObtenerPolizasOutRO response = polizaEndpoint.listarPoliza(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
	    List<PolizaDTO> listaPoliza = response.getListado();
	    listaPolizaView = PolizaWSBuilder.getListaPolizaBO(listaPoliza);
	}
	for (PolizaViewDTO polizaViewDTO : listaPolizaView) {
	    List<AudTrazabilidadDTO> listaTrazabilidad = obtenerTrazabilidaPoliza(polizaViewDTO.getIdPoliza());
	    polizaViewDTO.setNumTrazabilidad(new Long(listaTrazabilidad.size()));
	}    
	return listaPolizaView;
    }
     
    public List<AudTrazabilidadDTO> obtenerTrazabilidaPoliza(Long idPoliza){
	String nombreTabla = "MDI_POLIZA";
	Query query = getFindQueryTrazabilidad(nombreTabla, idPoliza);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }

    private Query getFindQueryTrazabilidad(String nombreTabla, Long idRef) {
	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append("select t ");
	jpql.append(" from AudTrazabilidad t ");
	jpql.append(" where 1 = 1 ");

	if (!StringUtil.isEmpty(nombreTabla)) {
	    jpql.append(" and t.nomTabla = :nomTabla ");
	}
	if (idRef != null ) {
	    jpql.append(" and t.refId = :refId ");
	}
	jpql.append(" order by t.fechaModificacion");
	queryString = jpql.toString();

	log.info("query moduloXAactividad: " + queryString);
	Query query = crudService.getEm().createQuery(queryString);
	if (!StringUtil.isEmpty(nombreTabla)) {
	    query.setParameter("nomTabla", nombreTabla);
	}
	if (idRef != null ) {
	    query.setParameter("refId", idRef);
	}	  
	return query;
    }

    ///////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Datos Tecnicos Local
    ////////////////////////////////////////////////////////////////////////////////////////
    public List<ProductoComercializacionDTO> obtenerProductosUnidadSupervisada(Long idUnidadSupervisada) {

	List<ProductoComercializacionDTO> listaProductoComercializacion = new ArrayList<ProductoComercializacionDTO>();
	ProductoComercializacionDTO productoComercializacionDTO = new ProductoComercializacionDTO();
	Date fechaModificacionProductos = null;
	String usuarioModificadorProductos = null;
	Date fechaModificacionCantidad = null;
	String usuarioModificadorCantidad = null;
	
	Date fechaModificacion = null;
	String usuarioModificador = null;

	ProductoUnidadSupervisadaDTO productoXUnidadSupervisada = new ProductoUnidadSupervisadaDTO();
	productoXUnidadSupervisada.setIdUnidadSupervisada(idUnidadSupervisada);
	productoXUnidadSupervisada.setEstado("1");
	Query query = getFindQueryProductoXUnidadSupervidad(productoXUnidadSupervisada);
	List<PghProductoXUnidadSup> listaProductoUnidadSupervisada = query.getResultList();
	StringBuilder cadIdProducto = new StringBuilder();
	for (PghProductoXUnidadSup pghProductoXUnidadSup : listaProductoUnidadSupervisada) {
	    cadIdProducto.append(pghProductoXUnidadSup.getPghProductoXUnidadSupPK().getIdProducto() + ", ");
	    // Se obtiene la fecha y usuario de creacion, ya que la unica modificacion es eliminar o agregar productos
	    fechaModificacionProductos = pghProductoXUnidadSup.getFechaCreacion();
	    usuarioModificadorProductos = pghProductoXUnidadSup.getUsuarioCreacion();
	    log.info("-- idProductos = " + cadIdProducto);
	}

	if (cadIdProducto.length() > 0) {
	    String productosUnidadSupervisada = "";
	    cadIdProducto.delete(cadIdProducto.length() - 2, cadIdProducto.length());
	    ProductoFilter filtroProducto = new ProductoFilter();
	    filtroProducto.setCadIdProducto(cadIdProducto.toString());
	    ObtenerProductosInRO peticion = new ObtenerProductosInRO();
	    peticion.setFiltroProducto(filtroProducto);

	    // productoEndpoint.buscarProducto(peticion);
	    ObtenerProductosOutRO response = productoEndpoint.buscarProducto(peticion);
	    // List<ProductoViewDTO> listaProductoView = new ArrayList<ProductoViewDTO>();
	    if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		List<ProductoDTO> listaProductoDTO = response.getListaProducto();
		for (ProductoDTO productoDTO : listaProductoDTO) {
		    productosUnidadSupervisada += productoDTO.getNombreCorto() + ", ";
		}
		productosUnidadSupervisada = productosUnidadSupervisada.substring(0, productosUnidadSupervisada.length() - 1);
		// listaProductoView = ProductoWSBuilder.getListProductoView(listaProductoDTO);
	    }
	    productosUnidadSupervisada = productosUnidadSupervisada.substring(0, productosUnidadSupervisada.length() - 2);
	    productoComercializacionDTO.setNombreProductos(productosUnidadSupervisada);
	}
	// //////////////////////////////////////////////////////////////////////////////////////
	// / Obteniendo detalle Unidad Supervisada - Cantidad
	// //////////////////////////////////////////////////////////////////////////////////////
	Query queryDetalleUniSup = getFindQueryDetalleUnidadSupervisada(idUnidadSupervisada);
	List<PghDetalleUnidadSupervisada> listaDetalleUnidadSupervisada = queryDetalleUniSup.getResultList();
	if (!listaDetalleUnidadSupervisada.isEmpty()) {
	    PghDetalleUnidadSupervisada detalle = listaDetalleUnidadSupervisada.get(0);
	    BigInteger capacidad = detalle.getCapacidad();
	    productoComercializacionDTO.setCapacidadTotal(capacidad);
	    fechaModificacionCantidad = detalle.getFechaActualizacion();
	    usuarioModificadorCantidad = detalle.getUsuarioActualizacion();
	}
	// ///////////////////////////////////////////////////////////////////////////////////
	if (fechaModificacionProductos != null && fechaModificacionCantidad != null) {
	    int comparacionFecha = fechaModificacionProductos.compareTo(fechaModificacionCantidad);
	    if (comparacionFecha < 0) {
		productoComercializacionDTO.setFechaCreacion(fechaModificacionCantidad);
		productoComercializacionDTO.setUsuarioCreacion(usuarioModificadorCantidad);
	    } else {
		productoComercializacionDTO.setFechaCreacion(fechaModificacionProductos);
		productoComercializacionDTO.setUsuarioCreacion(usuarioModificadorProductos);
	    }
	}
	if(fechaModificacionCantidad == null){
	    productoComercializacionDTO.setFechaCreacion(fechaModificacionProductos);
	    productoComercializacionDTO.setUsuarioCreacion(usuarioModificadorProductos);
	}
	if(fechaModificacionProductos == null){
	    productoComercializacionDTO.setFechaCreacion(fechaModificacionCantidad);
	    productoComercializacionDTO.setUsuarioCreacion(usuarioModificadorCantidad);
	}
	// / Obteniendo si existe trazabilidad
	String nombreTabla = "PGH_PRODUCTO_X_UNIDAD_SUP";
	Query queryTrazabilidad = getFindQueryTrazabilidad(nombreTabla, idUnidadSupervisada);
	List<AudTrazabilidad> listaAudTrazabilidad = queryTrazabilidad.getResultList();
	int cantidadTrazabilidad = listaAudTrazabilidad.size();
	productoComercializacionDTO.setNumTrazabilidad(new Long(cantidadTrazabilidad));
	productoComercializacionDTO.setIdUnidadSupervisada(idUnidadSupervisada);
	// /
	listaProductoComercializacion.add(productoComercializacionDTO);
	return listaProductoComercializacion;
    }
    
    private Query getFindQueryProductoXUnidadSupervidad(ProductoUnidadSupervisadaDTO productoXUnidadSupervisada) {
	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select p ");
	jpql.append(" from PghProductoXUnidadSup p ");
	jpql.append("  where 1=1 ");
	if (productoXUnidadSupervisada.getIdUnidadSupervisada() != null) {
	    jpql.append(" and  p.pghProductoXUnidadSupPK.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	if (!StringUtil.isEmpty(productoXUnidadSupervisada.getEstado())) {
	    jpql.append(" and  p.estado = :estado ");
	}
	log.info("query PghProductoXUnidadSup: " + queryString);
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (productoXUnidadSupervisada.getIdUnidadSupervisada() != null) {
	    query.setParameter("idUnidadSupervisada", productoXUnidadSupervisada.getIdUnidadSupervisada());
	}
	if (!StringUtil.isEmpty(productoXUnidadSupervisada.getEstado())) {
	    query.setParameter("estado", productoXUnidadSupervisada.getEstado());
	}
	return query;
    }
    
    private Query getFindQueryDetalleUnidadSupervisada(Long idUnidadSupervisada) {
	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select p ");
	jpql.append(" from PghDetalleUnidadSupervisada p ");
	jpql.append("  where 1=1 ");
	if (idUnidadSupervisada != null) {
	    jpql.append(" and  p.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	log.info("query PghDetalleUnidadSupervisada: " + queryString);
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (idUnidadSupervisada != null) {
	    query.setParameter("idUnidadSupervisada", idUnidadSupervisada);
	}
	return query;
    }
    
    public List<CertificadoConformidadViewDTO> obtenerCertificadosConformidad(Long idUnidadSupervisada){
	
	String nombreTabla = "PGH_CERTIFICADO_CONFORMIDAD";
	Query query = getFindQueryCertificadoConformidad(idUnidadSupervisada);
	List<PghCertificadoConformidad> listaCertificadoConformidad = query.getResultList();
	List<CertificadoConformidadViewDTO> listaCertificadoConformidadView  = CertificadoConformidadBuilder.getListCertificadoConformidadView(listaCertificadoConformidad);
	for (CertificadoConformidadViewDTO certificadoConformidadViewDTO : listaCertificadoConformidadView) {
	    Query queryTrazabilidad = getFindQueryTrazabilidad(nombreTabla, certificadoConformidadViewDTO.getIdCertificadoConformidad());
	    List<AudTrazabilidad> listaAudTrazabilidad = queryTrazabilidad.getResultList();
	    int cantidadTrazabilidad = listaAudTrazabilidad.size();
	    certificadoConformidadViewDTO.setNumTrazabilidad(new Long(cantidadTrazabilidad));
	    
	    String nombrePlantaEnvasadora = "";
	    PlantaEnvasadoraFilter filtro = new PlantaEnvasadoraFilter();
	    filtro.setCadIdPlantaEnvasadora(certificadoConformidadViewDTO.getIdPlanta().toString());
	    ObtenerPlantaEnvasadoraInRO peticion = new ObtenerPlantaEnvasadoraInRO();
	    peticion.setFiltro(filtro);
	    ObtenerPlantaEnvasadoraOutRO response = unidadSupervisadaEndpoint.buscarPlantaEnvasadora(peticion);
	    List<PlantaEnvasadoraViewDTO> listaPlantaEnvasadoraView = new ArrayList<PlantaEnvasadoraViewDTO>();
	    if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		List<PlantaEnvasadoraDTO> listaPlantaEnvasadoraDTO = response.getListaPlantaEnvasadora();
		nombrePlantaEnvasadora =listaPlantaEnvasadoraDTO.get(0).getRazonSocial();
//		listaPlantaEnvasadoraView = UnidadSupervisadaWSBuilder.getListaPlantaEnvasadaora(listaPlantaEnvasadoraDTO);
	    }
	    certificadoConformidadViewDTO.setNombrePlanta(nombrePlantaEnvasadora);
	}
	
	return listaCertificadoConformidadView;
    }
    
    private Query getFindQueryCertificadoConformidad(Long idUnidadSupervisada) {
	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select p ");
	jpql.append(" from PghCertificadoConformidad p ");
	jpql.append("  where 1=1 ");
	if (idUnidadSupervisada != null) {
	    jpql.append(" and  p.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	log.info("query PghCertificadoConformidad: " + queryString);
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (idUnidadSupervisada != null) {
	    query.setParameter("idUnidadSupervisada", idUnidadSupervisada);
	}
	return query;
    }

    public List<AudTrazabilidadDTO> obtenerTrazabilidaCertificadoConformidad(Long idCertificadoConformidad){
	String nombreTabla = "PGH_CERTIFICADO_CONFORMIDAD";
	Query query = getFindQueryTrazabilidad(nombreTabla, idCertificadoConformidad);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaProductosUnidadSupervisada(Long idUnidadSupervisada){
	String nombreTabla = "PGH_PRODUCTO_X_UNIDAD_SUP";
	Query query = getFindQueryTrazabilidad(nombreTabla, idUnidadSupervisada);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
 
    ///////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Registro Hidrocarburos
    ////////////////////////////////////////////////////////////////////////////////////////
    public List<RegistroHidrocarburoViewDTO> obtenerRegistroHidrocarburos(Long idUnidadSupervisada) {
	List<RegistroHidrocarburoViewDTO> listaRegistroHidrocarburoView = new ArrayList<RegistroHidrocarburoViewDTO>(); 
	try {
	    RegistroHidrocarburoFilter filtro = new RegistroHidrocarburoFilter();
	    ObtenerRegistroHidrocarburosInRO peticion = new ObtenerRegistroHidrocarburosInRO();
	    filtro.setIdUnidadSupervisada(idUnidadSupervisada);
	    peticion.setRegistroHidrocarburoFilter(filtro);
	    ObtenerRegistroHidrocarburosOutRO response = rhoEndpoint.buscarRegistroHidrocarburo(peticion);

	    if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		List<RegistroHidrocarburoDTO> listaRegistroHidrocarburo = response.getListaRegistroHidrocarburoDTO();
		listaRegistroHidrocarburoView = RhoWSBuilder.getListaRegistroHidrocarburoViewDTO(listaRegistroHidrocarburo);
	    }
	    
	    for (RegistroHidrocarburoViewDTO registroHidrocarburoViewDTO : listaRegistroHidrocarburoView) {
		List<AudTrazabilidadDTO> listaAudTrazabilidad = obtenerTrazabilidaRegistroHidrocarburo(registroHidrocarburoViewDTO.getIdRegistroHidrocarburo());
		registroHidrocarburoViewDTO.setNumTrazabilidad(new Long(listaAudTrazabilidad.size()));
	    }

	} catch (Exception e) {
	    log.error("Error", e);
	}
	return listaRegistroHidrocarburoView;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaRegistroHidrocarburo(Long idRegistroHidrocarburo){
	String nombreTabla = "MDI_REGISTRO_HIDROCARBURO";
	Query query = getFindQueryTrazabilidad(nombreTabla, idRegistroHidrocarburo);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    ///////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Documentos
    ////////////////////////////////////////////////////////////////////////////////////////
    public List<DocuUnidadSupervisadaViewDTO> obtenerDocumentos(Long idUnidadSupervisada){
	Query query = getFindQueryDocuUnidadSupervisada(idUnidadSupervisada);
	List<PghDocuUnidadSupervisada> listaDocuUnidadSupervisada = query.getResultList();
	List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisadaView = DocuUnidadSupervisadaBuilder.getDocuUnidadSupervisadaDTO(listaDocuUnidadSupervisada);
	for (DocuUnidadSupervisadaViewDTO docuUnidadSupervisadaView : listaDocuUnidadSupervisadaView) {
	    List<AudTrazabilidadDTO> listaAudTrazabilidad = obtenerTrazabilidaDocumentos(docuUnidadSupervisadaView.getIdDocuUnidadSup());
	    docuUnidadSupervisadaView.setNumTrazabilidad(new Long(listaAudTrazabilidad.size()));
	    if(docuUnidadSupervisadaView.getProceso().getIdMaestroColumna() != null){
		ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
		peticion.setIdMaestroColumna(docuUnidadSupervisadaView.getProceso().getIdMaestroColumna());
		ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerIdMaestroColumnaById(peticion);
		if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
		    MaestroColumnaViewDTO proceso = MaestroColumnaWSBuilder.getMaestroColumnaBO(response.getRegistro());
		    docuUnidadSupervisadaView.getProceso().setDescripcion(proceso.getDescripcion());
		}
	    }
	}
	return listaDocuUnidadSupervisadaView;
    }
    
    private Query getFindQueryDocuUnidadSupervisada(Long idUnidadSupervisada) {
	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select d ");
	jpql.append(" from PghDocuUnidadSupervisada d ");
	jpql.append("  where 1=1 ");
	if (idUnidadSupervisada != null) {
	    jpql.append(" and d.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	log.info("query PghCertificadoConformidad: " + queryString);
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (idUnidadSupervisada != null) {
	    query.setParameter("idUnidadSupervisada", idUnidadSupervisada);
	}
	return query;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaDocumentos(Long idDocumentoUnidadSupervisada){
	String nombreTabla = "PGH_DOCU_UNIDAD_SUPERVISADA";
	Query query = getFindQueryTrazabilidad(nombreTabla, idDocumentoUnidadSupervisada);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    ///////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Fotos
    ////////////////////////////////////////////////////////////////////////////////////////
    public List<DocumentoAdjuntoViewDTO> obtenerDocumentosAdjuntos(Long idUnidadSupervisada) {
	List<DocumentoAdjuntoViewDTO> listaDocAdjuntoViewDTO = new ArrayList<DocumentoAdjuntoViewDTO>();
	DocumentoAdjuntoUnidadSupFilter filtroWS = new DocumentoAdjuntoUnidadSupFilter();
	filtroWS.setIdUnidadSupervisada(idUnidadSupervisada);
	// filtroWS.setEstado(filtro.getEstado());
	ObtenerDocumentosUnidadSupInRO peticion = new ObtenerDocumentosUnidadSupInRO();
	peticion.setFiltro(filtroWS);
	ObtenerDocumentosAdjuntosOutRO response = new ObtenerDocumentosAdjuntosOutRO();
	response = documentoAdjuntoEndpoint.listarDocUnidadSupervisada(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
	    List<DocumentoAdjuntoDTO> listaDocAdjuntoUnidadSup = response.getListado();
	    listaDocAdjuntoViewDTO = DocumentoAdjuntoUnidadSupBuilder.getDocumentoAdjuntoUnidadSupervisada(listaDocAdjuntoUnidadSup);
	    
	    for (DocumentoAdjuntoViewDTO documentoAdjuntoViewDTO : listaDocAdjuntoViewDTO) {
		List<AudTrazabilidadDTO> listaAudTrazabilidad = obtenerTrazabilidaDocumentosAdjuntos(documentoAdjuntoViewDTO.getIdDocumentoAdjunto());
		documentoAdjuntoViewDTO.setNumTrazabilidad(new Long(listaAudTrazabilidad.size()));
	    }
	    
	    
	}
	return listaDocAdjuntoViewDTO;
    }

    public List<AudTrazabilidadDTO> obtenerTrazabilidaDocumentosAdjuntos(Long idDocumentoAdjunto) {
	String nombreTabla = "MDI_DOCUMENTO_ADJUNTO";
	Query query = getFindQueryTrazabilidad(nombreTabla, idDocumentoAdjunto);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
 
    /////////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Unidad Supervisada
    /////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public List<UnidadSupervisadaViewDTO> obtenerUnidadSupervisada(Long idUnidadSupervisada) {
	ObtenerUnidadSupervisadaInRO peticion = new ObtenerUnidadSupervisadaInRO();
	List<UnidadSupervisadaViewDTO> listaUnidadSupervisadaViewDTO = new ArrayList<UnidadSupervisadaViewDTO>();

	UnidadSupervisadaFilter filtroWS = new UnidadSupervisadaFilter();
	filtroWS.setIdUnidadSupervisada(idUnidadSupervisada);

	peticion.setFiltroUnidad(filtroWS);
	ObtenerUnidadSupervisadaOutRO response = null;
	response = unidadSupervisadaEndpoint.buscarUnidadSupervisadaEmpresa(peticion);

	if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
	    List<UnidadSupervisadaDTO> listaUnidadSupervisadaDTO = response.getListUnidadSupervisada();
	    listaUnidadSupervisadaViewDTO = BusquedaUnidadSupervisadaWSBuilder.listaUnidadSupervisadaViewEmpresaDTO(listaUnidadSupervisadaDTO);
	    for (UnidadSupervisadaViewDTO unidadSupervisadaViewDTO : listaUnidadSupervisadaViewDTO) {
		List<AudTrazabilidadDTO> listaAudTrazabilidad = obtenerTrazabilidaUnidadSupervisada(unidadSupervisadaViewDTO.getIdUnidadSupervisada());
		unidadSupervisadaViewDTO.setNumTrazabilidad(new Long(listaAudTrazabilidad.size()));
	    }
	}
	return listaUnidadSupervisadaViewDTO;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaUnidadSupervisada(Long idUnidadSupervisada){
	String nombreTabla = "MDI_UNIDAD_SUPERVISADA";
	Query query = getFindQueryTrazabilidad(nombreTabla, idUnidadSupervisada);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    /////////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Empresa Supervisada
    /////////////////////////////////////////////////////////////////////////////////////////
    public Map<String, Object> obtenerEmpresaSupervisada(Long idUnidadSupervisada) {
	// /////////////////////////////////////////////////////////////////////////////////
	Map<String, Object> result = new HashMap<String, Object>();
	try{
	    UnidadSupervisadaFilter filtroUnidad = new UnidadSupervisadaFilter();
	    filtroUnidad.setIdUnidadSupervisada(idUnidadSupervisada);
	    ObtenerUnidadSupervisadaInRO peticion = new ObtenerUnidadSupervisadaInRO();
	    peticion.setFiltroUnidad(filtroUnidad);
	    
	    Long idEmpresaSupervisada = null;
	    ObtenerUnidadSupervisadaOutRO responseUnidadSupervisada = unidadSupervisadaEndpoint.buscarUnidadSupervisadaEmpresa(peticion);
	    if (responseUnidadSupervisada != null && BaseConstantesOutBean.SUCCESS.equals(responseUnidadSupervisada.getRespuesta().getResultado())) {
		List<UnidadSupervisadaDTO> listadoUnidadSupervisada = responseUnidadSupervisada.getListUnidadSupervisada();
		idEmpresaSupervisada = listadoUnidadSupervisada.get(0).getEmpresaSupervisada().getIdEmpresaSupervisada();
	    }

	    ObtenerEmpresaSupervisadaCompletoOutRO response = null;
	    ObtenerEmpresaSupervisadaCompletoInRO resquest = new ObtenerEmpresaSupervisadaCompletoInRO();
	    resquest.setIdEmpresa(idEmpresaSupervisada);
	    response = empresaSupervisadaEndpoint.obtenerEmpresaSupervisadaCompleto(resquest);
	    if (response != null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		EmpresaSupViewDTO empresaSupViewDTO = EmpresaSupervisadaWSBuilder.getEmpresaSupervisadaBO(response.getEmpresaSupervisada());

		List<DireccionEmpSupViewDTO> listaDireccionEmpSupViewDTO = DireccionEmpSupWSBuilder.getListaDireccionEmpSupBO(response
			.getListaDirecciones());
		if (CollectionUtils.isEmpty(listaDireccionEmpSupViewDTO))
		    listaDireccionEmpSupViewDTO = new ArrayList<DireccionEmpSupViewDTO>();

		List<EmpresaContactoViewDTO> listaEmpresaContactoViewDTO = EmpresaContactoWSBuilder.getListaEmpresaContactoBO(response
			.getListaRepresentantes());
		if (CollectionUtils.isEmpty(listaEmpresaContactoViewDTO))
		    listaEmpresaContactoViewDTO = new ArrayList<EmpresaContactoViewDTO>();

		// /////////////////////////////////////////////
		List<AudTrazabilidadDTO> listaAudTrazabilidadEmpSup = obtenerTrazabilidaEmpresaSupervisada(empresaSupViewDTO
			.getIdEmpresaSupervisada());
		empresaSupViewDTO.setNumtrazabilidad(new Long(listaAudTrazabilidadEmpSup.size()));

		for (DireccionEmpSupViewDTO direccionEmpSupViewDTO : listaDireccionEmpSupViewDTO) {
		    List<AudTrazabilidadDTO> listaAudTrazabilidadDirecEmp = obtenerTrazabilidaDireccionEmpresaSupervisada(direccionEmpSupViewDTO
			    .getIdDireccion());
		    direccionEmpSupViewDTO.setNumTrazabilidad(new Long(listaAudTrazabilidadDirecEmp.size()));
		}

		for (EmpresaContactoViewDTO empresaContactoViewDTO : listaEmpresaContactoViewDTO) {
		    List<AudTrazabilidadDTO> listaAudTrazabilidadEmpContact = obtenerTrazabilidaEmpresaContacto(empresaContactoViewDTO
			    .getIdEmpresaContacto());
		    empresaContactoViewDTO.setNumTrazabilidad(new Long(listaAudTrazabilidadEmpContact.size()));
		}
		result.put("empresa", empresaSupViewDTO);
		result.put("direcciones", listaDireccionEmpSupViewDTO);
		result.put("representantes", listaEmpresaContactoViewDTO);
	    }
	} catch (Exception e) {
	    e.printStackTrace();
	}
	return result;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaEmpresaSupervisada(Long idEmpresaSupervisada){
	String nombreTabla = "MDI_EMPRESA_SUPERVISADA";
	Query query = getFindQueryTrazabilidad(nombreTabla, idEmpresaSupervisada);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaEmpresaContacto(Long idEmpresaContacto){
	String nombreTabla = "MDI_EMPRESA_CONTACTO";
	Query query = getFindQueryTrazabilidad(nombreTabla, idEmpresaContacto);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaDireccionEmpresaSupervisada(Long idDireccion){
	String nombreTabla = "MDI_DIRECCION_EMP_SUPERVISADA";
	Query query = getFindQueryTrazabilidad(nombreTabla, idDireccion);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    ///////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Placa
    ////////////////////////////////////////////////////////////////////////////////////////
    public List<PlacaViewDTO> obtenerPlaca(Long idUnidadSupervisada) {
	Query query = getFindQueryPlaca(idUnidadSupervisada);
	List<PghPlaca> listaPlaca = query.getResultList();
	List<PlacaViewDTO> listaPlacaView = PlacaBuilder.getListPlacaViewDTO(listaPlaca);
	
	for (PlacaViewDTO placaViewDTO : listaPlacaView) {
	    List<AudTrazabilidadDTO> listaTrazabilidad = obtenerTrazabilidaPlaca(placaViewDTO.getIdPlaca());
	    placaViewDTO.setNumTrazabilidad(new Long(listaTrazabilidad.size()));
	    
	    ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
	    peticion.setIdMaestroColumna(placaViewDTO.getTipoPlaca().getIdMaestroColumna());
	    ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerIdMaestroColumnaById(peticion);
	    if (response != null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		MaestroColumnaViewDTO proceso = MaestroColumnaWSBuilder.getMaestroColumnaBO(response.getRegistro());
		placaViewDTO.getTipoPlaca().setDescripcion(proceso.getDescripcion());
	    }
	}    
	return listaPlacaView;
    }
    
    private Query getFindQueryPlaca(Long idUnidadSupervisada) {
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select p ");
	jpql.append(" from PghPlaca p ");
	jpql.append("  where 1=1 ");
	if (idUnidadSupervisada != null) {
	    jpql.append(" and p.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	log.info("query PghPlaca: " + jpql.toString());
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (idUnidadSupervisada != null) {
	    query.setParameter("idUnidadSupervisada", idUnidadSupervisada);
	}
	return query;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaPlaca(Long idPlaca){
	String nombreTabla = "PGH_PLACA";
	Query query = getFindQueryTrazabilidad(nombreTabla, idPlaca);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    
    /* OSINE_SFS-598 - RSIS 24 - Inicio */

    public List<AudTrazabilidadDTO> obtenerTrazabilidadBombaIncendio(Long idBombaIncendio){
    	String nombreTabla = "PGH_BOMBA_INCENDIO";
    	Query query = getFindQueryTrazabilidad(nombreTabla, idBombaIncendio);
    	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
    	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
    	return listaAudTrazabilidadDTO;
    }
    
    /* OSINE_SFS-598 - RSIS 24 - Fin */

    
    
    
    ///////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Datos Tecnicos Transporte
    ////////////////////////////////////////////////////////////////////////////////////////
    public List<DetalleUnidadSupervisadaDTO> obtenerDatosTecnicosTransporte(Long idUnidadSupervisada) {

	String nombreUnidadMedida = "";
	Query query = getFindQueryDetalleUnidadSupervisada(idUnidadSupervisada);
	List<PghDetalleUnidadSupervisada> listaInformesTecnicos = query.getResultList();
	List<DetalleUnidadSupervisadaDTO> listaInformesTecnicosDTO = DetalleUnidadSupervisadaBuilder.getDetalleUnidadeSupervisadaDTO(listaInformesTecnicos);
	for (DetalleUnidadSupervisadaDTO detalleUnidadSupervisada : listaInformesTecnicosDTO) {
	    if (!StringUtil.isEmpty(nombreUnidadMedida)) {
		UnidadMedidaViewDTO unidadMedida = obtenerUnidadMedida(detalleUnidadSupervisada.getIdUnidadMedida());
		nombreUnidadMedida = unidadMedida.getNombreCorto();
	    }
	    detalleUnidadSupervisada.setNombreUnidadMedida(nombreUnidadMedida);
	    
	    List<AudTrazabilidadDTO> listaAudTrazabilidad = obtenerTrazabilidaDatosTecnicosTransporte(detalleUnidadSupervisada.getIdDetalleUnidadSupervisada());
	    detalleUnidadSupervisada.setNumTrazabilidad(new Long(listaAudTrazabilidad.size()));
	}
	return listaInformesTecnicosDTO;
    }
    
    private UnidadMedidaViewDTO obtenerUnidadMedida(Long idUnidadMedida) {
	UnidadMedidaViewDTO unidadMedida = new UnidadMedidaViewDTO();
	ObtenerUnidadMedidaInRO peticion = new ObtenerUnidadMedidaInRO();
	peticion.setIdUnidadMedida(idUnidadMedida);
	ObtenerUnidadMedidaOutRO response = unidadMedidaEndpoint.obtenerUnidadMedida(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
	    List<UnidadMedidaDTO> listaUnidadMedidaDTO = response.getListaUnidadMedida();
	    List<UnidadMedidaViewDTO> listaUnidadMedidaView = UnidadMedidaWSBuilder.getListaUnidadMedidaView(listaUnidadMedidaDTO);
	    if (!listaUnidadMedidaView.isEmpty()) {
		unidadMedida = listaUnidadMedidaView.get(0);
	    }
	}
	return unidadMedida;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaDatosTecnicosTransporte(Long idDetalleUnidadSupervisada){
	String nombreTabla = "PGH_DETALLE_UNIDAD_SUPERVISADA";
	Query query = getFindQueryTrazabilidad(nombreTabla, idDetalleUnidadSupervisada);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    ///////////////////////////////////////////////////////////////////////////////////////
    // Funciones Trazabilidad Almacenamiento
    ////////////////////////////////////////////////////////////////////////////////////////
    
    public List<AlmacenamientoViewDTO> obtenerAlmacenamiento(Long idUnidadSupervisada) {
	Query query = getFindQueryAlmacenamiento(idUnidadSupervisada);
	List<PghAlmacenamiento> listaAlmacenamiento = query.getResultList();
	List<AlmacenamientoViewDTO> listaAlmacenamientoView = AlmacenamientoBuilder.getListaAlmacenamientoBO(listaAlmacenamiento);
	
	for (AlmacenamientoViewDTO almacenamientoViewDTO : listaAlmacenamientoView) {
	    List<AudTrazabilidadDTO> listaTrazabilidad = obtenerTrazabilidaAlmacenamiento(almacenamientoViewDTO.getIdAlmacenamiento());
	    almacenamientoViewDTO.setNumTrazabilidad(new Long(listaTrazabilidad.size()));
	    
	    
	    UnidadMedidaViewDTO unidadMedida = obtenerUnidadMedida(almacenamientoViewDTO.getUnidadMedida().getIdUnidadMedida());
	    almacenamientoViewDTO.getUnidadMedida().setNombreCorto(unidadMedida.getNombreCorto());
	    almacenamientoViewDTO.getUnidadMedida().setNombreLargo(unidadMedida.getNombreLargo());
	    
	    ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
	    peticion.setIdMaestroColumna(almacenamientoViewDTO.getTipo().getIdMaestroColumna());
	    ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerIdMaestroColumnaById(peticion);
	    if (response != null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		MaestroColumnaViewDTO tipo = MaestroColumnaWSBuilder.getMaestroColumnaBO(response.getRegistro());
		almacenamientoViewDTO.getTipo().setDescripcion(tipo.getDescripcion());
	    }
	}    
	return listaAlmacenamientoView;
    }
    
    public List<CompartimientoViewDTO> obtenerCompartimientos(Long idAlmacenamiento, Long idActividad) {
	
	UnidadMedidaViewDTO unidadMedida = obtenerUnidadMedidaXActividad(idActividad);
	
	Query query = getFindQueryCompartimiento(idAlmacenamiento);
	List<PghCompartimiento> listaCompartimiento = query.getResultList();
	List<CompartimientoViewDTO> listaCompartimientoView = CompartimientoBuilder.getListaCompartimientoBO(listaCompartimiento);
	
	for (CompartimientoViewDTO compartimientoViewDTO : listaCompartimientoView) {
	    Query queryProductoAlmacenamiento =  getFindQueryProductoCompartimiento(compartimientoViewDTO.getIdCompartimiento());
	    List<PghProductoXCompartimiento> listaPghProductoXCompartimiento = queryProductoAlmacenamiento.getResultList();
	    if(listaPghProductoXCompartimiento != null && listaPghProductoXCompartimiento.size() == 1){
		compartimientoViewDTO.setUnProducto("1");
	    }else{
		compartimientoViewDTO.setUnProducto("0");
	    }
	    String cadIdProducto = "";
	    /* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
	    /*for (PghProductoXCompartimiento pghProductoXCompartimiento : listaPghProductoXCompartimiento) {
		cadIdProducto += pghProductoXCompartimiento.getPghProductoXCompartimientoPK().getIdProducto() +",";
	    }*/
	    /* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
	    if(!cadIdProducto.isEmpty()){
		cadIdProducto = cadIdProducto.substring(0, cadIdProducto.length()-1);
		
		ProductoFilter filtroProducto = new ProductoFilter();
		filtroProducto.setCadIdProducto(cadIdProducto);
		ObtenerProductosInRO peticion = new ObtenerProductosInRO();
		peticion.setFiltroProducto(filtroProducto);
		ObtenerProductosOutRO response = productoEndpoint.buscarProducto(peticion);
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		    List<ProductoDTO> listaProductoDTO = response.getListaProducto();
		    
		    List<ProductoCompartimientoViewDTO> listaProductoCompartimiento = new ArrayList<ProductoCompartimientoViewDTO>();
		    
		    for (ProductoDTO productoDTO : listaProductoDTO) {
			ProductoViewDTO productoViewDTO = ProductoWSBuilder.getProductoViewDTO(productoDTO);
			
			ProductoCompartimientoViewDTO productoCompartimientoViewDTO = new ProductoCompartimientoViewDTO();
			productoCompartimientoViewDTO.setProducto(productoViewDTO);
			listaProductoCompartimiento.add(productoCompartimientoViewDTO);
		    }
		    
		    compartimientoViewDTO.setListaProductos(listaProductoCompartimiento);
		}
	    }
	    compartimientoViewDTO.setUnidadMedida(unidadMedida);
	    
	    List<AudTrazabilidadDTO> listaTrazabilidad = obtenerTrazabilidaCompartimiento(compartimientoViewDTO.getIdCompartimiento());
	    compartimientoViewDTO.setNumTrazabilidad(new Long(listaTrazabilidad.size()));
	}
	return listaCompartimientoView;
    }
    
    private Query getFindQueryAlmacenamiento(Long idUnidadSupervisada) {
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select a ");
	jpql.append(" from PghAlmacenamiento a ");
	jpql.append("  where 1=1 ");
	if (idUnidadSupervisada != null) {
	    jpql.append(" and a.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	log.info("query PghAlmacenamiento: " + jpql.toString());
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (idUnidadSupervisada != null) {
	    query.setParameter("idUnidadSupervisada", idUnidadSupervisada);
	}
	return query;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaAlmacenamiento(Long idAlmacenamiento){
	String nombreTabla = "PGH_ALMACENAMIENTO";
	Query query = getFindQueryTrazabilidad(nombreTabla, idAlmacenamiento);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaCompartimiento(Long idCompartimiento){
	String nombreTabla = "PGH_COMPARTIMIENTO";
	Query query = getFindQueryTrazabilidad(nombreTabla, idCompartimiento);
	List<AudTrazabilidad> listaAudTrazabilidad = query.getResultList();
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = AudTrazabilidadBuilder.getListAudTrazabilidad(listaAudTrazabilidad);
	return listaAudTrazabilidadDTO;
    }
    
    private Query getFindQueryCompartimiento(Long idAlmacenamiento) {
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select c ");
	jpql.append(" from PghCompartimiento c ");
	jpql.append("  where 1=1 ");
	if (idAlmacenamiento != null) {
	    jpql.append(" and c.idAlmacenamiento.idAlmacenamiento = :idAlmacenamiento ");
	}
	log.info("query PghAlmacenamiento: " + jpql.toString());
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (idAlmacenamiento != null) {
	    query.setParameter("idAlmacenamiento", idAlmacenamiento);
	}
	return query;
    }
    
    private Query getFindQueryProductoCompartimiento(Long idCompartimiento) {
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select pc ");
	jpql.append(" from PghProductoXCompartimiento pc ");
	jpql.append("  where 1=1 ");
	jpql.append(" and pc.estado = '1' ");
	if (idCompartimiento != null) {
	    jpql.append(" and pc.pghProductoXCompartimientoPK.idCompartimiento = :idCompartimiento ");
	}
	log.info("query PghAlmacenamiento: " + jpql.toString());
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (idCompartimiento != null) {
	    query.setParameter("idCompartimiento", idCompartimiento);
	}
	return query;
    }
    
    private UnidadMedidaViewDTO obtenerUnidadMedidaXActividad(Long idActividad) {

	UnidadMedidaViewDTO unidadMedida = new UnidadMedidaViewDTO();

	ConfiguracionDTO configuracionDTO = new ConfiguracionDTO();
	configuracionDTO.setIdActividad(idActividad);
	Query query = getFindQueryConfiguracion(configuracionDTO);

	PghConfiguracion configuracion = (PghConfiguracion) query.getSingleResult();

	Long idUnidadMedida = configuracion.getIdUnidadMedida();

	ObtenerUnidadMedidaInRO peticion = new ObtenerUnidadMedidaInRO();
	peticion.setIdUnidadMedida(idUnidadMedida);
	ObtenerUnidadMedidaOutRO response = unidadMedidaEndpoint.obtenerUnidadMedida(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
	    List<UnidadMedidaDTO> listaUnidadMedidaDTO = response.getListaUnidadMedida();
	    List<UnidadMedidaViewDTO> listaUnidadMedidaView = UnidadMedidaWSBuilder.getListaUnidadMedidaView(listaUnidadMedidaDTO);
	    if (!listaUnidadMedidaView.isEmpty()) {
		unidadMedida = listaUnidadMedidaView.get(0);
	    }
	}
	return unidadMedida;
    }
    
    private Query getFindQueryConfiguracion(ConfiguracionDTO configuracion) {
	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select c ");
	jpql.append(" from PghConfiguracion c ");
	jpql.append("  where 1=1 ");
	if (configuracion.getIdActividad() != null) {
	    jpql.append(" and c.idActividad = :idActividad ");
	}
	log.info("query PghConfiguracion: " + queryString);
	Query query = crudService.getEm().createQuery(jpql.toString());

	if (configuracion.getIdActividad() != null) {
	    query.setParameter("idActividad", configuracion.getIdActividad());
	}
	return query;
    }


    /* OSINE_SFS-598 - RSIS XX - Inicio */
    
    private Query getFindQueryBombaIncendio(Long idUnidadSupervisada){
    	StringBuilder jpql = new StringBuilder();
    	jpql.append(" select bi ");
    	jpql.append(" from PghBombaIncendio  bi");
    	jpql.append(" where 1=1 ");
    	if (idUnidadSupervisada != null) {
			jpql.append(" and bi.idUnidadSupervisada = :idUnidadSupervisada");
		}
    	
    	log.info(" query PghBombaIncendio: " + jpql.toString());
    	Query query = crudService.getEm().createQuery(jpql.toString());
    	
    	if (idUnidadSupervisada != null) {
			query.setParameter("idUnidadSupervisada", idUnidadSupervisada);
		}
    	return query;
    }
    
    @Override
	public List<BombaIncendioDTO> obtenerBombaIncendio(Long idUnidadSupervisada) {
		Query query = getFindQueryBombaIncendio(idUnidadSupervisada);
		List<PghBombaIncendio> listaBomba = query.getResultList();
		//List<BombaIncendioDTO> listaBombaView = BombaIncendioBuilder.getListBombaIncendioDTO(listaBomba);
		// YA NO SE USA
		//return listaBombaView;
		return null;
  } 
    
    /*
     *  /*
     *  ///////////////////////////////////////////////////////////////////////////////////////
	    // Funciones Trazabilidad Placa
	    ////////////////////////////////////////////////////////////////////////////////////////
	  
 	public List<PlacaViewDTO> obtenerPlaca(Long idUnidadSupervisada) {
		Query query = getFindQueryPlaca(idUnidadSupervisada);
		List<PghPlaca> listaPlaca = query.getResultList();
		List<PlacaViewDTO> listaPlacaView = PlacaBuilder.getListPlacaViewDTO(listaPlaca);
		
		for (PlacaViewDTO placaViewDTO : listaPlacaView) {
		    List<AudTrazabilidadDTO> listaTrazabilidad = obtenerTrazabilidaPlaca(placaViewDTO.getIdPlaca());
		    placaViewDTO.setNumTrazabilidad(new Long(listaTrazabilidad.size()));
		    
		    ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
		    peticion.setIdMaestroColumna(placaViewDTO.getTipoPlaca().getIdMaestroColumna());
		    ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerIdMaestroColumnaById(peticion);
		    if (response != null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
				MaestroColumnaViewDTO proceso = MaestroColumnaWSBuilder.getMaestroColumnaBO(response.getRegistro());
				placaViewDTO.getTipoPlaca().setDescripcion(proceso.getDescripcion());
		    }
		}    
		  return listaPlacaView;
	   }
     * 
     * 
     * 
    private Query getFindQueryPlaca(Long idUnidadSupervisada) {
    	StringBuilder jpql = new StringBuilder();
    	jpql.append(" select p ");
    	jpql.append(" from PghPlaca p ");
    	jpql.append("  where 1=1 ");
    	if (idUnidadSupervisada != null) {
    	    jpql.append(" and p.idUnidadSupervisada = :idUnidadSupervisada ");
    	}
    	log.info("query PghPlaca: " + jpql.toString());
    	Query query = crudService.getEm().createQuery(jpql.toString());

    	if (idUnidadSupervisada != null) {
    	    query.setParameter("idUnidadSupervisada", idUnidadSupervisada);
    	}
    	return query;
    }
    */
    
    /* OSINE_SFS-598 - RSIS XX - Fin */
    

   
    
	
    
}
