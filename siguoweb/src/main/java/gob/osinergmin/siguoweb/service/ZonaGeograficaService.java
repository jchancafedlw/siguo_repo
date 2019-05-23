package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.UbigeoZonaGeograficaDTO;
import gob.osinergmin.siguoweb.dto.ZonaGeograficaDTO;

import java.util.List;

public interface ZonaGeograficaService {
	
    public List<GenericBeanDTO> listarZonasGeograficasBean(String nombreZonaGeografica, String estadoZonaGeografica) throws Exception;
    
    public List<UbigeoZonaGeograficaDTO> listarUbigeosZonaGeografica(Long idZonaGeografica, String estadoZonaGeografica) throws Exception;
	
    public ZonaGeograficaDTO registrarZonaGeografica(ZonaGeograficaDTO zonaGeograficaDTO) throws Exception;
	
	public ZonaGeograficaDTO obtenerZonaGeografica(Long idZonaGeografica, Boolean sinDatosAdicionales) throws Exception;
    
}
