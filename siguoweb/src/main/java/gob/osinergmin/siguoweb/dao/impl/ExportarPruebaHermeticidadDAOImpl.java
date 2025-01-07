package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.BaseDAO;
import gob.osinergmin.siguoweb.dao.ExportarPruebaHermeticidadDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarPruebaHermeticidadBuilder;
import gob.osinergmin.siguoweb.dto.ExportarPruebaHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

@Repository("ExportarPruebaHermeticidadDAO")
@Transactional
public class ExportarPruebaHermeticidadDAOImpl extends BaseDAOImpl implements ExportarPruebaHermeticidadDAO{
	 private static final Logger LOG = LoggerFactory.getLogger(ExportarPruebaHermeticidadDAOImpl.class);
	 
//	 @Inject
//	 private BaseDAO crud;
	 	 
	@Override
	public List<ExportarPruebaHermeticidadDTO> find(FiltroUnidadSupervisada filtro) {
		List<ExportarPruebaHermeticidadDTO> listado;
        
	    Query query = getFindQuery(filtro);
	    listado = ExportarPruebaHermeticidadBuilder.toListExportarPruebaHermeticidadDto(query.getResultList());
	    
		LOG.info("Tamanio Listado: "+listado.size());
		
//		int i= 0;
//		for(ExportarPruebaHermeticidadDTO obj : listado) {
//			LOG.info("Lista["+ i +"]");
//			LOG.info("Actividad: " + obj.getActividad());
//			LOG.info("CodigoOsineg: " + obj.getCodigoOsinergmin());
//			LOG.info("Departamento: " + obj.getDepartamento());
//			i++;
//		}
		
	    return listado;
	}
	
	private Query getFindQuery(FiltroUnidadSupervisada filtro) {
		
		Query query=null;
	    
	    try{
	    	
	    	if (filtro.getCodigoOsinerg() != null && !filtro.getCodigoOsinerg().equals("") || 
	    		    filtro.getRegistroHidrocarburos() != null && !filtro.getRegistroHidrocarburos().equals("") || 
	    		    filtro.getDireccionOperativa() != null && !filtro.getDireccionOperativa().equals("") || 
	    		    filtro.getRuc() != null && !filtro.getRuc().equals("") || 
	    		    filtro.getProducto() != null && !filtro.getProducto().equals("") || 
	    		    filtro.getNumeroSerie() != null && !filtro.getNumeroSerie().equals("")) {
	    		LOG.info("BUSCARA DESDE EL FILTRO PBA HERMETICIDAD");
						LOG.info("codigoOsinergmin: "  + filtro.getCodigoOsinerg());
								
						query = getEm().createNamedQuery("ExportarPruebaHermeticidad.findByFiltro");
								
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
							query.setParameter("numeroTanque",filtro.getNumeroSerie());
						else
							query.setParameter("numeroTanque", "%");
						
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
							query.setParameter("fechaProgramada",filtro.getFecha());
						else
							query.setParameter("fechaProgramada", "%");
									
			}else
				query = getEm().createNamedQuery("ExportarPruebaHermeticidad.findAll");

//	        query = getEm().createNamedQuery("ExportarPruebaHermeticidad.findAll"); 
	    		             
	    }catch(Exception e){
	    	
	        LOG.error("Error getFindQuery: "+e.getMessage());
	    }
	    
	    return query;
	  }

}
