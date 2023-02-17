package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPersonaNaturalDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPersonaNaturalFilter;


public interface ResultadoPersonaNaturalService {
    public List<ResultadoPersonaNaturalDTO> listarResultadoPersonaNatural(ResultadoPersonaNaturalFilter filtro);
}
