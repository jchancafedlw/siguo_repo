package gob.osinergmin.siguoweb.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FileNameAlfrescoUtil {

    /**
     * Log del aplicativo.
     */
    private static Logger log = LoggerFactory.getLogger(FileNameAlfrescoUtil.class);

    /**
     * Constante que indica el indice final de la busqueda de documentos.
     */
    private final static int INDICE_FINAL = -1;

    /**
     * Retorna el nombre del archivo formateado.
     * 
     * @param nombre cade de texto a formatear.
     * @return nombre del archivo formateado
     */
	public static String cleanFileName(String nombre) {
		int lastIndexOf = nombre.lastIndexOf(".");
		String nombreArchivo;
		if (lastIndexOf == INDICE_FINAL) {
			nombreArchivo = "";//AlfrescoUtil.cleanAlfrescoNodeName(nombre);
		} else {
			String inicio = "";/*AlfrescoUtil.cleanAlfrescoNodeName(nombre
					.substring(0, lastIndexOf));*/
			log.info("inicio: " + inicio);
			String fin = nombre.substring(lastIndexOf);
			log.info("fin: " + fin);
			nombreArchivo = inicio + fin;
		}
		return nombreArchivo;
	}
}
