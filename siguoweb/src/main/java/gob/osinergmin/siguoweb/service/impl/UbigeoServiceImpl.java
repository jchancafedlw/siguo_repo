package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.QueryParameter;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.DepartamentoDTO;
import gob.osinergmin.mdicommon.domain.dto.DistritoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProvinciaDTO;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerDistritosInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerProvinciasInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerDepartamentosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerDistritosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerProvinciasOutRO;
import gob.osinergmin.mdicommon.domain.ui.UbigeoFilter;
import gob.osinergmin.mdicommon.remote.UbigeoEndpoint;
import gob.osinergmin.siguoweb.domain.MdiUbigeo;
import gob.osinergmin.siguoweb.domain.builder.UbigeoBuilder;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.enums.ListUbigeoSortFieldEnum;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.builderWS.UbigeoWSBuilder;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("UbigeoService")
@Transactional(rollbackFor = Exception.class)
public class UbigeoServiceImpl implements UbigeoService {
	/* OSINE_SFS-598 - RSIS 09 - Inicio */
	private static final Logger log = LoggerFactory.getLogger(UbigeoServiceImpl.class);
	@Inject	
	private CrudService crudService;
	/* OSINE_SFS-598 - RSIS 09 - Fin */
	@Inject	
	private gob.osinergmin.siguoweb.service.common.CrudService crud;
	
	@Inject
	private UbigeoEndpoint ubigeoEndpoint;

	public List<DepartamentoViewDTO> obtenerDepartamentos() {

		List<DepartamentoViewDTO> listaDepartamentoDTO = new ArrayList<DepartamentoViewDTO>();
		ObtenerDepartamentosOutRO response = ubigeoEndpoint
				.obtenerDepartamentos();

		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			List<DepartamentoDTO> listaDepartamento = response
					.getListaDepartamentos();
			listaDepartamentoDTO = UbigeoWSBuilder
					.listaDepartamentoViewDTO(listaDepartamento);
		}
		return listaDepartamentoDTO;
	}

	@Override
	public List<ProvinciaViewDTO> obtenerProvincias(String idDepartamento) {

		List<ProvinciaViewDTO> listaProvinciaDTO = new ArrayList<ProvinciaViewDTO>();

		ObtenerProvinciasInRO peticion = new ObtenerProvinciasInRO();
		peticion.setIdDepartamento(idDepartamento);

		ObtenerProvinciasOutRO response = ubigeoEndpoint
				.obtenerProvincias(peticion);

		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			List<ProvinciaDTO> listaProvincia = response.getListaProvincias();
			listaProvinciaDTO = UbigeoWSBuilder
					.listaProvinciaViewDTO(listaProvincia);
		}
		return listaProvinciaDTO;
	}

	@Override
	public List<DistritoViewDTO> obtenerDistritos(String idDepartamento,
			String idProvincia) {

		List<DistritoViewDTO> listaDistritoDTO = new ArrayList<DistritoViewDTO>();

		ObtenerDistritosInRO peticion = new ObtenerDistritosInRO();
		peticion.setIdProvincia(idProvincia);
		peticion.setIdDepartamento(idDepartamento);

		ObtenerDistritosOutRO response = ubigeoEndpoint
				.obtenerDistritos(peticion);

		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			List<DistritoDTO> listaDistrito = response.getListaDistritos();
			listaDistritoDTO = UbigeoWSBuilder
					.listaDistritoViewDTO(listaDistrito);
		}
		return listaDistritoDTO;
	}
	
	/* OSINE_SFS-598 - RSIS 09 - Inicio */
	@Override
	@Transactional(readOnly=true)
	public List<UbigeoDTO> findByIdUbigeoPK(UbigeoFilter filtro) {
		log.info("inicio findByIdUbigeoPK");
		Query query=null;
		List<UbigeoDTO> listado=null;
        try{
        	if(filtro.getIdDepartamento()!=null && filtro.getIdProvincia()!=null && filtro.getIdDistrito()!=null){
        		query = crudService.getEm().createNamedQuery("MdiUbigeo.findByIdUbigeoPK");
        	}
            
        	if(filtro.getIdDepartamento()!=null && filtro.getIdProvincia()!=null && filtro.getIdDistrito()!=null){
    			query.setParameter("idDepartamento", filtro.getIdDepartamento());
    			query.setParameter("idProvincia", filtro.getIdProvincia());
    			query.setParameter("idDistrito", filtro.getIdDistrito());
    		}             
            
            listado = UbigeoBuilder.toListUbigeoDto(query.getResultList());
        } catch(Exception e){
            log.error("Error findByIdUbigeoPK: " + e);
        }
		return listado;
	}
	/* OSINE_SFS-598 - RSIS 09 - Inicio */
	
	@Override
    public List<GenericBeanDTO> listarDepartamentosBean(String estadoUbigeo) throws Exception{
    	List<GenericBeanDTO> ubigeos = new ArrayList<GenericBeanDTO>();

    	if(estadoUbigeo != null && estadoUbigeo.equals(Constantes.ESTADO_TODOS)){
    		estadoUbigeo = null;
    	}
    	
    	List<MdiUbigeo> results = (List<MdiUbigeo>)crud.findByNamedQuery(MdiUbigeo.GET_DEPARTAMENTOS,
    			QueryParameter.with("estado", estadoUbigeo).parameters(), 
    			null, null, ListUbigeoSortFieldEnum.NOMBRE_UBIGEO.getSortField(), null);
    	
    	if(results != null && results.size() > 0){
    		for(MdiUbigeo ubigeo : results){
    			ubigeos.add(ubigeo.getGenericBeanDTO());
    		}
    	}
    	
    	return ubigeos;
    }
    
    @Override
    public List<GenericBeanDTO> listarProvinciasBean(String codigoDepartamentoUbigeo, String estadoUbigeo) throws Exception{
    	List<GenericBeanDTO> ubigeos = new ArrayList<GenericBeanDTO>();

    	if(estadoUbigeo != null && estadoUbigeo.equals(Constantes.ESTADO_TODOS)){
    		estadoUbigeo = null;
    	}
    	
    	if(codigoDepartamentoUbigeo != null && codigoDepartamentoUbigeo.length() == 6){
    		List<MdiUbigeo> results = (List<MdiUbigeo>)crud.findByNamedQuery(MdiUbigeo.GET_PROVINCIAS_BY_DEPARTAMENTO,
        			QueryParameter.with("idDepartamento", codigoDepartamentoUbigeo.substring(0, 2))
            		.and("estado", estadoUbigeo)
            		.parameters(), 
        			null, null, ListUbigeoSortFieldEnum.NOMBRE_UBIGEO.getSortField(), null);
        	
        	if(results != null && results.size() > 0){
        		for(MdiUbigeo ubigeo : results){
        			ubigeos.add(ubigeo.getGenericBeanDTO());
        		}
        	}
    	}

    	return ubigeos;
    }
    
    @Override
    public List<GenericBeanDTO> listarDistritosBean(String codigoProvinciaUbigeo, String estadoUbigeo) throws Exception{
    	List<GenericBeanDTO> ubigeos = new ArrayList<GenericBeanDTO>();

    	if(estadoUbigeo != null && estadoUbigeo.equals(Constantes.ESTADO_TODOS)){
    		estadoUbigeo = null;
    	}
    	
    	if(codigoProvinciaUbigeo != null && codigoProvinciaUbigeo.length() == 6){
    		List<MdiUbigeo> results = (List<MdiUbigeo>)crud.findByNamedQuery(MdiUbigeo.GET_DISTRITOS_BY_PROVINCIA,
        			QueryParameter.with("idDepartamento", codigoProvinciaUbigeo.substring(0, 2))
        			.and("idProvincia", codigoProvinciaUbigeo.substring(2, 4))
            		.and("estado", estadoUbigeo)
            		.parameters(), 
        			null, null, ListUbigeoSortFieldEnum.NOMBRE_UBIGEO.getSortField(), null);
        	
        	if(results != null && results.size() > 0){
        		for(MdiUbigeo ubigeo : results){
        			ubigeos.add(ubigeo.getGenericBeanDTO());
        		}
        	}
    	}

    	return ubigeos;
    }
    
}
