package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.QueryParameter;
import gob.osinergmin.siguoweb.domain.PghUbigeoZonaGeografica;
import gob.osinergmin.siguoweb.domain.PghZonaGeografica;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.UbigeoZonaGeograficaDTO;
import gob.osinergmin.siguoweb.dto.ZonaGeograficaDTO;
import gob.osinergmin.siguoweb.enums.ListZonaGeograficaSortFieldEnum;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.ZonaGeograficaService;
import gob.osinergmin.siguoweb.service.common.CrudService;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("zonaService")
@Transactional(rollbackFor = Exception.class)
public class ZonaGeograficaServiceImpl implements ZonaGeograficaService{

	@Inject
	private CrudService crud;
	
	@Override
	public List<GenericBeanDTO> listarZonasGeograficasBean(String nombreZonaGeografica, String estadoZonaGeografica) throws Exception{
		List<GenericBeanDTO> zonasGeograficas = new ArrayList<GenericBeanDTO>();
		
		if(estadoZonaGeografica != null && estadoZonaGeografica.equals(Constantes.ESTADO_TODOS)){
			estadoZonaGeografica = null;
		}
		
		List<PghZonaGeografica> results = (List<PghZonaGeografica>)crud.findByNamedQuery(PghZonaGeografica.FIND_BY_NAME_AND_ESTADO,
				QueryParameter.with("nombreZonaGeografica", nombreZonaGeografica)
	    		.and("estadoZonaGeografica", estadoZonaGeografica)
	    		.parameters(), 
				null, null, ListZonaGeograficaSortFieldEnum.NOMBRE_ZONA_GEOGRAFICA.getSortField(), null);
		
		if(results != null && results.size() > 0){
			for(PghZonaGeografica zonaGeografica : results){
				zonasGeograficas.add(zonaGeografica.getGenericBeanDTO());
			}
		}
		return zonasGeograficas;  
	}
	
	@Override
	public List<UbigeoZonaGeograficaDTO> listarUbigeosZonaGeografica(Long idZonaGeografica, String estadoUbigeoZonaGeografica) throws Exception{
		List<UbigeoZonaGeograficaDTO> ubigeos = new ArrayList<UbigeoZonaGeograficaDTO>();
		
		if(estadoUbigeoZonaGeografica != null && estadoUbigeoZonaGeografica.equals(Constantes.ESTADO_TODOS)){
			estadoUbigeoZonaGeografica = null;
		}
		
		List<PghUbigeoZonaGeografica> results = (List<PghUbigeoZonaGeografica>)crud.findByNamedQuery(PghUbigeoZonaGeografica.GET_ALL_BY_ZONA_GEOGRAFICA,
				QueryParameter.with("idZonaGeografica", idZonaGeografica)
	    		.and("estadoUbigeoZonaGeografica", estadoUbigeoZonaGeografica)
	    		.parameters(), 
				null, null, null, null);
		
		if(results != null && results.size() > 0){
			for(PghUbigeoZonaGeografica ubigeoZonaGeografica : results){
				ubigeos.add(ubigeoZonaGeografica.getUbigeoZonaGeograficaDTO());
			}
		}
		return ubigeos;  
	}

	@Override
	public ZonaGeograficaDTO registrarZonaGeografica(ZonaGeograficaDTO zonaGeograficaDTO) throws Exception {
		if(this.existeZonaGeografica(zonaGeograficaDTO)){
    		throw new BusinessException("El nombre ingresado para la Zona Geogr\u00e1fica ya existe");
    	}
		PghZonaGeografica zonaGeografica = null;
    	if(zonaGeograficaDTO.getAnular() == null || !zonaGeograficaDTO.getAnular().booleanValue()){
	        if(zonaGeograficaDTO.getIdZonaGeografica() == null){
	        	zonaGeografica = new PghZonaGeografica(zonaGeograficaDTO);
	        	zonaGeografica = crud.create(zonaGeografica);
	        }else{
	        	zonaGeografica = crud.find(zonaGeograficaDTO.getIdZonaGeografica(), PghZonaGeografica.class);
	        	zonaGeografica.setUpdateData(zonaGeograficaDTO, PghZonaGeografica.MODIFICAR_ZONA_GEOGRAFICA);
	        	crud.update(zonaGeografica);
	        }
	        this.registrarUbigeosZonaGeografica(zonaGeografica.getIdZonaGeografica(), zonaGeograficaDTO.getUbigeos(), zonaGeograficaDTO.getUsuario(), zonaGeograficaDTO.getTerminal());
    	}else{
    		zonaGeografica = crud.find(zonaGeograficaDTO.getIdZonaGeografica(), PghZonaGeografica.class);    		
    		if(zonaGeografica.getEstadoZonaGeografica().equals(Constantes.ESTADO_INACTIVO)){
        		throw new BusinessException("La Zona Geogr\u00e1fica no puede ser anulada pues ya se encuentra en dicha situaci\u00f3n");
        	}
    		zonaGeografica.setUpdateData(zonaGeograficaDTO, PghZonaGeografica.ANULAR_ZONA_GEOGRAFICA);
        	crud.update(zonaGeografica);
    	}
    	return zonaGeografica.getZonaGeograficaDTO();
	}

	private boolean existeZonaGeografica(ZonaGeograficaDTO zonaGeograficaDTO) {
		boolean existe =  false;
		List<PghZonaGeografica> results = (List<PghZonaGeografica>)crud.findByNamedQuery(PghZonaGeografica.FIND_BY_NAME, 
        		QueryParameter.with("nombreZonaGeografica", zonaGeograficaDTO.getNombreZonaGeografica()).parameters(), 
        		null, null, null, null);
		if(results != null && results.size() > 0){
    		if(zonaGeograficaDTO.getIdZonaGeografica() == null){
    			existe = true;
    		}else{
    			if(results.size() > 1){
    				existe = true;
    			}else{
    				if(!results.get(0).getIdZonaGeografica().equals(zonaGeograficaDTO.getIdZonaGeografica())){
    					existe = true;
    				}
    			}
    		}
    	}
		return existe;
	}
	
	private void registrarUbigeosZonaGeografica(Long idZonaGeografica, List<UbigeoZonaGeograficaDTO> listUbigeoZonaGeograficaDTO, String usuario, String terminal) throws Exception {
		PghUbigeoZonaGeografica pghUbigeoZonaGeografica = null;
		if(listUbigeoZonaGeograficaDTO != null){
			//para obtener el listado actual de ubigeos de la zona geográfica
			List<UbigeoZonaGeograficaDTO> listUbigeoZonaGeograficaActualDTO = this.listarUbigeosZonaGeografica(idZonaGeografica, Constantes.ESTADO_ACTIVO);
			//para borrar los ítems ya registrados pero no incluidos en la actual transacción
			listUbigeoZonaGeograficaActualDTO.removeAll(listUbigeoZonaGeograficaDTO);
			for(UbigeoZonaGeograficaDTO ubigeoZonaGeograficaDTO : listUbigeoZonaGeograficaActualDTO){
				pghUbigeoZonaGeografica = crud.find(ubigeoZonaGeograficaDTO.getIdUbigeoZonaGeografica(), PghUbigeoZonaGeografica.class);
				crud.delete(pghUbigeoZonaGeografica);
			}
			for(UbigeoZonaGeograficaDTO ubigeoZonaGeograficaDTO : listUbigeoZonaGeograficaDTO){
				ubigeoZonaGeograficaDTO.setIdZonaGeografica(idZonaGeografica);
				if(this.existeUbigeoZonaGeografica(ubigeoZonaGeograficaDTO)){
		    		throw new BusinessException("El Ubigeo ya ha sido registrado para la Zona Geogr\u00e1fica");
		    	}
				ubigeoZonaGeograficaDTO.setUsuario(usuario);
				ubigeoZonaGeograficaDTO.setTerminal(terminal);
				if(ubigeoZonaGeograficaDTO.getIdUbigeoZonaGeografica() == null){
					pghUbigeoZonaGeografica = new PghUbigeoZonaGeografica(ubigeoZonaGeograficaDTO);
					crud.create(pghUbigeoZonaGeografica);
				}else{
					pghUbigeoZonaGeografica = crud.find(ubigeoZonaGeograficaDTO.getIdUbigeoZonaGeografica(), PghUbigeoZonaGeografica.class);
					pghUbigeoZonaGeografica.setUpdateData(ubigeoZonaGeograficaDTO, PghUbigeoZonaGeografica.MODIFICAR_UBIGEO_ZONA_GEOGRAFICA);
		        	crud.update(pghUbigeoZonaGeografica);
				}
			}
		}
	}
	
	private boolean existeUbigeoZonaGeografica(UbigeoZonaGeograficaDTO ubigeoZonaGeograficaDTO) {
		boolean existe =  false;
		List<PghUbigeoZonaGeografica> results = (List<PghUbigeoZonaGeografica>)crud.findByNamedQuery(PghUbigeoZonaGeografica.FIND_BY_UK, 
        		QueryParameter.with("idZonaGeografica", ubigeoZonaGeograficaDTO.getIdZonaGeografica())
        		.and("idDepartamento", ubigeoZonaGeograficaDTO.getIdDepartamento())
        		.and("idProvincia", ubigeoZonaGeograficaDTO.getIdProvincia())
        		.and("idDistrito", ubigeoZonaGeograficaDTO.getIdDistrito())
        		.parameters(), 
        		null, null, null, null);
		if(results != null && results.size() > 0){
    		if(ubigeoZonaGeograficaDTO.getIdUbigeoZonaGeografica() == null){
    			existe = true;
    		}else{
    			if(results.size() > 1){
    				existe = true;
    			}else{
    				if(!results.get(0).getIdUbigeoZonaGeografica().equals(ubigeoZonaGeograficaDTO.getIdUbigeoZonaGeografica())){
    					existe = true;
    				}
    			}
    		}
    	}
		return existe;
	}

	@Override
	public ZonaGeograficaDTO obtenerZonaGeografica(Long idZonaGeografica, Boolean sinDatosAdicionales) throws Exception {
		ZonaGeograficaDTO zonaGeograficaDTO = null;
		if(sinDatosAdicionales){
			zonaGeograficaDTO = this.obtenerZonaGeograficaSinDatosAdicionales(idZonaGeografica);
		}else{
			zonaGeograficaDTO = this.obtenerZonaGeografica(idZonaGeografica);
		}
    	return zonaGeograficaDTO;
	}
	
	public ZonaGeograficaDTO obtenerZonaGeograficaSinDatosAdicionales(Long idZonaGeografica) throws Exception {
		ZonaGeograficaDTO zonaGeograficaDTO = null;
        if(idZonaGeografica != null){
        	PghZonaGeografica zonaGeografica = crud.find(idZonaGeografica, PghZonaGeografica.class);
        	zonaGeograficaDTO = zonaGeografica.getZonaGeograficaDTO();
        }
    	return zonaGeograficaDTO;
	}
	
	public ZonaGeograficaDTO obtenerZonaGeografica(Long idZonaGeografica) throws Exception {
		ZonaGeograficaDTO zonaGeograficaDTO = null;
        if(idZonaGeografica != null){
        	PghZonaGeografica zonaGeografica = crud.find(idZonaGeografica, PghZonaGeografica.class);
        	if(zonaGeografica != null){
        		zonaGeograficaDTO = zonaGeografica.getZonaGeograficaDTO();
        		zonaGeograficaDTO.setUbigeos(this.listarUbigeosZonaGeografica(idZonaGeografica, Constantes.ESTADO_ACTIVO));
        	}
        }
    	return zonaGeograficaDTO;
	}
	
}
