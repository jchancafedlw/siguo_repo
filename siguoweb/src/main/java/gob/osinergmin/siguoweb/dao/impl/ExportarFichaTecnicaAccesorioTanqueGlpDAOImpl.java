package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.persistence.Query;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import gob.osinergmin.siguoweb.dao.ExportarFichaTecnicaAccesorioTanqueGlpDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarFichaTecnicaAccesorioTanqueGlpBuilder;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaAccesorioTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

@Repository("exportarFichaTecnicaAccesorioTanqueGlpDAO")
public class ExportarFichaTecnicaAccesorioTanqueGlpDAOImpl extends BaseDAOImpl implements ExportarFichaTecnicaAccesorioTanqueGlpDAO{
    private static final Logger LOG = LoggerFactory.getLogger(ExportarFichaTecnicaAccesorioTanqueGlpDAOImpl.class);

	@Override
	public List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> listar(FiltroUnidadSupervisada filtro) {
		List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> listado;
		Query query = getFindQuery(filtro);
		LOG.info(query.toString());
		listado = ExportarFichaTecnicaAccesorioTanqueGlpBuilder.toDTO(query.getResultList());
		return listado;
	}
	
	private Query getFindQuery(FiltroUnidadSupervisada filtro) {
		LOG.info("filtro: {}", filtro);
		Query query = null;
		try {
			if(filtro != null) {
				query = getEm().createNamedQuery("ExportarFichaTecnicaAccesorioTanquesGlp.findByFiltro");
				//query.setParameter("idUnidadSupervisada", filtro.getId);
				
				if(StringUtils.isNotBlank(filtro.getCodigoOsinerg()))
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
				
			} else {
				query = getEm().createNamedQuery("ExportarFichaTecnicaAccesorioTanquesGlp.findAll");
			}
		}catch(Exception ex) {
	        LOG.error("Error getFindQuery: "+ex.getMessage());
		}
		return query;
	}

}
