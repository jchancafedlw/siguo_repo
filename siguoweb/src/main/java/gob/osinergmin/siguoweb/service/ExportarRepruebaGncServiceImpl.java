package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dao.ExportarRepruebaGncDAO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGncDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

public class ExportarRepruebaGncServiceImpl implements ExportarRepruebaGncService{
	private static final Logger LOG = LoggerFactory.getLogger(ExportarRepruebaGncServiceImpl.class);
	
    @Inject
    private ExportarRepruebaGncDAO exportarRepruebaGncDAO;
	
    @Override
    @Transactional(readOnly = true)
	public List<ExportarRepruebaGncDTO> listarRepruebasGnc(FiltroUnidadSupervisada filtro) {
         return exportarRepruebaGncDAO.listarRepruebasGnc(filtro);
	}
	
}
