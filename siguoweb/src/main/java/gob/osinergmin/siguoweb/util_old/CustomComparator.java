/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.util_old;

import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import java.util.Comparator;

/**
 *
 * @author pmoralesg
 */
public class CustomComparator  implements Comparator<PlacaViewDTO> {
    @Override
    public int compare(PlacaViewDTO o1, PlacaViewDTO o2) {
        return o1.getTipoPlaca().getIdMaestroColumna().compareTo(o2.getTipoPlaca().getIdMaestroColumna());
    }
}
