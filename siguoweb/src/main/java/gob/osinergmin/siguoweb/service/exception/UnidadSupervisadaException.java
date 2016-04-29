package gob.osinergmin.siguoweb.service.exception;

public class UnidadSupervisadaException extends BaseException{
	private static final long serialVersionUID = -3547542456201836536L;
	
	/**
	 * Constructor de la clase UnidadSupervisadaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public UnidadSupervisadaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase UnidadSupervisadaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public UnidadSupervisadaException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase UnidadSupervisadaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public UnidadSupervisadaException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase UnidadSupervisadaException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public UnidadSupervisadaException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase UnidadSupervisadaException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public UnidadSupervisadaException(String codigo) {
		super(codigo);	
	}
}

