/**
* Resumen
* Objeto			: ElementoAreaProcesoException.java
* Descripción		: Objeto que maneja las excepciones sobre los Elementos del Area Proceso.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.service.exception;

public class ElementoAreaProcesoException  extends BaseException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor de la clase ElementoAreaProcesoException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public ElementoAreaProcesoException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase ElementoAreaProcesoException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public ElementoAreaProcesoException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase ElementoAreaProcesoException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public ElementoAreaProcesoException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase ElementoAreaProcesoException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public ElementoAreaProcesoException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase ElementoAreaProcesoException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public ElementoAreaProcesoException(String codigo) {
		super(codigo);	
	}
}


