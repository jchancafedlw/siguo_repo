package gob.osinergmin.siguoweb.service_old.exception;

import gob.osinergmin.siguoweb.service.exception.BaseException;

public class MacroRegionException extends BaseException{		
	private static final long serialVersionUID = -3547542456201836536L;
	/**
	 * Constructor de la clase MacroRegionException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public MacroRegionException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase MacroRegionException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public MacroRegionException(String message, Exception exception) {
		super(message, exception);
	}	
	
	/**
	 * Constructor de la clase MacroRegionException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public MacroRegionException(String message) {
		super(message);	
	}	

	
}
