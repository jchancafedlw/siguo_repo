package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.ExportarPHInspectoresDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarPHInspectoresBuilder;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

@Repository("ExportarPHInspectoresDAO")
@Transactional
public class ExportarPHInspectoresDAOImpl extends BaseDAOImpl implements ExportarPHInspectoresDAO{
    private static final Logger LOG = LoggerFactory.getLogger(ExportarPHInspectoresDAOImpl.class);

	@Override
	public List<ExportarPHInspectoresDTO> FindPHInspectores(FiltroUnidadSupervisada filtro) {
		LOG.info("INSPECTORES"); 
		
		 List<ExportarPHInspectoresDTO>  listado;
		 
		 Query query = getFindQuery(filtro);
	
	     listado = ExportarPHInspectoresBuilder.toExportarPHInspectoresDto(query.getResultList());
	     
	     LOG.info("TAMANIO INSPECTORES: " + listado.size()); 
	     
	     return listado;
	}
	
	private Query getFindQuery(FiltroUnidadSupervisada filtro) {
        
		Query query=null;
		
		try {
		
			if(filtro.getCodigoOsinerg() != null || filtro.getRegistroHidrocarburos() != null || 
			   filtro.getDireccionOperativa() != null || filtro.getDireccionOperativa() != null ||
			   filtro.getRuc() != null) {
					LOG.info("BUSCARA DESDE EL FILTRO PH-INSPECTORES");
						LOG.info("codigoOsinergmin: "  + filtro.getCodigoOsinerg());
								
						query = getEm().createNamedQuery("ExportarPHInspectores.findByFiltro");
								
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
						
						if(filtro.getProducto() != null && !filtro.getProducto().equals(""))
							query.setParameter("producto",filtro.getProducto());
						else
							query.setParameter("producto", "%");
						
						if(filtro.getNumeroSerie() != null && !filtro.getNumeroSerie().equals(""))
							query.setParameter("numeroTanque",filtro.getNumeroSerie());
						else
							query.setParameter("numeroTanque", "%");
						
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
						
//						if(filtro.getDescripcionComponenteAlm() != null && !filtro.getDescripcionComponenteAlm().equals(""))
//							query.setParameter("descripcion",filtro.getDescripcionComponenteAlm());
//						else
//							query.setParameter("descripcion", "%");
						
						if(filtro.getIdComponenteAlmacenamiento() != null && !filtro.getIdComponenteAlmacenamiento().toString().equals("")) {
							String tipoPrueba = "%";
							if(filtro.getIdComponenteAlmacenamiento() == 5)
								tipoPrueba = "PRUEBA DE HERMETICIDAD";
							if(filtro.getIdComponenteAlmacenamiento() == 6)
								tipoPrueba = "%";
							if(filtro.getIdComponenteAlmacenamiento() == 8)
								tipoPrueba = "%";
							if(filtro.getIdComponenteAlmacenamiento() == 17)
								tipoPrueba = "PRUEBA TANQUE GLP";
							if(filtro.getIdComponenteAlmacenamiento() == 18)
								tipoPrueba = "REPRUEBA CILINDRO GNV";
							if(filtro.getIdComponenteAlmacenamiento() == 19)
								tipoPrueba = "%";
							query.setParameter("tipoPrueba", tipoPrueba);
						}else {
							query.setParameter("tipoPrueba", "%");
						}
						
						if(filtro.getEstado() != null && !filtro.getEstado().equals(""))
							query.setParameter("estado",filtro.getEstado());
						else
							query.setParameter("estado", "%");
						
						if(filtro.getFecha() != null && !filtro.getFecha().equals(""))
							query.setParameter("fechaFin",filtro.getFecha());
						else
							query.setParameter("fechaFin", "%");
									
			}else
						query = getEm().createNamedQuery("ExportarPHInspectores.findByExpAll");

	        	
//	      query = getEm().createNamedQuery("ExportarPHInspectores.findByExpAll");  
			
		} catch (Exception e) {
	        LOG.error("Error getFindQuery: "+e.getMessage());
		}
        
		return query;
        
	}

}
