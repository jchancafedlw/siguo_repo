package gob.osinergmin.siguoweb.service.exception;

public class ProductoException extends BaseException{
	private static final long serialVersionUID = -3547542456201836536L;
	
	/**
	 * Constructor de la clase ProductoException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public ProductoException(Exception exception) {
		super(exception);
		if(exception instanceof BaseException){
			BaseException superEx = (BaseException) exception;
			super.setCodigo(superEx.getCodigo());
		}
	}

	/**
	 * Constructor de la clase ProductoException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public ProductoException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase ProductoException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public ProductoException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase ProductoException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public ProductoException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase ProductoException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public ProductoException(String codigo) {
		super(codigo);	
	}
}

