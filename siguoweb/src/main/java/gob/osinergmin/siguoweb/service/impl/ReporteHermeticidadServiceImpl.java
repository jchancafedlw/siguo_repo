package gob.osinergmin.siguoweb.service.impl;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ReporteHermeticidadDAO;
import gob.osinergmin.siguoweb.dto.FiltroReporteHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.ReporteRf03DTO;
import gob.osinergmin.siguoweb.dto.ReporteRf04DTO;
import gob.osinergmin.siguoweb.service.ReporteHermeticidadService;

@Service("ReporteHermeticidadService")
public class ReporteHermeticidadServiceImpl implements ReporteHermeticidadService {

    private static final Logger LOG = LoggerFactory.getLogger(ReporteHermeticidadServiceImpl.class);

    @Inject
    private ReporteHermeticidadDAO reporteHermeticidadDAO;

    @Override
    public List<ReporteRf03DTO> generarRf03(FiltroReporteHermeticidadDTO filtro) {
        LOG.info("ReporteHermeticidadServiceImpl.generarRf03 - Inicio");
        List<ReporteRf03DTO> lista = new ArrayList<ReporteRf03DTO>();
        try {
            lista = reporteHermeticidadDAO.findRf03(filtro);
        } catch (Exception e) {
            LOG.error("ReporteHermeticidadServiceImpl.generarRf03 - Error: " + e.getMessage(), e);
        }
        LOG.info("ReporteHermeticidadServiceImpl.generarRf03 - Fin. Registros: " + lista.size());
        return lista;
    }

    @Override
    public List<ReporteRf04DTO> generarRf04(FiltroReporteHermeticidadDTO filtro) {
        LOG.info("ReporteHermeticidadServiceImpl.generarRf04 - Inicio");
        List<ReporteRf04DTO> lista = new ArrayList<ReporteRf04DTO>();
        try {
            lista = reporteHermeticidadDAO.findRf04(filtro);
        } catch (Exception e) {
            LOG.error("ReporteHermeticidadServiceImpl.generarRf04 - Error: " + e.getMessage(), e);
        }
        LOG.info("ReporteHermeticidadServiceImpl.generarRf04 - Fin. Registros: " + lista.size());
        return lista;
    }
}
