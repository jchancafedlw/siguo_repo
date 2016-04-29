package gob.osinergmin.siguoweb.service_old.exception;

import gob.osinergmin.siguoweb.service.exception.BaseException;

/**
*
* @author Tomas Torres
* @version 1.0 08/01/2014	
* @see
*/
public class LocalidadException extends BaseException{

	private static final long serialVersionUID = 7665436234091990557L;
	
	public LocalidadException(Exception exception) {
		super(exception);
	}
	
	public LocalidadException(String message, Exception exception) {
		super(message, exception);
	}

	public LocalidadException(String message) {
		super(message);
	}

}
