package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.AspersorDTO;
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
import gob.osinergmin.siguoweb.domain.builder.UbigeoBuilder;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.builderWS.UbigeoWSBuilder;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("UbigeoService")
public class UbigeoServiceImpl implements UbigeoService {
	/* OSINE_SFS-598 - RSIS 09 - Inicio */
	private static final Logger log = LoggerFactory.getLogger(UbigeoServiceImpl.class);
	@Inject	
	private CrudService crudService;
	/* OSINE_SFS-598 - RSIS 09 - Fin */
	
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
}
