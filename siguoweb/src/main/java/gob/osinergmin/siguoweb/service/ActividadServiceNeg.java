
package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ActividadDTO2;
import gob.osinergmin.siguoweb.dto.filter.ActividadFilter;


/**
 *
 * @author jpiro
 */
public interface ActividadServiceNeg {
   
	public List<ActividadDTO2> listarActividad(ActividadFilter filtro, int[] cuenta);

}
