/**
* Resumen		
* Objeto			: ValvulaSistemaAperturaException.java
* Descripción		: Clase Exception ValvulaSistemaAperturaException
* Fecha de Creación	: 17/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.service.exception;

public class ValvulaSistemaAperturaException extends BaseException {
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase ValvulaSistemaAperturaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public ValvulaSistemaAperturaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase ValvulaSistemaAperturaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public ValvulaSistemaAperturaException(String message, Exception exception) {
		super(message, exception);
	}
}
