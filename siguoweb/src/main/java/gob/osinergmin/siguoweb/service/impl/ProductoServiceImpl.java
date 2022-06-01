/**
* Resumen
* Objeto			: ProductoServiceImpl.java
* Descripción		: Objeto con las implementaciones del service de Producto.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
	
package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.QueryParameter;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.builder.ProductoBuilder;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.enums.ListProductoSortFieldEnum;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("productoService")
@Transactional(rollbackFor = Exception.class)
public class ProductoServiceImpl implements ProductoService {

	private static final Logger LOG = LoggerFactory.getLogger(ProductoServiceImpl.class);
	
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaService;
	@Inject
	private CrudService crudService;
	@Inject	
	private gob.osinergmin.siguoweb.service.common.CrudService crud;
	
	@Override
	@Transactional
	public List<ProductoDTO> listarProductos(ProductoFilter tanque) {
		LOG.info("listarProductos");
        List<ProductoDTO> listado=null;
        try{
        	Query query = getFindQuery(tanque);
            listado= ProductoBuilder.toListProductoDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarProductos",e);
        }
        return listado;
	}
	
	private Query getFindQuery(ProductoFilter filtro){
		LOG.info("getFindQuery");
        Query query=null;
        
		try{
			if(filtro.getIdentificador()!=null && !filtro.getIdentificador().equals("")){
                query = crudService.getEm().createNamedQuery("MdiProducto.findByIdentificador");
            }
			
			if(filtro.getIdentificador()!=null && !filtro.getIdentificador().equals("")){
	        	query.setParameter("identificador",filtro.getIdentificador());
	        }
			
		}catch(Exception e){
			LOG.error("Error getFindQuery: "+e.getMessage());
		}
		
		return query;
	}

	// REQF-006 - BITMINDS - Inicio
	@Override
	@Transactional
	public ProductoDTO getById(ProductoFilter productoFilter) {
		ProductoDTO resultado = new ProductoDTO();
		try {
			MdiProducto mdiProducto = crudService.find(productoFilter.getIdProducto(), MdiProducto.class);
			resultado = ProductoBuilder.toProductoDto(mdiProducto);
		} catch (Exception ex) {
			LOG.error("Error - getById ProductoServiceImpl: " + ex);
		}
		return resultado;
	}
	// REQF-006 - BITMINDS - Fin

	@Override
	@Transactional
	public List<ProductoDTO> buscarProducto(ProductoFilter productoFilter){
		Query query = null;
		// REQF-006 - BITMINDS - Inicio
		if(StringUtils.isEmpty(productoFilter.getNombreCorto())
				&& StringUtils.isEmpty(productoFilter.getNombreLargo())) {
			query = crudService.getEm().createNamedQuery("MdiProducto.getActiveByUnidadSupervisada");
			query.setParameter("idUnidadSupervisada",productoFilter.getDedicado());		
		} else if(StringUtils.isNotEmpty(productoFilter.getNombreCorto())
				&& StringUtils.isEmpty(productoFilter.getNombreLargo())) {
			query = crudService.getEm().createNamedQuery("MdiProducto.findByNombreCorto");
			query.setParameter("nombreCorto", "%"+ productoFilter.getNombreCorto().toUpperCase()+"%");
		} else if(StringUtils.isNotEmpty(productoFilter.getNombreLargo())
				&& StringUtils.isEmpty(productoFilter.getNombreCorto())) {
			query = crudService.getEm().createNamedQuery("MdiProducto.findByNombreLargo");
			query.setParameter("nombreLargo","%"+productoFilter.getNombreLargo().toUpperCase()+"%");
		}
		// REQF-006 - BITMINDS - Fin
		List<MdiProducto> lista = query.getResultList();
		List<ProductoDTO> listaDto = new ArrayList<ProductoDTO>();
		if(lista!=null){
			listaDto =  ProductoBuilder.toListProductoDto(lista);
		}
		return listaDto;
	}	

	public List<ProductoDTO> buscarProductoCompartimiento(ProductoFilter productoFilter){
		Query query = null;
	
		if((productoFilter.getNombreCorto()!=null ) || 
				(productoFilter.getNombreLargo()!=null )){
			//query = crudService.getEm().createNamedQuery("MdiProducto.findByNombresProductoCompartimiento");
			query = crudService.getEm().createNamedQuery("MdiProducto.getActiveByUnidadSupervisadaTanque");
			query.setParameter("idUnidadSupervisada",productoFilter.getDedicado());					
		}
		
		if( productoFilter.getNombreCorto()!=null){
			query.setParameter("nombreCorto", "%"+productoFilter.getNombreCorto()+"%");
		}
		
		if(productoFilter.getNombreLargo()!=null){
			query.setParameter("nombreLargo", "%"+productoFilter.getNombreLargo()+"%");
		}
		
		List<MdiProducto> lista = query.getResultList();
		List<ProductoDTO> listaDto = null;		
		if(lista!=null){
			listaDto=ProductoBuilder.toListProductoDto(lista);
		}
		return listaDto;
	}
	
	public List<ProductoDTO> buscarProductoCompartimientoDos(ProductoFilter productoFilter){
		Query query = null;
	
		if((productoFilter.getNombreCorto()!=null ) || 
				(productoFilter.getNombreLargo()!=null )){
			//query = crudService.getEm().createNamedQuery("MdiProducto.findByNombresProductoCompartimiento");
			query = crudService.getEm().createNamedQuery("MdiProducto.getActiveByUnidadSupervisadaTanque");
			query.setParameter("idUnidadSupervisada",productoFilter.getDedicado());					
		}
		
		if( productoFilter.getNombreCorto()!=null){
			query.setParameter("nombreCorto", "%"+productoFilter.getNombreCorto()+"%");
		}
		
		if(productoFilter.getNombreLargo()!=null){
			query.setParameter("nombreLargo", "%"+productoFilter.getNombreLargo()+"%");
		}
		
		List<MdiProducto> lista = query.getResultList();
		List<ProductoDTO> listaDto = null;		
		if(lista!=null){
			listaDto=ProductoBuilder.toListProductoDto(lista);
		}
		return listaDto;
	}
	
	@Override
    public List<GenericBeanDTO> listarProductosBean(String estadoProducto) throws Exception{
    	List<GenericBeanDTO> productos = new ArrayList<GenericBeanDTO>();

    	if(estadoProducto != null && estadoProducto.equals(Constantes.ESTADO_TODOS)){
    		estadoProducto = null;
    	}
    	
    	List<MdiProducto> results = (List<MdiProducto>)crud.findByNamedQuery(MdiProducto.GET_PRODUCTOS,
    			QueryParameter.with("estado", estadoProducto).parameters(), 
    			null, null, ListProductoSortFieldEnum.NOMBRE_LARGO_PRODUCTO.getSortField(), null);
    	
    	if(results != null && results.size() > 0){
    		for(MdiProducto producto : results){
    			productos.add(producto.getGenericBeanDTO());
    		}
    	}
    	
    	return productos;
    }

	@Override 	
	@Transactional
	public List<ProductoDTO> buscarProductoUnidadSupervisada(Long idUnidadSupervisada) {

		StringBuilder sqlNative= new StringBuilder();
		sqlNative.append(" SELECT MP.ID_PRODUCTO, MP.NOMBRE_CORTO, MP.NOMBRE_LARGO, P.CODIGO CODIGO_PRODUCTO, MP.ESTADO ");
		sqlNative.append(" FROM PROD_UNOP_PUO PU, SFH_PRDCTOS P, SFH_UNDDES_OPRTVAS U, MDI_PRODUCTO MP, MDI_UNIDAD_SUPERVISADA MU ");
		sqlNative.append(" WHERE 1=1 ");
		sqlNative.append(" AND PU.PROD_ID=P.ID ");
		sqlNative.append(" AND PU.UNIOPE_ID=U.ID ");
		sqlNative.append(" AND MP.CODIGO=P.CODIGO ");
		sqlNative.append(" AND U.CODIGO_OSINERG=MU.CODIGO_OSINERGMIN ");
		sqlNative.append(" AND MU.ID_UNIDAD_SUPERVISADA=:idUnidadSupervisada ");		
		sqlNative.append(" AND PU.PUO_INDEST='A' ");
		sqlNative.append(" AND P.ACTIVO='SI' ");
		sqlNative.append(" AND MP.ESTADO=1 ");
		//sqlNative.append(" AND UPPER( MP.NOMBRE_LARGO) like UPPER('%%') ");
		
		Query query=crudService.getEm().createNativeQuery(sqlNative.toString());
		query.setParameter("idUnidadSupervisada", idUnidadSupervisada);
		
		List<Object[]> resultado = query.getResultList();
		List<MdiProducto> lista = new ArrayList<MdiProducto>(); 
		ProductoDTO productoDTO;
		 if(lista != null){
			 MdiProducto pr = null;
		    	for (Object[]  maestro : resultado) {
		    		pr = new MdiProducto();
		    		pr.setIdProducto(Long.parseLong(maestro[0].toString()));
					pr.setNombreCorto(maestro[1].toString());
					pr.setNombreLargo(maestro[2].toString());
					pr.setCodigo(maestro[3].toString());
					pr.setEstado(maestro[4].toString());
					lista.add(pr);	                
	            }
		    }
		
		LOG.info(" >>>>>>> CAntridad de registros en lista: " + lista.size());
		
		List<ProductoDTO> listaDto = new ArrayList<ProductoDTO>();
		if(lista!=null){
			System.out.println("Entrando");
			listaDto =  ProductoBuilder.toListProductoDto(lista);
			LOG.info(" >>>>>>> CAntridad de registros en listaDto: " + listaDto.size());
		}
		return listaDto;
	}

	@Override
	public List<ProductoDTO> buscarProductosByCriteria(ProductoFilter criteria) {

		StringBuilder sqlNative= new StringBuilder();
		sqlNative.append(" SELECT MP.ID_PRODUCTO, MP.NOMBRE_CORTO, MP.NOMBRE_LARGO, P.CODIGO CODIGO_PRODUCTO, MP.ESTADO ");
		sqlNative.append(" FROM PROD_UNOP_PUO PU, SFH_PRDCTOS P, SFH_UNDDES_OPRTVAS U, MDI_PRODUCTO MP, MDI_UNIDAD_SUPERVISADA MU ");
		sqlNative.append(" WHERE PU.PROD_ID = P.ID ");
		sqlNative.append(" AND PU.UNIOPE_ID = U.ID ");
		sqlNative.append(" AND MP.CODIGO = P.CODIGO ");
		sqlNative.append(" AND U.CODIGO_OSINERG = MU.CODIGO_OSINERGMIN ");
		sqlNative.append(" AND MU.ID_UNIDAD_SUPERVISADA = :idUnidadSupervisada ");		
		sqlNative.append(" AND PU.PUO_INDEST = 'A' ");
		sqlNative.append(" AND P.ACTIVO = 'SI' ");
		sqlNative.append(" AND MP.ESTADO = ").append(Constantes.CONSTANTE_ESTADO_ACTIVO);
		sqlNative.append(" AND (:nombreLargo IS NULL OR UPPER( MP.NOMBRE_LARGO) like UPPER('%' || :nombreLargo || '%')) ");
		sqlNative.append(" AND (:nombreCorto IS NULL OR UPPER( MP.NOMBRE_CORTO) like UPPER('%' || :nombreCorto || '%')) ");
		
		Query query = crudService.getEm().createNativeQuery(sqlNative.toString());
		query.setParameter("idUnidadSupervisada", Long.valueOf(criteria.getDedicado()));
		query.setParameter("nombreLargo", criteria.getNombreLargo());
		query.setParameter("nombreCorto", criteria.getNombreCorto());
		
		List<Object[]> resultado = query.getResultList();
		List<ProductoDTO> result = new ArrayList<ProductoDTO>(); 
    	for (Object[]  maestro : resultado) {
    		MdiProducto product = new MdiProducto();
    		product.setIdProducto(Long.parseLong(maestro[0].toString()));
			product.setNombreCorto(maestro[1].toString());
			product.setNombreLargo(maestro[2].toString());
			product.setCodigo(maestro[3].toString());
			product.setEstado(maestro[4].toString());
			result.add(ProductoBuilder.toProductoDto(product));	                
        }
		return result;
	}
	
}
