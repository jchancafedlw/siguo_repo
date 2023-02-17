package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.PersAutPorTipoPruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.PersAutPorTipoPruebaFilter;


public interface PersAutPorTipoPruebaService {
	
	public List<PersAutPorTipoPruebaDTO> ListarPersonalAutorizado(PersAutPorTipoPruebaFilter filtro);

}
