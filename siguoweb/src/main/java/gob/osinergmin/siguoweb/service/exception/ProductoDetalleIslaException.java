package gob.osinergmin.siguoweb.service.exception;

public class ProductoDetalleIslaException extends BaseException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor de la clase IslaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public ProductoDetalleIslaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase IslaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public ProductoDetalleIslaException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase IslaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public ProductoDetalleIslaException(String codigo, Exception exception, boolean buscarCodigo) {		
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
	public ProductoDetalleIslaException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase IslaException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public ProductoDetalleIslaException(String codigo) {
		super(codigo);	
	}
}
