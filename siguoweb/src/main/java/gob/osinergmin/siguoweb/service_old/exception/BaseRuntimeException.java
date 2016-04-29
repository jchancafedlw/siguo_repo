package gob.osinergmin.siguoweb.service_old.exception;

/**
 *
 * @author Erick Ortiz Gil
 * @version 1.0 07/01/2014	
 * @see
 */
public abstract class BaseRuntimeException extends RuntimeException {	
	private static final long serialVersionUID = 899341684890599451L;	
	
	/**
	 * Constructor de la clase BaseRuntimeException que recibe como parametros
	 * message y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public BaseRuntimeException(String message, Exception exception) {
		super(message, exception);
	}
	

	/**
	 * Constructor de la clase BaseRuntimeException que recibe como parametro a
	 * la variable exception
	 * 
	 * @param exception
	 */
	public BaseRuntimeException(Exception exception) {
		super(exception);
	}
	
}
