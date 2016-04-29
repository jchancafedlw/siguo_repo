package gob.osinergmin.common.util;

import gob.osinergmin.siguoweb.exception_old.ConversionException;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Clase utilitaria encarga de administrar la fechas.
 * 
 * @author cflorian
 * @version 1.0
 * @see
 */
public final class DateUtil {

    public static final String DD_MM_YYYY = "dd/MM/yyyy";
    public static final SimpleDateFormat FORMAY_DD_MM_YYYY = new SimpleDateFormat(
	    DD_MM_YYYY);
    public static final int UTIMO_DIA_MES = 1;
    public static final int PRIMER_DIA_MES = 2;
    public static final int DIA_EXACTO_MES = 3;
    private static final Logger log = LoggerFactory.getLogger(DateUtil.class);

    /**
     * Constructor de la clase DateUtil
     */
    private DateUtil () {
    }

    /**
     * Metodo que permite darle formato a la fecha que se recibe como parametro
     * 
     * @param date
     * @return
     */
    public static String formatDDMMYYY ( Date date ) {
	return FORMAY_DD_MM_YYYY.format(date);
    }

    /**
     * Metodo que permite obtener una fecha anterior a la actual, segun los dias
     * pasados como parametros
     * 
     * @param diasArestar
     * @return Fecha con los dias restados
     */
    public static String restarDias ( int diasArestar ) {
	Calendar calendar = Calendar.getInstance();// obtiene la fecha de hoy
	calendar.add(Calendar.DATE, (-1)*diasArestar);

	if ( calendar != null ) {
	    return FORMAY_DD_MM_YYYY.format(calendar.getTime());
	}

	return FORMAY_DD_MM_YYYY.format(new Date());
    }

    /**
     * Metodo que permite calcular los dias de una fecha dada
     * 
     * @param strDate
     * @return cantidad de dias
     * @throws ConversionException
     */
    public static String procesoCalcularDia ( Date strDate )
	    throws ConversionException {
	String numDiaCalculado = "";
	java.util.Date date = strDate;
	Timestamp timestamp = new Timestamp(date.getTime());
	long lFechaFin = timestamp.getTime();
	Timestamp fechaActual = new Timestamp(System.currentTimeMillis());
	long fechaActualT = fechaActual.getTime();
	long milisDia = 24 * 60 * 60 * 1000;
	long numDias = 0;
	numDias = ( fechaActualT - lFechaFin ) / ( milisDia );
	numDiaCalculado = Long.toString(numDias);
	return numDiaCalculado;
    }

    /**
     * Metodo que pasa de string a date una fecha
     * 
     * @param dateStr
     * @param pattern
     * @return fecha de tipo string
     * @throws ConversionException
     */
    public static java.util.Date stringToDate ( String dateStr , String pattern )
	    throws ConversionException {
	java.util.Date date = null;
	if ( dateStr == null || dateStr.trim().equals("") ) {
	    throw new ConversionException("Invalid value for parameter dateStr");
	}
	SimpleDateFormat formatter = new SimpleDateFormat(pattern);
	try {
	    date = formatter.parse(dateStr);
	} catch ( ParseException pe ) {
	    throw new ConversionException(pe);
	}
	return date;
    }

    /**
     * Obtiene una fecha de tipo sql Date
     * 
     * @param tms
     * @return fecha de tipo sql Date
     */
    public static java.sql.Date getSqlDate ( Timestamp tms ) {
	Calendar cal = ( GregorianCalendar ) Calendar.getInstance();
	cal.setTime(new java.sql.Date(tms.getTime()));
	int day = cal.get(5);
	int month = cal.get(2);
	int year = cal.get(1);
	java.util.Date fecha = new GregorianCalendar(year, month, day)
		.getTime();
	return new java.sql.Date(fecha.getTime());
    }

    /**
     * Convierte de sql date a tiemstamp
     * 
     * @param dsql
     * @return fecha de tipo timestamp
     */
    public static Timestamp getSqlTimeStamp ( java.sql.Date dsql ) {
	return new Timestamp(dsql.getTime());
    }

    /**
     * Convierte fecha de tipo sql data a util date
     * 
     * @param dsql
     * @return fecha de tipo util date
     */
    public static java.util.Date getUtilDate ( java.sql.Date dsql ) {
	return new java.util.Date(dsql.getTime());
    }

    /**
     * Convierte fecha de util date a sql date
     * 
     * @param dutil
     * @return fecha de tipo sql date
     */
    public static java.sql.Date getSqlDate ( java.util.Date dutil ) {
	return new java.sql.Date(dutil.getTime());
    }

    /**
     * Convierte de util date a string
     * 
     * @param fecha
     * @return fecha de string
     */
    public static String convertirFechaString ( java.util.Date fecha ) {
	try {
	    SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
	    return df.format(fecha);
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Convierte de sql date a string
     * 
     * @param fecha
     * @return fecha de tipo string
     */
    public static String convertirFechaString ( java.sql.Date fecha ) {
	try {
	    SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
	    return df.format(fecha);
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Convierte de string a sql date
     * 
     * @param fecha
     * @return fecha de tipo sql date
     */
    public static java.sql.Date convertirFechaDate ( String fecha ) {
	try {
	    SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
	    return getSqlDate(df.parse(fecha));
	} catch ( Exception e ) {
	    log.info("error: convertir FechaDate " + e);
	}
	return null;
    }

    /**
     * Convierte util date a un string y con un formato
     * 
     * @param fecha
     * @param formato
     * @return fecha de tipo string con formato
     */
    public static String convertirFechaString ( java.sql.Date fecha ,
	    String formato ) {
	try {
	    SimpleDateFormat df = new SimpleDateFormat(formato);
	    return df.format(fecha);
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Convierte de una fecha string a sql date y con un formato
     * 
     * @param fecha
     * @param formato
     * @return Fecha de tipo sql date con formato
     */
    public static java.sql.Date convertirFechaDate ( String fecha ,
	    String formato ) {
	try {
	    SimpleDateFormat df = new SimpleDateFormat(formato);
	    return getSqlDate(df.parse(fecha));
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Valida si la fecha es correcta en su estructura
     * 
     * @param fecha
     * @return true: ok, false: error
     */
    public static boolean validarFecha ( String fecha ) {
	try {
	    SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
	    java.util.Date date = df.parse(fecha);
	    log.debug("[validarFecha] " + date);
	    return true;
	} catch ( Exception e ) {
	}
	return false;
    }

    /**
     * Obtiene el año de un sql date
     * 
     * @param dsql
     * @return anio de tipo Integer
     */
    public static Integer annoFecha ( java.sql.Date dsql ) {
	try {
	    java.util.Date dutil = new java.util.Date(dsql.getTime());
	    Calendar calendar = new GregorianCalendar();
	    calendar.setTime(dutil);
	    return Integer.valueOf(calendar.get(1));
	} catch ( Exception e ) {
	}
	return Integer.valueOf(0);
    }

    /**
     * Obtiene el mes de una fecha de tipo sql date
     * 
     * @param dsql
     * @return Mes de tipo Integer
     */
    public static Integer mesFecha ( java.sql.Date dsql ) {
	try {
	    java.util.Date dutil = new java.util.Date(dsql.getTime());
	    Calendar calendar = new GregorianCalendar();
	    calendar.setTime(dutil);
	    return Integer.valueOf(calendar.get(2) + 1);
	} catch ( Exception e ) {
	}
	return Integer.valueOf(0);
    }

    /**
     * Obtiene los dias entre 2 fechas
     * 
     * @param fecha1
     * @param fecha2
     * @return numero de dias
     */
    public static long numeroDias ( java.sql.Date fecha1 , java.sql.Date fecha2 ) {
	try {

	    java.util.Date date1 = getUtilDate(fecha1);
	    java.util.Date date2 = getUtilDate(fecha2);

	    long diff = date1.getTime() - date2.getTime();
	    return diff / 86400000L;
	} catch ( Exception e ) {
	}
	return 0L;
    }

    /**
     * Obtiene el anio actual de la fecha actual
     * 
     * @return anio actual
     */
    public static long annoActual () {
	try {
	    java.util.Date date = new java.util.Date();
	    Calendar birth = new GregorianCalendar();
	    birth.setTime(date);

	    return birth.get(1);
	} catch ( Exception e ) {
	}
	return 0L;
    }

    /**
     * Obtiene una fecha actual
     * 
     * @return fecha de tipo Timestamp
     */
    public static Timestamp currentDate () {
	try {
	    return new Timestamp(new java.util.Date().getTime());
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Obtiene la fecha actual
     * 
     * @return fecha actual de tipo sql date
     */
    public static java.sql.Date diaActual () {
	try {
	    return getSqlDate(new java.util.Date());
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Adiciona una cantidad de dias a la fecha pasada como parametro
     * 
     * @param fecha
     * @param numDias
     * @return fecha de tipo sql date con los dias sumados
     */
    public static java.sql.Date sumarNumDiasCalendariosFecha (
	    java.sql.Date fecha , int numDias ) {
	try {
	    GregorianCalendar c = new GregorianCalendar();
	    c.setTime(fecha);
	    c.add(5, numDias);
	    return getSqlDate(c.getTime());
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Obtiene el ani actual
     * 
     * @return anio de tipo Integer
     */
    public static Integer annoActualInteger () {
	try {
	    java.util.Date date = new java.util.Date();
	    Calendar birth = new GregorianCalendar();
	    birth.setTime(date);
	    int anno = birth.get(1);

	    return Integer.valueOf(anno);
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Suma una cantidad de meses a la fecha pasada como parametro
     * 
     * @param fecha
     * @param numMeses
     * @return fecha de tipo sql date con los meses sumados
     */
    public static java.sql.Date sumarNumMesesFecha ( java.sql.Date fecha ,
	    int numMeses ) {
	try {
	    GregorianCalendar c = new GregorianCalendar();
	    c.setTime(fecha);

	    c.add(2, numMeses);
	    return getSqlDate(c.getTime());
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Obtiene la fecha fin del mes pasado como parametro
     * 
     * @param fecha
     * @return fecha fin del mes de tipo sql date
     */
    public static java.sql.Date fechaFinDeMes ( java.sql.Date fecha ) {
	GregorianCalendar c1 = null;
	try {
	    GregorianCalendar c = new GregorianCalendar();
	    c.setTime(fecha);
	    c1 = new GregorianCalendar(c.get(1), c.get(2), numberOfDaysDate(c));
	    return getSqlDate(c1.getTime());
	} catch ( Exception e ) {
	}
	return null;
    }

    /**
     * Compara 2 fechas si son iguales
     * 
     * @param c
     * @param c1
     * @return true o false
     */
    public static boolean equals ( GregorianCalendar c , GregorianCalendar c1 ) {
	return c.equals(c1);
    }

    /**
     * Convierte fecha de tipo gregorian a fecha con formato dd/mm/yyyy
     * 
     * @param c
     * @return fecha de tipo string
     */
    public static String toString ( GregorianCalendar c ) {
	return c.get(5) + "/" + c.get(2) + "/" + c.get(1);
    }

    /**
     * Verifica si la fecha es sabado o domingo
     * 
     * @param c
     * @return true, false
     */
    public static boolean isSundaySaturday ( Calendar c ) {
	return ( ( c.get(7) == 7 ) || ( c.get(7) == 1 ) );
    }

    /**
     * Verifica si la fecha es sabado
     * 
     * @param c
     * @return true, false
     */
    public static boolean isSaturday ( Calendar c ) {
	return ( c.get(7) == 7 );
    }

    /**
     * Verifica si la fecha es domingo
     * 
     * @param c
     * @return true, false
     */
    public static boolean isSunday ( Calendar c ) {
	return ( c.get(7) == 1 );
    }

    /**
     * Metodo que calcula el numero de dias
     * 
     * @param c
     * @return numero de dias de tipo int
     */
    public static int numberOfDaysDate ( Calendar c ) {
	return c.getActualMaximum(5);
    }
}