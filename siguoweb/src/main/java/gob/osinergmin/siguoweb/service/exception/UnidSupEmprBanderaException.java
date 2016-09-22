/**
* Resumen		
* Objeto			: UnidSupeEmprBanderaException.java
* Descripción		: Clase Exception UnidSupeEmprBanderaException
* Fecha de Creación	: 13/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 05
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.service.exception;

public class UnidSupEmprBanderaException extends BaseException {
	private static final long serialVersionUID = -4577410147373576569L;

	/**
	 * Constructor de la clase UnidSupeEmprBanderaException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public UnidSupEmprBanderaException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase UnidSupeEmprBanderaException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public UnidSupEmprBanderaException(String message, Exception exception) {
		super(message, exception);
	}
}
