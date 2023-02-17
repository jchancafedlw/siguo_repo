/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.AlmacenaCompartiProdDTO;
import gob.osinergmin.siguoweb.dto.filter.AlmacenaCompartiProdFilter;
import gob.osinergmin.siguoweb.service.exception.AlmacenaCompartiProdException;

/**
 * @author jpiro
 */
public interface AlmacenaCompartiProdDAO {
	
    public List<AlmacenaCompartiProdDTO> find(AlmacenaCompartiProdFilter filtro) throws AlmacenaCompartiProdException;
}
