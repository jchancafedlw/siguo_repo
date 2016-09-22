/**
* Resumen
* Objeto			: BombaIncendioDAOImpl.java
* Descripción		: Clase BombaIncendioDAOImpl que implementa los métodos para hacer consultas..
* PR de Creación	: OSINE_SFS-598-RSIS24.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.dao.impl;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Query;

import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.mdicommon.domain.ui.BombaFilter;
import gob.osinergmin.siguoweb.dao.BombaIncendioDAO;
import gob.osinergmin.siguoweb.domain.PghBombaIncendio;
import gob.osinergmin.siguoweb.domain.builder.BombaIncendioBuilder;
import gob.osinergmin.siguoweb.service.exception.BombaIncendioException;
import gob.osinergmin.siguoweb.service.impl.BombaIncendioServiceImpl;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;


@Repository
public class BombaIncendioDAOImpl extends BaseDAOImpl implements BombaIncendioDAO {
	
	private static final Logger LOG = LoggerFactory.getLogger(BombaIncendioServiceImpl.class);
	

	@Override
	public void guardar(PghBombaIncendio pghBombaIncendio) throws Exception {
		create(pghBombaIncendio);
	}

	@Override
	public void eliminar(PghBombaIncendio pghBombaIncendio) throws Exception {
		update(pghBombaIncendio);
	}

	@Override
	public void actualizar(PghBombaIncendio pghBombaIncendio) throws Exception {
		update(pghBombaIncendio);
	}

	@Override
	public List<PghBombaIncendio> listarBombas(BombaFilter bombaFilter) throws Exception {
			LOG.info("listar Bombas");
			List<PghBombaIncendio> listaBomba = new ArrayList<PghBombaIncendio>();
			try {
				Query query = getFindQuery(bombaFilter);
				listaBomba = query.getResultList();
			} catch (Exception e) {
				LOG.error("Error en listar Bombas ",e);
				throw new BombaIncendioException(e.getMessage(), e);
			}
			
			return listaBomba;
	}

	private Query getFindQuery(BombaFilter filtro) throws BombaIncendioException{
    	LOG.info("getFindQuery");
        Query query=null;
        try{
			if(filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null && !filtro.getIdUnidadSupervisada().getIdUnidadSupervisada().equals("")){
                query = getEm().createNamedQuery("PghBombaIncendio.findByUnidadSupervisada");
            }
			if(filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
	        	query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada().getIdUnidadSupervisada());
	        }
			
		}catch(Exception e){
			LOG.error("Error getFindQuery: "+e.getMessage());
			throw new BombaIncendioException(e.getMessage(), e);
		}
		return query;
	}

	
	
	
	

}
