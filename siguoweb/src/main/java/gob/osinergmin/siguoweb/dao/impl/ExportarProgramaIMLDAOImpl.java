package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.ExportarProgramaIMLDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarProgramaIMLBuilder;
import gob.osinergmin.siguoweb.dto.ExportarProgramaIMLDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

@Repository("ExportarProgramaIMLDAO")
@Transactional
public class ExportarProgramaIMLDAOImpl extends BaseDAOImpl implements ExportarProgramaIMLDAO{
    private static final Logger LOG = LoggerFactory.getLogger(ExportarProgramaIMLDAOImpl.class);

	@Override
	public List<ExportarProgramaIMLDTO> FindProgramaIML(FiltroUnidadSupervisada filtro) {
		
		 List<ExportarProgramaIMLDTO>  listado;
		 
		 Query query = getFindQuery(filtro);
	        
	     LOG.info(query.toString());
	
	     listado = ExportarProgramaIMLBuilder.toExportarProgramaIMLDto(query.getResultList());
	     
	     return listado;
	}
	
	private Query getFindQuery(FiltroUnidadSupervisada filtro) {
        
		Query query=null;        
		try {      
			
			if(filtro.getCodigoOsinerg() != null || filtro.getRegistroHidrocarburos() != null || 
					   filtro.getDireccionOperativa() != null || filtro.getDireccionOperativa() != null ||
					   filtro.getRuc() != null || filtro.getNumeroSerie() != null || filtro.getProducto() != null) {
				LOG.info("BUSCARA DESDE EL FILTRO INSP-MANT-LIMP");
						LOG.info("codigoOsinergmin: "  + filtro.getCodigoOsinerg());
								
						query = getEm().createNamedQuery("ExportarProgramaIML.findByFiltro");
								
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
						
						if(filtro.getProducto() != null && !filtro.getProducto().equals(""))
							query.setParameter("producto",filtro.getProducto());
						else
							query.setParameter("producto", "%");
						
						if(filtro.getNumeroSerie() != null && !filtro.getNumeroSerie().equals(""))
							query.setParameter("nroTanque",filtro.getNumeroSerie());
						else
							query.setParameter("nroTanque", "%");
						
//						if(filtro.getDescripcionComponenteAlm() != null && !filtro.getDescripcionComponenteAlm().equals(""))
//							query.setParameter("descripcion",filtro.getDescripcionComponenteAlm());
//						else
//							query.setParameter("descripcion", "%");
						
						if(filtro.getEstado() != null && !filtro.getEstado().equals(""))
							query.setParameter("estado",filtro.getEstado());
						else
							query.setParameter("estado", "%");
						
						if(filtro.getFecha() != null && !filtro.getFecha().equals(""))
							query.setParameter("fechaProgramacion",filtro.getFecha());
						else
							query.setParameter("fechaProgramacion", "%");
						
			}else
						query = getEm().createNamedQuery("ExportarProgramaIML.findByExpAll");

			
//			query = getEm().createNamedQuery("ExportarProgramaIML.findByExpAll");  
					
		} catch (Exception e) {
			LOG.error("Error getFindQuery: "+e.getMessage());
		}
        
		return query;
        
	}

}
