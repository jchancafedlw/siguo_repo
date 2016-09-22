/**
* Resumen		
* Objeto			: AspersorException.java
* Descripción		: Clase Exception AspersorException
* Fecha de Creación	: 21/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.service.exception;

public class AspersorException extends BaseException {
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase AspersorException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public AspersorException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase AspersorException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public AspersorException(String message, Exception exception) {
		super(message, exception);
	}
}
