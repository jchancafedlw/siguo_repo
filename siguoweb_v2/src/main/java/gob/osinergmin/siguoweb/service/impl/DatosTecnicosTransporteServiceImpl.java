package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadMedidaInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadMedidaOutRO;
import gob.osinergmin.mdicommon.remote.UnidadMedidaEndpoint;
import gob.osinergmin.siguoweb.domain.PghCertificadoConformidad;
import gob.osinergmin.siguoweb.domain.PghConfiguracion;
import gob.osinergmin.siguoweb.domain.PghDetalleUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.builder.DetalleUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.dto.ConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DatosTecnicosTransporteService;
import gob.osinergmin.siguoweb.service.builderWS.UnidadMedidaWSBuilder;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("DatosTecnicosTransporteService")
public class DatosTecnicosTransporteServiceImpl implements DatosTecnicosTransporteService {

    private static final Logger log = LoggerFactory.getLogger(DatosTecnicosLocalServiceImpl.class);

    @Inject
    private CrudService crud;

    @Autowired
    private UnidadMedidaEndpoint unidadMedidaEndpoint;

    @Override
    public UnidadMedidaViewDTO obtenerUnidadMedida(Long idActividad) {

	UnidadMedidaViewDTO unidadMedida = new UnidadMedidaViewDTO();

	ConfiguracionDTO configuracionDTO = new ConfiguracionDTO();
	configuracionDTO.setIdActividad(idActividad);
	Query query = getFindQueryConfiguracion(configuracionDTO);

	List<PghConfiguracion> configuracion = (List<PghConfiguracion>) query.getResultList();
	if(!configuracion.isEmpty()){
		Long idUnidadMedida = configuracion.get(0).getIdUnidadMedida();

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
	}
	
	return unidadMedida;
    }

    private Query getFindQueryConfiguracion(ConfiguracionDTO configuracion) {
	StringBuilder jpql = new StringBuilder();
	jpql.append(" select c ");
	jpql.append(" from PghConfiguracion c ");
	jpql.append("  where 1=1 ");
	if (configuracion.getIdActividad() != null) {
	    jpql.append(" and c.idActividad = "+configuracion.getIdActividad());
	}
	log.info("query PghConfiguracion: " + jpql);
	Query query = crud.getEm().createQuery(jpql.toString());

//	if (configuracion.getIdActividad() != null) {
//	    query.setParameter("idActividad", configuracion.getIdActividad());
//	}
	return query;
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public void guardarDetalleUnidadSupervisada(DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO, UsuarioViewDTO usuario) {
	log.info("-- DatosTecnicosTransporteService -- guardarProductosUnidadSupervisada");

	detalleUnidadSupervisadaDTO.setDiferenciada("1");
	detalleUnidadSupervisadaDTO.setPuntoTransferencia("1");
	detalleUnidadSupervisadaDTO.setSistemaEnfriamiento("1");
	detalleUnidadSupervisadaDTO.setNumeroResolucionDicapi("1");
	detalleUnidadSupervisadaDTO.setEsEstrategica("1");
	detalleUnidadSupervisadaDTO.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
	// ///////////////////////////////////
	PghDetalleUnidadSupervisada detalleUnidadSupervisada = DetalleUnidadSupervisadaBuilder.getDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
	detalleUnidadSupervisada.setDatosAuditoria(usuario);
	crud.create(detalleUnidadSupervisada);
    }
    
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public void actualizarDetalleUnidadSupervisada(DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO, UsuarioViewDTO usuario) {
	log.info("-- DatosTecnicosTransporteService -- actualizarDetalleUnidadSupervisada");

	detalleUnidadSupervisadaDTO.setDiferenciada("1");
	detalleUnidadSupervisadaDTO.setPuntoTransferencia("1");
	detalleUnidadSupervisadaDTO.setSistemaEnfriamiento("1");
	detalleUnidadSupervisadaDTO.setNumeroResolucionDicapi("1");
	detalleUnidadSupervisadaDTO.setEsEstrategica("1");
	// ///////////////////////////////////
	PghDetalleUnidadSupervisada detalleUnidadSupervisada = DetalleUnidadSupervisadaBuilder.getDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
	detalleUnidadSupervisada.setDatosAuditoria(usuario);
	crud.update(detalleUnidadSupervisada);
    }
    
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public void eliminarDetalleUnidadSupervisada(Long idDetalleUnidadSupervisada) {
	log.info("-- DatosTecnicosTransporteService -- eliminarDetalleUnidadSupervisada");
	PghDetalleUnidadSupervisada detalleUnidadSupervisada = crud.find(idDetalleUnidadSupervisada, PghDetalleUnidadSupervisada.class);
	detalleUnidadSupervisada.setEstado("0");
	//crud.delete(detalleUnidadSupervisada);
	crud.update(detalleUnidadSupervisada);

    }
    
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public List<DetalleUnidadSupervisadaDTO> obtenerInformesTecnicos(Long idUnidadSupervisada, Long idActividad) {

	UnidadMedidaViewDTO unidadMedidaView = obtenerUnidadMedida(idActividad);
	
	DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO = new DetalleUnidadSupervisadaDTO();
	detalleUnidadSupervisadaDTO.setIdUnidadSupervisada(idUnidadSupervisada);

	Query query = getFindQueryDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO);
	List<PghDetalleUnidadSupervisada> listaInformesTecnicos = query.getResultList();
	List<DetalleUnidadSupervisadaDTO> listaInformesTecnicosDTO = DetalleUnidadSupervisadaBuilder.getDetalleUnidadeSupervisadaDTO(listaInformesTecnicos);
	for (DetalleUnidadSupervisadaDTO detalleUnidadSupervisada : listaInformesTecnicosDTO) {
	    detalleUnidadSupervisada.setNombreUnidadMedida(unidadMedidaView.getNombreCorto());
	    detalleUnidadSupervisada.setIdUnidadMedida(unidadMedidaView.getIdUnidadMedida());
	}
	return listaInformesTecnicosDTO;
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
	jpql.append(" and d.estado = '1' ");
	log.info("query PghDetalleUnidadSupervisada: " + queryString);
	Query query = crud.getEm().createQuery(jpql.toString());

	if (detalleUnidadSupervisadaDTO.getIdUnidadSupervisada() != null) {
	    query.setParameter("idUnidadSupervisada", detalleUnidadSupervisadaDTO.getIdUnidadSupervisada());
	}
	return query;
    }

    

}
