package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghMarca;
import gob.osinergmin.siguoweb.dto.MarcaViewDTO;

public class MarcaBuilder {

    public static MarcaViewDTO getMarcaView(PghMarca marca) {
	MarcaViewDTO marcaViewDTO = null;
	if (marca != null) {
	    marcaViewDTO = new MarcaViewDTO();;
	    marcaViewDTO.setColor(marca.getColor());
	    marcaViewDTO.setEstado(marca.getEstado());
	    marcaViewDTO.setIdMarca(marca.getIdMarca());
	    marcaViewDTO.setIdUnidadSupervisada(marca.getIdUnidadSupervisada());
	    marcaViewDTO.setSigno(marca.getSigno());
	}
	return marcaViewDTO;

    }
    
}
