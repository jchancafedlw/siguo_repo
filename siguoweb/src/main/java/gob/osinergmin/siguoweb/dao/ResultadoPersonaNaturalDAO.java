package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPersonaNaturalDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPersonaNaturalFilter;
import gob.osinergmin.siguoweb.service.exception.ResultadoPersonaNaturalException;


public interface ResultadoPersonaNaturalDAO {
    public List<ResultadoPersonaNaturalDTO> find(ResultadoPersonaNaturalFilter filtro) throws ResultadoPersonaNaturalException;
}
