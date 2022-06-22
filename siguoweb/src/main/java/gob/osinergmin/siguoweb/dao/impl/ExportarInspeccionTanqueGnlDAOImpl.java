package gob.osinergmin.siguoweb.dao.impl;

import gob.osinergmin.siguoweb.dao.ExportarInspeccionTanqueGnlDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarInspeccionTanqueGnlBuilder;
import gob.osinergmin.siguoweb.domain.builder.ExportarRepruebaGncBuilder;
import gob.osinergmin.siguoweb.dto.ExportarInspeccionTanqueGnlDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGncDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

import java.util.List;

import javax.persistence.Query;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class ExportarInspeccionTanqueGnlDAOImpl extends BaseDAOImpl implements ExportarInspeccionTanqueGnlDAO{
	
    private static final Logger LOG = LoggerFactory.getLogger(ExportarInspeccionTanqueGnlDAOImpl.class);

	@Override
	public List<ExportarInspeccionTanqueGnlDTO> listarInspecciones(FiltroUnidadSupervisada filtro) {
		 Query query = getFindQuery(filtro);
	     return ExportarInspeccionTanqueGnlBuilder.toDto(query.getResultList());
	}
	
	private Query getFindQuery(FiltroUnidadSupervisada filtro) {
        
		Query query = getEm().createNamedQuery("ExportarInspeccionTanqueGnl.findByFiltro");
				
		if( StringUtils.isNotBlank(filtro.getCodigoOsinerg()) )
			query.setParameter("codigoOsinergmin", filtro.getCodigoOsinerg());
		else
			query.setParameter("codigoOsinergmin", "%");
				
		if( StringUtils.isNotBlank(filtro.getRegistroHidrocarburos()) )
			query.setParameter("registroHidrocarburo",filtro.getRegistroHidrocarburos());
		else
			query.setParameter("registroHidrocarburo", "%");
				
		if( StringUtils.isNotBlank(filtro.getDireccionOperativa()) )
			query.setParameter("direccionOperativa",filtro.getDireccionOperativa());
		else
			query.setParameter("direccionOperativa", "%");
				
		if( StringUtils.isNotBlank(filtro.getRuc()) )
			query.setParameter("ruc",filtro.getRuc());
		else
			query.setParameter("ruc", "%");
		
		if( StringUtils.isNotBlank(filtro.getRazonSocial()) )
			query.setParameter("razonSocial",filtro.getRazonSocial());
		else
			query.setParameter("razonSocial", "%");
		
		if( StringUtils.isNotBlank(filtro.getDepartamento()) )
			query.setParameter("departamento",filtro.getDepartamento());
		else
			query.setParameter("departamento", "%");
		
		if( StringUtils.isNotBlank(filtro.getDistrito()) )
			query.setParameter("distrito",filtro.getDistrito());
		else
			query.setParameter("distrito", "%");
		
		if( StringUtils.isNotBlank(filtro.getProvincia()) )
			query.setParameter("provincia",filtro.getProvincia());
		else
			query.setParameter("provincia", "%");
		
		if( StringUtils.isNotBlank(filtro.getNumeroSerie()) )
			query.setParameter("numeroSerieTanque",filtro.getNumeroSerie());
		else
			query.setParameter("numeroSerieTanque", "%");

		if( StringUtils.isNotBlank(filtro.getEstado()) && !filtro.getEstado().equals("0") )
			query.setParameter("estadoInspeccion",filtro.getEstado());
		else
			query.setParameter("estadoInspeccion", "%");
		
		return query;
	}

}
