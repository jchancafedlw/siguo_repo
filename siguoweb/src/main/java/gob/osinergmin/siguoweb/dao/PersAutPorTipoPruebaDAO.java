package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.PersAutPorTipoPruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.PersAutPorTipoPruebaFilter;
import gob.osinergmin.siguoweb.service.exception.PersAutPorTipoPruebaException;


public interface PersAutPorTipoPruebaDAO {
	public List<PersAutPorTipoPruebaDTO> find(PersAutPorTipoPruebaFilter filtro) throws PersAutPorTipoPruebaException;

}
