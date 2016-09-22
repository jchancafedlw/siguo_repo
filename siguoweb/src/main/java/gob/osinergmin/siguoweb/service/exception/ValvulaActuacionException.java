/**
* Resumen		
* Objeto			: ValvulaActuacionException.java
* Descripción		: Clase Exception ValvulaActuacionException
* Fecha de Creación	: 16/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.service.exception;

public class ValvulaActuacionException extends BaseException {
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase ValvulaActuacionException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public ValvulaActuacionException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase ValvulaActuacionException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public ValvulaActuacionException(String message, Exception exception) {
		super(message, exception);
	}
}
