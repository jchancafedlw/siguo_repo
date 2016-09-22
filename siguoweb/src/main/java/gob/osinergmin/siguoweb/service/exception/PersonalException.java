/**
* Resumen		
* Objeto			: PersonalException.java
* Descripción		: Clase Exception PersonalException
* Fecha de Creación	: 25/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.exception;
public class PersonalException extends BaseException{
	private static final long serialVersionUID = 1L;

	public PersonalException(Exception exception) {
            super(exception);
    }

    /**
     * @param message
     * @param exception
     */
    public PersonalException(String message, Exception exception) {
            super(message, exception);
    }
}
