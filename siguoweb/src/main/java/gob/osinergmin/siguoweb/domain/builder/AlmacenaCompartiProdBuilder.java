/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain.builder;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.PghAlmacenaCompartiProdV;
import gob.osinergmin.siguoweb.dto.AlmacenaCompartiProdDTO;

/**
 *
 * @author jpiro
 */
 public class AlmacenaCompartiProdBuilder {
	
  public static List<AlmacenaCompartiProdDTO> toListAlmacenaCompartiProdDto(List<PghAlmacenaCompartiProdV> lista) {
	  AlmacenaCompartiProdDTO registroDTO;
        List<AlmacenaCompartiProdDTO> retorno = new ArrayList<AlmacenaCompartiProdDTO>();
        if (lista != null) {
            for (PghAlmacenaCompartiProdV maestro : lista) {
                registroDTO = toAlmacenaCompartiProdDto(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
    } 
  
    public static AlmacenaCompartiProdDTO toAlmacenaCompartiProdDto(PghAlmacenaCompartiProdV registro) {
    	AlmacenaCompartiProdDTO registroDTO = new AlmacenaCompartiProdDTO();
    	    	
        registroDTO.setIdProductoXCompartimiento(registro.getIdProductoXCompartimiento());
        registroDTO.setIdUnidSupervTanque(registro.getIdUnidSupervTanque());
        registroDTO.setIdAlmacenamiento(registro.getIdAlmacenamiento());
        registroDTO.setNumeroTanque(registro.getNumeroTanque());
        registroDTO.setIdCompartimiento(registro.getIdCompartimiento());
        registroDTO.setNumeroCompartimiento(registro.getNumeroCompartimiento());
        registroDTO.setCapacidad(registro.getCapacidad());
        registroDTO.setIdProducto(registro.getIdProducto());
        registroDTO.setNombreLargoProducto(registro.getNombreLargoProducto());
        registroDTO.setFechaProxPruebaCompart(registro.getFechaProxPruebaCompart());
        registroDTO.setFechaProxPrueba(registro.getFechaProxPrueba());
        registroDTO.setIdUnidadMedida(registro.getIdUnidadMedida());
        registroDTO.setDescripcionMedida(registro.getDescripcionMedida());
        registroDTO.setAbreviaturaMedida(registro.getAbreviaturaMedida());
        registroDTO.setNumero(registro.getNumero());
        registroDTO.setCapacidadProdComp(registro.getCapacidadProdComp());
        registroDTO.setTipoProceso(registro.getTipoProceso());
        
        return registroDTO;
    }
}
