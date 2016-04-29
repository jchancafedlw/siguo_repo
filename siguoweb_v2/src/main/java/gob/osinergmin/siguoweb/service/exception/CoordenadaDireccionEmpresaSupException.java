package gob.osinergmin.siguoweb.service.exception;

public class CoordenadaDireccionEmpresaSupException extends BaseException{
	private static final long serialVersionUID = -3547542456201836536L;
	
	/**
	 * Constructor de la clase CoordenadaDireccionEmpresaSupException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public CoordenadaDireccionEmpresaSupException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase CoordenadaDireccionEmpresaSupException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public CoordenadaDireccionEmpresaSupException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase CoordenadaDireccionEmpresaSupException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public CoordenadaDireccionEmpresaSupException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase CoordenadaDireccionEmpresaSupException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public CoordenadaDireccionEmpresaSupException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase CoordenadaDireccionEmpresaSupException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public CoordenadaDireccionEmpresaSupException(String codigo) {
		super(codigo);	
	}
}


