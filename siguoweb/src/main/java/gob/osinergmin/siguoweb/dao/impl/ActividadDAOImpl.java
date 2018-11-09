/**
* Resumen           
* Objeto            : ActividadDAOImpl.java
* Descripcion       : Clase implementacion del acceso a datos del mantenimiento de actividades en el MYC.
* Fecha de Creacion : 
* PR de Creacion    : OSINE_SFS-600
* Autor             : GMD.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripcion
* REQF-0009			04/07/2016		Hernan Torres Saenz
* REQF-0008			05/07/2016		Mario Dioses Fernandez
* ---------------------------------------------------------------------------------------------------
*/

package gob.osinergmin.siguoweb.dao.impl;

import gob.osinergmin.siguoweb.dao.ActividadDAO;
import gob.osinergmin.siguoweb.domain.builder.ActividadBuilder;
import gob.osinergmin.siguoweb.dto.ActividadDTO2;
import gob.osinergmin.siguoweb.dto.filter.ActividadFilter;
import gob.osinergmin.siguoweb.service.exception.ActividadException;

import java.util.List;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jpiro
 */
@Repository
public class ActividadDAOImpl extends BaseDAOImpl implements ActividadDAO {
    private static final Logger LOG = LoggerFactory.getLogger(ActividadDAOImpl.class);
     
    @Override
    public List<ActividadDTO2> find(ActividadFilter filtro) throws ActividadException{
        List<ActividadDTO2> listado;
    	LOG.info("Entro aqui...");

        Query query = getFindQuery(filtro, false);
        if (filtro.getStartIndex() != null && filtro.getResultsNumber() != null) {
            query.setFirstResult(filtro.getStartIndex());
            query.setMaxResults(filtro.getResultsNumber());
        }

        listado = ActividadBuilder.toListActividadDto(query.getResultList());

        return listado;
    }
    
    @Override
    public Long count(ActividadFilter filtro) throws ActividadException{
        Query query = getFindQuery(filtro, true);
        return (Long) query.getSingleResult();
    }
    
    private Query getFindQuery(ActividadFilter filtro, boolean count) {
        Query query=null;
        try{
            if (count) {
                if (filtro.getIdProcedimiento()!= null && filtro.getIdTramite()!= null) {
                	LOG.info("Entro aqui...1");
                    query = getEm().createNamedQuery("MdiActividad.countByIdProcedimientoIdTramite");
                }else if (filtro.getIdProcedimiento()!= null) {
                	LOG.info("Entro aqui...2");
                    query = getEm().createNamedQuery("MdiActividad.countByIdProcedimiento");
                }else if (filtro.getIdTramiteActividad()!= null) {
                	LOG.info("Entro aqui...3");
                    query = getEm().createNamedQuery("MdiActividad.countByIdTramiteActividad");
                }else{
                	LOG.info("Entro aqui...4");
                    query = getEm().createNamedQuery("MdiActividad.countAll");
                }
            }else {
                if (filtro.getIdProcedimiento()!= null && filtro.getIdTramite()!= null) {
                	LOG.info("Entro aqui...5");
                    query = getEm().createNamedQuery("MdiActividad.findByIdProcedimientoIdTramite");
                }else if (filtro.getIdProcedimiento()!= null) {
                	LOG.info("Entro aqui...6");
                    query = getEm().createNamedQuery("MdiActividad.findByIdProcedimiento");
                }else if (filtro.getIdTramiteActividad()!= null) {
                	LOG.info("Entro aqui...7");
                    query = getEm().createNamedQuery("MdiActividad.findByIdTramiteActividad");
				/* OSINE_SFS-600 - REQF-0009 - Inicio */
                }else if (filtro.isFlagListarActividadesPadre()) {
                	LOG.info("Entro aqui...8");
                    query = getEm().createNamedQuery("MdiActividad.findActividadPadre");
                }
                else if (filtro.getIdActividadPadre()!=null) {
                	LOG.info("Entro aqui...9");
                    query = getEm().createNamedQuery("MdiActividad.findAgentesByIdActividadPadre");
                }
                /* OSINE_SFS-600 - REQF-0009 - Fin */
                /* OSINE_SFS-600 - REQF-0008 - Inicio */
                else if (filtro.getIdActividad()!= null) {
                	LOG.info("Entro aqui...10");
                    query = getEm().createNamedQuery("MdiActividad.findByIdActividad2");
                }
                /* OSINE_SFS-600 - REQF-0008 - Fin */
                else if (filtro.getIdRubroOpcion()!= null) {
                	LOG.info("Entro aqui...11");
                    query = getEm().createNamedQuery("MdiActividad.findByIdRubroOpcion");
                }else{
                	LOG.info("Entro aqui...12");
                    query = getEm().createNamedQuery("MdiActividad.findAll2");
                }
            }

            if (filtro.getIdProcedimiento()!= null) {
            	LOG.info("Entro aqui...1x");
                query.setParameter("idProcedimiento",filtro.getIdProcedimiento());
            }
            if (filtro.getIdTramite()!= null) {
            	LOG.info("Entro aqui...2x");
                query.setParameter("idTramite",filtro.getIdTramite());
            }
            if (filtro.getEstado()!= null){
            	LOG.info("Entro aqui...3x");
                query.setParameter("estado",filtro.getEstado());
            }
            if (filtro.getIdTramiteActividad()!= null){
            	LOG.info("Entro aqui...4x");
                query.setParameter("idTramiteActivdad",filtro.getIdTramiteActividad());
            }
			/* OSINE_SFS-600 - REQF-0009 - Inicio */
            if (filtro.getIdActividad()!= null){
            	LOG.info("Entro aqui...5x");
                query.setParameter("idActividad",filtro.getIdActividad());
            }
            if (filtro.getIdActividadPadre()!= null){
            	LOG.info("Entro aqui...6x");
                query.setParameter("idActividadPadre",filtro.getIdActividadPadre());
            }
            /* OSINE_SFS-600 - REQF-0009 - Fin */
        }catch(Exception e){
        	
            LOG.error("Error getFindQuery: "+e.getMessage());
        }
        
        return query;
    }
    
}
