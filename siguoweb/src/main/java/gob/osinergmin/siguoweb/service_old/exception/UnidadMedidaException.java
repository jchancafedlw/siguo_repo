package gob.osinergmin.siguoweb.service_old.exception;

import gob.osinergmin.siguoweb.service.exception.BaseException;


/**
 *
 * @author Erick Ortiz Gil
 * @version 1.0 07/01/2014	
 * @see
 */
public class UnidadMedidaException extends BaseException{		
	private static final long serialVersionUID = -3547542456201836536L;
	/**
	 * Constructor de la clase UnidadMedidaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public UnidadMedidaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase UnidadMedidaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public UnidadMedidaException(String message, Exception exception) {
		super(message, exception);
	}	
	
	/**
	 * Constructor de la clase UnidadMedidaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public UnidadMedidaException(String message) {
		super(message);	
	}	

}
