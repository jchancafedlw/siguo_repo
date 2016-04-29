//
//package gob.osinergmin.siguoweb.service;
//
//import gob.osinergmin.siguoweb.dto.EmpresaCompletaViewDTO;
//import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
//import gob.osinergmin.siguoweb.service.exception.EmpresaSunatException;
//
//import java.util.List;
//
///**
// * Servicio web en el cliente.
// * @author Erick Ortiz
// *
// */
//public interface SunatService {	
//	/**
//	 * buscar lista de empresa por coincidencia de razon social
//	 * @param razonSocial razon social a buscar
//	 * @return lista de empresas supervisadas de sunat
//	 * @throws EmpresaSunatException
//	 */
//	List<EmpresaSupViewDTO> buscarEmpresasSunat(String razonSocial) throws EmpresaSunatException;
//	/**
//	 * busca la empresa supervisada por numero de documento
//	 * @param numeroDocumento numero de documento a buscar
//	 * @return Empresa supervisada buscada
//	 * @throws EmpresaSunatException
//	 */
//	EmpresaCompletaViewDTO buscarEmpresaSunat(String numeroDocumento) throws EmpresaSunatException;		
//}
