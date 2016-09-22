/**
* Resumen
* Objeto			: TanqueException.java
* Descripción		: Objeto que maneja las excepciones sobre  Tanques.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.service.exception;

public class TanqueException  extends BaseException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor de la clase TanqueException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public TanqueException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase TanqueException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public TanqueException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase TanqueException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public TanqueException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase TanqueException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public TanqueException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase TanqueException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public TanqueException(String codigo) {
		super(codigo);	
	}
}


