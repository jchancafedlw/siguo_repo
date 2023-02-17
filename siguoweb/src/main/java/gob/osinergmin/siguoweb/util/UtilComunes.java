package gob.osinergmin.siguoweb.util;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.util.CollectionUtils;

public class UtilComunes {

	public static String FORMATO_NUMERO = "#,###.##";
	private static DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
	private static DecimalFormat CapacidadFormat = new DecimalFormat("0.00");
	
	static{
		DecimalFormatSymbols otherSymbols = new DecimalFormatSymbols();
		otherSymbols.setDecimalSeparator('.');
		CapacidadFormat.setDecimalFormatSymbols(otherSymbols);		
	}

	public static String formatroNumero(long numero, String formato) {
		simbolo.setDecimalSeparator('.');
		simbolo.setGroupingSeparator(',');
		DecimalFormat formateador = new DecimalFormat(formato, simbolo);
		String strNumero = formateador.format(numero);
		return strNumero;
	}
	
	/**
	 * Convierte lsita de maestro a lista de mapas
	 * @param listaMaestro Lista de MaestroColumnaViewDTO a convertir
	 * @return Mapa MaestroColumnaViewDTO convertido
	 */
	public static Map<Long, MaestroColumnaViewDTO> getAsMap(List<MaestroColumnaViewDTO> listaMaestro){
		Map<Long, MaestroColumnaViewDTO> mapa = null;
		if(!CollectionUtils.isEmpty(listaMaestro)){
			mapa = new HashMap<Long, MaestroColumnaViewDTO>();
			for(MaestroColumnaViewDTO maestroView : listaMaestro ){
				mapa.put(maestroView.getIdMaestroColumna(), maestroView);				
			}
		}	
		return mapa;
	}
	
	/**
	 * Convierte lista de unidad de medida a lista de mapas
	 * @param listaUM lista de UnidadMedidaViewDTO a convertir
	 * @return Mapa UnidadSupervisadaViewDTO convertido
	 */
	public static Map<Long, UnidadMedidaViewDTO> getAsMapUM(List<UnidadMedidaViewDTO> listaUM){
		Map<Long, UnidadMedidaViewDTO> mapa = null;
		if(!CollectionUtils.isEmpty(listaUM)){
			mapa = new HashMap<Long, UnidadMedidaViewDTO>();
			for(UnidadMedidaViewDTO umView : listaUM ){
				mapa.put(umView.getIdUnidadMedida(), umView);				
			}
		}	
		return mapa;
	}
	
	/**
	 * Convierte lista de unidad de medida a lista de mapas
	 * @param listaProd lista de UnidadMedidaViewDTO a convertir
	 * @return Mapa UnidadSupervisadaViewDTO convertido
	 */
	public static Map<Long, ProductoViewDTO> getAsMapProd(List<ProductoViewDTO> listaProd){
		Map<Long, ProductoViewDTO> mapa = null;
		if(!CollectionUtils.isEmpty(listaProd)){
			mapa = new HashMap<Long, ProductoViewDTO>();
			for(ProductoViewDTO prodView : listaProd ){
				mapa.put(prodView.getIdProducto(), prodView);				
			}
		}	
		return mapa;
	}
	
	public static String formatCapacidad(BigDecimal capacidad){
		return CapacidadFormat.format(capacidad);		
	}

    public static boolean isEmptyCollection(Collection c){
    	if( c == null )
    		return true;
    	else if( c.isEmpty() )
    		return true;
    	return false;
    }

    public static List<MaestroColumnaDTO> getMaestroColumnasByCodigo (List<MaestroColumnaDTO> columnas, String... codigos){
    	List<MaestroColumnaDTO> result = new ArrayList<MaestroColumnaDTO>();
    	for( String codigoColumna: codigos ){
        	for( MaestroColumnaDTO c: columnas ){
        		if( c.getCodigo().equals(codigoColumna) ){
        			result.add(c);
        			break;
        		}
        	}
    	}
    	return result;
    }
    
    public static boolean isAnyOf(String value, String... params){
    	for( String s: params ){
    		if( value.equals(s) ){
    			return true;
    		}
    	}
    	return false;
    }
    
    public static boolean isAnyNull(Object... params){
    	for( Object s: params ){
    		if( s == null ){
    			return true;
    		}
    	}
    	return false;
    }
    
    public static boolean isAllNotNull(Object... params){
    	for( Object s: params ){
    		if( s == null ){
    			return false;
    		}
    	}
    	return true;
    }
}
