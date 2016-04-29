package gob.osinergmin.siguoweb.service;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;

import java.util.List;

import org.springframework.stereotype.Service;
@Service
public interface UbigeoService {

	public List<DepartamentoViewDTO> obtenerDepartamentos();
	public List<ProvinciaViewDTO> obtenerProvincias(String idDepartamento);
	public List<DistritoViewDTO> obtenerDistritos(String idDepartamento,String idProvincia);
	
}
