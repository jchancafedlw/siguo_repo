package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.siguoweb.dao.ExportarInspeccionTanqueGnlDAO;
import gob.osinergmin.siguoweb.dto.ExportarInspeccionTanqueGnlDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.ExportarInspeccionTanqueGnlService;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExportarInspeccionTanqueGnlServiceImpl implements ExportarInspeccionTanqueGnlService{
	
	private static final Logger LOG = LoggerFactory.getLogger(ExportarInspeccionTanqueGnlServiceImpl.class);
    
	@Inject
    private ExportarInspeccionTanqueGnlDAO exportarInspeccionTanqueGnlDAO;
	
    @Override
    @Transactional(readOnly = true)
	public List<ExportarInspeccionTanqueGnlDTO> listarInspecciones(FiltroUnidadSupervisada filtro) {
    	return exportarInspeccionTanqueGnlDAO.listarInspecciones(filtro);
	}
	
}
