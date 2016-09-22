package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.RociadorDTO;
import gob.osinergmin.mdicommon.domain.dto.RociadorListDTO;
import gob.osinergmin.siguoweb.domain.PghRociador;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RociadorListBuilder {
	private static final Logger LOG = LoggerFactory.getLogger(RociadorListBuilder.class);
	
	public static List<RociadorDTO> toRociadorList(List<PghRociador> listaRociador){
		List<RociadorDTO> lista = new ArrayList<RociadorDTO>();
		try {
			lista = RociadorBuilder.toListRociadorDTO(listaRociador);
		} catch (Exception e) {
			LOG.error("Error en  toRociadorList : " ,e.getMessage());
		}
		return lista;
	}
	
}
