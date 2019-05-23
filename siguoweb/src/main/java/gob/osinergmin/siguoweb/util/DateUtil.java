package gob.osinergmin.siguoweb.util;

import java.lang.ref.SoftReference;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.regex.Pattern;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DateUtil {

    private static final Logger LOG = LoggerFactory.getLogger(DateUtil.class);
    private static final ThreadLocal<SoftReference<DateFormat>> TL_DF = new ThreadLocal<SoftReference<DateFormat>>();
    private static final ThreadLocal<SoftReference<DateFormat>> TL_DTF = new ThreadLocal<SoftReference<DateFormat>>();
    private static final ThreadLocal<SoftReference<DateFormat>> TL_YMF = new ThreadLocal<SoftReference<DateFormat>>();
    private static final ThreadLocal<SoftReference<DateFormat>> TL_YMDF = new ThreadLocal<SoftReference<DateFormat>>();
    private static final String PATTERN_DATE = "dd/MM/yyyy";
    private static final String PATTERN_DATETIME = "dd/MM/yyyy hh:mm:ss a";
    private static final String PATTERN_SHORT_24_DATETIME = "dd/MM/yyyy HH:mm";
    private static final String PATTERN_YEARMONTH = "yyyyMM";
    private static final String PATTERN_YEARMONTHDAY = "yyyyMMdd";
    private static final Pattern date_ptrn1 = Pattern.compile("^\\[\\$\\-.*?\\]");
    private static final Pattern date_ptrn2 = Pattern.compile("^\\[[a-zA-Z]+\\]");
    private static final Pattern date_ptrn3 = Pattern.compile("^[\\[\\]yYmMdDhHsS\\-/,. :\"\\\\]+0*[ampAMP/]*$");
    private static final Pattern date_ptrn4 = Pattern.compile("^\\[([hH]+|[mM]+|[sS]+)\\]");

    private DateUtil() {
    }
    
    public static DateFormat getDateFormatter(){
    	SoftReference<DateFormat> ref = TL_DF.get();
    	if(ref != null){
    		DateFormat result = ref.get();
    		if(result != null){
    			return result;
    		}
    	}
    	DateFormat result = new SimpleDateFormat(PATTERN_DATE);
    	result.setLenient(false);
    	ref = new SoftReference<DateFormat>(result);
    	TL_DF.set(ref);
    	return result;
    }
    
    public static DateFormat getDateTimeFormatter(){
    	SoftReference<DateFormat> ref = TL_DTF.get();
    	if(ref != null){
    		DateFormat result = ref.get();
    		if(result != null){
    			return result;
    		}
    	}
    	DateFormat result = new SimpleDateFormat(PATTERN_DATETIME);
    	result.setLenient(false);
    	ref = new SoftReference<DateFormat>(result);
    	TL_DTF.set(ref);
    	return result;
    }
    
    public static DateFormat getShort24DateTimeFormatter(){
    	SoftReference<DateFormat> ref = TL_DTF.get();
    	if(ref != null){
    		DateFormat result = ref.get();
    		if(result != null){
    			return result;
    		}
    	}
    	DateFormat result = new SimpleDateFormat(PATTERN_SHORT_24_DATETIME);
    	result.setLenient(false);
    	ref = new SoftReference<DateFormat>(result);
    	TL_DTF.set(ref);
    	return result;
    }
    
    public static DateFormat getYearMonthFormatter(){
    	SoftReference<DateFormat> ref = TL_YMF.get();
    	if(ref != null){
    		DateFormat result = ref.get();
    		if(result != null){
    			return result;
    		}
    	}
    	DateFormat result = new SimpleDateFormat(PATTERN_YEARMONTH);
    	result.setLenient(false);
    	ref = new SoftReference<DateFormat>(result);
    	TL_YMF.set(ref);
    	return result;
    }
    
    public static DateFormat getYearMonthDayFormatter(){
    	SoftReference<DateFormat> ref = TL_YMDF.get();
    	if(ref != null){
    		DateFormat result = ref.get();
    		if(result != null){
    			return result;
    		}
    	}
    	DateFormat result = new SimpleDateFormat(PATTERN_YEARMONTHDAY);
    	result.setLenient(false);
    	ref = new SoftReference<DateFormat>(result);
    	TL_YMDF.set(ref);
    	return result;
    }
    
    public static Date getFechaMinima(){
    	Date fechaMinima = null;
    	try{
    		fechaMinima = getDateFormatter().parse(Constantes.FECHA_MINIMA);
    	}catch(Exception ex){}
    	return fechaMinima;
    }
    
    public static String obtenerMesAnio(Date fecha){
    	String mesAnio = null;
    	try{
    		Calendar cal = Calendar.getInstance();
    		cal.setTime(fecha);
    		int anio = cal.get(Calendar.YEAR);
    		int mes = cal.get(Calendar.MONTH);
    		String nombreMes = null;
    		switch(mes){
	    		case 0:
	    			nombreMes = "Enero";
	    			break;
	    		case 1:
	    			nombreMes = "Febrero";
	    			break;
	    		case 2:
	    			nombreMes = "Marzo";
	    			break;
	    		case 3:
	    			nombreMes = "Abril";
	    			break;
	    		case 4:
	    			nombreMes = "Mayo";
	    			break;
	    		case 5:
	    			nombreMes = "Junio";
	    			break;
	    		case 6:
	    			nombreMes = "Julio";
	    			break;
	    		case 7:
	    			nombreMes = "Agosto";
	    			break;
	    		case 8:
	    			nombreMes = "Setiembre";
	    			break;
	    		case 9:
	    			nombreMes = "Octubre";
	    			break;
	    		case 10:
	    			nombreMes = "Noviembre";
	    			break;
	    		case 11:
	    			nombreMes = "Diciembre";
	    			break;
    		}
    		mesAnio = nombreMes + " " + anio;
    	}catch(Exception ex){
    		LOG.error("Ocurrió un error al intentar obtener el año y el mes de la fecha", ex);
    	}
    	return mesAnio;
    }
    
    public static boolean validarFormatoAAAAMM(String anioMes){
    	boolean formatoValido = true;
    	if(anioMes != null && anioMes.length() == 6){
	    	String anioString = anioMes.substring(0, 4);
	    	String mesString = anioMes.substring(4);
	    	try{
	    		int anio = new Integer(anioString);
	    		int mes = new Integer(mesString);
	    		if(anio < 1000){
	    			formatoValido = false;
	    		}
	    		if(mes <= 0 || mes > 12){
	    			formatoValido = false;
	    		}
	    	}catch(NumberFormatException nx){
	    		formatoValido = false;
	    	}
    	}else{
    		formatoValido = false;
    	}
    	return formatoValido;
    }
    
    public static boolean validarFormatoHHMM(String hora){
    	boolean formatoValido = true;
    	if(hora != null && hora.length() == 5){
	    	String horaString = hora.substring(0, 2);
	    	String separador = hora.substring(2, 3);
	    	String minutosString = hora.substring(3);
	    	try{
	    		int horaInt = new Integer(horaString);
	    		int minutoInt = new Integer(minutosString);
	    		if(23 < horaInt || horaInt < 0){
	    			formatoValido = false;
	    		}
	    		if(!separador.equals(":")){
	    			formatoValido = false;
	    		}
	    		if(59 < minutoInt || minutoInt < 0){
	    			formatoValido = false;
	    		}
	    	}catch(NumberFormatException nx){
	    		formatoValido = false;
	    	}
    	}else if(hora != null && hora.length() == 4){
	    	String horaString = hora.substring(0, 1);
	    	String separador = hora.substring(1, 2);
	    	String minutosString = hora.substring(2);
	    	try{
	    		int horaInt = new Integer(horaString);
	    		int minutoInt = new Integer(minutosString);
	    		if(23 < horaInt || horaInt < 0){
	    			formatoValido = false;
	    		}
	    		if(!separador.equals(":")){
	    			formatoValido = false;
	    		}
	    		if(59 < minutoInt || minutoInt < 0){
	    			formatoValido = false;
	    		}
	    	}catch(NumberFormatException nx){
	    		formatoValido = false;
	    	}
    	}else{
    		formatoValido = false;
    	}
    	return formatoValido;
    }
    
    public static String convertirNumeroFormatoHHMM(String hora){
    	String horaString = null;
    	Double HoraDouble = new Double(hora);
    	Double numeroHorasDouble = HoraDouble*24;
    	Double numeroMinutosDouble = (numeroHorasDouble - numeroHorasDouble.intValue())*60;
    	Integer numeroHoras = numeroHorasDouble.intValue();
    	Integer numeroMinutos = numeroMinutosDouble.intValue();
    	if(Integer.toString(numeroMinutos).length() == 1){
    		horaString = numeroHoras.toString() + ":" + "0" + numeroMinutos.toString();
    	}else{
    		horaString = numeroHoras.toString() + ":" + numeroMinutos.toString();
    	}
    	return horaString;
    }
    
    public static Date truncateFecha(Date fechaHora){
    	// Get Calendar object set to the date and time of the given Date object
    	Calendar cal = Calendar.getInstance();
    	cal.setTime(fechaHora);
    	 
    	// Set time fields to zero
    	cal.set(Calendar.HOUR_OF_DAY, 0);
    	cal.set(Calendar.MINUTE, 0);
    	cal.set(Calendar.SECOND, 0);
    	cal.set(Calendar.MILLISECOND, 0);
    	 
    	// Put it back in the Date object
    	return cal.getTime();
    }
    
    public static Date getFirstDayOfMonth(String monthDesde){
    	Date fechaFirstDayOfMonth = null;
    	if(monthDesde != null && !monthDesde.equals("")){
    		try{
    			fechaFirstDayOfMonth = getYearMonthDayFormatter().parse(monthDesde.concat("01"));
    		}catch(Exception ex){}
    	}
    	return fechaFirstDayOfMonth;
    }
 
    public static Date getLastDayOfMonth(String monthHasta){
    	Calendar calendar = Calendar.getInstance();
    	Date fechaFirstDayOfMonth = null;
    	Date fechaLastDayOfMonth = null;
    	if(monthHasta != null && !monthHasta.equals("")){
	    	try{
	    		fechaFirstDayOfMonth = getYearMonthDayFormatter().parse(monthHasta.concat("01"));
	    	}catch(Exception ex){}
    		calendar.setTime(fechaFirstDayOfMonth);
    		int ultimoDiaMes = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    		calendar.set(Calendar.DATE, ultimoDiaMes);
    		fechaLastDayOfMonth = calendar.getTime();
    	}
    	return fechaLastDayOfMonth;
    }
    
    public static boolean isValidExcelDate(double value)
    {
        return (value > -Double.MIN_VALUE);
    }
    
    public static boolean isCellDateFormatted(Cell cell) {
        if (cell == null) return false;
        boolean bDate = false;

        double d = cell.getNumericCellValue();
        if ( DateUtil.isValidExcelDate(d) ) {
            CellStyle style = cell.getCellStyle();
            if(style==null) return false;
            int i = style.getDataFormat();
            String f = style.getDataFormatString();
            bDate = isADateFormat(i, f);
        }
        return bDate;
    }
    
    public static boolean isADateFormat(int formatIndex, String formatString) {
        // First up, is this an internal date format?
        if(isInternalDateFormat(formatIndex)) {
            return true;
        }

        // If we didn't get a real string, it can't be
        if(formatString == null || formatString.length() == 0) {
            return false;
        }

        String fs = formatString;
        if (false) {
            // Normalize the format string. The code below is equivalent
            // to the following consecutive regexp replacements:

             // Translate \- into just -, before matching
             fs = fs.replaceAll("\\\\-","-");
             // And \, into ,
             fs = fs.replaceAll("\\\\,",",");
             // And \. into .
             fs = fs.replaceAll("\\\\\\.",".");
             // And '\ ' into ' '
             fs = fs.replaceAll("\\\\ "," ");

             // If it end in ;@, that's some crazy dd/mm vs mm/dd
             //  switching stuff, which we can ignore
             fs = fs.replaceAll(";@", "");

             // The code above was reworked as suggested in bug 48425:
             // simple loop is more efficient than consecutive regexp replacements.
        }
        StringBuilder sb = new StringBuilder(fs.length());
        for (int i = 0; i < fs.length(); i++) {
            char c = fs.charAt(i);
            if (i < fs.length() - 1) {
                char nc = fs.charAt(i + 1);
                if (c == '\\') {
                    switch (nc) {
                        case '-':
                        case ',':
                        case '.':
                        case ' ':
                        case '\\':
                            // skip current '\' and continue to the next char
                            continue;
                    }
                } else if (c == ';' && nc == '@') {
                    i++;
                    // skip ";@" duplets
                    continue;
                }
            }
            sb.append(c);
        }
        fs = sb.toString();

        // short-circuit if it indicates elapsed time: [h], [m] or [s]
        if(date_ptrn4.matcher(fs).matches()){
            return true;
        }

        // If it starts with [$-...], then could be a date, but
        //  who knows what that starting bit is all about
        fs = date_ptrn1.matcher(fs).replaceAll("");
        // If it starts with something like [Black] or [Yellow],
        //  then it could be a date
        fs = date_ptrn2.matcher(fs).replaceAll("");
        // You're allowed something like dd/mm/yy;[red]dd/mm/yy
        //  which would place dates before 1900/1904 in red
        // For now, only consider the first one
        if(fs.indexOf(';') > 0 && fs.indexOf(';') < fs.length()-1) {
           fs = fs.substring(0, fs.indexOf(';'));
        }

        // Otherwise, check it's only made up, in any case, of:
        //  y m d h s - \ / , . :
        // optionally followed by AM/PM
        return date_ptrn3.matcher(fs).matches();
    }
    
    public static boolean isInternalDateFormat(int format) {
        switch(format) {
            // Internal Date Formats as described on page 427 in
            // Microsoft Excel Dev's Kit...
            case 0x0e:
            case 0x0f:
            case 0x10:
            case 0x11:
            case 0x12:
            case 0x13:
            case 0x14:
            case 0x15:
            case 0x16:
            case 0x2d:
            case 0x2e:
            case 0x2f:
                return true;
        }
	   return false;
	}
    
    public static Date sumarRestarDiasFecha(Date fecha, int dias){
    	GregorianCalendar calendar = new GregorianCalendar();
    	calendar.setTime(fecha);
    	calendar.add(Calendar.DAY_OF_YEAR, dias);
    	return calendar.getTime();
    }
    
}
