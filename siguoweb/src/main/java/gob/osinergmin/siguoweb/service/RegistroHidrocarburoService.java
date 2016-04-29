package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoDTO;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface RegistroHidrocarburoService {

	public List<RegistroHidrocarburoDTO> obtenerEstadoRHO(); 
}
