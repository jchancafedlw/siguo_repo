package gob.osinergmin.siguoweb.service.exception;

/**
 * 
 * @author Erick Ortiz
 *
 */
public class EmpresaSupervisadaException extends BaseException{
	private static final long serialVersionUID = -3547542456201836536L;
	
	/**
	 * Constructor de la clase EmpresaSupervisadaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public EmpresaSupervisadaException(Exception exception) {
		super(exception);
		if(exception instanceof BaseException){
			BaseException superEx = (BaseException) exception;
			super.setCodigo(superEx.getCodigo());
		}
	}

	/**
	 * Constructor de la clase EmpresaSupervisadaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public EmpresaSupervisadaException(String message, Exception exception) {
		super(message, exception);
	}
	
	/**
	 * Constructor de la clase EmpresaSupervisadaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public EmpresaSupervisadaException(String codigo, Exception exception, boolean buscarCodigo) {		
		super(codigo, exception, buscarCodigo);
	}

	/**
	 * Constructor de la clase EmpresaSupervisadaException que recibe como parametros
	 * codigoException, message y exception
	 * 
	 * @param codigo
	 * @param message
	 * @param exception
	 */
	public EmpresaSupervisadaException(String codigo, String message, Exception exception) {		
		super(codigo, message, exception);		
	}

	/**
	 * Constructor de la clase EmpresaSupervisadaException que recibe como parametro
	 * codigoException
	 * 
	 * @param codigo
	 */
	public EmpresaSupervisadaException(String codigo) {
		super(codigo);	
	}
}

