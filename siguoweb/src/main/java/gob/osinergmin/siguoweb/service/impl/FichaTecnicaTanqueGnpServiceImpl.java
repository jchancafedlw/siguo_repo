package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ExportarFichaTecnicaAccesorioTanqueGlpDAO;
import gob.osinergmin.siguoweb.dao.ExportarFichaTecnicaTanqueGlpDAO;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaAccesorioTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.FichaTecnicaTanqueGlpService;

@Service("fichaTecnicaTanqueGlpService")
public class FichaTecnicaTanqueGnpServiceImpl implements FichaTecnicaTanqueGlpService{
	private static final Logger LOG = LoggerFactory.getLogger(FichaTecnicaTanqueGnpServiceImpl.class);
	
	@Inject
	ExportarFichaTecnicaTanqueGlpDAO exportarFichaTecnicaTanqueGlpDAO; 
	@Inject
	ExportarFichaTecnicaAccesorioTanqueGlpDAO exportarFichaTecnicaAccesorioTanqueGlpDAO;

	@Override
	public List<ExportarFichaTecnicaTanqueGlpDTO> exportarFichaTecnicaTanqueGlpDTO(FiltroUnidadSupervisada filtro) {
		LOG.info("exportarFichaTecnicaTanqueGlpDTO - inicio");
		List<ExportarFichaTecnicaTanqueGlpDTO> respuesta = null;
		try {
			respuesta = exportarFichaTecnicaTanqueGlpDAO.listar(filtro);
			LOG.info("nro de elementos obtenidos {}", respuesta.size());
		}catch(Exception ex) {
			ex.getStackTrace();
			LOG.error(ex.getMessage());
		}
		LOG.info("exportarFichaTecnicaTanqueGlpDTO - fin");
		return respuesta;
	}

	@Override
	public List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> exportarFichaTecnicaAccesorioTanqueGlpDTO(FiltroUnidadSupervisada filtro) {
		LOG.info("exportarFichaTecnicaAccesorioTanqueGlpDTO - inicio");
		List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> respuesta = null;
		try {
			respuesta = exportarFichaTecnicaAccesorioTanqueGlpDAO.listar(filtro);
			LOG.info("nro de elementos obtenidos {}", respuesta.size());
		}catch(Exception ex) {
			ex.getStackTrace();
			LOG.error(ex.getMessage());
		}
		LOG.info("exportarFichaTecnicaTanqueGlpDTO - fin");
		return respuesta;
	}
}
