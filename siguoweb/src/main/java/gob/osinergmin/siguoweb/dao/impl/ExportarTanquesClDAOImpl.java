package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ExportarPruebaGlpDAO;
import gob.osinergmin.siguoweb.dao.ExportarTanqueClDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarExcelClBuilder;
import gob.osinergmin.siguoweb.domain.builder.ExportarPruebaGlpBuilder;
import gob.osinergmin.siguoweb.dto.ExportarExcelTanquesClDTO;
import gob.osinergmin.siguoweb.dto.ExportarPruebaGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

@Repository("ExportarTanqueClDAO")
@Transactional
public class ExportarTanquesClDAOImpl extends BaseDAOImpl implements ExportarTanqueClDAO {

	private static final Logger LOG = LoggerFactory.getLogger(ExportarTanquesClDAOImpl.class);

	@Override
	public List<ExportarExcelTanquesClDTO> FindTanquesCl(FiltroUnidadSupervisada filtro) {
		List<ExportarExcelTanquesClDTO> listado = null;

		Query query = getFindQuery(filtro);

		LOG.info(query.toString());

		 listado =
				 ExportarExcelClBuilder.toListExportarExcelTanquesClDto(query.getResultList());

		return listado;
	}

	private Query getFindQuery(FiltroUnidadSupervisada filtro) {
		Query query = null;

		try {
			boolean tieneFiltro = filtro.getCodigoOsinerg() != null || filtro.getRegistroHidrocarburos() != null
					|| filtro.getDireccionOperativa() != null || filtro.getRuc() != null
					|| filtro.getNumeroSerie() != null || filtro.getDepartamento() != null
					|| filtro.getProvincia() != null || filtro.getDistrito() != null || filtro.getRazonSocial() != null
					|| filtro.getEstado() != null;

			if (tieneFiltro) {
				LOG.info("Aplicando filtro a ExportarTanquesCL");

				query = getEm().createNamedQuery("ExportarTanquesCL.findByFiltro");

				query.setParameter("codigoOsinergmin",
						filtro.getCodigoOsinerg() != null ? filtro.getCodigoOsinerg() : "%");
				query.setParameter("numeroRegistroHidrocarburo",
						filtro.getRegistroHidrocarburos() != null ? filtro.getRegistroHidrocarburos() : "%");
				query.setParameter("direccionCompleta",
						filtro.getDireccionOperativa() != null ? filtro.getDireccionOperativa() : "%");
				query.setParameter("numeroSerie", filtro.getNumeroSerie() != null ? filtro.getNumeroSerie() : "%");
				query.setParameter("departamento", filtro.getDepartamento() != null ? filtro.getDepartamento() : "%");
				query.setParameter("provincia", filtro.getProvincia() != null ? filtro.getProvincia() : "%");
				query.setParameter("distrito", filtro.getDistrito() != null ? filtro.getDistrito() : "%");
				query.setParameter("razonSocial", filtro.getRazonSocial() != null ? filtro.getRazonSocial() : "%");
				query.setParameter("estadoTanque", filtro.getEstado() != null ? filtro.getEstado() : "%");

				

			} else {
				query = getEm().createNamedQuery("ExportarTanquesCL.findAll");
			}
		} catch (Exception e) {
			LOG.error("Error getFindQuery: " + e.getMessage());
		}
		return query;
	}

}
