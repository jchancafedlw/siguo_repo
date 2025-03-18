/**
* Resumen		
* Objeto			: OrgaActiModuSeccServiceImpl.java
* Descripción		: Clase Service Implement OrgaActiModuSeccServiceImpl
* Fecha de Creación	: 25/07/2016
* PR de Creación	: RSIS 04
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.impl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.persistence.Query;

import gob.osinergmin.siguoweb.domain.PghOrgaActiModuSecc;
import gob.osinergmin.siguoweb.domain.PghResultadoPruebaReprueba;
import gob.osinergmin.siguoweb.domain.PghSeccion;
import gob.osinergmin.siguoweb.domain.PghSolicitudPruebaRepruebaV;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpConsumidorDirecto;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpPlantaEnvasadora;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpUnidadTransporte;
import gob.osinergmin.siguoweb.dto.SeccionDTO;
import gob.osinergmin.siguoweb.util.Constantes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.siguoweb.domain.builder.OrgaActiModuSeccBuilder;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.builderWS.BusquedaUnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.exception.OrgaActiModuSeccException;

@Service("OrgaActiModuSeccService")
public class OrgaActiModuSeccServiceImpl implements OrgaActiModuSeccService {
	private static final Logger LOG = LoggerFactory.getLogger(OrgaActiModuSeccServiceImpl.class);
	@Inject
	private CrudService crud;
	
	@Transactional(readOnly=true)
	public List<OrgaActiModuSeccDTO> listarModulosSeccion(OrgaActiModuSeccFilter filtro) throws OrgaActiModuSeccException {
		LOG.info("inicio listarModulosSeccion");
		List<OrgaActiModuSeccDTO> listaModulosSeccion=null;
		Query query=null;
		try{
			if(filtro.isFlagComponente()){
				query = getFindQueryOrgaActiSecc(filtro);
			} else{
				query = getFindQueryOrgaActiModuSecc(filtro);
			}				
			listaModulosSeccion = OrgaActiModuSeccBuilder.toListOrgaActiModuSeccDto(query.getResultList());
			LOG.info("fin listarModulosSeccion");
		}catch(Exception ex){
			LOG.error("error listarModulosSeccion", ex);
			throw new OrgaActiModuSeccException(ex);
		}
		return listaModulosSeccion;
	}
	
	public List<OrgaActiModuSeccDTO> findOrgaActiModuSecc(OrgaActiModuSeccFilter filtro) throws OrgaActiModuSeccException {
		LOG.info("inicio findOrgaActiModuSecc");
		Query query=null;
		List<OrgaActiModuSeccDTO> listado=null;
        try{
            if(filtro.getIdUnidadOrganica()!=null){
            	listado=listarModulosSeccion(filtro);
            } else {
            	 query = crud.getEm().createNamedQuery("PghOrgaActiModuSecc.findAll");
            	 listado=OrgaActiModuSeccBuilder.toListOrgaActiModuSeccDto(query.getResultList());
            }    
        }catch(Exception e){
            LOG.error("Error getFindQuery: "+e.getMessage());
            throw new OrgaActiModuSeccException(e);
        }
		return listado;		
	}
	
	private Query getFindQueryOrgaActiModuSecc(OrgaActiModuSeccFilter filtro){
		LOG.info("inicio getFindQueryOrgaActiModuSecc");
		String queryString = "";
		StringBuilder jpql = new StringBuilder();
		jpql.append("SELECT DISTINCT new PghOrgaActiModuSecc(oams.idOrgaActiModuSecc, oams.ordenComponente, oams.ordenSeccion, oams.estado, ");
		jpql.append("sec.idSeccion, sec.descripcion, sec.ruta, sec.observaciones, sec.estado, ");
		jpql.append("mo.idModulo, mo.ruta, mo.descripcion, mo.estado, mo.observaciones, ");
		jpql.append("uo.idUnidadOrganica, uo.descripcion, uo.detalle, uo.codDepSiga, uo.sigla, uo.estado, ");
		jpql.append("act.idActividad, act.codigo, act.nombre) ");		
		jpql.append("FROM PghOrgaActiModuSecc oams ");
		jpql.append("INNER JOIN oams.idUnidadOrganica uo ");
		jpql.append("INNER JOIN oams.idActividad act ");
		jpql.append("INNER JOIN oams.idModulo mo ");
		jpql.append("INNER JOIN oams.idSeccion sec ");
		jpql.append("WHERE 1 = 1 AND ");
		jpql.append("oams.estado = '1' AND uo.estado = '1' AND mo.estado = '1' AND sec.estado='1' ");
		if(filtro.getIdUnidadOrganica()!=null){
			jpql.append("AND uo.idUnidadOrganica = :idUnidadOrganica ");
		}
		if(filtro.getIdActividad()!=null){
			jpql.append("AND act.idActividad = :idActividad ");
		}
		if(filtro.getIdModulo()!=null){
			jpql.append("AND mo.idModulo = :idModulo ");
		}
		if(filtro.isFlagComponente()){
			jpql.append("ORDER BY oams.ordenComponente, oams.ordenSeccion ");
		} else {
			jpql.append("ORDER BY oams.ordenSeccion ");	
		}
	    queryString = jpql.toString();	    
	    
	    LOG.info("query getFindQueryOrgaActiModuSecc: " + queryString);
		Query query = crud.getEm().createQuery(queryString);
		if (filtro.getIdUnidadOrganica()!= null) {
    		query.setParameter("idUnidadOrganica", filtro.getIdUnidadOrganica());
    	}	
		if(filtro.getIdActividad()!=null){
			query.setParameter("idActividad", filtro.getIdActividad());
		}
		if(filtro.getIdModulo()!=null){
			query.setParameter("idModulo", filtro.getIdModulo());
		}
		return query;
	}
	
	private Query getFindQueryOrgaActiSecc(OrgaActiModuSeccFilter filtro){
		LOG.info("inicio getFindQueryOrgaActiSecc");
		String queryString = "";
		StringBuilder jpql = new StringBuilder();	
		jpql.append("SELECT DISTINCT new PghOrgaActiModuSecc(oams.ordenComponente, oams.estado, ");
		jpql.append("mo.idModulo, mo.ruta, mo.descripcion, mo.estado, mo.observaciones, ");
		jpql.append("uo.idUnidadOrganica, uo.descripcion, uo.detalle, uo.codDepSiga, uo.sigla, uo.estado, ");
		jpql.append("act.idActividad, act.codigo, act.nombre) ");		
		jpql.append("FROM PghOrgaActiModuSecc oams ");
		jpql.append("INNER JOIN oams.idUnidadOrganica uo ");
		jpql.append("INNER JOIN oams.idActividad act ");
		jpql.append("INNER JOIN oams.idModulo mo ");
		jpql.append("WHERE 1 = 1 AND ");
		jpql.append("oams.estado = '1' AND uo.estado = '1' AND mo.estado = '1' ");

		if(filtro.getIdUnidadOrganica()!=null){
			jpql.append("AND uo.idUnidadOrganica = :idUnidadOrganica ");
		}
		if(filtro.getIdActividad()!=null){
			jpql.append("AND act.idActividad = :idActividad ");
		}
		if(filtro.getIdModulo()!=null){
			jpql.append("AND mo.idModulo = :idModulo ");
		}
		jpql.append("ORDER BY oams.ordenComponente ");	
	    queryString = jpql.toString();	    
	    
	    LOG.info("query getFindQueryOrgaActiSecc: " + queryString);
		Query query = crud.getEm().createQuery(queryString);
		if (filtro.getIdUnidadOrganica()!= null) {
    		query.setParameter("idUnidadOrganica", filtro.getIdUnidadOrganica());
    	}
		if(filtro.getIdActividad()!=null){
			query.setParameter("idActividad", filtro.getIdActividad());
		}
		if(filtro.getIdModulo()!=null){
			query.setParameter("idModulo", filtro.getIdModulo());
		}
		return query;
	}
	
	// REQF-007 - BITMINDS - Inicio
	@Transactional(readOnly=true)
	public List<OrgaActiModuSeccDTO> getByIdSeccion(SeccionDTO seccionDto) {
		List<OrgaActiModuSeccDTO> orgaActiModuSeccDtoLst = null;
		try {
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("idSeccion", seccionDto.getIdSeccion());
			parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
			List<PghOrgaActiModuSecc> pghOrgaActiModuSeccLst = crud.findByNamedQuery("PghOrgaActiModuSecc.findByIdSeccion", parameters);
			orgaActiModuSeccDtoLst = OrgaActiModuSeccBuilder.toListOrgaActiModuSeccDto(pghOrgaActiModuSeccLst);
		} catch (Exception ex) {
			LOG.error("Error OrgaActiModuSeccServiceImpl - getByIdSeccion: " + ex.getMessage());
		}
		return orgaActiModuSeccDtoLst;
	}
	// REQF-007 - BITMINDS - Fin
	
	@Transactional(readOnly=true)
	public List<BusquedaUnidadSupervisadaViewDTO> getByIdCodigoOsi(Long idUnidadSupervisadaGLP,Long cod) {
		List<BusquedaUnidadSupervisadaViewDTO> lista = null;
		try {
			List<PghTanqueGlpPlantaEnvasadora> pghTanqueGlpPlantaEnvasadora = null;
			List<PghTanqueGlpUnidadTransporte> pghTanqueGlpUnidadTransporte = null;
			List<PghTanqueGlpConsumidorDirecto> pghTanqueGlpConsumidorDirecto = null;

			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("idUnidadSupervisada", idUnidadSupervisadaGLP);

			if(cod == 52) {
				pghTanqueGlpPlantaEnvasadora = crud.findByNamedQuery("PghTanqueGlpPlantaEnvasadora.findByIdUniSup", parameters);
				lista = BusquedaUnidadSupervisadaWSBuilder.listTanqueGlpPlantaEnvasadoraDTOFilter(pghTanqueGlpPlantaEnvasadora);
			}
			
			if(cod == 53) {
				pghTanqueGlpUnidadTransporte = crud.findByNamedQuery("PghTanqueGlpUnidadTransporte.findByIdUniSup", parameters);
				lista = BusquedaUnidadSupervisadaWSBuilder.listaTanqueGlpUnidadTransporteDTOFilter(pghTanqueGlpUnidadTransporte);
			}
			
			if(cod == 37 || cod == 17) {
				pghTanqueGlpConsumidorDirecto = crud.findByNamedQuery("PghTanqueGlpConsumidorDirecto.findByIdUniSup", parameters);
				lista = BusquedaUnidadSupervisadaWSBuilder.listaTanqueGlpConsumidorDirectoDTOFilter(pghTanqueGlpConsumidorDirecto);
			}
			
		} catch (Exception ex) {
			LOG.error("Error OrgaActiModuSeccServiceImpl - getByIdSeccion: " + ex.getMessage());
		}
		return lista;
	}
}
