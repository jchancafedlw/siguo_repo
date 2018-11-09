/**
* Resumen           
* Objeto            : ActividadServiceNegImpl.java
* Descripcion       : Clase service implementacion del mantenimiento de actividades en el MYC.
* Fecha de Creacion : 
* PR de Creacion    : OSINE_SFS-600
* Autor             : GMD.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripcion
* REQF-0009			04/07/2016		Hernan Torres Saenz
* ---------------------------------------------------------------------------------------------------
***/

package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ActividadDAO;
import gob.osinergmin.siguoweb.dto.ActividadDTO2;
import gob.osinergmin.siguoweb.dto.filter.ActividadFilter;
import gob.osinergmin.siguoweb.service.ActividadServiceNeg;
import gob.osinergmin.siguoweb.util.Constantes;

/**
 *
 * @author jpiro
 */
@Service("ActividadServiceNeg")
public class ActividadServiceNegImpl implements ActividadServiceNeg{
    private static final Logger LOG = LoggerFactory.getLogger(ActividadServiceNeg.class);
    @Inject
    private ActividadDAO actividadDAO;    
    
    @Override
    public List<ActividadDTO2> listarActividad(ActividadFilter filtro, int[] cuenta){
        LOG.info("Neg listarActividad");
        List<ActividadDTO2> retorno=null;
        try{
            filtro.setEstado(Constantes.CONSTANTE_ESTADO_ACTIVO);
            cuenta[0] = actividadDAO.count(filtro).intValue();
            if (cuenta[0] > 0) {
                retorno = actividadDAO.find(filtro);
                LOG.info("cuenta -size: "+retorno.size());
            }

        }catch(Exception ex){
            LOG.error("",ex);
        }
        return retorno;
    }
    


}
