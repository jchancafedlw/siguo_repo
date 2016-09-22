/**
* Resumen		
* Objeto			: EmpresaBanderaException.java
* Descripción		: Clase Exception EmpresaBanderaException
* Fecha de Creación	: 14/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 07
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.service.exception;

public class EmpresaBanderaException extends BaseException {
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase EmpresaBanderaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public EmpresaBanderaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase EmpresaBanderaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public EmpresaBanderaException(String message, Exception exception) {
		super(message, exception);
	}
}
