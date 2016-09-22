/**
* Resumen		
* Objeto			: DocumentoAdjuntoNeg.java
* Descripción		: Clase con la interface para la gestión de documentos.
* Fecha de Creación	: 10/08/2016
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.mdicommon.domain.in.GuardarDocumentoAdjuntoInRO;
import gob.osinergmin.mdicommon.domain.out.GuardarDocumentoAdjuntoOutRO;


import java.io.File;
import java.io.InputStream;

public interface DocumentoAdjuntoNeg {
	
	InputStream descargarDatosAlfresco(DocumentoAdjuntoDTO archivo);
    GuardarDocumentoAdjuntoOutRO enviarDatosAlfresco(DocumentoAdjuntoDTO archivo,File file);
    GuardarDocumentoAdjuntoOutRO registrarDocumentoAdjunto(GuardarDocumentoAdjuntoInRO in);
    /* OSINE_SFS-598 - RSIS 18 - Inicio */
    GuardarDocumentoAdjuntoOutRO actualizarDocumentoAdjunto(GuardarDocumentoAdjuntoInRO in);
    /* OSINE_SFS-598 - RSIS 18 - Fin */
}