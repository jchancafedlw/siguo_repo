package gob.osinergmin.siguoweb.service.exception;

public class AlmacenamientoAguaException extends BaseException{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4577410147373576569L;

	
	/**
	 * Constructor de la clase AlmacenamientoAguaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public AlmacenamientoAguaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase AlmacenamientoAguaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public AlmacenamientoAguaException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase AlmacenamientoAguaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public AlmacenamientoAguaException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase AlmacenamientoAguaException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public AlmacenamientoAguaException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase AlmacenamientoAguaException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public AlmacenamientoAguaException(String codigo) {
		super(codigo);	
	}
	
	

}
