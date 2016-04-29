package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;

/**
 * Clase de servicio en el cliente
 * @author eortiz
 *
 */
public interface UnidadMedidaService {
	/**
	 * Buca una unidad de medida por su nombre corto
	 * @param abbr nombre corto
	 * @return unidad de medida encontrada
	 * @throws UnidadMedidaException
	 */
	UnidadMedidaViewDTO buscarUnidadMedidaPorAbbr(String abbr) throws UnidadMedidaException;
	
	/**
	 * Buscar lista de unidades de medida mediante una lista de ids de unidades de medida dada
	 * @param listaIds Lista de ids a buscar
	 * @return lista de unidades de medida
 	 * @throws UnidadMedidaException
	 */
	List<UnidadMedidaViewDTO> buscarUnidadMedidaPorIds(List<Long> listaIds) throws UnidadMedidaException;
}
