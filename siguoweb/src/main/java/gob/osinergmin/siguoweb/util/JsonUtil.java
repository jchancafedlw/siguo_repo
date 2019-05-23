package gob.osinergmin.siguoweb.util;

import gob.osinergmin.siguoweb.util.jqgrid.JqGridDataDTO;

import java.io.IOException;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;

import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonUtil {
	
	public static Logger logger = LoggerFactory.getLogger(JsonUtil.class);
	public static final String EMPTY_JSON_STRING = "[]";
	
	public static String convertListToJSON(List<? extends Serializable> lista) throws JsonGenerationException, JsonMappingException, IOException {
		ObjectMapper objectMapper = new ObjectMapper();
		Writer strWriter = new StringWriter();
		objectMapper.writeValue(strWriter, lista);
		return strWriter.toString();
	}
	
	public static String convertObjectToJSON(Object obj) throws JsonGenerationException, JsonMappingException, IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        Writer strWriter = new StringWriter();
        objectMapper.writeValue(strWriter, obj);
        return strWriter.toString();
    }
	
	public static String emptyJSONForJqGrid() {
        try {
            return convertObjectToJSON(JqGridDataDTO.empty());
        } catch (Exception ex) {
        	logger.error("Error al crear el JSON vacio.", ex);
            return null;
        }
    }
	
}
