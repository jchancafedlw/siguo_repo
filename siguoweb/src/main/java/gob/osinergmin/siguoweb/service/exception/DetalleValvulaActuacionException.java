/**
* Resumen		
* Objeto			: DetalleValvulaActuacionException.java
* Descripción		: Clase Exception DetalleValvulaActuacionException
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

public class DetalleValvulaActuacionException extends BaseException {
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase DetalleValvulaActuacionException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public DetalleValvulaActuacionException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase DetalleValvulaActuacionException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public DetalleValvulaActuacionException(String message, Exception exception) {
		super(message, exception);
	}
}
