package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.QueryParameter;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.mdicommon.domain.ui.UbigeoFilter;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.MdiUbigeo;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghAlertaNivelExistenciaCombustible;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghCompartimientoHermTemp;
import gob.osinergmin.siguoweb.domain.PghCompartimientoTemp;
import gob.osinergmin.siguoweb.domain.PghDestinatarioAlertaNivelExistenciaCombustible;
import gob.osinergmin.siguoweb.domain.PghNivelExistenciaCombustible;
import gob.osinergmin.siguoweb.domain.PghZonaGeografica;
import gob.osinergmin.siguoweb.dto.AlertaNivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DestinatarioAlertaNivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.NivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.ProductoUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.dto.ZonaGeograficaDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroNivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.enums.ListUbigeoSortFieldEnum;
import gob.osinergmin.siguoweb.enums.ListUnidadSupervisadaSortFieldEnum;
import gob.osinergmin.siguoweb.enums.ListZonaGeograficaSortFieldEnum;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.NivelExistenciaCombustibleService;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.ZonaGeograficaService;
import gob.osinergmin.siguoweb.service.common.CrudService;
import gob.osinergmin.siguoweb.util.Constantes;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("nivelExistenciaCombustibleService")
@Transactional(rollbackFor = Exception.class)
public class NivelExistenciaCombustibleServiceImpl implements NivelExistenciaCombustibleService{

	@Inject
	private CrudService crud;
	@Inject
	private UbigeoService ubigeoService;
	@Inject
	private ZonaGeograficaService zonaGeograficaService;
	@Inject
	private ProductoService productoService;
	
	private static final Integer TAMANIO_PAGINA_QUERY_EXCEL = new Integer(1000);
	
	@Override
	public Long getCantidadNivelesExistenciaCombustibles(FiltroNivelExistenciaCombustibleDTO filtroNivelExistenciaCombustibleDTO) throws Exception {
		Long count = (Long)(crud.findByNamedQuery(PghNivelExistenciaCombustible.GET_COUNT_RECORDS_BY_PARAMETERS,
				QueryParameter.with("idTipoNivelExistenciaCombustibleMaestro", filtroNivelExistenciaCombustibleDTO.getIdTipoNivelExistenciaCombustibleMaestro())
				.and("idDepartamento", filtroNivelExistenciaCombustibleDTO.getIdDepartamento())
				.and("idProvincia", filtroNivelExistenciaCombustibleDTO.getIdProvincia())
				.and("idDistrito", filtroNivelExistenciaCombustibleDTO.getIdDistrito())
				.and("idZonaGeografica", filtroNivelExistenciaCombustibleDTO.getIdZonaGeografica())
				.and("idUnidadSupervisada", filtroNivelExistenciaCombustibleDTO.getIdUnidadSupervisada())
    			.and("idProducto", filtroNivelExistenciaCombustibleDTO.getIdProducto())
    			.and("idCompartimiento", filtroNivelExistenciaCombustibleDTO.getIdCompartimiento())
    			.and("idTipoUmbralAlertasNivelExistenciaCombustibleMaestro", filtroNivelExistenciaCombustibleDTO.getIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro())
    			.and("estadoNivelExistenciaCombustible", filtroNivelExistenciaCombustibleDTO.getEstadoNivelExistenciaCombustible())
        		.parameters(), 
    			null, null, null, null).get(0));
    	
    	return count;
	}
	
	@SuppressWarnings("unchecked")
	@Override
    public List<GenericBeanDTO> listarEntidadesBean(String nombreEntidad, String tipoNivelExistencia, String estadoEntidad) throws Exception{
    	List<GenericBeanDTO> entidades = new ArrayList<GenericBeanDTO>();
    	
    	if(estadoEntidad != null && estadoEntidad.equals(Constantes.ESTADO_TODOS)){
    		estadoEntidad = null;
    	}
    	if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO)){
    		List<MdiUbigeo> results = (List<MdiUbigeo>)crud.findByNamedQuery(MdiUbigeo.FIND_BY_NAME_DEPARTAMENTO,
        			QueryParameter.with("nombreUbigeo", nombreEntidad)
            		.and("estadoUbigeo", estadoEntidad)
            		.parameters(), 
        			null, null, ListUbigeoSortFieldEnum.NOMBRE_UBIGEO.getSortField(), null);
        	
        	if(results != null && results.size() > 0){
        		for(MdiUbigeo ubigeo : results){
        			entidades.add(ubigeo.getGenericBeanDTO());
        		}
        	}
    	}else if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA)){
    		List<MdiUbigeo> results = (List<MdiUbigeo>)crud.findByNamedQuery(MdiUbigeo.FIND_BY_NAME_PROVINCIA,
        			QueryParameter.with("nombreUbigeo", nombreEntidad)
            		.and("estadoUbigeo", estadoEntidad)
            		.parameters(), 
        			null, null, ListUbigeoSortFieldEnum.NOMBRE_UBIGEO.getSortField(), null);
        	
        	if(results != null && results.size() > 0){
        		UbigeoFilter filtro = new UbigeoFilter();
        		for(MdiUbigeo ubigeo : results){
        			GenericBeanDTO departamentoProvincia = new GenericBeanDTO();
        			filtro.setIdDepartamento(ubigeo.getMdiUbigeoPK().getIdDepartamento());
        			filtro.setIdProvincia("00");
        			filtro.setIdDistrito("00");
        			List<UbigeoDTO> listUbigeo= ubigeoService.findByIdUbigeoPK(filtro);
        			departamentoProvincia.setLabel(listUbigeo.get(0).getNombre() + " " + ubigeo.getNombre());
        			departamentoProvincia.setValue(ubigeo.getGenericBeanDTO().getValue());
        			entidades.add(departamentoProvincia);
        		}
        	}
    	}else if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO)){
    		List<MdiUbigeo> results = (List<MdiUbigeo>)crud.findByNamedQuery(MdiUbigeo.FIND_BY_NAME_DISTRITO,
        			QueryParameter.with("nombreUbigeo", nombreEntidad)
            		.and("estadoUbigeo", estadoEntidad)
            		.parameters(), 
        			null, null, ListUbigeoSortFieldEnum.NOMBRE_UBIGEO.getSortField(), null);
        	
        	if(results != null && results.size() > 0){
        		for(MdiUbigeo ubigeo : results){
        			UbigeoFilter filtro = new UbigeoFilter();
        			GenericBeanDTO departamentoProvincia = new GenericBeanDTO();
        			filtro.setIdDepartamento(ubigeo.getMdiUbigeoPK().getIdDepartamento());
        			filtro.setIdProvincia("00");
        			filtro.setIdDistrito("00");
        			List<UbigeoDTO> listUbigeoDepartamento= ubigeoService.findByIdUbigeoPK(filtro);
        			filtro.setIdDepartamento(ubigeo.getMdiUbigeoPK().getIdDepartamento());
        			filtro.setIdProvincia(ubigeo.getMdiUbigeoPK().getIdProvincia());
        			filtro.setIdDistrito("00");
        			List<UbigeoDTO> listUbigeoProvincia= ubigeoService.findByIdUbigeoPK(filtro);
        			departamentoProvincia.setLabel(listUbigeoDepartamento.get(0).getNombre() + " " + listUbigeoProvincia.get(0).getNombre() + " "  + ubigeo.getNombre());
        			departamentoProvincia.setValue(ubigeo.getGenericBeanDTO().getValue());
        			entidades.add(departamentoProvincia);
        		}
        	}
    	}else if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA)){
    		List<PghZonaGeografica> results = (List<PghZonaGeografica>)crud.findByNamedQuery(PghZonaGeografica.FIND_BY_NAME_AND_ESTADO,
        			QueryParameter.with("nombreZonaGeografica", nombreEntidad)
            		.and("estadoZonaGeografica", estadoEntidad)
            		.parameters(), 
        			null, null, ListZonaGeograficaSortFieldEnum.NOMBRE_ZONA_GEOGRAFICA.getSortField(), null);
        	
        	if(results != null && results.size() > 0){
        		for(PghZonaGeografica zonaGeografica : results){
        			entidades.add(zonaGeografica.getGenericBeanDTO());
        		}
        	}
    	}else if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP) || tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO)){
    		List<MdiUnidadSupervisada> results = (List<MdiUnidadSupervisada>)crud.findByNamedQuery(MdiUnidadSupervisada.FIND_BY_NAME_AND_CODIGO,
        			QueryParameter.with("nombreUnidadSupervisada", nombreEntidad)
            		.and("estadoUnidadSupervisada", estadoEntidad)
            		.parameters(), 
        			null, null, ListUnidadSupervisadaSortFieldEnum.NOMBRE_UNIDAD_SUPERVISADA.getSortField(), null);
        	
        	if(results != null && results.size() > 0){
        		for(MdiUnidadSupervisada unidadSupervisada : results){
        			entidades.add(unidadSupervisada.getGenericBeanDTO());
        		}
        	}
    	}else{
    		
    	}
    	return entidades;
    }
    
	@SuppressWarnings("unchecked")
	@Override
	public List<GenericBeanDTO> listarProductosUnidadSupervisadaBean(Long idUnidadSupervisada, boolean soloActivos) throws Exception{
    	List<GenericBeanDTO> productos = new ArrayList<GenericBeanDTO>();
    	if(idUnidadSupervisada != null){
    		List<MdiProducto> results = null;
    		if(soloActivos){
	    		results = (List<MdiProducto>)crud.findByNamedQuery(MdiProducto.GET_ACTIVE_BY_UNIDAD_SUPERVISADA,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada).parameters(), 
	        			null, null, null, null);
    		}else{
    			results = (List<MdiProducto>)crud.findByNamedQuery(MdiProducto.GET_ALL_BY_UNIDAD_SUPERVISADA,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada).parameters(), 
	        			null, null, null, null);
    		}
        	if(results != null && results.size() > 0){
        		for(MdiProducto mdiProducto : results){
        			productos.add(mdiProducto.getGenericBeanDTO());
        		}
        	}
    	}
    	return productos;
    }
	
	@SuppressWarnings("unchecked")
	@Override
	public List<GenericBeanDTO> listarProductosUnidadSupervisadaBean(Long idUnidadSupervisada, String nombreProducto, boolean soloActivos) throws Exception{
    	List<GenericBeanDTO> productos = new ArrayList<GenericBeanDTO>();
    	List<MdiProducto> results = null;
    	if(idUnidadSupervisada != null){
    		if(soloActivos){
	    		results = (List<MdiProducto>)crud.findByNamedQuery(MdiProducto.GET_ACTIVE_BY_NAME_AND_UNIDAD_SUPERVISADA,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("nombreProducto", nombreProducto)
	        			.parameters(),
	        			null, null, null, null);
    		}else{
    			results = (List<MdiProducto>)crud.findByNamedQuery(MdiProducto.GET_ALL_BY_NAME_AND_UNIDAD_SUPERVISADA,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada) 
	        			.and("nombreProducto", nombreProducto)
	        			.parameters(),
	        			null, null, null, null);
    		}
    	}else{
    		String estadoProducto = null;
    		if(soloActivos){
    			estadoProducto = Constantes.ESTADO_ACTIVO;
    		}
    		results = (List<MdiProducto>)crud.findByNamedQuery(MdiProducto.GET_ALL_BY_NAME_AND_STATE,
        			QueryParameter.with("nombreProducto", nombreProducto)
        			.and("estado", estadoProducto)
        			.parameters(),
        			null, null, null, null);
    		
    	}
    	if(results != null && results.size() > 0){
    		for(MdiProducto mdiProducto : results){
    			productos.add(mdiProducto.getGenericBeanDTO());
    		}
    	}
    	return productos;
    }
	
	public List<ProductoUnidadSupervisadaDTO> listarProductoUnidadSupervisada(Long idUnidadSupervisada, Long idProducto) throws Exception{
    	List<ProductoUnidadSupervisadaDTO>  productosUnidadSupervisada = (List<ProductoUnidadSupervisadaDTO>)crud.findByNamedQuery(PghCompartimiento.FIND_UNIDAD_SUPERVISADA_AND_PRODUCTO,
		    	QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
				.and("idProducto", idProducto)
				.parameters(), 
				null, null, null, null);
    	return productosUnidadSupervisada;
    }
	
	@SuppressWarnings("unchecked")
	@Override
	public List<GenericBeanDTO> listarCompartimientosUnidadSupervisadaProductoBean(Long idUnidadSupervisada, Long idProducto, boolean soloActivos) throws Exception{
    	List<GenericBeanDTO> compartimientos = new ArrayList<GenericBeanDTO>();
    	if(idUnidadSupervisada != null && idProducto != null){
    		List<PghCompartimiento> results = null;
    		if(soloActivos){
	    		results = (List<PghCompartimiento>)crud.findByNamedQuery(PghCompartimiento.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.parameters(), 
	        			null, null, null, null);
    		}else{
    			results = (List<PghCompartimiento>)crud.findByNamedQuery(PghCompartimiento.GET_ALL_BY_UNIDAD_SUPERVISADA_PRODUCTO,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.parameters(), 
	        			null, null, null, null);
    		}
        	if(results != null && results.size() > 0){
        		for(PghCompartimiento pghCompartimiento : results){
        			compartimientos.add(pghCompartimiento.getGenericBeanDTO());
        		}
        	}
    	}
    	return compartimientos;
    }
	
	@SuppressWarnings("unchecked")
	@Override
	public List<GenericBeanDTO> listarCompartimientosUnidadSupervisadaProductoBean2(Long idUnidadSupervisada, Long idProducto, Long idCompartimiento, boolean soloActivos) throws Exception{
    	List<GenericBeanDTO> compartimientos = new ArrayList<GenericBeanDTO>();
    	if(idUnidadSupervisada != null && idProducto != null){
    		List<PghCompartimiento> results = null;
    		if(soloActivos){
	    		results = (List<PghCompartimiento>)crud.findByNamedQuery(PghCompartimiento.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.and("idCompartimiento", idCompartimiento)
	        			.parameters(), 
	        			null, null, null, null);
    		}else{
    			results = (List<PghCompartimiento>)crud.findByNamedQuery(PghCompartimiento.GET_ALL_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.and("idCompartimiento", idCompartimiento)
	        			.parameters(), 
	        			null, null, null, null);
    		}
        	if(results != null && results.size() > 0){
        		for(PghCompartimiento pghCompartimiento : results){
        			compartimientos.add(pghCompartimiento.getGenericBeanDTO());
        		}
        	}
    	}
    	return compartimientos;
    }
	
	@SuppressWarnings("unchecked")
	@Override
	public List<GenericBeanDTO> listarCompartimientosUnidadSupervisadaProductoBean2Temp(Long idUnidadSupervisada, Long idProducto, Long idCompartimiento, boolean soloActivos) throws Exception{
    	List<GenericBeanDTO> compartimientos = new ArrayList<GenericBeanDTO>();
    	if(idUnidadSupervisada != null && idProducto != null){
    		List<PghCompartimientoHermTemp> results = null;
    		if(soloActivos){
	    		results = (List<PghCompartimientoHermTemp>)crud.findByNamedQuery(PghCompartimientoHermTemp.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.and("idCompartimiento", idCompartimiento)
	        			.parameters(), 
	        			null, null, null, null);
    		}else{
    			results = (List<PghCompartimientoHermTemp>)crud.findByNamedQuery(PghCompartimientoHermTemp.GET_ALL_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.and("idCompartimiento", idCompartimiento)
	        			.parameters(), 
	        			null, null, null, null);
    		}
        	if(results != null && results.size() > 0){
        		for(PghCompartimientoHermTemp pghCompartimiento : results){
        			compartimientos.add(pghCompartimiento.getGenericBeanDTO());
        		}
        	}
    	}
    	return compartimientos;
    }
	@SuppressWarnings("unchecked")
	public List<PghCompartimiento> listarCompartimientosUnidadSupervisadaProducto(Long idUnidadSupervisada, Long idProducto, boolean soloActivos) throws Exception{
		List<PghCompartimiento> results = null;
		if(idUnidadSupervisada != null && idProducto != null){
    		if(soloActivos){
	    		results = (List<PghCompartimiento>)crud.findByNamedQuery(PghCompartimiento.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.parameters(), 
	        			null, null, null, null);
    		}else{
    			results = (List<PghCompartimiento>)crud.findByNamedQuery(PghCompartimiento.GET_ALL_BY_UNIDAD_SUPERVISADA_PRODUCTO,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.parameters(), 
	        			null, null, null, null);
    		}
    	}
    	return results;
    }
	
	@Override
	public NivelExistenciaCombustibleDTO registrarNivelExistenciaCombustible(NivelExistenciaCombustibleDTO nivelExistenciaCombustibleDTO) throws Exception {
		PghNivelExistenciaCombustible nivelExistenciaCombustible = null;
		List<AlertaNivelExistenciaCombustibleDTO> alertas = new ArrayList<AlertaNivelExistenciaCombustibleDTO>();
		alertas.add(nivelExistenciaCombustibleDTO.getAlertaRiesgoAlto());
		alertas.add(nivelExistenciaCombustibleDTO.getAlertaRiesgoMedio());
		alertas.add(nivelExistenciaCombustibleDTO.getAlertaRiesgoBajo());
		Long idProducto = nivelExistenciaCombustibleDTO.getIdProducto();
		if(nivelExistenciaCombustibleDTO.getAnular() == null || !nivelExistenciaCombustibleDTO.getAnular().booleanValue()){
			//Para listar las alertas
			String codigoTipoNivelExistenciaCombustibleMaestro = nivelExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro();
			String mensajeExistencia = "";
			if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO)){
				mensajeExistencia = "Ya existe una Configuraci\u00f3n de Nivel de Existencia de Combustibles para el Departamento y producto";
				nivelExistenciaCombustibleDTO.setIdProvincia("00");
				nivelExistenciaCombustibleDTO.setIdDistrito("00");
				List<DepartamentoViewDTO> departamentos = ubigeoService.obtenerDepartamentos();
				List<GenericBeanDTO> productos = null;
				if(nivelExistenciaCombustibleDTO.getIdDepartamento() == null || nivelExistenciaCombustibleDTO.getIdDepartamento().equals("")){
					if(idProducto == null){
						productos = productoService.listarProductosBean(Constantes.ESTADO_ACTIVO);
					}
					for(DepartamentoViewDTO departamento : departamentos){
						nivelExistenciaCombustibleDTO.setIdDepartamento(departamento.getIdDepartamento());
						if(idProducto == null){
				        	for(GenericBeanDTO producto : productos){
				        		nivelExistenciaCombustibleDTO.setIdProducto(new Long(producto.getValue()));
				        		nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
				        	}
						}else{
							nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
						}
					}
				}else{
					if(idProducto == null){						
						productos = productoService.listarProductosBean(Constantes.ESTADO_ACTIVO);
			        	for(GenericBeanDTO producto : productos){
			        		nivelExistenciaCombustibleDTO.setIdProducto(new Long(producto.getValue()));
			        		nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
			        	}
					}else{
						nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, false, mensajeExistencia);
					}
				}
			}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA)){
				mensajeExistencia = "Ya existe una Configuraci\u00f3n de Nivel de Existencia de Combustibles para la Provincia y producto";
				List<GenericBeanDTO> productos = null;
				nivelExistenciaCombustibleDTO.setIdDistrito("00");
				if(nivelExistenciaCombustibleDTO.getIdProvincia() == null || nivelExistenciaCombustibleDTO.getIdProvincia().equals("")){					
					List<ProvinciaViewDTO> provincias = ubigeoService.obtenerProvincias(nivelExistenciaCombustibleDTO.getIdDepartamento());
					if(idProducto == null){
						productos = productoService.listarProductosBean(Constantes.ESTADO_ACTIVO);
					}
					for(ProvinciaViewDTO provincia : provincias){
						nivelExistenciaCombustibleDTO.setIdDepartamento(nivelExistenciaCombustibleDTO.getIdDepartamento());
						nivelExistenciaCombustibleDTO.setIdProvincia(provincia.getIdProvincia());
						if(idProducto == null){
				        	for(GenericBeanDTO producto : productos){
				        		nivelExistenciaCombustibleDTO.setIdProducto(new Long(producto.getValue()));
				        		nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
				        	}
						}else{
							nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
						}
					}
				}else{
					idProducto = nivelExistenciaCombustibleDTO.getIdProducto();
					if(idProducto == null){
						productos = productoService.listarProductosBean(Constantes.ESTADO_ACTIVO);
						for(GenericBeanDTO producto : productos){
			        		nivelExistenciaCombustibleDTO.setIdProducto(new Long(producto.getValue()));
			        		nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
			        	}
					}else{
						nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, false, mensajeExistencia);
					}
				}
			}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO)){
				mensajeExistencia = "Ya existe una Configuraci\u00f3n de Nivel de Existencia de Combustibles para la Distrito y producto";
				List<GenericBeanDTO> productos = null;
				if(nivelExistenciaCombustibleDTO.getIdDistrito() == null || nivelExistenciaCombustibleDTO.getIdDistrito().equals("")){
					List<DistritoViewDTO> distritos = ubigeoService.obtenerDistritos(nivelExistenciaCombustibleDTO.getIdDepartamento(), nivelExistenciaCombustibleDTO.getIdProvincia());
					if(idProducto == null){
						productos = productoService.listarProductosBean(Constantes.ESTADO_ACTIVO);
					}
					for(DistritoViewDTO distrito : distritos){
						nivelExistenciaCombustibleDTO.setIdDepartamento(nivelExistenciaCombustibleDTO.getIdDepartamento());
						nivelExistenciaCombustibleDTO.setIdProvincia(nivelExistenciaCombustibleDTO.getIdProvincia());
						nivelExistenciaCombustibleDTO.setIdDistrito(distrito.getIdDistrito());
						if(idProducto == null){
				        	for(GenericBeanDTO producto : productos){
				        		nivelExistenciaCombustibleDTO.setIdProducto(new Long(producto.getValue()));
				        		nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
				        	}
						}else{
							nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
						}
					}
				}else{
					if(idProducto == null){
						productos = productoService.listarProductosBean(Constantes.ESTADO_ACTIVO);
						for(GenericBeanDTO producto : productos){
			        		nivelExistenciaCombustibleDTO.setIdProducto(new Long(producto.getValue()));
			        		nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
			        	}
					}else{
						nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, false, mensajeExistencia);
					}
				}
			}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA)){
				mensajeExistencia = "Ya existe una Configuraci\u00f3n de Nivel de Existencia de Combustibles para la Zona Geogr\u00e1fica y el Producto";
				nivelExistenciaCombustibleDTO.getZonaGeografica().setUsuario(nivelExistenciaCombustibleDTO.getUsuario());
        		nivelExistenciaCombustibleDTO.getZonaGeografica().setTerminal(nivelExistenciaCombustibleDTO.getTerminal());
				ZonaGeograficaDTO zonaGeografica = null;
				zonaGeografica = zonaGeograficaService.registrarZonaGeografica(nivelExistenciaCombustibleDTO.getZonaGeografica());
				Long idZonaGeografica = zonaGeografica.getIdZonaGeografica();
				nivelExistenciaCombustibleDTO.setIdZonaGeografica(idZonaGeografica);
        		if(nivelExistenciaCombustibleDTO.getIdProducto() == null){
					List<GenericBeanDTO>  productos = productoService.listarProductosBean(Constantes.ESTADO_ACTIVO);
		        	for(GenericBeanDTO producto : productos){
		        		nivelExistenciaCombustibleDTO.setIdProducto(new Long(producto.getValue()));
		        		nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
		        	}
				}else{
					nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, false, mensajeExistencia);
				}
			}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP)){
				mensajeExistencia = "Ya existe una Configuraci\u00f3n de Nivel de Existencia de Combustibles para la EVP y Producto";
				if(nivelExistenciaCombustibleDTO.getIdUnidadSupervisada() == null || nivelExistenciaCombustibleDTO.getIdProducto() == null){
					List<ProductoUnidadSupervisadaDTO> productosUnidadSupervisada = this.listarProductoUnidadSupervisada(nivelExistenciaCombustibleDTO.getIdUnidadSupervisada(), nivelExistenciaCombustibleDTO.getIdProducto());
		        	if(productosUnidadSupervisada != null && productosUnidadSupervisada.size() > 0){
		        		for(ProductoUnidadSupervisadaDTO productoUnidadSupervisada : productosUnidadSupervisada){
			        		nivelExistenciaCombustibleDTO.setIdUnidadSupervisada(productoUnidadSupervisada.getIdUnidadSupervisada());
			        		nivelExistenciaCombustibleDTO.setIdProducto(productoUnidadSupervisada.getIdProducto());
			        		nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, false, mensajeExistencia);
			        	}
		        	}
				}else{
		        	nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, false, mensajeExistencia);
				}
			}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO)){
				mensajeExistencia = "Ya existe una Configuraci\u00f3n de Nivel de Existencia de Combustibles para la EVP, Producto y Compartimiento";
				if(nivelExistenciaCombustibleDTO.getIdProducto() == null){
					List<GenericBeanDTO> productos = null;
					List<PghCompartimiento> compartimientos = null;
					productos = this.listarProductosUnidadSupervisadaBean(nivelExistenciaCombustibleDTO.getIdUnidadSupervisada(), true);
					Long idCompartimiento = nivelExistenciaCombustibleDTO.getIdCompartimiento();
		        	for(GenericBeanDTO producto : productos){
		        		nivelExistenciaCombustibleDTO.setIdProducto(new Long(producto.getValue()));
		        		if(idCompartimiento == null){
		        			compartimientos = this.listarCompartimientosUnidadSupervisadaProducto(nivelExistenciaCombustibleDTO.getIdUnidadSupervisada(), nivelExistenciaCombustibleDTO.getIdProducto(), true);
		        			for(PghCompartimiento compartimiento : compartimientos){
		        				nivelExistenciaCombustibleDTO.setIdCompartimiento(compartimiento.getIdCompartimiento());
		        				nivelExistenciaCombustibleDTO.setIdAlmacenamiento(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
		        				nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
		        			}
		        		}else{
		        			PghCompartimiento compartimiento = crud.find(nivelExistenciaCombustibleDTO.getIdCompartimiento(), PghCompartimiento.class);
		        			nivelExistenciaCombustibleDTO.setIdAlmacenamiento(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
		        			nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, false, mensajeExistencia);
		        		}
		        	}
				}else{
					if(nivelExistenciaCombustibleDTO.getIdCompartimiento() == null){
						List<PghCompartimiento> compartimientos = this.listarCompartimientosUnidadSupervisadaProducto(nivelExistenciaCombustibleDTO.getIdUnidadSupervisada(), nivelExistenciaCombustibleDTO.getIdProducto(), true);
	        			for(PghCompartimiento compartimiento : compartimientos){
	        				nivelExistenciaCombustibleDTO.setIdCompartimiento(compartimiento.getIdCompartimiento());
	        				nivelExistenciaCombustibleDTO.setIdAlmacenamiento(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
	        				nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, true, mensajeExistencia);
	        			}
	        		}else{
	        			PghCompartimiento compartimiento = crud.find(nivelExistenciaCombustibleDTO.getIdCompartimiento(), PghCompartimiento.class);
	        			nivelExistenciaCombustibleDTO.setIdAlmacenamiento(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
	        			nivelExistenciaCombustible = this.crearActualizarNivelExistenciaCombustible(nivelExistenciaCombustible, nivelExistenciaCombustibleDTO, alertas, false, mensajeExistencia);
	        		}
				}
			}
		}else{
			nivelExistenciaCombustible = crud.find(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible(), PghNivelExistenciaCombustible.class);    		
    		if(nivelExistenciaCombustible.getEstadoNivelExistenciaCombustible().equals(Constantes.ESTADO_INACTIVO)){
        		throw new BusinessException("La Configuraci\u00f3n de Nivel de Existencia de Combustibles no puede ser anulada pues ya se encuentra en dicha situaci\u00f3n");
        	}
    		nivelExistenciaCombustible.setUpdateData(nivelExistenciaCombustibleDTO, PghNivelExistenciaCombustible.ANULAR_NIVEL_EXISTENCIA_COMBUSTIBLE);
        	crud.update(nivelExistenciaCombustible);
		}
    	return nivelExistenciaCombustible.getNivelExistenciaCombustibleDTO();
	}
	
	private PghNivelExistenciaCombustible crearActualizarNivelExistenciaCombustible(PghNivelExistenciaCombustible nivelExistenciaCombustible, NivelExistenciaCombustibleDTO nivelExistenciaCombustibleDTO, List<AlertaNivelExistenciaCombustibleDTO> alertas,Boolean configuracionAplicaParaTodos, String mensajeExistencia) throws Exception {
		//Para el caso en el que la configuración aplique para todos(departamentos, provincias, distritos, productos, compartimientos)
		if(configuracionAplicaParaTodos){
			nivelExistenciaCombustibleDTO.setIdNivelExistenciaCombustible(null);
		}
		if(this.existeNivelExistenciaCombustible(nivelExistenciaCombustibleDTO, configuracionAplicaParaTodos)){
    		throw new BusinessException(mensajeExistencia);
    	}
		if(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible() == null){
        	nivelExistenciaCombustible = new PghNivelExistenciaCombustible(nivelExistenciaCombustibleDTO);
        	nivelExistenciaCombustible = crud.create(nivelExistenciaCombustible);
        	//Para borrar el id de las alertas y crear nuevas (solo cuando la configuración aplique para todos)
        	if(configuracionAplicaParaTodos){
	        	nivelExistenciaCombustibleDTO.getAlertaRiesgoAlto().setIdAlertaNivelExistenciaCombustible(null);
	        	nivelExistenciaCombustibleDTO.getAlertaRiesgoMedio().setIdAlertaNivelExistenciaCombustible(null);
	        	nivelExistenciaCombustibleDTO.getAlertaRiesgoBajo().setIdAlertaNivelExistenciaCombustible(null);
        	}
        }else{
        	nivelExistenciaCombustible = crud.find(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible(), PghNivelExistenciaCombustible.class);
        	nivelExistenciaCombustible.setUpdateData(nivelExistenciaCombustibleDTO, PghNivelExistenciaCombustible.MODIFICAR_NIVEL_EXISTENCIA_COMBUSTIBLE);
        	crud.update(nivelExistenciaCombustible);
        	//Para establecer los ids de las alertas por tipo de riesgo correspondientes a la configuración de nivel de existencias (solo cuando la configuración aplique para todos)
        	if(configuracionAplicaParaTodos){
            	nivelExistenciaCombustibleDTO.getAlertaRiesgoAlto().setIdAlertaNivelExistenciaCombustible(this.obtenerIdAlerta(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible(), Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO));
            	nivelExistenciaCombustibleDTO.getAlertaRiesgoMedio().setIdAlertaNivelExistenciaCombustible(this.obtenerIdAlerta(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible(), Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO));
            	nivelExistenciaCombustibleDTO.getAlertaRiesgoBajo().setIdAlertaNivelExistenciaCombustible(this.obtenerIdAlerta(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible(), Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO));
        	}
        }
		this.registrarAlertasNivelExistenciaCombustible(nivelExistenciaCombustible.getIdNivelExistenciaCombustible(), alertas, nivelExistenciaCombustibleDTO.getUsuario(), nivelExistenciaCombustibleDTO.getTerminal());
		return nivelExistenciaCombustible;
	}
	
	@SuppressWarnings("unchecked")
	private boolean existeNivelExistenciaCombustible(NivelExistenciaCombustibleDTO nivelExistenciaCombustibleDTO, Boolean configuracionAplicaParaTodos) {
		boolean existe =  false;
		List<PghNivelExistenciaCombustible> results = null;
		String tipoNivelExistencia = nivelExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro();
		if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO) || tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA)
			|| tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO)){
			results = (List<PghNivelExistenciaCombustible>)crud.findByNamedQuery(PghNivelExistenciaCombustible.FIND_BY_UK_1, 
	        		QueryParameter.with("idTipoNivelExistenciaCombustibleMaestro", nivelExistenciaCombustibleDTO.getIdTipoNivelExistenciaCombustibleMaestro())
	        		.and("idDepartamento", nivelExistenciaCombustibleDTO.getIdDepartamento())
	        		.and("idProvincia", nivelExistenciaCombustibleDTO.getIdProvincia())
	        		.and("idDistrito", nivelExistenciaCombustibleDTO.getIdDistrito())
	        		.and("idProducto", nivelExistenciaCombustibleDTO.getIdProducto())
	        		.parameters(), 
	        		null, null, null, null);
		}else if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA)){
			results = (List<PghNivelExistenciaCombustible>)crud.findByNamedQuery(PghNivelExistenciaCombustible.FIND_BY_UK_2,
					QueryParameter.with("idTipoNivelExistenciaCombustibleMaestro", nivelExistenciaCombustibleDTO.getIdTipoNivelExistenciaCombustibleMaestro())
	        		.and("idZonaGeografica", nivelExistenciaCombustibleDTO.getIdZonaGeografica())
	        		.and("idProducto", nivelExistenciaCombustibleDTO.getIdProducto())
	        		.parameters(), 
	        		null, null, null, null);
		}else if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP)){
			results = (List<PghNivelExistenciaCombustible>)crud.findByNamedQuery(PghNivelExistenciaCombustible.FIND_BY_UK_3,
					QueryParameter.with("idTipoNivelExistenciaCombustibleMaestro", nivelExistenciaCombustibleDTO.getIdTipoNivelExistenciaCombustibleMaestro())
	        		.and("idUnidadSupervisada", nivelExistenciaCombustibleDTO.getIdUnidadSupervisada())
	        		.and("idProducto", nivelExistenciaCombustibleDTO.getIdProducto())
	        		.parameters(), 
	        		null, null, null, null);
		}else if(tipoNivelExistencia.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO)){
			results = (List<PghNivelExistenciaCombustible>)crud.findByNamedQuery(PghNivelExistenciaCombustible.FIND_BY_UK_4,
					QueryParameter.with("idTipoNivelExistenciaCombustibleMaestro", nivelExistenciaCombustibleDTO.getIdTipoNivelExistenciaCombustibleMaestro())
	        		.and("idUnidadSupervisada", nivelExistenciaCombustibleDTO.getIdUnidadSupervisada())
	        		.and("idProducto", nivelExistenciaCombustibleDTO.getIdProducto())
	        		.and("idCompartimiento", nivelExistenciaCombustibleDTO.getIdCompartimiento())
	        		.parameters(), 
	        		null, null, null, null);
		}
		if(results != null && results.size() > 0){
			if(!configuracionAplicaParaTodos){
	    		if(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible() == null){
	    			existe = true;
	    		}else{
	    			if(results.size() > 1){
	    				existe = true;
	    			}else{
	    				if(!results.get(0).getIdNivelExistenciaCombustible().equals(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible())){
	    					existe = true;
	    				}
	    			}
	    		}
			}else{
				if(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible() != null){
					if(!results.get(0).getIdNivelExistenciaCombustible().equals(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible())){
						existe = true;
					}
				}else{
					nivelExistenciaCombustibleDTO.setIdNivelExistenciaCombustible(results.get(0).getIdNivelExistenciaCombustible());
				}
			}
    	}
		return existe;
	}
	
	private void registrarAlertasNivelExistenciaCombustible(Long idNivelExistenciaCombustible, List<AlertaNivelExistenciaCombustibleDTO> listAlertaNivelExistenciaCombustibleDTO, String usuario, String terminal) throws Exception {
		for(AlertaNivelExistenciaCombustibleDTO alertaNivelExistenciaCombustibleDTO : listAlertaNivelExistenciaCombustibleDTO){
			alertaNivelExistenciaCombustibleDTO.setIdNivelExistenciaCombustible(idNivelExistenciaCombustible);
			if(this.existeAlertaNivelExistenciaCombustible(alertaNivelExistenciaCombustibleDTO)){
	    		throw new BusinessException("Ya existe una Alerta registrada para el Nivel de existencia y el Riesgo");
	    	}
			PghAlertaNivelExistenciaCombustible alertaNivelExistenciaCombustible = null;
			alertaNivelExistenciaCombustibleDTO.setUsuario(usuario);
			alertaNivelExistenciaCombustibleDTO.setTerminal(terminal);
			if(alertaNivelExistenciaCombustibleDTO.getIdAlertaNivelExistenciaCombustible() == null){
				alertaNivelExistenciaCombustible = new PghAlertaNivelExistenciaCombustible(alertaNivelExistenciaCombustibleDTO);
				alertaNivelExistenciaCombustible = crud.create(alertaNivelExistenciaCombustible);
			}else{
				alertaNivelExistenciaCombustible = crud.find(alertaNivelExistenciaCombustibleDTO.getIdAlertaNivelExistenciaCombustible(), PghAlertaNivelExistenciaCombustible.class);
				alertaNivelExistenciaCombustible.setUpdateData(alertaNivelExistenciaCombustibleDTO, PghAlertaNivelExistenciaCombustible.MODIFICAR_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE);
	        	crud.update(alertaNivelExistenciaCombustible);
			}
			this.registrarDestinatariosAlertaNivelExistenciaCombustible(alertaNivelExistenciaCombustible.getIdAlertaNivelExistenciaCombustible(), alertaNivelExistenciaCombustibleDTO.getDestinatarios(), usuario, terminal);
		}
	}
	
	@SuppressWarnings("unchecked")
	private boolean existeAlertaNivelExistenciaCombustible(AlertaNivelExistenciaCombustibleDTO alertaNivelExistenciaCombustibleDTO) {
		boolean existe =  false;
		List<PghAlertaNivelExistenciaCombustible> results = (List<PghAlertaNivelExistenciaCombustible>)crud.findByNamedQuery(PghAlertaNivelExistenciaCombustible.FIND_BY_UK, 
        		QueryParameter.with("idNivelExistenciaCombustible", alertaNivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible())
        		.and("idRiesgoNivelExistenciaCombustibleMaestro", alertaNivelExistenciaCombustibleDTO.getIdRiesgoNivelExistenciaCombustibleMaestro())
        		.parameters(), 
        		null, null, null, null);
		if(results != null && results.size() > 0){
    		if(alertaNivelExistenciaCombustibleDTO.getIdAlertaNivelExistenciaCombustible() == null){
    			existe = true;
    		}else{
    			if(results.size() > 1){
    				existe = true;
    			}else{
    				if(!results.get(0).getIdAlertaNivelExistenciaCombustible().equals(alertaNivelExistenciaCombustibleDTO.getIdAlertaNivelExistenciaCombustible())){
    					existe = true;
    				}
    			}
    		}
    	}
		return existe;
	}
	
	private void registrarDestinatariosAlertaNivelExistenciaCombustible(Long idAlertaNivelExistenciaCombustible, List<DestinatarioAlertaNivelExistenciaCombustibleDTO> listDestinatarioAlertaNivelExistenciaCombustibleDTO, String usuario, String terminal) throws Exception {
		PghDestinatarioAlertaNivelExistenciaCombustible destinatarioAlertaNivelExistenciaCombustible = null;
		if(listDestinatarioAlertaNivelExistenciaCombustibleDTO != null){
			//para obtener el listado actual de destinatarios del alerta
			List<DestinatarioAlertaNivelExistenciaCombustibleDTO> listDestinatarioAlertaNivelExistenciaCombustibleActualDTO = this.listarDestinatarioAlertaNivelExistenciaCombustible(idAlertaNivelExistenciaCombustible);
			//para borrar los ítems ya registrados pero no incluidos en la actual transacción
			listDestinatarioAlertaNivelExistenciaCombustibleActualDTO.removeAll(listDestinatarioAlertaNivelExistenciaCombustibleDTO);
			for(DestinatarioAlertaNivelExistenciaCombustibleDTO destinatarioAlertaNivelExistenciaCombustibleDTO : listDestinatarioAlertaNivelExistenciaCombustibleActualDTO){
				destinatarioAlertaNivelExistenciaCombustible = crud.find(destinatarioAlertaNivelExistenciaCombustibleDTO.getIdDestinatarioAlertaNivelExistenciaCombustible(), PghDestinatarioAlertaNivelExistenciaCombustible.class);
				crud.delete(destinatarioAlertaNivelExistenciaCombustible);
			}
			for(DestinatarioAlertaNivelExistenciaCombustibleDTO destinatarioAlertaNivelExistenciaCombustibleDTO : listDestinatarioAlertaNivelExistenciaCombustibleDTO){
				destinatarioAlertaNivelExistenciaCombustibleDTO.setIdAlertaNivelExistenciaCombustible(idAlertaNivelExistenciaCombustible);
				if(this.existeDestinatarioAlertaNivelExistenciaCombustible(destinatarioAlertaNivelExistenciaCombustibleDTO)){
		    		throw new BusinessException("El Destinatario ya ha sido registrado");
		    	}
				destinatarioAlertaNivelExistenciaCombustibleDTO.setUsuario(usuario);
				destinatarioAlertaNivelExistenciaCombustibleDTO.setTerminal(terminal);
				if(destinatarioAlertaNivelExistenciaCombustibleDTO.getIdDestinatarioAlertaNivelExistenciaCombustible() == null){
					destinatarioAlertaNivelExistenciaCombustible = new PghDestinatarioAlertaNivelExistenciaCombustible(destinatarioAlertaNivelExistenciaCombustibleDTO);
					crud.create(destinatarioAlertaNivelExistenciaCombustible);
				}else{
					destinatarioAlertaNivelExistenciaCombustible = crud.find(destinatarioAlertaNivelExistenciaCombustibleDTO.getIdDestinatarioAlertaNivelExistenciaCombustible(), PghDestinatarioAlertaNivelExistenciaCombustible.class);
					destinatarioAlertaNivelExistenciaCombustible.setUpdateData(destinatarioAlertaNivelExistenciaCombustibleDTO, PghDestinatarioAlertaNivelExistenciaCombustible.MODIFICAR_DESTINANARIO_ALERTA_NIVEL_EXISTENCIA);
		        	crud.update(destinatarioAlertaNivelExistenciaCombustible);
				}
			}
		}
	}

	@SuppressWarnings("unchecked")
	private boolean existeDestinatarioAlertaNivelExistenciaCombustible(DestinatarioAlertaNivelExistenciaCombustibleDTO destinatarioAlertaNivelExistenciaCombustibleDTO) {
		boolean existe =  false;
		List<PghDestinatarioAlertaNivelExistenciaCombustible> results = (List<PghDestinatarioAlertaNivelExistenciaCombustible>)crud.findByNamedQuery(PghDestinatarioAlertaNivelExistenciaCombustible.FIND_BY_UK, 
        		QueryParameter.with("idAlertaNivelExistenciaCombustible", destinatarioAlertaNivelExistenciaCombustibleDTO.getIdAlertaNivelExistenciaCombustible())
        		.and("emailDestinatarioAlertaNivelExistenciaCombustible", destinatarioAlertaNivelExistenciaCombustibleDTO.getEmailDestinatarioAlertaNivelExistenciaCombustible())
        		.parameters(), 
        		null, null, null, null);
		if(results != null && results.size() > 0){
    		if(destinatarioAlertaNivelExistenciaCombustibleDTO.getIdDestinatarioAlertaNivelExistenciaCombustible() == null){
    			existe = true;
    		}else{
    			if(results.size() > 1){
    				existe = true;
    			}else{
    				if(!results.get(0).getIdDestinatarioAlertaNivelExistenciaCombustible().equals(destinatarioAlertaNivelExistenciaCombustibleDTO.getIdDestinatarioAlertaNivelExistenciaCombustible())){
    					existe = true;
    				}
    			}
    		}
    	}
		return existe;
	}
	
	@SuppressWarnings("unchecked")
	private List<DestinatarioAlertaNivelExistenciaCombustibleDTO> listarDestinatarioAlertaNivelExistenciaCombustible(Long idAlertaNivelExistenciaCombustible) throws Exception {
		List<DestinatarioAlertaNivelExistenciaCombustibleDTO> listDestinatarioAlertaNivelExistenciaCombustible = new ArrayList<DestinatarioAlertaNivelExistenciaCombustibleDTO>();
		List<PghDestinatarioAlertaNivelExistenciaCombustible> results = (List<PghDestinatarioAlertaNivelExistenciaCombustible>)crud.findByNamedQuery(PghDestinatarioAlertaNivelExistenciaCombustible.GET_ALL_BY_ALERTA_NIVEL_EXISTENCIA, 
        		QueryParameter.with("idAlertaNivelExistenciaCombustible", idAlertaNivelExistenciaCombustible).parameters(), 
        		null, null, null, null);
		if(results != null && results.size() > 0){
    		for(PghDestinatarioAlertaNivelExistenciaCombustible destinatarioAlertaNivelExistenciaCombustible : results){
    			listDestinatarioAlertaNivelExistenciaCombustible.add(destinatarioAlertaNivelExistenciaCombustible.getDestinatarioAlertaNivelExistenciaCombustibleDTO());
    		}
    	}
		return listDestinatarioAlertaNivelExistenciaCombustible;
	}
	
	@Override
	public NivelExistenciaCombustibleDTO obtenerNivelExistenciaCombustible(Long idNivelExistenciaCombustible, Boolean sinDatosAdicionales) throws Exception {
		NivelExistenciaCombustibleDTO nivelExistenciaCombustibleDTO = null;
		if(sinDatosAdicionales){
			nivelExistenciaCombustibleDTO = this.obtenerNivelExistenciaCombustibleSinDatosAdicionales(idNivelExistenciaCombustible);
		}else{
			nivelExistenciaCombustibleDTO = this.obtenerNivelExistenciaCombustible(idNivelExistenciaCombustible);
		}
    	return nivelExistenciaCombustibleDTO;
	}
	
	public NivelExistenciaCombustibleDTO obtenerNivelExistenciaCombustibleSinDatosAdicionales(Long idNivelExistenciaCombustible) throws Exception {
		NivelExistenciaCombustibleDTO nivelExistenciaCombustibleDTO = null;
        if(idNivelExistenciaCombustible != null){
        	PghNivelExistenciaCombustible nivelExistenciaCombustible = crud.find(idNivelExistenciaCombustible, PghNivelExistenciaCombustible.class);
        	nivelExistenciaCombustibleDTO = nivelExistenciaCombustible.getNivelExistenciaCombustibleDTO();
        }
    	return nivelExistenciaCombustibleDTO;
	}
	
	public NivelExistenciaCombustibleDTO obtenerNivelExistenciaCombustible(Long idNivelExistenciaCombustible) throws Exception {
		NivelExistenciaCombustibleDTO nivelExistenciaCombustibleDTO = null;
        if(idNivelExistenciaCombustible != null){
        	PghNivelExistenciaCombustible nivelExistenciaCombustible = crud.find(idNivelExistenciaCombustible, PghNivelExistenciaCombustible.class);
        	if(nivelExistenciaCombustible != null){
        		nivelExistenciaCombustibleDTO = nivelExistenciaCombustible.getNivelExistenciaCombustibleDTO();
        		ZonaGeograficaDTO zonaGeografica = zonaGeograficaService.obtenerZonaGeografica(nivelExistenciaCombustibleDTO.getIdZonaGeografica(), false);
        		nivelExistenciaCombustibleDTO.setZonaGeografica(zonaGeografica!=null?zonaGeografica:null);
        		nivelExistenciaCombustibleDTO.setAlertaRiesgoAlto(this.obtenerAlertaNivelExistencia(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible(), Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO));
        		nivelExistenciaCombustibleDTO.setAlertaRiesgoMedio(this.obtenerAlertaNivelExistencia(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible(), Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO));
        		nivelExistenciaCombustibleDTO.setAlertaRiesgoBajo(this.obtenerAlertaNivelExistencia(nivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible(), Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO));
        	}
        }
    	return nivelExistenciaCombustibleDTO;
	}
	
	public AlertaNivelExistenciaCombustibleDTO obtenerAlertaNivelExistencia(Long idNivelExistenciaCombustible, String codigoRiesgoNivelExistenciaCombustibleMaestro) throws Exception {
		AlertaNivelExistenciaCombustibleDTO alertaNivelExistenciaCombustibleDTO = null;
        if(idNivelExistenciaCombustible != null){
        	PghAlertaNivelExistenciaCombustible alertaNivelExistenciaCombustible = (PghAlertaNivelExistenciaCombustible)crud.findObjectByNamedQuery(PghAlertaNivelExistenciaCombustible.GET_ALERTA_BY_CODIGO_RIESGO, 
    				QueryParameter.with("idNivelExistenciaCombustible", idNivelExistenciaCombustible)
    				.and("codigoRiesgoNivelExistenciaCombustibleMaestro", codigoRiesgoNivelExistenciaCombustibleMaestro)
            		.parameters());
        	if(alertaNivelExistenciaCombustible != null){
        		alertaNivelExistenciaCombustibleDTO = alertaNivelExistenciaCombustible.getAlertaNivelExistenciaCombustibleDTO();
        		alertaNivelExistenciaCombustibleDTO.setDestinatarios(this.listarDestinatarioAlertaNivelExistenciaCombustible(alertaNivelExistenciaCombustibleDTO.getIdAlertaNivelExistenciaCombustible()));
        	}
        }
    	return alertaNivelExistenciaCombustibleDTO;
	}
	
	
    public Long obtenerIdAlerta(Long idNivelExistenciaCombustible, String codigoRiesgoNivelExistenciaCombustibleMaestro) throws Exception{
		return (Long)crud.findObjectByNamedQuery(PghAlertaNivelExistenciaCombustible.GET_ID_ALERTA_BY_NIVEL_AND_RIESGO, QueryParameter.with("idNivelExistenciaCombustible", idNivelExistenciaCombustible).and("codigoRiesgoNivelExistenciaCombustibleMaestro", codigoRiesgoNivelExistenciaCombustibleMaestro).parameters());
    }
	
	@SuppressWarnings("unchecked")
	@Override
	public List<NivelExistenciaCombustibleDTO> listarNivelesExistenciaCombustibles(FiltroNivelExistenciaCombustibleDTO filtroNivelExistenciaCombustibleDTO) throws Exception {
		List<NivelExistenciaCombustibleDTO> listNivelExistenciaCombustibleDTO = new ArrayList<NivelExistenciaCombustibleDTO>();
    	
		Integer startIndex = null;
		if(filtroNivelExistenciaCombustibleDTO.getRowsPerPage() != null && filtroNivelExistenciaCombustibleDTO.getStartPage() != null){
    		startIndex = new Integer(filtroNivelExistenciaCombustibleDTO.getRowsPerPage().intValue() * (filtroNivelExistenciaCombustibleDTO.getStartPage().intValue() - 1));
    	}
    	
    	String sortField = null;
    	if(filtroNivelExistenciaCombustibleDTO.getSortField() != null){
    		sortField = filtroNivelExistenciaCombustibleDTO.getSortField().getSortField();
    	}
    	
    	String sortOrder = null;
    	if(filtroNivelExistenciaCombustibleDTO.getSortOrder() != null){
    		sortOrder = filtroNivelExistenciaCombustibleDTO.getSortOrder().getOrder();
    	}
    	
    	List<PghNivelExistenciaCombustible> results = (List<PghNivelExistenciaCombustible>)crud.findByNamedQuery(PghNivelExistenciaCombustible.FIND_BY_PARAMETERS,
    			QueryParameter.with("idTipoNivelExistenciaCombustibleMaestro", filtroNivelExistenciaCombustibleDTO.getIdTipoNivelExistenciaCombustibleMaestro())
				.and("idDepartamento", filtroNivelExistenciaCombustibleDTO.getIdDepartamento())
				.and("idProvincia", filtroNivelExistenciaCombustibleDTO.getIdProvincia())
				.and("idDistrito", filtroNivelExistenciaCombustibleDTO.getIdDistrito())
				.and("idZonaGeografica", filtroNivelExistenciaCombustibleDTO.getIdZonaGeografica())
				.and("idUnidadSupervisada", filtroNivelExistenciaCombustibleDTO.getIdUnidadSupervisada())
    			.and("idProducto", filtroNivelExistenciaCombustibleDTO.getIdProducto())
    			.and("idCompartimiento", filtroNivelExistenciaCombustibleDTO.getIdCompartimiento())
    			.and("idTipoUmbralAlertasNivelExistenciaCombustibleMaestro", filtroNivelExistenciaCombustibleDTO.getIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro())
    			.and("estadoNivelExistenciaCombustible", filtroNivelExistenciaCombustibleDTO.getEstadoNivelExistenciaCombustible())
        		.parameters(), 
        		startIndex, filtroNivelExistenciaCombustibleDTO.getRowsPerPage(), 
    			sortField, sortOrder);
    	
    	if(results != null && results.size() > 0){
    		for(PghNivelExistenciaCombustible pghNivelExistenciaCombustible : results){
    			listNivelExistenciaCombustibleDTO.add(pghNivelExistenciaCombustible.getNivelExistenciaCombustibleDTO());
    		}
    	}
    	return listNivelExistenciaCombustibleDTO;	
	}
	
	@Override
	public MdiUnidadSupervisada obtenerUnidadSupervisadaByCodigoOsinergmin(String codigoOsinergmin) throws Exception{
		MdiUnidadSupervisada unidadSupervisada = null;
		if(codigoOsinergmin != null){
        	try{
        		unidadSupervisada = (MdiUnidadSupervisada)crud.findObjectByNamedQuery("MdiUnidadSupervisada.findByCodigoOsinergmin", 
        				QueryParameter.with("codigoOsinergmin", codigoOsinergmin)
                		.parameters());
        	}catch(Exception ex){
        		unidadSupervisada = null;
    		}
        }
		return unidadSupervisada;
	}
	
	@Override
	public File generarListadoNivelesExistenciaCombustiblesParaDescarga(FiltroNivelExistenciaCombustibleDTO filtroNivelExistenciaCombustibleDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);
		
		
		Font fontHeader = wb.createFont();
		fontHeader.setFontHeightInPoints((short) 10);
		fontHeader.setColor(IndexedColors.WHITE.getIndex());
		fontHeader.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fontHeader.setFontName("Arial");
		
		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		CellStyle cellStyleHeader = wb.createCellStyle();
		cellStyleHeader.setFont(fontHeader);
		cellStyleHeader.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleHeader.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleHeader.setWrapText(true);
		cellStyleHeader.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setFont(font);
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setTopBorderColor(IndexedColors.BLACK.getIndex());
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setRightBorderColor(IndexedColors.BLACK.getIndex());
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		String tituloExcel = "Niveles de Existencia";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
        
		String[] columnas = {
				"C\u00f3digo",
				"Tipo de alerta",
				"Departamento",
				"Provincia",
				"Distrito",
				"Zona gegr\u00e1fica",
				"EVP",
				"Producto",
				"Componente de almacenamiento",
				"Tipo de l\u00edmite",
				"Estado"
		};

		int totalCount = this.getCantidadNivelesExistenciaCombustibles(filtroNivelExistenciaCombustibleDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<NivelExistenciaCombustibleDTO> listNivelExistenciaCombustibleDTO = null;
		
		while(currentPage <= numberOfPages){
			filtroNivelExistenciaCombustibleDTO.setStartPage(currentPage);
			filtroNivelExistenciaCombustibleDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listNivelExistenciaCombustibleDTO = this.listarNivelesExistenciaCombustibles(filtroNivelExistenciaCombustibleDTO);
			
			sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
	        
			currentRow = 0;
			startCol = 0;
			row = sheet.createRow(currentRow);
			row.setHeightInPoints(20);
			cell = null;
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleHeader);
				
				sheet.autoSizeColumn(i);
				int getColumnWidth = sheet.getColumnWidth(i);
				if (getColumnWidth < 6000) {
					sheet.setColumnWidth(i, 6000);
                }
			}
            
			for(NivelExistenciaCombustibleDTO NivelExistenciaCombustibleDTO : listNivelExistenciaCombustibleDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getIdNivelExistenciaCombustible().toString());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreTipoNivelExistenciaCombustibleMaestro());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreDepartamento());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreProvincia());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 4);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreDistrito());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 5);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreZonaGeografica());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 6);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getCodigoNombreUnidadSupervisada());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 7);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreProducto());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 8);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreComponenteAlmacenamiento());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 9);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 10);
				cell.setCellValue(NivelExistenciaCombustibleDTO.getNombreEstadoNivelExistenciaCombustible());
				cell.setCellStyle(cellStyleCenter);
			}
			currentPage++;
		}
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<GenericBeanDTO> listarCompartimientosUnidadSupervisadaProductoMangueraBean(Long idUnidadSupervisada, Long idProducto) throws Exception{
    	List<GenericBeanDTO> compartimientos = new ArrayList<GenericBeanDTO>();
    	if(idUnidadSupervisada != null && idProducto != null){
    		List<PghCompartimiento> results = null;
    		
	    	results = (List<PghCompartimiento>)crud.findByNamedQuery(PghCompartimiento.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO_MANGUERA,
	        			QueryParameter.with("idUnidadSupervisada", idUnidadSupervisada)
	        			.and("idProducto", idProducto)
	        			.parameters(), 
	        			null, null, null, null);
    		
        	if(results != null && results.size() > 0){
        		for(PghCompartimiento pghCompartimiento : results){
        			compartimientos.add(pghCompartimiento.getGenericBeanDTO());
        		}
        	}
    	}
    	return compartimientos;
    }
	
}
