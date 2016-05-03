package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.StringUtil;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.dto.busqueda.BusquedaUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.in.BuscarDatosUnidadInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarCoordenadaInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarDireccionUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerDireccionesUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerProductosInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.out.BuscarDatosUnidadOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarCoordenadaOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarDireccionUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerDireccionesUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerProductosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.mdicommon.remote.ProductoEndpoint;
import gob.osinergmin.mdicommon.remote.UnidadSupervisadaEndpoint;
import gob.osinergmin.siguoweb.domain.PghActividadConfiguracion;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghDetalleUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghDocuUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghPlaca;
import gob.osinergmin.siguoweb.domain.builder.ActividadConfiguracionBuilder;
import gob.osinergmin.siguoweb.domain.builder.AlmacenamientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.CompartimientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.DetalleUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.domain.builder.DocuUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.domain.builder.PlacaBuilder;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PlacaDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoCompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.service.builderWS.ActividadWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.BusquedaUnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.CoordenadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.DireccionEmpSupWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.DireccionUnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.DocuUnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaContactoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.PolizaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.ProductoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.UnidadSupervisadaException;
import gob.osinergmin.siguoweb.util.UtilComunes;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

@Service
public class UnidadSupervisadaServiceImpl implements UnidadSupervisadaService {

    private static final Logger LOG = LoggerFactory.getLogger(UnidadSupervisadaServiceImpl.class);

    @Inject
    private CrudService crud;

    @Inject
    private UnidadSupervisadaEndpoint unidadSupervisadaEndpoint;
    
    @Inject 
    private MaestroColumnaService maestroService;
    
    @Inject 
    private UnidadMedidaService unidadMedidaService;
    
    @Inject
    private ProductoEndpoint productoEndpoint;
        

    @Override
    public List<BusquedaUnidadSupervisadaViewDTO> buscarUnidadSupervisada(FiltroUnidadSupervisada filtroUnidad) {

		ObtenerUnidadSupervisadaInRO peticion = new ObtenerUnidadSupervisadaInRO();
		List<BusquedaUnidadSupervisadaViewDTO> listaBusquedaUnidadSupervisadaViewDTO = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
	
		UnidadSupervisadaFilter filtroWS = new UnidadSupervisadaFilter();
		filtroWS.setCodigoOsinerg(filtroUnidad.getCodigoOsinerg());
		filtroWS.setCadIdUnidadSupervisada(filtroUnidad.getCadIdUnidadSupervisada());
		filtroWS.setDireccionOperativa(filtroUnidad.getDireccionOperativa());
		filtroWS.setIdDepartamento(filtroUnidad.getIdDepartamento());
		filtroWS.setNroPlaca(filtroUnidad.getNroPlaca());
		filtroWS.setRazonSocial(filtroUnidad.getRazonSocial());
		filtroWS.setRegistroHidrocarburos(filtroUnidad.getRegistroHidrocarburos());
		filtroWS.setIdDistrito(filtroUnidad.getIdDistrito());
		filtroWS.setIdProvincia(filtroUnidad.getIdProvincia());
		filtroWS.setExpediente(filtroUnidad.getExpediente());
		filtroWS.setEstadoHidrocarburo(filtroUnidad.getEstadoHidrocarburo());
		filtroWS.setActividad(filtroUnidad.getActividad());
		filtroWS.setNombreUnidad(filtroUnidad.getNombreUnidad());
		filtroWS.setNroDoc(filtroUnidad.getNroDoc());
		filtroWS.setTipoDoc(filtroUnidad.getTipoDoc());
	
		peticion.setFiltroUnidad(filtroWS);
		ObtenerUnidadSupervisadaOutRO response = null;
		response = unidadSupervisadaEndpoint.buscarUnidadSupervisada(peticion);
	
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		    List<BusquedaUnidadSupervisadaDTO> listaBusquedaUnidadSupervisadaDTO = response.getListUnidadSupervisadabusqueda();
		    listaBusquedaUnidadSupervisadaViewDTO = BusquedaUnidadSupervisadaWSBuilder
			    .listaUnidadSupervisadaViewDTO(listaBusquedaUnidadSupervisadaDTO);
		}
		return listaBusquedaUnidadSupervisadaViewDTO;
    }

    @Override
    public List<PlacaViewDTO> buscarPlacaxUnidadSupervisada(
	    FiltroUnidadSupervisada unidadSupervisada) {

		LOG.info("entro findPlaca");
		List<PlacaViewDTO> listaPlacaDTO = null;
		try {
		    Query query = getFindQueryPlacasxUnidadSupervisada(unidadSupervisada);
		    List<PghPlaca> listaPlacas = query.getResultList();
		    listaPlacaDTO = PlacaBuilder.getListPlacaViewDTO(listaPlacas);
		} catch (Exception e) {
		    LOG.error("error", e);
		}
		return listaPlacaDTO;
    }

    public Query getFindQueryPlacasxUnidadSupervisada(FiltroUnidadSupervisada unidadSupervisada) {

		String queryString = "";
		StringBuilder jpql = new StringBuilder();
		jpql.append(" select p ");
		jpql.append(" from PghPlaca p ");
		jpql.append("  where 1=1 ");
		if (!StringUtil.isEmpty(unidadSupervisada.getNroPlaca())) {
		    jpql.append(" and  p.numeroPlaca= :numeroPlaca ");
		}
		if (!StringUtil.isEmpty(unidadSupervisada.getCadIdUnidadSupervisada())) {
		    jpql.append(" and p.idUnidadSupervisada in ( " + unidadSupervisada.getCadIdUnidadSupervisada() + ")");
		}
		LOG.info("query Placa: " + queryString);
		Query query = crud.getEm().createQuery(jpql.toString());
	
		if (!StringUtil.isEmpty(unidadSupervisada.getNroPlaca())) {
		    query.setParameter("numeroPlaca", unidadSupervisada.getNroPlaca());
		}
		return query;
    }

    @Override
    public List<BusquedaUnidadSupervisadaDTO> obtenerDatosUnidadSupervisada(
	    List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisadaViewDTO,
	    List<PlacaViewDTO> listaPlacaDTO) {

		Hashtable<Long, String> mapPlaca = new Hashtable<Long, String>();
		if(listaPlacaDTO != null){
		    for (PlacaViewDTO placaDTO : listaPlacaDTO) {
			mapPlaca.put(placaDTO.getIdUnidadSupervisada(), placaDTO.getNumeroPlaca());
		    }    
		}
	
		List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = new ArrayList<BusquedaUnidadSupervisadaDTO>();
		Integer indice = 1;
		for (BusquedaUnidadSupervisadaViewDTO unidadSupervisadaViewDTO : listaUnidadSupervisadaViewDTO) {
		    BusquedaUnidadSupervisadaDTO resultadoUnidadSupervisadaDTO = new BusquedaUnidadSupervisadaDTO();
	
		    resultadoUnidadSupervisadaDTO.setIdUnidadSupervisada(unidadSupervisadaViewDTO.getIdUnidadSupervisada());
		    resultadoUnidadSupervisadaDTO.setCodigoOsinergmin(unidadSupervisadaViewDTO.getCodigoOsinergmin());
		    resultadoUnidadSupervisadaDTO.setDireccion(unidadSupervisadaViewDTO.getDireccion());
		    resultadoUnidadSupervisadaDTO.setNombreUnidad(unidadSupervisadaViewDTO.getNombreUnidad());
		    resultadoUnidadSupervisadaDTO.setRazonSocial(unidadSupervisadaViewDTO.getRazonSocial());
		    resultadoUnidadSupervisadaDTO.setNroRegistroHidrocarburo(unidadSupervisadaViewDTO.getNroRegistroHidrocarburo());
		    resultadoUnidadSupervisadaDTO.setActividad(unidadSupervisadaViewDTO.getActividad());
	
		    Long id = unidadSupervisadaViewDTO.getIdUnidadSupervisada();
		    if (mapPlaca.get(id) != null) {
			String numeroPlaca = (String) mapPlaca.get(id);
			resultadoUnidadSupervisadaDTO.setNroPlaca(numeroPlaca);
		    }
		    resultadoUnidadSupervisadaDTO.setIndex(indice);
		    listaResultadoUnidadSupervisadaDTO.add(resultadoUnidadSupervisadaDTO);
		    indice++;
		}
		return listaResultadoUnidadSupervisadaDTO;
	    }
	
	    @Override
	    public List<DocuUnidadSupervisadaViewDTO> buscarDocxUnidadSupervisada(
		    FiltroUnidadSupervisada FiltroUnidad) {
	
		LOG.info("entro findDocumento");
		List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisadaDTO = null;
		try {
		    Query query = getFindQueryDocumentoxUnidadSupervisada(FiltroUnidad);
		    List<PghDocuUnidadSupervisada> listaDocuUnidadSupervisada = query.getResultList();
		    listaDocuUnidadSupervisadaDTO = DocuUnidadSupervisadaBuilder.getDocuUnidadSupervisadaDTO(listaDocuUnidadSupervisada);
	
		} catch (Exception e) {
		    LOG.error("error", e);
		}
		return listaDocuUnidadSupervisadaDTO;
    }

    public Query getFindQueryDocumentoxUnidadSupervisada(FiltroUnidadSupervisada unidadSupervisada) {
		String queryString = "";
		StringBuilder jpql = new StringBuilder();
		jpql.append(" select d ");
		jpql.append(" from  PghDocuUnidadSupervisada d ");
	
		if (!StringUtil.isEmpty(unidadSupervisada.getExpediente())) {
		    jpql.append(" where  d.numero= :numeroExpediente ");
		}
		if (!StringUtil.isEmpty(unidadSupervisada.getCadIdUnidadSupervisada())) {
		    jpql.append(" and d.idUnidadSupervisada in ( " + unidadSupervisada.getCadIdUnidadSupervisada() + ")");
		}
		LOG.info("query Doc Unidad Supervisada: " + queryString);
	
		Query query = crud.getEm().createQuery(jpql.toString());
	
		if (!StringUtil.isEmpty(unidadSupervisada.getExpediente())) {
		    query.setParameter("numeroExpediente", unidadSupervisada.getExpediente());
		}
		return query;
    }

    @Override
    public List<DetalleUnidadSupervisadaDTO> buscarDetalleUnidadSupervisada(
	    FiltroUnidadSupervisada filtroUnidad) {

		List<DetalleUnidadSupervisadaDTO> listaDetalleUnidadSupervisada = new ArrayList<DetalleUnidadSupervisadaDTO>();
		try {
		    Query query = getFingDetalleUnidadSupervisada(filtroUnidad);
		    List<PghDetalleUnidadSupervisada> listaDetalleUnidadSupevisada = query.getResultList();
		    listaDetalleUnidadSupervisada = DetalleUnidadSupervisadaBuilder.getDetalleUnidadeSupervisadaDTO(listaDetalleUnidadSupevisada);
		} catch (Exception e) {
		    LOG.error("Error", e);
		}
	
		return listaDetalleUnidadSupervisada;
    }

    public Query getFingDetalleUnidadSupervisada(FiltroUnidadSupervisada filtroUnidad) {

		String queryString = "";
		StringBuilder jpql = new StringBuilder();
		jpql.append(" select du ");
		jpql.append(" from  PghDetalleUnidadSupervisada du ");
	
		if (!StringUtil.isEmpty(filtroUnidad.getNroITF())) {
		    jpql.append(" where  du.numeroInformeTecnico= :numeroInformeTecnico ");
		}
		if (!StringUtil.isEmpty(filtroUnidad.getCadIdUnidadSupervisada())) {
		    jpql.append(" and du.idUnidadSupervisada in ( " + filtroUnidad.getCadIdUnidadSupervisada() + ")");
		}
		LOG.info("query Doc Unidad Supervisada: " + queryString);
	
		Query query = crud.getEm().createQuery(jpql.toString());
		if (!StringUtil.isEmpty(filtroUnidad.getNroITF())) {
		    query.setParameter("numeroInformeTecnico", filtroUnidad.getNroITF());
		}
		return query;
    }

    @Override
    public UnidadSupervisadaViewDTO guardarUnidadSupervisada(UnidadSupervisadaViewDTO unidadSupervisada,
	    List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisada, UsuarioViewDTO usuario) {
		LOG.info("-- guardarUnidadSupervisada --");
	
		unidadSupervisada.setEstado("1");
		UnidadSupervisadaDTO unidadSupervisadaWS = UnidadSupervisadaWSBuilder.getUnidadSupervisadaDTO(unidadSupervisada);
		LOG.info("-- getCodigoOsinergmin = " + unidadSupervisadaWS.getCodigoOsinergmin());
		LOG.info("-- getIdUnidadSupervisada = " + unidadSupervisadaWS.getIdUnidadSupervisada());
		LOG.info("-- getNombreUnidad = " + unidadSupervisadaWS.getNombreUnidad());
		LOG.info("-- getIdEmpresaSupervisada --" + unidadSupervisadaWS.getEmpresaSupervisada().getIdEmpresaSupervisada());
	
		List<DireccionUnidadSupervisadaDTO> listaDireccionUnidadSupervisadaWS = DireccionUnidadSupervisadaWSBuilder
			.getListDireccionUnidadSupervisadaDTO(listaDireccionUnidadSupervisada);
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
	
		GuardarUnidadSupervisadaInRO peticion = new GuardarUnidadSupervisadaInRO();
		peticion.setUnidadSupervisada(unidadSupervisadaWS);
		peticion.setListaDireccionUnidadSupervisas(listaDireccionUnidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		GuardarUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.guardarUnidadSupervisada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    unidadSupervisada.setCodigoOsinergmin(response.getCodigoOsinergmin());
		    unidadSupervisada.setIdUnidadSupervisada(response.getIdUnidadSupervisada());
		}
		return unidadSupervisada;
    }
    
    @Override
    public UnidadSupervisadaViewDTO actualizarUnidadSupervisada(UnidadSupervisadaViewDTO unidadSupervisada, UsuarioViewDTO usuario) {
		LOG.info("-- actualizarUnidadSupervisada --");
	
		unidadSupervisada.setEstado("1");
		UnidadSupervisadaDTO unidadSupervisadaWS = UnidadSupervisadaWSBuilder.getUnidadSupervisadaDTO(unidadSupervisada);
		LOG.info("-- getCodigoOsinergmin = " + unidadSupervisadaWS.getCodigoOsinergmin());
		LOG.info("-- getIdUnidadSupervisada = " + unidadSupervisadaWS.getIdUnidadSupervisada());
		LOG.info("-- getNombreUnidad = " + unidadSupervisadaWS.getNombreUnidad());
		LOG.info("-- getIdEmpresaSupervisada --" + unidadSupervisadaWS.getEmpresaSupervisada().getIdEmpresaSupervisada());
	
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
	
		GuardarUnidadSupervisadaInRO peticion = new GuardarUnidadSupervisadaInRO();
		peticion.setUnidadSupervisada(unidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		GuardarUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.actualizarUnidadSupervisada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    unidadSupervisada.setCodigoOsinergmin(response.getCodigoOsinergmin());
		    unidadSupervisada.setIdUnidadSupervisada(response.getIdUnidadSupervisada());
		}
		return unidadSupervisada;
    }

    @Override
    public List<DireccionUnidadSupervisadaViewDTO> obtenerDireccionUnidadSupervisada(Long idUnidadSupervisada) {
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisadaView = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
		ObtenerDireccionesUnidadSupervisadaInRO peticion = new ObtenerDireccionesUnidadSupervisadaInRO();
		peticion.setIdUnidadSupervisada(idUnidadSupervisada);
		ObtenerDireccionesUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.buscarDireccionesUnidadSupervisada(peticion);
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		    listaDireccionUnidadSupervisadaView = DireccionUnidadSupervisadaWSBuilder.getListBusquedaDireccionxUnidadSupervida(response.getListaDireccionUnidadSupervisada());
		}
		return listaDireccionUnidadSupervisadaView;
    }
    
    @Override
    public Long guardarDireccionUnidadUsupervisada(DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaView, UsuarioViewDTO usuario){
	
		Long idDireccionUnidadSupervisada = null;
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
		DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaWS = DireccionUnidadSupervisadaWSBuilder.getDireccionUnidadSupervisadaDTO(direccionUnidadSupervisadaView);
		GuardarDireccionUnidadSupervisadaInRO peticion = new GuardarDireccionUnidadSupervisadaInRO();
		peticion.setDireccion(direccionUnidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		GuardarDireccionUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.guardarDireccionUnidadSupervisada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    idDireccionUnidadSupervisada = response.getIdDireccion();
		}
		return idDireccionUnidadSupervisada;
    }
    
    @Override
    public Long actualizarDireccionUnidadUsupervisada(DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaView, UsuarioViewDTO usuario){
	
		Long idDireccionUnidadSupervisada = null;
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
		DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaWS = DireccionUnidadSupervisadaWSBuilder.getDireccionUnidadSupervisadaDTO(direccionUnidadSupervisadaView);
		GuardarDireccionUnidadSupervisadaInRO peticion = new GuardarDireccionUnidadSupervisadaInRO();
		peticion.setDireccion(direccionUnidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		GuardarDireccionUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.actualizarDireccionUnidadSupervisada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    idDireccionUnidadSupervisada = response.getIdDireccion();
		}
		return idDireccionUnidadSupervisada;
    }
    
    @Override
    public void eliminarDireccionUnidadSupervisada(Long idDireccionUnidadSupervisada, UsuarioViewDTO usuarioView){
		
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuarioView);
		GuardarDireccionUnidadSupervisadaInRO peticion = new GuardarDireccionUnidadSupervisadaInRO();
		DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaWS = new DireccionUnidadSupervisadaDTO();
		direccionUnidadSupervisadaWS.setIdDirccionUnidadSuprvisada(idDireccionUnidadSupervisada);
		peticion.setDireccion(direccionUnidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		
		GuardarDireccionUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.eliminarDireccionUnidadSupervisada(peticion);
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    LOG.info("-- se elimino la direccion");
		}
    }
    
    @Override
    public Long guardarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario){	
		Long idCoordenada = null;
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
		CoordenadaDTO coordenadaWS =  CoordenadaWSBuilder.getCoordenadaDTO(coordenada);
		GuardarCoordenadaInRO peticion = new GuardarCoordenadaInRO();
		peticion.setUsuario(usuarioWS);
		peticion.setCoordenada(coordenadaWS);
		GuardarCoordenadaOutRO response = unidadSupervisadaEndpoint.guardarCoordenada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    //idCoordenada = response.getIdCoordenada();
		    idCoordenada = response.getCoordenada().getIdCoordenada();
		}
		return idCoordenada;
    }
    
    @Override
    public Long actualizarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario){	
		Long idCoordenada = null;
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
		CoordenadaDTO coordenadaWS =  CoordenadaWSBuilder.getCoordenadaDTO(coordenada);
		GuardarCoordenadaInRO peticion = new GuardarCoordenadaInRO();
		peticion.setUsuario(usuarioWS);
		peticion.setCoordenada(coordenadaWS);
		GuardarCoordenadaOutRO response = unidadSupervisadaEndpoint.actualizarCoordenada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    //idCoordenada = response.getIdCoordenada();
		    idCoordenada = response.getCoordenada().getIdCoordenada();
		}
		return idCoordenada;
    }

	@Override
	@Transactional(readOnly=true)
	public Map<String, Object> getDatosUnidad(Long idUnidadSupervisada) throws UnidadSupervisadaException{
		LOG.info("inicio getDatosUnidad");
		Map<String, Object> datosUnidad = null;
		try{
			datosUnidad = new HashMap<String, Object>();
			BuscarDatosUnidadOutRO response = null;
			BuscarDatosUnidadInRO request = new BuscarDatosUnidadInRO();
			request.setIdUnidad(idUnidadSupervisada);
			response = unidadSupervisadaEndpoint.buscarDatosUnidad(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				UnidadSupervisadaViewDTO unidadSupervisada = UnidadSupervisadaWSBuilder.getUnidadSupervisadaViewDTO(response.getUnidadSupervisada());
				datosUnidad.put("unidadSupervisada", unidadSupervisada!=null ? unidadSupervisada: new UnidadSupervisadaViewDTO());
				ActividadViewDTO actividad = ActividadWSBuilder.getActividadViewDTO(response.getUnidadSupervisada().getActividad());
				datosUnidad.put("actividad", actividad!=null ? actividad: new ActividadViewDTO());
				EmpresaSupViewDTO empresaSupervisada = EmpresaSupervisadaWSBuilder.getEmpresaSupervisadaBO(response.getEmpresa());				
				datosUnidad.put("empresaSupervisada", empresaSupervisada!=null ? empresaSupervisada : new EmpresaSupViewDTO());
				List<DireccionEmpSupViewDTO> direccionesEmpresa = DireccionEmpSupWSBuilder.getListaDireccionEmpSupBO(response.getListaDireccionesEmpresa());
				datosUnidad.put("direccionesEmpresa", direccionesEmpresa!=null ? direccionesEmpresa : new ArrayList<DireccionEmpSupViewDTO>());
				List<EmpresaContactoViewDTO> representantes = EmpresaContactoWSBuilder.getListaEmpresaContactoBO(response.getListaRepresentantes());
				datosUnidad.put("representantes", representantes!=null ? representantes: new ArrayList<EmpresaContactoViewDTO>());
				List<DireccionUnidadSupervisadaViewDTO> direccionesUnidad = DireccionUnidadSupervisadaWSBuilder.getListaDireccionEmpSupBO(response.getListaDireccionesUnidad());
				datosUnidad.put("direccionesUnidad", direccionesUnidad!=null? direccionesUnidad: new ArrayList<DireccionUnidadSupervisadaViewDTO>());
				List<PolizaViewDTO> polizas = PolizaWSBuilder.getListaPolizaBO(response.getListaPolizas());
				datosUnidad.put("polizas", polizas!=null? polizas: new ArrayList<PolizaViewDTO>());
				//traemos las listas locales 
				//documentos 
				Map<String, Object> parameters = new HashMap<String, Object>();
				parameters.put("idUnidadSupervisada", idUnidadSupervisada);
				parameters.put("estado", "1");
				List<PghDocuUnidadSupervisada> listaDocumentos = crud.findByNamedQuery("PghDocuUnidadSupervisada.findAllByUnidad", parameters);
				List<DocuUnidadSupervisadaViewDTO> listaDocumentosView = DocuUnidadSupervisadaWSBuilder.getListaDocuUnidadSupervisadaViewDTO(listaDocumentos);
				if(!CollectionUtils.isEmpty(listaDocumentosView)){
					//cargamos la lista de procesos
					List<MaestroColumnaViewDTO> listaMaestros = maestroService.buscarTodos(Constantes.DOMINIO_PROCESO_EXPEDIENTE);
					Map<Long, MaestroColumnaViewDTO> mapaMaestros = UtilComunes.getAsMap(listaMaestros);
					MaestroColumnaViewDTO procesoView = null;
					for(DocuUnidadSupervisadaViewDTO documento : listaDocumentosView){
						if(documento.getProceso()!=null && documento.getProceso().getIdMaestroColumna()!=null){
							procesoView = mapaMaestros.get(documento.getProceso().getIdMaestroColumna());
							if(procesoView!=null){
								documento.setProceso(procesoView);
							}							
						}						
					}
				}
				datosUnidad.put("documentos", listaDocumentosView!=null?listaDocumentosView: new ArrayList<DocuUnidadSupervisadaViewDTO>());
				
				//placas
				parameters = new HashMap<String, Object>();
				parameters.put("idUnidadSupervisada", idUnidadSupervisada);
				parameters.put("estado", "1");
				List<PghPlaca> listaPlacas = crud.findByNamedQuery("PghPlaca.findByUnidad", parameters);
				List<PlacaViewDTO> listaPlacasView = PlacaBuilder.getListPlacaViewDTO(listaPlacas);		
				//buscamos los tipos de placas
				if(!CollectionUtils.isEmpty(listaPlacasView)){
					List<MaestroColumnaViewDTO> listaMaestros = maestroService.buscarTodos(Constantes.DOMINIO_TIPO_PLACA);
					Map<Long, MaestroColumnaViewDTO> mapaMaestros = UtilComunes.getAsMap(listaMaestros);
					MaestroColumnaViewDTO tipoPlacaView = null;
					for(PlacaViewDTO placaView : listaPlacasView){
						if(placaView.getTipoPlaca()!=null && placaView.getTipoPlaca().getIdMaestroColumna()!=null){
							tipoPlacaView = mapaMaestros.get(placaView.getTipoPlaca().getIdMaestroColumna());
							if(tipoPlacaView!=null){
								placaView.setTipoPlaca(tipoPlacaView);
							}
						}
					}
				}
				
				datosUnidad.put("placas", listaPlacasView!=null?listaPlacasView: new ArrayList<PlacaViewDTO>());
				
				//almacenamientos
				parameters = new HashMap<String, Object>();
				parameters.put("idUnidadSupervisada", idUnidadSupervisada);
				parameters.put("estado", Constantes.CONSTANTE_BOOLEANO_TRUE);
				List<PghAlmacenamiento> listaAlmacenamiento = crud.findByNamedQuery("PghAlmacenamiento.findByUnidad", parameters);
				List<AlmacenamientoViewDTO> listaAlmView = AlmacenamientoBuilder.getListaAlmacenamientoBO(listaAlmacenamiento);
				if(!CollectionUtils.isEmpty(listaAlmView)){
					//recopilamos los ids de unidades de medida para los almacenamientos (por ahora es solo 1 o ninguno para todos)
					Map<Long, Long> clavesUM = new HashMap<Long, Long>();				
					for(AlmacenamientoViewDTO almView : listaAlmView){
						if(almView.getUnidadMedida()!=null && almView.getUnidadMedida().getIdUnidadMedida()!=null){
							clavesUM.put(almView.getUnidadMedida().getIdUnidadMedida(), almView.getUnidadMedida().getIdUnidadMedida());
						}					
					}	
					//cargamos las unidades de medida
					//List<UnidadMedidaViewDTO> listaUMs = new ArrayList<UnidadMedidaViewDTO>();
					Map<Long, UnidadMedidaViewDTO> mapaUnidades = new HashMap<Long, UnidadMedidaViewDTO>();
					List<Long> listaIdsUM = new ArrayList<Long>(clavesUM.keySet()); 
					if(!CollectionUtils.isEmpty(listaIdsUM)){
						List<UnidadMedidaViewDTO> listaUMs = unidadMedidaService.buscarUnidadMedidaPorIds(listaIdsUM);
						mapaUnidades = UtilComunes.getAsMapUM(listaUMs);						
					}
					Set<Long> idsProductos = new HashSet<Long>();									
					//cargamos los tipos almacenamiento
					List<MaestroColumnaViewDTO> listaMaestros = maestroService.buscarTodos(Constantes.DOMINIO_TIPO_ALMACENAMIENTO);
					Map<Long, MaestroColumnaViewDTO> mapaTipos = UtilComunes.getAsMap(listaMaestros);					
					MaestroColumnaViewDTO tipoAlmacenamientoView = null;
					UnidadMedidaViewDTO unidadMedidaView = null;
					for(AlmacenamientoViewDTO almView : listaAlmView){
						if(almView.getUnidadMedida()!=null && almView.getUnidadMedida().getIdUnidadMedida()!=null){
							unidadMedidaView = mapaUnidades.get(almView.getUnidadMedida().getIdUnidadMedida());
							if(unidadMedidaView!=null){
								almView.setUnidadMedida(unidadMedidaView);
							}
						}
						if(almView.getTipo()!=null && almView.getTipo().getIdMaestroColumna()!=null){
							tipoAlmacenamientoView = mapaTipos.get(almView.getTipo().getIdMaestroColumna());
							if(tipoAlmacenamientoView!=null){
								almView.setTipo(tipoAlmacenamientoView);
							}
						}
						parameters = new HashMap<String, Object>();
						parameters.put("idAlmacenamiento", almView.getIdAlmacenamiento());
						parameters.put("estado", "1");
						List<PghCompartimiento> listaCompartimientos = crud.findByNamedQuery("PghCompartimiento.findByUnidad", parameters);
						
						almView.setListaCompartimientos(CompartimientoBuilder.getListaCompartimientoBO(listaCompartimientos));						
						
						if(CollectionUtils.isEmpty(almView.getListaCompartimientos()))
							almView.setListaCompartimientos(new ArrayList<CompartimientoViewDTO>());
						else{
							for(CompartimientoViewDTO compView : almView.getListaCompartimientos() ){
								compView.setUnidadMedida(almView.getUnidadMedida());
								for(ProductoCompartimientoViewDTO prodComView : compView.getListaProductos()){
									idsProductos.add(prodComView.getProducto().getIdProducto());
								}								
							}
						}						
					}
					//traemos los productos desde mdi
					String cadenaIdProductos = "";
					for(Long idProd : idsProductos){
						cadenaIdProductos += idProd + ",";
					}
					if(cadenaIdProductos.length()>1){
						cadenaIdProductos = cadenaIdProductos.substring(0,cadenaIdProductos.length()-1);
					}
					//buscamos los productos
					ObtenerProductosInRO peticion = new ObtenerProductosInRO();
					ProductoFilter filtro = new ProductoFilter();
					filtro.setCadIdProducto(cadenaIdProductos);
					peticion.setFiltroProducto(filtro);					
					ObtenerProductosOutRO responseProds = productoEndpoint.buscarProducto(peticion);
					if(responseProds!=null && BaseConstantesOutBean.SUCCESS.equals(responseProds.getCodigoResultado())){
						Map<Long, ProductoViewDTO> mapaProds = UtilComunes.getAsMapProd(ProductoWSBuilder.getListProductoView(responseProds.getListaProducto()));
						if(mapaProds!=null){
							for(AlmacenamientoViewDTO almView : listaAlmView){
								for(CompartimientoViewDTO comView : almView.getListaCompartimientos()){
									comView.setIndexAlmacenamiento(almView.getIndex());
									for(ProductoCompartimientoViewDTO proComView : comView.getListaProductos()){
										ProductoViewDTO proVw = mapaProds.get(proComView.getProducto().getIdProducto());
										if(proVw!=null){
											proComView.setProducto(proVw);
										}										
									}
								}
							}
						}	
					}else{
						throw new UnidadSupervisadaException("Erro al buscar lista de productos");
					}					
				}
				datosUnidad.put("almacenamientos", listaAlmView!=null?listaAlmView: new ArrayList<AlmacenamientoViewDTO>());												
			}else{
				throw new UnidadSupervisadaException("Error al buscar mdi unidad supervisada");
			}
			LOG.info("fin getDatosUnidad");			
		}catch(UnidadSupervisadaException ex){
			LOG.error("error getDatosUnidad", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error getDatosUnidad", ex);
			throw new UnidadSupervisadaException(ex);
		}		
		return datosUnidad;
	}
	
	@Override
	@Transactional(readOnly=true)
	public ActividadConfiguracionDTO obtenerActividadConfiguracion(Long idActividad) throws UnidadSupervisadaException {
		LOG.info("inicio obtenerActividadConfiguracion");
		ActividadConfiguracionDTO actividadConfiguracion = null;
		try{
		    Map<String, Object> parameters = new HashMap<String, Object>();
		    parameters.put("idActividad", idActividad);
		    List<PghActividadConfiguracion> listaPghActividadConfiguracion = crud.findByNamedQuery("PghActividadConfiguracion.findByIdActividad",parameters);
		    if(!listaPghActividadConfiguracion.isEmpty()){
			actividadConfiguracion = ActividadConfiguracionBuilder.getPghAlmacenamientoMerged(listaPghActividadConfiguracion.get(0));
		    }
		    LOG.info("fin obtenerActividadConfiguracion");
		}catch(Exception ex){
		    LOG.error("error obtenerActividadConfiguracion", ex);
		    //throw new UnidadSupervisadaException(ex);
		    ex.printStackTrace();
		}
		return actividadConfiguracion;
	}
}
