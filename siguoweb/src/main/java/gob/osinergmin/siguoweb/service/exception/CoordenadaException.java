package gob.osinergmin.siguoweb.service.exception;

public class CoordenadaException extends BaseException {
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase CoordenadaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public CoordenadaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase CoordenadaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public CoordenadaException(String message, Exception exception) {
		super(message, exception);
	}
}
