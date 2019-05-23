package gob.osinergmin.siguoweb.util.jqgrid;

import gob.osinergmin.siguoweb.util.JsonUtil;

import java.io.PrintWriter;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JqGridUtil {

    private static final Logger LOG = LoggerFactory.getLogger(JqGridUtil.class);

    private JqGridUtil() {
    }

    public static void printJSONOnGrid(HttpServletResponse response, String json) {
        try {
            PrintWriter writer = null;
            try {
                writer = response.getWriter();
                writer.write(json);
            } finally {
                if (writer != null) {
                    writer.flush();
                    writer.close();
                }
            }
        } catch (Exception ex) {
            LOG.error("No se pudo armar la cadena json.", ex);
            printEmptyJSONOnGrid(response);
        }
    }

    private static void printEmptyJSONOnGrid(HttpServletResponse response) {
        try {
            PrintWriter writer = null;
            try {
                writer = response.getWriter();
                writer.write(JsonUtil.emptyJSONForJqGrid());
            } finally {
                if (writer != null) {
                    writer.flush();
                    writer.close();
                }
            }
        } catch (Exception ex) {
            LOG.error("No se pudo armar la cadena json vacia.", ex);
        }
    }
    
}
