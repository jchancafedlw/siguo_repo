package gob.osinergmin.siguoweb.service.exception;

public class RhoException extends BaseException{
	private static final long serialVersionUID = -3547542456201836536L;
	
	/**
	 * Constructor de la clase RhoException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public RhoException(Exception exception) {
		super(exception);
		if(exception instanceof BaseException){
			BaseException superEx = (BaseException) exception;
			super.setCodigo(superEx.getCodigo());
		}
	}

	/**
	 * Constructor de la clase RhoException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public RhoException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase RhoException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public RhoException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase RhoException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public RhoException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase RhoException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public RhoException(String codigo) {
		super(codigo);	
	}
}


