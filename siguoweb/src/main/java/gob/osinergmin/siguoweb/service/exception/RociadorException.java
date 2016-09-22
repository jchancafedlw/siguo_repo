package gob.osinergmin.siguoweb.service.exception;

public class RociadorException extends BaseException{
	/**
	 * 
	 */
	private static final long serialVersionUID = -4577410147373576569L;

	
	/**
	 * Constructor de la clase RociadorException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public RociadorException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase RociadorException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public RociadorException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase RociadorException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public RociadorException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase RociadorException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public RociadorException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase RociadorException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public RociadorException(String codigo) {
		super(codigo);	
	}
	
	
	
}
