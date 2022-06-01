/**
* Resumen
* Objeto			: MaestroColumnaServiceNeg.java
* Descripción		: Clase Interfaz de la capa de negocio que contiene la declaración de métodos a implementarse en el MaestroColumnaServiceNegImpl
* Fecha de Creación	: 01/08/2016.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: GMD.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* --------------------------------------------------------------------------------------------------- 
* 
*/

package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;

import java.util.List;

public interface MaestroColumnaServiceNeg {
    public List<MaestroColumnaDTO> findByDominioAplicacionCodigo(String dominio,String aplicacion,String codigo);
    public List<MaestroColumnaDTO> findByDominioAplicacion(String dominio,String aplicacion);
    public List<MaestroColumnaDTO> findByDominioAplicacionForActivity(String dominio,String aplicacion,String codigo);
    /* OSINE_SFS-598 - RSIS 21 - Inicio */
    public List<MaestroColumnaDTO> findByAllDominioAplicacion(String dominio,String aplicacion);
    /* OSINE_SFS-598 - RSIS 21 - Fin */
	public List<MaestroColumnaDTO> buscarTodos(String dominio);
	public List<MaestroColumnaDTO> findByIdMaestroColumna(Long idMaestroColumna);
	public List<MaestroColumnaDTO> buscarByDominioByAplicacionByCodigo(String dominioSupervMuestPeriodo, String aplicacionInps,String codigoPeriodo);
	public List<MaestroColumnaDTO> findByDominioAplicacionDescripcion(String dominio,String aplicacion,String descripcion);
	
	public List<GenericBeanDTO> listarDatosGenericosBean(String aplicacion, String dominioDatosGenericos, String estadoDatoGenerico, String ordenDatoGenerico) throws Exception;
	public MaestroColumnaDTO obtenerDatoGenerico(Long idMaestroColumna) throws Exception;
	public MaestroColumnaDTO obtenerDatoGenerico(String aplicacion, String dominioDatosGenericos, String codigoDatoGenerico) throws Exception;
	public List<GenericBeanDTO> listarDatosGenericosScopBean(String dominioDatosGenericos) throws Exception;
	public MaestroColumnaDTO obtenerDatoGenericoScop(String dominioDatosGenericos, String codigoDatoGenerico) throws Exception;
	List<MaestroColumnaDTO> findByDominioAplicacionIdOrder(String dominio,String aplicacion) throws Exception;
	
}
