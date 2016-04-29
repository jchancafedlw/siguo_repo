package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.StringUtil;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.PlantaEnvasadoraDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerPlantaEnvasadoraInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerProductosInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadMedidaInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerPlantaEnvasadoraOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerProductosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadMedidaOutRO;
import gob.osinergmin.mdicommon.domain.ui.PlantaEnvasadoraFilter;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.mdicommon.remote.ProductoEndpoint;
import gob.osinergmin.mdicommon.remote.UnidadMedidaEndpoint;
import gob.osinergmin.mdicommon.remote.UnidadSupervisadaEndpoint;
import gob.osinergmin.siguoweb.domain.AudProductoXUnidadSup;
import gob.osinergmin.siguoweb.domain.AudProductoXUnidadSupPK;
import gob.osinergmin.siguoweb.domain.AudTrazabilidad;
import gob.osinergmin.siguoweb.domain.PghCertificadoConformidad;
import gob.osinergmin.siguoweb.domain.PghConfiguracion;
import gob.osinergmin.siguoweb.domain.PghDetalleUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghMarca;
import gob.osinergmin.siguoweb.domain.PghProductoXActividad;
import gob.osinergmin.siguoweb.domain.PghProductoXUnidadSup;
import gob.osinergmin.siguoweb.domain.PghProductoXUnidadSupPK;
import gob.osinergmin.siguoweb.domain.builder.CertificadoConformidadBuilder;
import gob.osinergmin.siguoweb.domain.builder.DetalleUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.domain.builder.MarcaBuilder;
import gob.osinergmin.siguoweb.domain.builder.ProductoXActividadBuilder;
import gob.osinergmin.siguoweb.domain.builder.ProductoXUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;
import gob.osinergmin.siguoweb.dto.ConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.MarcaViewDTO;
import gob.osinergmin.siguoweb.dto.PlantaEnvasadoraViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoActividadViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DatosTecnicosLocalService;
import gob.osinergmin.siguoweb.service.builderWS.ProductoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UnidadMedidaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("DatosTecnicosLocalService")
public class DatosTecnicosLocalServiceImpl implements DatosTecnicosLocalService {

    private static final Logger log = LoggerFactory.getLogger(DatosTecnicosLocalServiceImpl.class);

    @Autowired
    private CrudService crud;

    @Autowired
    private ProductoEndpoint productoEndpoint;

    @Autowired
    private UnidadSupervisadaEndpoint unidadSupervisadaEndpoint;

    @Autowired
    private UnidadMedidaEndpoint unidadMedidaEndpoint;

    @SuppressWarnings("unchecked")
    @Override
    @Transactional(readOnly= true)
    public List<ProductoViewDTO> obtenerProductos(Long idActividad) {
	ProductoActividadViewDTO productoXActividad = new ProductoActividadViewDTO();
	productoXActividad.setIdActividad(idActividad);
	Query query = getFindQueryProductoXActividad(productoXActividad);
	List<PghProductoXActividad> listaProductoXActividad = query.getResultList();
	List<ProductoActividadViewDTO> listaProductoActividad = ProductoXActividadBuilder.getListProductoActividadDTO(listaProductoXActividad);
	StringBuilder cadIdProducto = new StringBuilder();
	for (ProductoActividadViewDTO productoActividadViewDTO : listaProductoActividad) {
	    cadIdProducto.append(productoActividadViewDTO.getIdProducto() + ", ");
//	    log.info("-- idProductos = " + cadIdProducto);
	}
	if (cadIdProducto.length() > 0) {
	    cadIdProducto.delete(cadIdProducto.length() - 2, cadIdProducto.length());
	}
//	log.info("-- idProductos = " + cadIdProducto);
	ProductoFilter filtroProducto = new ProductoFilter();
	filtroProducto.setCadIdProducto(cadIdProducto.toString());

	ObtenerProductosInRO peticion = new ObtenerProductosInRO();
	peticion.setFiltroProducto(filtroProducto);
	ObtenerProductosOutRO response = productoEndpoint.buscarProducto(peticion);
	List<ProductoViewDTO> listaProductoView = new ArrayList<ProductoViewDTO>();
	if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
	    List<ProductoDTO> listaProductoDTO = response.getListaProducto();
	    listaProductoView = ProductoWSBuilder.getListProductoView(listaProductoDTO);
	}

	return listaProductoView;
    }

    private Query getFindQueryProductoXActividad(ProductoActividadViewDTO productoXActividad) {

	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select p ");
	jpql.append(" from PghProductoXActividad p ");
	jpql.append("  where 1=1 ");
	if (productoXActividad.getIdActividad() != null) {
	    jpql.append(" and  p.pghProductoXActividadPK.idActividad = :idActividad ");
	}
	log.info("query PghProductoXActividad: " + queryString);
	Query query = crud.getEm().createQuery(jpql.toString());

	if (productoXActividad.getIdActividad() != null) {
	    query.setParameter("idActividad", productoXActividad.getIdActividad());
	}
	return query;

    }

    @Override
    @Transactional(readOnly= true)
    public UnidadMedidaViewDTO obtenerUnidadMedida(Long idActividad) {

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
	Query query = crud.getEm().createQuery(jpql.toString());

	if (configuracion.getIdActividad() != null) {
	    query.setParameter("idActividad", configuracion.getIdActividad());
	}
	return query;
    }

    private Query getFindQueryDetalleUnidadSupervisada(DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO) {

	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select d ");
	jpql.append(" from PghDetalleUnidadSupervisada d ");
	jpql.append("  where 1=1 ");
	if (detalleUnidadSupervisadaDTO.getIdUnidadSupervisada() != null) {
	    jpql.append(" and d.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	log.info("query PghDetalleUnidadSupervisada: " + queryString);
	Query query = crud.getEm().createQuery(jpql.toString());

	if (detalleUnidadSupervisadaDTO.getIdUnidadSupervisada() != null) {
	    query.setParameter("idUnidadSupervisada", detalleUnidadSupervisadaDTO.getIdUnidadSupervisada());
	}
	return query;
    }

    @Override
    @Transactional(readOnly= true)
    public DetalleUnidadSupervisadaDTO obtenerDetalleUnidadSuper(Long idUnidadSupervisada) {

	DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO = new DetalleUnidadSupervisadaDTO();
	detalleUnidadSupervisadaDTO.setIdUnidadSupervisada(idUnidadSupervisada);

	Query query = getFindQueryDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
	PghDetalleUnidadSupervisada detalleUnidadSupervisada = (PghDetalleUnidadSupervisada) query.getSingleResult();
	detalleUnidadSupervisadaDTO = DetalleUnidadSupervisadaBuilder.getDetalleUnidadSupervisadaDTO(detalleUnidadSupervisada);
	return detalleUnidadSupervisadaDTO;
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public void guardarDatosTecnicosLocal(List<ProductoViewDTO> listaProductos, BigInteger capacidad, Long idUnidadMedida, Long idUnidadSupervisada, UsuarioViewDTO usuario) {
	log.info("-- DatosTecnicosLocalServiceImpl -- guardarProductosUnidadSupervisada");
	try{
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////
	String idProductosNuevos = "";
	String productosAntes = getProductoUnidadSupervisadaTrazabilidad(idUnidadSupervisada);
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////
	Date fechaProductos = new Date();
	for (ProductoViewDTO productoViewDTO : listaProductos) {

	    ProductoUnidadSupervisadaDTO productoUnidadSupervisadaDTO = new ProductoUnidadSupervisadaDTO();
	    productoUnidadSupervisadaDTO.setIdProducto(productoViewDTO.getIdProducto());
	    productoUnidadSupervisadaDTO.setIdUnidadSupervisada(idUnidadSupervisada);
	    productoUnidadSupervisadaDTO.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
	    Query query = getFindQueryProductoUnidadSupervisada(productoUnidadSupervisadaDTO);
	    List<PghProductoXUnidadSup> listaProductoUnidadSupervisada = query.getResultList();
	    ///////////
//	    List<PghProductoXUnidadSup> listaProductoUnidadSupervisada =  new ArrayList<PghProductoXUnidadSup>();
	    ///////////////////
	    if (listaProductoUnidadSupervisada.isEmpty()) {
		if (productoViewDTO.getSeleccionado()) {
		    PghProductoXUnidadSupPK productoUnidadSupPK = new PghProductoXUnidadSupPK();
		    productoUnidadSupPK.setIdProducto(productoViewDTO.getIdProducto());
		    productoUnidadSupPK.setIdUnidadSupervisada(idUnidadSupervisada);

		    PghProductoXUnidadSup productoUnidadSup = new PghProductoXUnidadSup();
		    productoUnidadSup.setPghProductoXUnidadSupPK(productoUnidadSupPK);
		    productoUnidadSup.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		    productoUnidadSup.setDatosAuditoria(usuario);
//		    productoUnidadSup.setFechaAutomatica(false);
		    productoUnidadSup.setFechaCreacion(fechaProductos);
		    crud.create(productoUnidadSup);
		    
		    idProductosNuevos += productoViewDTO.getIdProducto() + ",";
		}
	    } else {
		PghProductoXUnidadSup productoUnidadSup = listaProductoUnidadSupervisada.get(0);
		if (productoViewDTO.getSeleccionado()) {
		    productoUnidadSup.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		} else {
		    productoUnidadSup.setEstado(Constantes.CONSTANTE_BOOLEANO_FALSE);
		}
		crud.update(productoUnidadSup);
	    }
	}
	BigInteger capacidadAnterior = null; 
	if (capacidad != null) {
	    DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO = new DetalleUnidadSupervisadaDTO();
	    detalleUnidadSupervisadaDTO.setIdUnidadSupervisada(idUnidadSupervisada);
	    detalleUnidadSupervisadaDTO.setCapacidad(capacidad);
	    detalleUnidadSupervisadaDTO.setIdUnidadMedida(idUnidadMedida);
	    ///guardarDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO, usuario);
	    
	    Query query = getFindQueryDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
	    List<PghDetalleUnidadSupervisada> listaDetalleUnidadSupervisada = query.getResultList();
	    if (listaDetalleUnidadSupervisada.isEmpty()) {
		// //////////////////////////////////
		detalleUnidadSupervisadaDTO.setDiferenciada("1");
		detalleUnidadSupervisadaDTO.setPuntoTransferencia("1");
		detalleUnidadSupervisadaDTO.setSistemaEnfriamiento("1");
		detalleUnidadSupervisadaDTO.setNumeroResolucionDicapi("1");
		detalleUnidadSupervisadaDTO.setEsEstrategica("1");
		detalleUnidadSupervisadaDTO.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		// ///////////////////////////////////
		PghDetalleUnidadSupervisada detalleUnidadSupervisada = DetalleUnidadSupervisadaBuilder
			.getDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
		detalleUnidadSupervisada.setDatosAuditoria(usuario);
		crud.create(detalleUnidadSupervisada);
	    } else {
		PghDetalleUnidadSupervisada detalleUnidadSupervisada = listaDetalleUnidadSupervisada.get(0);
		capacidadAnterior = detalleUnidadSupervisada.getCapacidad();
		detalleUnidadSupervisada.setCapacidad(detalleUnidadSupervisadaDTO.getCapacidad());
		detalleUnidadSupervisada.setDatosAuditoria(usuario);
		crud.update(detalleUnidadSupervisada);
	    }
	}
	
	///////////////////////////////////////////////////////////////////////////////////////////////////
	System.out.println(" Unidad Supervisada = "+idUnidadSupervisada);
	String productosDespues = getProductoUnidadSupervisadaTrazabilidad(idUnidadSupervisada);
	
	if(productosAntes.isEmpty()){
	    
	    idProductosNuevos = idProductosNuevos.substring(0, idProductosNuevos.length() - 1);
	    
	    AudProductoXUnidadSupPK audProductoXUnidadSupPK = new AudProductoXUnidadSupPK();
	    audProductoXUnidadSupPK.setIdUnidadSupervisada(idUnidadSupervisada);
	    audProductoXUnidadSupPK.setIdProducto(idProductosNuevos);
	    
	    AudProductoXUnidadSup audProductoXUnidadSup = new AudProductoXUnidadSup();
	    audProductoXUnidadSup.setAudProductoXUnidadSupPK(audProductoXUnidadSupPK);
	    audProductoXUnidadSup.setCantidad(capacidad);
	    audProductoXUnidadSup.setUsuarioCreacion(usuario.getCodigo());
	    audProductoXUnidadSup.setTerminalCreacion(usuario.getTerminal());
	    audProductoXUnidadSup.setFechaCreacion(fechaProductos);
	    audProductoXUnidadSup.setEstado("1");
	    crud.create(audProductoXUnidadSup);
	}else{
	    if(!productosAntes.equals(productosDespues)){
		AudTrazabilidad audTrazabilidad = new AudTrazabilidad();
		audTrazabilidad.setNomTabla("PGH_PRODUCTO_X_UNIDAD_SUP");
		audTrazabilidad.setNomColumna("ID_PRODUCTO");
		audTrazabilidad.setTipoCambio(	"CAMBIO PRODUCTO");
		audTrazabilidad.setRefId(idUnidadSupervisada);
		audTrazabilidad.setDatoAnterior(productosAntes);
		audTrazabilidad.setDatoActual(productosDespues);
		audTrazabilidad.setFechaModificacion(fechaProductos);
		audTrazabilidad.setUsuarioModificador(usuario.getCodigo());
		crud.create(audTrazabilidad);
	    }else if(capacidadAnterior != null && !capacidadAnterior.equals(capacidad) ){
		AudTrazabilidad audTrazabilidad = new AudTrazabilidad();
		audTrazabilidad.setNomTabla("PGH_PRODUCTO_X_UNIDAD_SUP");
		audTrazabilidad.setNomColumna("CANTIDAD");
		audTrazabilidad.setTipoCambio(	"CAMBIO CANTIDAD");
		audTrazabilidad.setRefId(idUnidadSupervisada);
		audTrazabilidad.setDatoAnterior(capacidadAnterior.toString());
		audTrazabilidad.setDatoActual(capacidad.toString());
		audTrazabilidad.setFechaModificacion(fechaProductos);
		audTrazabilidad.setUsuarioModificador(usuario.getCodigo());
		crud.create(audTrazabilidad);
	    }
	    
	}
	/////////////////////////////////////////////////////////////////////////////////////////////////
	}catch(Exception ex){
	    ex.printStackTrace();
	}
    }
    
    private String getProductoUnidadSupervisadaTrazabilidad(Long idUnidadSupervisada){
	String productos = "";
	ProductoUnidadSupervisadaDTO productoUnidadSupervisadaDTO_ = new ProductoUnidadSupervisadaDTO();
	productoUnidadSupervisadaDTO_.setIdUnidadSupervisada(idUnidadSupervisada);
	productoUnidadSupervisadaDTO_.setEstado("1");
	Query query_ = getFindQueryProductoUnidadSupervisada(productoUnidadSupervisadaDTO_);
	List<PghProductoXUnidadSup> listaProductoUnidadSupervisada_ = query_.getResultList();
	if(!listaProductoUnidadSupervisada_.isEmpty()){
	    for (PghProductoXUnidadSup pghProductoXUnidadSup : listaProductoUnidadSupervisada_) {
		Long idProducto = pghProductoXUnidadSup.getPghProductoXUnidadSupPK().getIdProducto();
		ObtenerProductosInRO peticionProductos = new ObtenerProductosInRO();
		ProductoFilter productoFilter = new ProductoFilter();
		productoFilter.setCadIdProducto(idProducto.toString());
		peticionProductos.setFiltroProducto(productoFilter);
		
		ObtenerProductosOutRO response = productoEndpoint.buscarProducto(peticionProductos);
		List<ProductoViewDTO> listaProductoView = new ArrayList<ProductoViewDTO>();
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		    List<ProductoDTO> listaProductoDTO = response.getListaProducto();
		    listaProductoView = ProductoWSBuilder.getListProductoView(listaProductoDTO);
		    productos += listaProductoView.get(0).getNombreCorto() +", ";
		}
	    }
	    productos = productos.substring(0, productos.length() - 2);
	}
	return productos;
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public List<ProductoUnidadSupervisadaDTO> getListaProductoUnidadSupervisada(Long idUnidadSupervisada){
	ProductoUnidadSupervisadaDTO productoUnidadSupervisadaDTO = new ProductoUnidadSupervisadaDTO();
	productoUnidadSupervisadaDTO.setIdUnidadSupervisada(idUnidadSupervisada);
	Query query = getFindQueryProductoUnidadSupervisada(productoUnidadSupervisadaDTO);
	List<PghProductoXUnidadSup> listaProductoUnidadSupervisada = query.getResultList();
	List<ProductoUnidadSupervisadaDTO> listaProductoUnidadSupervisadaDTO =  ProductoXUnidadSupervisadaBuilder.getListProductoUnidadSupervisadaDTO(listaProductoUnidadSupervisada);
	return listaProductoUnidadSupervisadaDTO;
    }
    
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public DetalleUnidadSupervisadaDTO getDetalleUnidadSupervisadaDTO(Long idUnidadSupervisada){
	
	DetalleUnidadSupervisadaDTO detalle = null;
	DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO = new DetalleUnidadSupervisadaDTO();
	detalleUnidadSupervisadaDTO.setIdUnidadSupervisada(idUnidadSupervisada);
	
	Query query = getFindQueryDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
	
	List<PghDetalleUnidadSupervisada> listaDetalleUnidadSupervisada = query.getResultList();
	if (!listaDetalleUnidadSupervisada.isEmpty()){
	    PghDetalleUnidadSupervisada detalleUnidadSupervisada = listaDetalleUnidadSupervisada.get(0);
	    detalle = DetalleUnidadSupervisadaBuilder.getDetalleUnidadSupervisadaDTO(detalleUnidadSupervisada);
	}
	return detalle;
    }
    
    private Query getFindQueryProductoUnidadSupervisada(ProductoUnidadSupervisadaDTO productoUnidadSupervisadaDTO) {

	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select p ");
	jpql.append(" from PghProductoXUnidadSup p ");
	jpql.append("  where 1=1 ");
	if (productoUnidadSupervisadaDTO.getIdUnidadSupervisada() != null) {
	    jpql.append(" and p.pghProductoXUnidadSupPK.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	if (productoUnidadSupervisadaDTO.getIdProducto() != null) {
	    jpql.append(" and p.pghProductoXUnidadSupPK.idProducto = :idProducto ");
	}
	if (!StringUtil.isEmpty(productoUnidadSupervisadaDTO.getEstado())) {
	    jpql.append(" and p.estado = :estado");	    
	}
	log.info("query PghProductoXActividad: " + queryString);
	Query query = crud.getEm().createQuery(jpql.toString());

	if (productoUnidadSupervisadaDTO.getIdUnidadSupervisada() != null) {
	    query.setParameter("idUnidadSupervisada", productoUnidadSupervisadaDTO.getIdUnidadSupervisada());
	}
	if (productoUnidadSupervisadaDTO.getIdProducto() != null) {
	    query.setParameter("idProducto", productoUnidadSupervisadaDTO.getIdProducto());
	}
	if (!StringUtil.isEmpty(productoUnidadSupervisadaDTO.getEstado())) {
	    query.setParameter("estado", productoUnidadSupervisadaDTO.getEstado());
	}
	return query;

    }

//    @Override
//    @Transactional(rollbackFor = RuntimeException.class)
//    public void guardarDetalleUnidadSupervisada(DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO, UsuarioViewDTO usuario) {
//	log.info("-- DatosTecnicosLocalServiceImpl -- guardarProductosUnidadSupervisada");
//
//	Query query = getFindQueryDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
//	List<PghDetalleUnidadSupervisada> listaDetalleUnidadSupervisada = query.getResultList();
//	if (listaDetalleUnidadSupervisada.isEmpty()) {
//	    // //////////////////////////////////
//	    detalleUnidadSupervisadaDTO.setDiferenciada("1");
//	    detalleUnidadSupervisadaDTO.setPuntoTransferencia("1");
//	    detalleUnidadSupervisadaDTO.setSistemaEnfriamiento("1");
//	    detalleUnidadSupervisadaDTO.setNumeroResolucionDicapi("1");
//	    detalleUnidadSupervisadaDTO.setEsEstrategica("1");
//	    detalleUnidadSupervisadaDTO.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
//	    // ///////////////////////////////////
//	    PghDetalleUnidadSupervisada detalleUnidadSupervisada = DetalleUnidadSupervisadaBuilder
//		    .getDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
//	    detalleUnidadSupervisada.setDatosAuditoria(usuario);
//	    crud.create(detalleUnidadSupervisada);
//	} else {
//	    PghDetalleUnidadSupervisada detalleUnidadSupervisada = listaDetalleUnidadSupervisada.get(0);
//	    detalleUnidadSupervisada.setCapacidad(detalleUnidadSupervisadaDTO.getCapacidad());
//	    crud.update(detalleUnidadSupervisada);
//	}
//    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public List<PlantaEnvasadoraViewDTO> obtenerPlantasEnvasadoras(String razonSocial) {
	log.info("-- DatosTecnicosLocalServiceImpl -- obtenerPlantasEnvasadoras");
	ObtenerPlantaEnvasadoraInRO peticion = new ObtenerPlantaEnvasadoraInRO();
	PlantaEnvasadoraFilter filtro = new PlantaEnvasadoraFilter();
	filtro.setRazonSocial(razonSocial);
	peticion.setFiltro(filtro);

	ObtenerPlantaEnvasadoraOutRO response = unidadSupervisadaEndpoint.buscarPlantaEnvasadora(peticion);
	List<PlantaEnvasadoraViewDTO> listaPlantaEnvasadoraView = new ArrayList<PlantaEnvasadoraViewDTO>();
	if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
	    List<PlantaEnvasadoraDTO> listaPlantaEnvasadoraDTO = response.getListaPlantaEnvasadora();
	    listaPlantaEnvasadoraView = UnidadSupervisadaWSBuilder.getListaPlantaEnvasadaora(listaPlantaEnvasadoraDTO);
	}
	return listaPlantaEnvasadoraView;

    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public MarcaViewDTO obtenerMarcar(Long idPlantaEnvasadora) {
	log.info("-- DatosTecnicosLocalServiceImpl -- obtenerMarcar");
	MarcaViewDTO marcaView = new MarcaViewDTO();
	marcaView.setIdUnidadSupervisada(idPlantaEnvasadora);
	Query query = getFindQueryMarca(marcaView);
	PghMarca marca = (PghMarca) query.getSingleResult();
	marcaView = MarcaBuilder.getMarcaView(marca);
	return marcaView;
    }

    private Query getFindQueryMarca(MarcaViewDTO marcaView) {

	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select m ");
	jpql.append(" from PghMarca m ");
	jpql.append("  where 1=1 ");
	if (marcaView.getIdUnidadSupervisada() != null) {
	    jpql.append(" and m.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	log.info("query PghProductoXActividad: " + queryString);
	Query query = crud.getEm().createQuery(jpql.toString());

	if (marcaView.getIdUnidadSupervisada() != null) {
	    query.setParameter("idUnidadSupervisada", marcaView.getIdUnidadSupervisada());
	}
	return query;

    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public CertificadoConformidadViewDTO guardarCertificadoConformidad(CertificadoConformidadViewDTO certificadoConformidadView,
	    UsuarioViewDTO usuario) {
	PghCertificadoConformidad certificadoConformidad = CertificadoConformidadBuilder.getCertificadoConformidad(certificadoConformidadView);
	certificadoConformidad.setDatosAuditoria(usuario);
	certificadoConformidad = crud.create(certificadoConformidad);
	certificadoConformidadView = CertificadoConformidadBuilder.getCertificadoConformidadView(certificadoConformidad);
	return certificadoConformidadView;
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public CertificadoConformidadViewDTO actualizarCertificadoConformidad(CertificadoConformidadViewDTO certificadoConformidadView,
	    UsuarioViewDTO usuario) {
	PghCertificadoConformidad certificadoConformidad = CertificadoConformidadBuilder.getCertificadoConformidad(certificadoConformidadView);
	certificadoConformidad.setDatosAuditoria(usuario);
	certificadoConformidad = crud.update(certificadoConformidad);
	certificadoConformidadView = CertificadoConformidadBuilder.getCertificadoConformidadView(certificadoConformidad);
	return certificadoConformidadView;
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public void eliminarCertificadoConformidad(Long idCertificadoConformidad) {

	PghCertificadoConformidad certificadoConformidad = crud.find(idCertificadoConformidad, PghCertificadoConformidad.class);
	crud.delete(certificadoConformidad);

    }

    @Override
    public List<CertificadoConformidadViewDTO> obtenerCertificadoConformidad(Long idUnidadSupervisada) {
	CertificadoConformidadViewDTO certificadoConformidad = new CertificadoConformidadViewDTO();
	certificadoConformidad.setIdUnidadSupervisada(idUnidadSupervisada);
	Query query = getFindQueryCertificadoConformidad(certificadoConformidad);
	List<PghCertificadoConformidad> listaCertificadoConformidad = query.getResultList();
	List<CertificadoConformidadViewDTO> listaCertificadoConformidadView = CertificadoConformidadBuilder
		.getListCertificadoConformidadView(listaCertificadoConformidad);
	String idsPlantaEnvasadora = "";
	for (CertificadoConformidadViewDTO certificadoConformidadViewDTO : listaCertificadoConformidadView) {
	    idsPlantaEnvasadora += certificadoConformidadViewDTO.getIdPlanta() + ",";
	}
	if (!idsPlantaEnvasadora.isEmpty()) {
	    idsPlantaEnvasadora = idsPlantaEnvasadora.substring(0, idsPlantaEnvasadora.length() - 1);
	}
	// //////////////////////////////////////
	ObtenerPlantaEnvasadoraInRO peticion = new ObtenerPlantaEnvasadoraInRO();
	PlantaEnvasadoraFilter filtro = new PlantaEnvasadoraFilter();
	filtro.setCadIdPlantaEnvasadora(idsPlantaEnvasadora);
	peticion.setFiltro(filtro);

	Map<Long, String> mapPlantaEnvasadora = new HashMap<Long, String>();
	ObtenerPlantaEnvasadoraOutRO response = unidadSupervisadaEndpoint.buscarPlantaEnvasadora(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
	    List<PlantaEnvasadoraDTO> listaPlantaEnvasadoraDTO = response.getListaPlantaEnvasadora();
	    for (PlantaEnvasadoraDTO plantaEnvasadoraDTO : listaPlantaEnvasadoraDTO) {
		mapPlantaEnvasadora.put(plantaEnvasadoraDTO.getIdPlantaEnvasadora(), plantaEnvasadoraDTO.getRazonSocial());
	    }
	}
	for (CertificadoConformidadViewDTO certificadoConformidadViewDTO : listaCertificadoConformidadView) {
	    if (mapPlantaEnvasadora.get(certificadoConformidadViewDTO.getIdPlanta()) != null) {
		certificadoConformidadViewDTO.setNombrePlanta(mapPlantaEnvasadora.get(certificadoConformidadViewDTO.getIdPlanta()));
	    }
	}
	// ///////////////////////////////////////
	return listaCertificadoConformidadView;
    }

    private Query getFindQueryCertificadoConformidad(CertificadoConformidadViewDTO certificadoConformidad) {

	String queryString = "";
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select c ");
	jpql.append(" from PghCertificadoConformidad c ");
	jpql.append("  where 1=1 ");
	if (certificadoConformidad.getIdUnidadSupervisada() != null) {
	    jpql.append(" and c.idUnidadSupervisada = :idUnidadSupervisada ");
	}
	log.info("query PghCertificadoConformidad: " + queryString);
	Query query = crud.getEm().createQuery(jpql.toString());

	if (certificadoConformidad.getIdUnidadSupervisada() != null) {
	    query.setParameter("idUnidadSupervisada", certificadoConformidad.getIdUnidadSupervisada());
	}
	return query;
    }

    public PlantaEnvasadoraViewDTO obtenerPlantaEnvasadora(Long idPlantaEnvasadora) {
	log.info("-- obtenerPlantaEnvasadora ");
	PlantaEnvasadoraViewDTO plantaEnvasadora = new PlantaEnvasadoraViewDTO();
	ObtenerPlantaEnvasadoraInRO peticion = new ObtenerPlantaEnvasadoraInRO();
	PlantaEnvasadoraFilter filtro = new PlantaEnvasadoraFilter();
	filtro.setCadIdPlantaEnvasadora(idPlantaEnvasadora.toString());
	peticion.setFiltro(filtro);

	ObtenerPlantaEnvasadoraOutRO response = unidadSupervisadaEndpoint.buscarPlantaEnvasadora(peticion);
	if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
	    List<PlantaEnvasadoraDTO> listaPlantaEnvasadoraDTO = response.getListaPlantaEnvasadora();
	    plantaEnvasadora = UnidadSupervisadaWSBuilder.getPlantaEnvasadora(listaPlantaEnvasadoraDTO.get(0));
	}
	return plantaEnvasadora;
    }
}
