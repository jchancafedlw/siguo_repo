package gob.osinergmin.siguoweb.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author diego.gil
 */
public class StringUtil {

    private static Logger log = LoggerFactory.getLogger(StringUtil.class);
    public static final String REGEX_BLANK_SPACE = "\\s{2,}";
    public static final String REGEX_BLANK_SPACE_SIMPLE = " ";

    public static boolean isEmpty(String obj) {
        if ((obj == null) || (obj.trim().length() == 0)) {
            return true;
        } else {
            return false;
        }
    }
    
    public static boolean isEmptyNum(Long obj) {
        if ((obj == null) || (obj.longValue() == 0)) {
            return true;
        } else {
            return false;
        }
    }
    

    public static String fixer(String cadena) {
        if (!isEmpty(cadena)) {
            cadena = (cadena.replaceAll(REGEX_BLANK_SPACE, " ")).trim();
        }
        return cadena;
    }

    public static String removeBlank(String cadena) {
        if (!isEmpty(cadena)) {
            cadena = (cadena.replaceAll(REGEX_BLANK_SPACE_SIMPLE, " ")).trim();
        }
        return cadena;
    }
    
    public static String fixerUpper(String cadena) {
        if (!isEmpty(cadena)) {
            cadena = (cadena.replaceAll(REGEX_BLANK_SPACE, " ")).trim().toUpperCase();
        }
        return cadena;
    }
    
    public static Integer nullToZeroI(Object texto) {
        try {
            if (texto == null || texto.toString().trim().equals("")) {
                return Integer.valueOf(0);
            }
        } catch (Exception e) {
            return Integer.valueOf(0);
        }
        return Integer.valueOf(texto.toString());
    }
    
    public static Long StringToLong(Object texto) {
        try {
            if (texto == null) {
                return null;
            }
            return Long.valueOf(texto.toString());
        } catch (Exception e) {
            return null;
        }
    }
    
    public static Date stringToDate(String fecha, String formato) {
	try {
	    fecha = nullToBlank(fecha);
	    GregorianCalendar gc = new GregorianCalendar();
	    SimpleDateFormat df = new SimpleDateFormat(formato);
	    gc.setTime(df.parse(fecha));
	    return gc.getTime();
	} catch ( ParseException ex ) {
	    return null;
	}

    }
    
    public static String nullToBlank(Object texto) {
        try {
            if (texto == null) {
                return "";
            }
            if (texto.toString().trim().equals("null")) {
                return "";
            }
            return texto.toString().trim();
        } catch (Exception e) {
            return "";
        }

    }
}