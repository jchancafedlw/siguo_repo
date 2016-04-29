/*
 * ConversionException.java
 * 
 * Created on July 24, 2003, 4:04 PM
 */

package gob.osinergmin.siguoweb.exception_old;

/**
 * Clase que permite manejar una exception de conversion de tipo java lang
 * 
 * @author cflorian
 * @version 1.0
 * @see
 */
public class ConversionException extends java.lang.Exception {

    /**
	 * 
	 */
    private static final long serialVersionUID = 1L;

    /**
     * Creates a new instance of <code>ConversionException</code> without detail
     * message.
     */
    public ConversionException () {
    }

    /**
     * Constructs an instance of <code>ConversionException</code> with the
     * specified detail message.
     * 
     * @param msg
     *            the detail message.
     */
    public ConversionException ( String msg ) {
	super(msg);
    }

    public ConversionException ( Throwable e ) {
	super(e);
    }
}
