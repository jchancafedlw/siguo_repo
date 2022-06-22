package gob.osinergmin.siguoweb.dao.impl;

import gob.osinergmin.siguoweb.dao.ExportarRepruebaGncDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarRepruebaGncBuilder;
import gob.osinergmin.siguoweb.domain.builder.ExportarRepruebaGnvBuilder;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGncDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

import java.util.List;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class ExportarRepruebaGncDAOImpl extends BaseDAOImpl implements ExportarRepruebaGncDAO{
	
    private static final Logger LOG = LoggerFactory.getLogger(ExportarRepruebaGnvDAOImpl.class);

	@Override
	public List<ExportarRepruebaGncDTO> listarRepruebasGnc(FiltroUnidadSupervisada filtro) {

		 Query query = getFindQuery(filtro);

		 List<ExportarRepruebaGncDTO> listado = ExportarRepruebaGncBuilder.toExportarRepruebaGncDto(query.getResultList());
	     
	     return listado;
	}
	
	private Query getFindQuery(FiltroUnidadSupervisada filtro) {
        
		Query query = getEm().createNamedQuery("ExportarRepruebaGNC.findByFiltro");
				
		if(filtro.getCodigoOsinerg() != null && !filtro.getCodigoOsinerg().equals("") )
			query.setParameter("codigoOsinergmin", filtro.getCodigoOsinerg());
		else
			query.setParameter("codigoOsinergmin", "%");
				
		if(filtro.getRegistroHidrocarburos() != null && !filtro.getRegistroHidrocarburos().equals("") )
			query.setParameter("registroHidrocarburo",filtro.getRegistroHidrocarburos());
		else
			query.setParameter("registroHidrocarburo", "%");
				
		if(filtro.getDireccionOperativa() != null && !filtro.getDireccionOperativa().equals(""))
			query.setParameter("direccionOperativa",filtro.getDireccionOperativa());
		else
			query.setParameter("direccionOperativa", "%");
				
		if(filtro.getRuc() != null && !filtro.getRuc().equals(""))
			query.setParameter("ruc",filtro.getRuc());
		else
			query.setParameter("ruc", "%");
		
		if(filtro.getRazonSocial() != null && !filtro.getRazonSocial().equals(""))
			query.setParameter("razonSocial",filtro.getRazonSocial());
		else
			query.setParameter("razonSocial", "%");
		
		if(filtro.getDepartamento() != null && !filtro.getDepartamento().equals(""))
			query.setParameter("departamento",filtro.getDepartamento());
		else
			query.setParameter("departamento", "%");
		
		if(filtro.getDistrito() != null && !filtro.getDistrito().equals(""))
			query.setParameter("distrito",filtro.getDistrito());
		else
			query.setParameter("distrito", "%");
		
		if(filtro.getProvincia() != null && !filtro.getProvincia().equals(""))
			query.setParameter("provincia",filtro.getProvincia());
		else
			query.setParameter("provincia", "%");
		
		if(filtro.getNumeroSerie() != null && !filtro.getNumeroSerie().equals(""))
			query.setParameter("nroSerie",filtro.getNumeroSerie());
		else
			query.setParameter("nroSerie", "%");

		if(filtro.getEstado() != null && !filtro.getEstado().equals(""))
			query.setParameter("estado",filtro.getEstado());
		else
			query.setParameter("estado", "%");
			
		if(filtro.getFecha() != null && !filtro.getFecha().equals(""))
			query.setParameter("fechaProximaReprueba",filtro.getFecha());
		else
			query.setParameter("fechaProximaReprueba", "%");


		return query;
        
	}

}
