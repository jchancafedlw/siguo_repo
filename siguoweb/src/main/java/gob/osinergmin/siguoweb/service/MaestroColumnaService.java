package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;

import java.util.List;

/**
 * 
 * @author eortiz
 *
 */
public interface MaestroColumnaService {

	/**
	 * Busca todos los valores para un dominio particular
	 * @param dominio Dominio de valores a buscar
	 * @return Lista de valores 
	 * @throws MaestroColumnaException
	 */
	public List<MaestroColumnaViewDTO> buscarTodos(String dominio) throws MaestroColumnaException;
	
	/**
	 * Busca un valor para dominio y codigo
	 * @param dominio Dominio de valor a buscar
	 * @param codigo Codigo de valor a buscar
	 * @return valor a buscar
	 * @throws MaestroColumnaException
	 */
	public MaestroColumnaViewDTO buscarCodigo(String dominio, String codigo) throws MaestroColumnaException;
	
	/**
	 * Busca en lista de valores por dominio y maxresults resultados
	 * @param dominio dominio a buscar
	 * @param codigo codigo a buscar
	 * @param maxresults maxima cantidad de resultados
	 * @return
	 * @throws MaestroColumnaException
	 */
	public MaestroColumnaViewDTO buscarPorParametros(String dominio, String codigo, int maxresults) throws MaestroColumnaException;

	public MaestroColumnaViewDTO buscarDominioUnico(String dominio) throws MaestroColumnaException;
	
}
