/**
* Resumen		
* Objeto			: OrgaActiModuSeccException.java
* Descripción		: Clase Exception OrgaActiModuSeccException
* Fecha de Creación	: 25/07/2016
* PR de Creación	: 
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.exception;

public class OrgaActiModuSeccException extends BaseException{
private static final long serialVersionUID = -3547542456201836536L;
	
	/**
	 * Constructor de la clase OrgaActiModuSeccException que recibe como parametro exception
	 * 
	 * @param exception
	 */
	public OrgaActiModuSeccException(Exception exception) {
		super(exception);
	}

	/**
	 * Constructor de la clase OrgaActiModuSeccException que recibe como parametros message
	 * y exception
	 * 
	 * @param message
	 * @param exception
	 */
	public OrgaActiModuSeccException(String message, Exception exception) {
		super(message, exception);
	}
	
	public OrgaActiModuSeccException(String idOrgaActiModuSecc) {
		super(idOrgaActiModuSecc);	
	}
}
