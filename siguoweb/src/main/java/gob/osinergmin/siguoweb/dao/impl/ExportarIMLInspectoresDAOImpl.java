package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.ExportarIMLInspectoresDAO;
import gob.osinergmin.siguoweb.dao.ExportarProgramaIMLDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarIMLInspectoresBuilder;
import gob.osinergmin.siguoweb.domain.builder.ExportarProgramaIMLBuilder;
import gob.osinergmin.siguoweb.dto.ExportarIMLInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarProgramaIMLDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

@Repository("ExportarIMLInspectoresDAO")
@Transactional
public class ExportarIMLInspectoresDAOImpl extends BaseDAOImpl implements ExportarIMLInspectoresDAO{
    private static final Logger LOG = LoggerFactory.getLogger(ExportarIMLInspectoresDAOImpl.class);

	@Override
	public List<ExportarIMLInspectoresDTO> FindIMLInspectores(FiltroUnidadSupervisada filtro) {
		
		 List<ExportarIMLInspectoresDTO>  listado;
		 
		 Query query = getFindQuery(filtro);
	        
	     LOG.info(query.toString());
	
	     listado = ExportarIMLInspectoresBuilder.toExportarIMLInspectoresDto(query.getResultList());
	     
	     return listado;
	}
	
	private Query getFindQuery(FiltroUnidadSupervisada filtro) {
        
		Query query=null;
        
		try {
			
			if(filtro.getCodigoOsinerg() != null || filtro.getRegistroHidrocarburos() != null || 
			   filtro.getDireccionOperativa() != null || filtro.getDireccionOperativa() != null ||
			   filtro.getRuc() != null || filtro.getRazonSocial() != null) {
				LOG.info("BUSCARA DESDE EL FILTRO IML-INSPECTORES");
				LOG.info("codigoOsinergmin: "  + filtro.getCodigoOsinerg());
				
				query = getEm().createNamedQuery("ExportarIMLInspectores.findByFiltro");
				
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
				
//				if(filtro.getDescripcionComponenteAlm() != null && !filtro.getDescripcionComponenteAlm().equals(""))
//					query.setParameter("descripcion",filtro.getDescripcionComponenteAlm());
//				else
//					query.setParameter("descripcion", "%");
				
				if(filtro.getEstado() != null && !filtro.getEstado().equals(""))
					query.setParameter("estado",filtro.getEstado());
				else
					query.setParameter("estado", "%");
				
				if(filtro.getFecha() != null && !filtro.getFecha().equals(""))
					query.setParameter("fechaFin",filtro.getFecha());
				else
					query.setParameter("fechaFin", "%");
					
			}else
				query = getEm().createNamedQuery("ExportarIMLInspectores.findByExpAll");
			
		} catch (Exception e) {
			LOG.error("ERROR GETFINDQUERY: "  + e.getMessage());
		}
        
		return query;
        
	}

}
