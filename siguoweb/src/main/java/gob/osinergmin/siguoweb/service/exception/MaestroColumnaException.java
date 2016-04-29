package gob.osinergmin.siguoweb.service.exception;

/**
*
* @author Erick Ortiz Gil
* @version 1.0 07/01/2014	
* @see
*/
public class MaestroColumnaException extends BaseException{
	private static final long serialVersionUID = -3547542456201836536L;
	
	/**
	 * Constructor de la clase MaestroColulmnaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public MaestroColumnaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase MaestroColulmnaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public MaestroColumnaException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase MaestroColulmnaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public MaestroColumnaException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase MaestroColulmnaException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public MaestroColumnaException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase MaestroColulmnaException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public MaestroColumnaException(String codigo) {
		super(codigo);	
	}
}

