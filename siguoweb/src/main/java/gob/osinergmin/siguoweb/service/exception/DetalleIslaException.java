package gob.osinergmin.siguoweb.service.exception;

public class DetalleIslaException extends BaseException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor de la clase IslaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public DetalleIslaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase IslaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public DetalleIslaException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase IslaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public DetalleIslaException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase IslaException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public DetalleIslaException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase IslaException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public DetalleIslaException(String codigo) {
		super(codigo);	
	}
}
