package gob.osinergmin.siguoweb.service.exception;

public class EquipoContraIncendioException extends BaseException{
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase ValvulaActuacionException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public EquipoContraIncendioException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase ValvulaActuacionException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public EquipoContraIncendioException(String message, Exception exception) {
		super(message, exception);
	}
}
