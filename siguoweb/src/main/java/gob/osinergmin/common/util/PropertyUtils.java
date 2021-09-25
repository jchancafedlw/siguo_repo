package gob.osinergmin.common.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PropertyUtils {

	private static final Properties properties;
	private static final String SIGUOWEB_PROPERTIES = "messages.properties";
	private static final Logger LOG = LoggerFactory.getLogger(PropertyUtils.class);
        private static final Long TIME_OFFSET = 6000L; // 6 secs
        
	static {
		properties = new Properties();
		try {
			InputStream stream = Thread.currentThread().getContextClassLoader()
					.getResourceAsStream(SIGUOWEB_PROPERTIES);
			properties.load(stream);
		} catch (IOException ie) {
			LOG.error("No se pudo inicializar el PropertyUtils", ie);
		} catch (Exception ex) {
			LOG.error("No se pudo inicializar el PropertyUtils", ex);
		}
	}

	private PropertyUtils() {
	}

	public static String getProperty(String name) {
		return (properties == null) ? null : properties.getProperty(name);
	}
        
         /**
        *
        * @param item
        * @return boolean
        */
       public static boolean validarTimeStamp(final Date item) {
           Long creacion = item.getTime();
           Long actual = System.currentTimeMillis();
           return actual - creacion < TIME_OFFSET;
       }

}
