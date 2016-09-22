package gob.osinergmin.siguoweb.service.exception;

public class DireccionUnidadSupervisadaException  extends BaseException {
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase DireccionUnidadSupervisadaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public DireccionUnidadSupervisadaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase DireccionUnidadSupervisadaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public DireccionUnidadSupervisadaException(String message, Exception exception) {
		super(message, exception);
	}
}