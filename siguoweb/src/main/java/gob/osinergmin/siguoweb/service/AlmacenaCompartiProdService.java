/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service;


import java.util.List;

import gob.osinergmin.siguoweb.dto.AlmacenaCompartiProdDTO;
import gob.osinergmin.siguoweb.dto.filter.AlmacenaCompartiProdFilter;

/**
 * @author jpiro
 */

public interface AlmacenaCompartiProdService {
	
    public List<AlmacenaCompartiProdDTO> listarAlmacenaCompartiProd(AlmacenaCompartiProdFilter filtro);
}
