package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.QueryParameter;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoDTO;
import gob.osinergmin.mdicommon.domain.dto.CompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoXCompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerProductosInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerProductosOutRO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.mdicommon.remote.ProductoEndpoint;
import gob.osinergmin.siguoweb.domain.AudCompartimiento;
import gob.osinergmin.siguoweb.domain.AudTrazabilidad;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.domain.PghAlmacenamientoHermTemp;
import gob.osinergmin.siguoweb.domain.PghAlmacenamientoTemp;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghCompartimientoHermTemp;
import gob.osinergmin.siguoweb.domain.PghCompartimientoTemp;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimientoTemp;
import gob.osinergmin.siguoweb.domain.builder.AlmacenamientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.CilindroGncBuilder;
import gob.osinergmin.siguoweb.domain.builder.CompartimientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.ProductoXCompartimientoBuilder;
import gob.osinergmin.siguoweb.dto.AlmacenamientoHerTempDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoTempDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.ProductoCompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoXCompartimientoTempDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.AlmacenamientoService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.builderWS.ProductoCompartimientoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.AlmacenamientoException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

@Service
public class AlmacenamientoServiceImpl implements AlmacenamientoService{
	
	private static final Logger LOG = LoggerFactory.getLogger(AlmacenamientoServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Inject
	private ProductoEndpoint productoEndpoint;

	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg; 	// REQF-002 - BITMINDS

	/* OSINE_SFS-598 - RSIS 11 - Inicio */
	@Override
	@Transactional
	public List<AlmacenamientoDTO> listarAlmacenamientos(AlmacenamientoDTO almacenamiento) {
		LOG.info("listarAlmacenamientos");
        List<AlmacenamientoDTO> listado=null;
        try{
        	Query query = getFindQueryAlmacenamiento(almacenamiento);
        	listado= AlmacenamientoBuilder.toListAlmacenamientoDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarAlmacenamientos",e);
        }
        return listado;
	}
	
	@Override
	@Transactional
	public List<AlmacenamientoHerTempDTO> listarAlmacenamientosTemp(AlmacenamientoHerTempDTO almacenamiento) {
		LOG.info("listarAlmacenamientos");
        List<AlmacenamientoHerTempDTO> listado=null;
        try{
        	Query query = getFindQueryAlmacenamientoTemp(almacenamiento);
        	listado= AlmacenamientoBuilder.toListAlmacenamientoTempDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarAlmacenamientosTemp ",e);
        }
        return listado;
	}
	
	
	private Query getFindQueryAlmacenamiento(AlmacenamientoDTO filtro){
		LOG.info("getFindQuery");
        Query query=null;
        
		try{
			if(filtro.getIdUnidadSupervisada()!=null && !filtro.getIdUnidadSupervisada().equals("")){
                query = crudService.getEm().createNamedQuery(PghAlmacenamiento.FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO);
            }
			if(filtro.getIdUnidadSupervisada()!=null){
	        	query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
	        	query.setParameter("estado","1");
	        }
		}catch(Exception e){
			LOG.error("Error getFindQuery: "+e.getMessage());
		}
		
		return query;
	}
	
	private Query getFindQueryAlmacenamientoTemp(AlmacenamientoHerTempDTO filtro){
		LOG.info("getFindQuery");
        Query query=null;
        
		try{
			if(filtro.getIdUnidadSupervisadaTemp()!=null && !filtro.getIdUnidadSupervisadaTemp().equals("")){
                query = crudService.getEm().createNamedQuery(PghAlmacenamientoHermTemp.FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO);
            }
			if(filtro.getIdUnidadSupervisadaTemp()!=null){
	        	query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisadaTemp());
	        	query.setParameter("estado","1");
	        }
		}catch(Exception e){
			LOG.error("Error getFindQuery: "+e.getMessage());
		}
		
		return query;
	}
	@Override
	@Transactional
	public Map<String, Object> guardarAlmacenamientoTanque(AlmacenamientoDTO almacenamiento, UsuarioDTO usuario){
		LOG.info("Neg guardarAlmacenamientoTanque");

		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghAlmacenamiento registro = AlmacenamientoBuilder.getPghAlmacenamiento(almacenamiento);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(ConstantesWeb.ESTADO_ACTIVO);
        	// REQF-002 - BITMINDS - Inicio
			List<MaestroColumnaDTO> tipoEstadoInoperativoLst =
					maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
							gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_TANCL,
							gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
							gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_TANCL_INOPERATIVO);
        	registro.setIdTipoEstado(
        			new MdiMaestroColumna(tipoEstadoInoperativoLst.get(0).getIdMaestroColumna()));
			// REQF-002 - BITMINDS - Fin
        	synchronized (this) {
        		BigInteger bigIntegerNumero = getNumeroTanque(almacenamiento.getIdUnidadSupervisada());
        		registro.setNumero(bigIntegerNumero);
        		registro = crudService.create(registro);
        		
        		syncAlmacenamientoTemp(registro, usuario);
        		
    			retorno.put("Almacenamiento", AlmacenamientoBuilder.toAlmacenamientoDto(registro));
			}
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("error guardarAlmacenamientoTanque",ex);
        }
		return retorno;
	}

	@Transactional
	public Map<String, Object> guardarAlmacenamientoTanqueTemp(AlmacenamientoHerTempDTO almacenamiento, 
			CompartimientoTempDTO compartimiento,List<ProductoXCompartimientoTempDTO> producto, UsuarioDTO usuario){
		LOG.info("Neg guardarAlmacenamientoTanque");

		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghAlmacenamiento registro = AlmacenamientoBuilder.getPghAlmacenamientoUptTemp(almacenamiento);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(ConstantesWeb.ESTADO_ACTIVO);
        	// Guardar Almacenamiento
			List<MaestroColumnaDTO> tipoEstadoInoperativoLst =
					maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
							gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_TANCL,
							gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
							gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_TANCL_INOPERATIVO);
        	registro.setIdTipoEstado(
        			new MdiMaestroColumna(tipoEstadoInoperativoLst.get(0).getIdMaestroColumna()));
			// REQF-002 - BITMINDS - Fin
        	synchronized (this) {
        		BigInteger bigIntegerNumero = getNumeroTanque(almacenamiento.getIdUnidadSupervisada());
        		registro.setNumero(bigIntegerNumero);
        		registro = crudService.create(registro);
        		syncAlmacenamientoUpdateTemp(registro, usuario,almacenamiento.getIdItem());
        		
        		
        	}
//        	//Guardar Compartimiento
//        		if (compartimiento != null && producto != null) {
//        		almacenamiento.setIdAlmacenamiento(registro.getIdAlmacenamiento());
//        		compartimiento.setIdAlmacenamiento(almacenamiento);
//    			PghCompartimiento mdiCompartimiento = CompartimientoBuilder.getPghCompartimientoTemp(compartimiento);
//    			mdiCompartimiento.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
//    			mdiCompartimiento.setDatosAuditoria(usuario);			
//    			mdiCompartimiento = crudService.create(mdiCompartimiento);	
//        		
//    			//guardamos los productos
//    			if(!CollectionUtils.isEmpty(compartimiento.getProductoXCompartimientoList())){
//    				compartimiento.setIdCompartimiento(mdiCompartimiento.getIdCompartimiento());
//    				compartimiento.setProductoXCompartimientoList(producto);
//    			    for (ProductoXCompartimientoTempDTO productoList : compartimiento.getProductoXCompartimientoList()) {
//    			        productoList.setIdCompartimiento(mdiCompartimiento.getIdCompartimiento());
//    			        productoList.setCapacidad(mdiCompartimiento.getCapacidad().intValue());
//    			        productoList.setEstado(mdiCompartimiento.getEstado());
//    			    }
//    				List<PghProductoXCompartimiento> listaProdComp = ProductoCompartimientoWSBuilder.getListaPghProductoXCompartimientoTemp(compartimiento.getProductoXCompartimientoList());
//    				for(PghProductoXCompartimiento pghProdItem : listaProdComp){
//    					pghProdItem.setIdCompartimiento(mdiCompartimiento);
//    					//pghProdItem.setIdProducto(producto);
//    					pghProdItem.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
//    					pghProdItem.setDatosAuditoria(usuario);
//    					crudService.create(pghProdItem);
//
//    				}
//    				
//    			}
//    			//actualizamos la capacidad del almacenamiento
//    			BigDecimal capacidad = new BigDecimal("0");
//    			PghAlmacenamiento almStored = mdiCompartimiento.getIdAlmacenamiento();
//    			for(PghCompartimiento pghCompStored : almStored.getPghCompartimientoList()){
//    				if("1".equals(pghCompStored.getEstado())){
//    					capacidad = capacidad.add(pghCompStored.getCapacidad());					
//    				}
//    			}
//    			almStored.setCapacidad(mdiCompartimiento.getCapacidad());
//    			almStored.setDatosAuditoria(usuario);
//    			crudService.merge(almStored);			
//        		syncCompartimientoUpdateTemp(mdiCompartimiento, usuario,compartimiento.getIdItem());
//
//        		}
        		guardarCompartimientoTanqueTemp2(registro,producto, compartimiento, usuario);
    			retorno.put("Almacenamiento", AlmacenamientoBuilder.toAlmacenamientoDto(registro));
			//}
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("error guardarAlmacenamientoTanque",ex);
        }
		return retorno;
	}
	
	@Transactional
	public Map<String, Object> guardarCompartimientoTanqueTemp2(PghAlmacenamiento registro2,List<ProductoXCompartimientoTempDTO> producto, CompartimientoTempDTO compartimiento, UsuarioDTO usuario){
		LOG.info("Neg guardarAlmacenamientoTanque");

		Map<String, Object> retorno = new HashMap<String, Object>();
		try{

			// REQF-002 - BITMINDS - Fin
			synchronized (this) {
        		
        	//Guardar Compartimiento

    			PghCompartimiento mdiCompartimiento = CompartimientoBuilder.getPghCompartimientoTemp(compartimiento);
	    			mdiCompartimiento.setIdTipoEstado(compartimiento.getIdTipoEstado());
    			mdiCompartimiento.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
    			mdiCompartimiento.setDatosAuditoria(usuario);			
	    			mdiCompartimiento.setIdAlmacenamiento(registro2);
    			mdiCompartimiento = crudService.create(mdiCompartimiento);			
    				
    			//actualizamos la capacidad del almacenamiento
    			BigDecimal capacidad = new BigDecimal("0");
    			PghAlmacenamiento almStored = mdiCompartimiento.getIdAlmacenamiento();
    			for(PghCompartimiento pghCompStored : almStored.getPghCompartimientoList()){
    				if("1".equals(pghCompStored.getEstado())){
    					capacidad = capacidad.add(pghCompStored.getCapacidad());					
    				}
    			}
    			almStored.setCapacidad(mdiCompartimiento.getCapacidad());
    			almStored.setDatosAuditoria(usuario);
    			crudService.merge(almStored);			
        		syncCompartimientoUpdateTemp(mdiCompartimiento, usuario,compartimiento.getIdItem());

	        		
	    			if(!CollectionUtils.isEmpty(compartimiento.getProductoXCompartimientoList())){
	    				compartimiento.setIdCompartimiento(mdiCompartimiento.getIdCompartimiento());
	        	        	// REQF-002 - BITMINDS - Inicio
	        				List<MaestroColumnaDTO> tipoEstadoProductoOperativoLst =
	        						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
	        								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
	        								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
	        								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_OPERATIVO);
	        				List<PghProductoXCompartimiento> listaProdComp = ProductoCompartimientoWSBuilder.getListaPghProductoXCompartimientoTemp(compartimiento.getProductoXCompartimientoList());
	        				for(PghProductoXCompartimiento pghProdItem : listaProdComp){
//	        					
	        					pghProdItem.setIdCompartimiento(mdiCompartimiento);
	        					//pghProdItem.setIdProducto(producto);
	        					pghProdItem.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
	        					pghProdItem.setDatosAuditoria(usuario);
	        					pghProdItem.setIdTipoEstado(tipoEstadoProductoOperativoLst.get(0).getIdMaestroColumna());
	        					pghProdItem = crudService.create(pghProdItem);
	            	        	//crudService.create(pro);

	        					syncProductoXCompartimientoUpdateTemp(pghProdItem,compartimiento, usuario);

	        				}
 				
        		}
            	
            	
				retorno.put("Compartimiento",CompartimientoBuilder.toCompartimientoDto(mdiCompartimiento));

    			//retorno.put("Almacenamiento", AlmacenamientoBuilder.toAlmacenamientoTempDto(registro));
			}
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("error guardarAlmacenamientoTanque",ex);
        }
		return retorno;
	}
	
	@Transactional
	public Map<String, Object> guardarCompartimientoTanqueTemp(AlmacenamientoDTO almacenamientoDTO,List<ProductoXCompartimientoTempDTO> producto,CompartimientoTempDTO compartimiento, UsuarioDTO usuario){
		LOG.info("Neg guardarAlmacenamientoTanque");

		Map<String, Object> retorno = new HashMap<String, Object>();
		try{

			// REQF-002 - BITMINDS - Fin
        	synchronized (this) {
	
        	//Guardar Compartimiento
    			PghAlmacenamiento registro = AlmacenamientoBuilder.getPghAlmacenamiento(almacenamientoDTO);

    			PghCompartimiento mdiCompartimiento = CompartimientoBuilder.getPghCompartimientoTemp(compartimiento);
    			mdiCompartimiento.setIdTipoEstado(compartimiento.getIdTipoEstado());
    			mdiCompartimiento.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
    			mdiCompartimiento.setDatosAuditoria(usuario);			
    			mdiCompartimiento.setIdAlmacenamiento(registro);
    			mdiCompartimiento = crudService.create(mdiCompartimiento);			

    			//actualizamos la capacidad del almacenamiento
    			BigDecimal capacidad = new BigDecimal("0");
    			PghAlmacenamiento almStored = mdiCompartimiento.getIdAlmacenamiento();
    			for(PghCompartimiento pghCompStored : almStored.getPghCompartimientoList()){
    				if("1".equals(pghCompStored.getEstado())){
    					capacidad = capacidad.add(pghCompStored.getCapacidad());					
    				}
    			}
    			
    			almStored.setCapacidad(mdiCompartimiento.getCapacidad());
    			almStored.setDatosAuditoria(usuario);
    			crudService.merge(almStored);			
        		syncCompartimientoUpdateTemp(mdiCompartimiento, usuario,compartimiento.getIdItem());

            	
    			if(!CollectionUtils.isEmpty(compartimiento.getProductoXCompartimientoList())){
    				compartimiento.setIdCompartimiento(mdiCompartimiento.getIdCompartimiento());
        	        	// REQF-002 - BITMINDS - Inicio
        				List<MaestroColumnaDTO> tipoEstadoProductoOperativoLst =
        						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
        								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
        								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
        								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_OPERATIVO);
        				List<PghProductoXCompartimiento> listaProdComp = ProductoCompartimientoWSBuilder.getListaPghProductoXCompartimientoTemp(compartimiento.getProductoXCompartimientoList());
        				for(PghProductoXCompartimiento pghProdItem : listaProdComp){
//        					
        					pghProdItem.setIdCompartimiento(mdiCompartimiento);
        					//pghProdItem.setIdProducto(producto);
        					pghProdItem.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
        					pghProdItem.setDatosAuditoria(usuario);
        					pghProdItem.setIdTipoEstado(tipoEstadoProductoOperativoLst.get(0).getIdMaestroColumna());
        					pghProdItem = crudService.create(pghProdItem);
            	        	//crudService.create(pro);

        					syncProductoXCompartimientoUpdateTemp(pghProdItem,compartimiento, usuario);

        				}
        	            // REQF-002 - BITMINDS - Fin
    				
    			}
    			

            	
				retorno.put("Compartimiento",CompartimientoBuilder.toCompartimientoDto(mdiCompartimiento));

    			//retorno.put("Almacenamiento", AlmacenamientoBuilder.toAlmacenamientoDto(registro));
			}
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("error guardarAlmacenamientoTanque",ex);
        }
		return retorno;
	}
	
	@SuppressWarnings("unchecked")
	@Transactional
	private BigInteger getNumeroTanque(Long idUnidadSupervisada){
		BigInteger respuesta = BigInteger.ZERO; 
		StringBuilder sqlNativeQuery = new StringBuilder();
		sqlNativeQuery.append("SELECT ");
		sqlNativeQuery.append("COUNT(0)+1, MAX(A.NUMERO)+1 ");
		sqlNativeQuery.append("FROM ");
		sqlNativeQuery.append("PGH_ALMACENAMIENTO A ");
		sqlNativeQuery.append("WHERE ");
		sqlNativeQuery.append("A.ID_UNIDAD_SUPERVISADA  = :idUnidadSupervisada ");
		sqlNativeQuery.append("AND A.ESTADO = '1' ");
		List<Object[]> lstObj = crudService.findByNativeQuery(sqlNativeQuery.toString(), QueryParameter.with("idUnidadSupervisada",idUnidadSupervisada).parameters());
		if(lstObj != null && lstObj.size() >0){
			Object[] arrObj = lstObj.get(0);
		    if(arrObj[0] != null ){
		    	if(arrObj[1] != null){
		    		respuesta = new BigInteger(arrObj[1].toString());
		    	}else{
		    		respuesta = new BigInteger(arrObj[0].toString());
		    	}
		    }
		}
		return respuesta;
	}
	
	@Override
	@Transactional
	public Map<String, Object> actualizarAlmacenamientoTanqueTemp(AlmacenamientoHerTempDTO almacenamiento, UsuarioDTO usuario) {
		LOG.info("Neg actualizarAlmacenamientoTanque");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghAlmacenamientoHermTemp registro = crudService.find(almacenamiento.getIdAlmacenamiento(), PghAlmacenamientoHermTemp.class);
        	registro.setDatosAuditoria(usuario);
        	
        	if(almacenamiento.getCapacidad()!=null){
        		registro.setCapacidad(almacenamiento.getCapacidad());
        	}else{
	        	registro.setAnioFabricacion(almacenamiento.getAnioFabricacion());
	            if(almacenamiento.getIdMesFabricacion()!=null && almacenamiento.getIdMesFabricacion().getIdMaestroColumna()!=null){
	                MdiMaestroColumna maestroMes=new MdiMaestroColumna();
	                maestroMes.setIdMaestroColumna(almacenamiento.getIdMesFabricacion().getIdMaestroColumna());
	                registro.setIdMesFabricacion(maestroMes);
	            }else{
	                registro.setIdMesFabricacion(null);
	            }
	            registro.setIdUbicacionTanque(almacenamiento.getIdUbicacionTanque());
	            
	            // REQF-002 - BITMINDS - Inicio
				registro.setNumeroSerie(almacenamiento.getNumeroSerie().toUpperCase());
	            registro.setFechaInstalacion(almacenamiento.getFechaInstalacion());
	            registro.setNombreFabricante(almacenamiento.getNombreFabricante());
				registro.setIdTipoTanque(almacenamiento.getIdTipoTanque());

				List<MaestroColumnaDTO> tipoTanqueCilindricoLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_TANQUE_TANCL,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_TANQUE_TANCL_CILINDRICO);
				List<MaestroColumnaDTO> tipoTanqueElipticoLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_TANQUE_TANCL,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_TANQUE_TANCL_ELIPTICO);
				List<MaestroColumnaDTO> tipoTanqueRectangularLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_TANQUE_TANCL,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_TANQUE_TANCL_RECTANGULAR);
				List<MaestroColumnaDTO> tipoTanqueCuadradoLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_TANQUE_TANCL,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_TANQUE_TANCL_CUADRADO);

				if (almacenamiento.getIdTipoTanque().equals(tipoTanqueCilindricoLst.get(0).getIdMaestroColumna())) {
					// Cilindrico
					registro.setLongitud(almacenamiento.getLongitud());
					registro.setIdUnidadMedidaLongitud(almacenamiento.getIdUnidadMedidaLongitud());
					registro.setDiametro(almacenamiento.getDiametro());
					registro.setIdUnidadMedidaDiametro(almacenamiento.getIdUnidadMedidaDiametro());

					registro.setEjeMayor(null);
					registro.setIdUnidadEjeMayor(null);
					registro.setEjeMenor(null);
					registro.setIdUnidadEjeMenor(null);
					registro.setProfundidad(null);
					registro.setIdUnidadProfundidad(null);
					registro.setAlto(null);
					registro.setIdUnidadAlto(null);
					registro.setAncho(null);
					registro.setIdUnidadAncho(null);
					registro.setLado(null);
					registro.setIdUnidadLado(null);
				} else if (almacenamiento.getIdTipoTanque().equals(tipoTanqueElipticoLst.get(0).getIdMaestroColumna())) {
					// Eliptico
					registro.setEjeMayor(almacenamiento.getEjeMayor());
					registro.setIdUnidadEjeMayor(almacenamiento.getIdUnidadEjeMayor());
					registro.setEjeMenor(almacenamiento.getEjeMenor());
					registro.setIdUnidadEjeMenor(almacenamiento.getIdUnidadEjeMenor());
					registro.setProfundidad(almacenamiento.getProfundidad());
					registro.setIdUnidadProfundidad(almacenamiento.getIdUnidadProfundidad());

					registro.setLongitud(null);
					registro.setIdUnidadMedidaLongitud(null);
					registro.setDiametro(null);
					registro.setIdUnidadMedidaDiametro(null);
					registro.setAlto(null);
					registro.setIdUnidadAlto(null);
					registro.setAncho(null);
					registro.setIdUnidadAncho(null);
					registro.setLado(null);
					registro.setIdUnidadLado(null);
				} else if (almacenamiento.getIdTipoTanque().equals(tipoTanqueRectangularLst.get(0).getIdMaestroColumna())) {
					// Rectangular
					registro.setAlto(almacenamiento.getAlto());
					registro.setIdUnidadAlto(almacenamiento.getIdUnidadAlto());
					registro.setAncho(almacenamiento.getAncho());
					registro.setIdUnidadAncho(almacenamiento.getIdUnidadAncho());
					registro.setProfundidad(almacenamiento.getProfundidad());
					registro.setIdUnidadProfundidad(almacenamiento.getIdUnidadProfundidad());

					registro.setLongitud(null);
					registro.setIdUnidadMedidaLongitud(null);
					registro.setDiametro(null);
					registro.setIdUnidadMedidaDiametro(null);
					registro.setEjeMayor(null);
					registro.setIdUnidadEjeMayor(null);
					registro.setEjeMenor(null);
					registro.setIdUnidadEjeMenor(null);
					registro.setLado(null);
					registro.setIdUnidadLado(null);
				} else if (almacenamiento.getIdTipoTanque().equals(tipoTanqueCuadradoLst.get(0).getIdMaestroColumna())) {
					// Cuadrado
					registro.setLado(almacenamiento.getLado());
					registro.setIdUnidadLado(almacenamiento.getIdUnidadLado());
					registro.setProfundidad(almacenamiento.getProfundidad());
					registro.setIdUnidadProfundidad(almacenamiento.getIdUnidadProfundidad());

					registro.setLongitud(null);
					registro.setIdUnidadMedidaLongitud(null);
					registro.setDiametro(null);
					registro.setIdUnidadMedidaDiametro(null);
					registro.setEjeMayor(null);
					registro.setIdUnidadEjeMayor(null);
					registro.setEjeMenor(null);
					registro.setIdUnidadEjeMenor(null);
					registro.setAlto(null);
					registro.setIdUnidadAlto(null);
					registro.setAncho(null);
					registro.setIdUnidadAncho(null);
				}

	            registro.setIdMaterial(almacenamiento.getIdMaterial());
	            registro.setEspesor(almacenamiento.getEspesor());
	            registro.setIdUnidadEspesor(almacenamiento.getIdUnidadEspesor());
	            registro.setIdPared(almacenamiento.getIdPared());
	            registro.setProteccionPintura(almacenamiento.getProteccionPintura());
	            registro.setProteccionCatodica(almacenamiento.getProteccionCatodica());
	            registro.setProteccionRevestimiento(almacenamiento.getProteccionRevestimiento());
	            registro.setTuberiaEnterrada(almacenamiento.getTuberiaEnterrada());
				// REQF-002 - BITMINDS - Fin
        	}
        	List<PghCompartimientoHermTemp> lista = listarPghCompartimientoTemp(almacenamiento);
        	if(registro.getIdUbicacionTanque() != null){
        		List<MaestroColumnaDTO> lstUbicacionTanqueEnSuperficie = maestroColumnaServiceNeg.findByIdMaestroColumna(registro.getIdUbicacionTanque());
        		Set<String> setApliPruebaHermeticidad = getSetAplicaPruebaHermeticidad();
        		if(setApliPruebaHermeticidad != null && setApliPruebaHermeticidad.size() > 0){
        			if(!setApliPruebaHermeticidad.contains(lstUbicacionTanqueEnSuperficie.get(0).getCodigo())){
        				for(PghCompartimientoHermTemp pghCompartimiento : lista){
                			pghCompartimiento.setFechaProxPruebHermeticidad(null);
                			pghCompartimiento.setDatosAuditoria(usuario);
                			crudService.update(pghCompartimiento);
                			//syncCompartimientoTemp(pghCompartimiento, usuario);
                		}
        			}
        		}
        	}
            crudService.update(registro);
            
            //syncAlmacenamientoTemp(registro, usuario);
            
			retorno.put("Almacenamiento",AlmacenamientoBuilder.toAlmacenamientoTempDto(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("error actualizarAlmacenamientoTanque",ex);
        }
		return retorno;
	}
	@Override
	@Transactional
	public Map<String, Object> actualizarAlmacenamientoTanque(AlmacenamientoDTO almacenamiento, UsuarioDTO usuario) {
		LOG.info("Neg actualizarAlmacenamientoTanque");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			PghAlmacenamiento registro = crudService.find(almacenamiento.getIdAlmacenamiento(), PghAlmacenamiento.class);
        	registro.setDatosAuditoria(usuario);
        	
        	if(almacenamiento.getCapacidad()!=null){
        		registro.setCapacidad(almacenamiento.getCapacidad());
        	}else{
	        	registro.setAnioFabricacion(almacenamiento.getAnioFabricacion());
	            if(almacenamiento.getIdMesFabricacion()!=null && almacenamiento.getIdMesFabricacion().getIdMaestroColumna()!=null){
	                MdiMaestroColumna maestroMes=new MdiMaestroColumna();
	                maestroMes.setIdMaestroColumna(almacenamiento.getIdMesFabricacion().getIdMaestroColumna());
	                registro.setIdMesFabricacion(maestroMes);
	            }else{
	                registro.setIdMesFabricacion(null);
	            }
	            registro.setIdUbicacionTanque(almacenamiento.getIdUbicacionTanque());
	            
	            // REQF-002 - BITMINDS - Inicio
				registro.setNumeroSerie(almacenamiento.getNumeroSerie().toUpperCase());
	            registro.setFechaInstalacion(almacenamiento.getFechaInstalacion());
	            registro.setNombreFabricante(almacenamiento.getNombreFabricante());
				registro.setIdTipoTanque(almacenamiento.getIdTipoTanque());

				List<MaestroColumnaDTO> tipoTanqueCilindricoLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_TANQUE_TANCL,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_TANQUE_TANCL_CILINDRICO);
				List<MaestroColumnaDTO> tipoTanqueElipticoLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_TANQUE_TANCL,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_TANQUE_TANCL_ELIPTICO);
				List<MaestroColumnaDTO> tipoTanqueRectangularLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_TANQUE_TANCL,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_TANQUE_TANCL_RECTANGULAR);
				List<MaestroColumnaDTO> tipoTanqueCuadradoLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_TANQUE_TANCL,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_TANQUE_TANCL_CUADRADO);

				if (almacenamiento.getIdTipoTanque().equals(tipoTanqueCilindricoLst.get(0).getIdMaestroColumna())) {
					// Cilindrico
					registro.setLongitud(almacenamiento.getLongitud());
					registro.setIdUnidadMedidaLongitud(almacenamiento.getIdUnidadMedidaLongitud());
					registro.setDiametro(almacenamiento.getDiametro());
					registro.setIdUnidadMedidaDiametro(almacenamiento.getIdUnidadMedidaDiametro());

					registro.setEjeMayor(null);
					registro.setIdUnidadEjeMayor(null);
					registro.setEjeMenor(null);
					registro.setIdUnidadEjeMenor(null);
					registro.setProfundidad(null);
					registro.setIdUnidadProfundidad(null);
					registro.setAlto(null);
					registro.setIdUnidadAlto(null);
					registro.setAncho(null);
					registro.setIdUnidadAncho(null);
					registro.setLado(null);
					registro.setIdUnidadLado(null);
				} else if (almacenamiento.getIdTipoTanque().equals(tipoTanqueElipticoLst.get(0).getIdMaestroColumna())) {
					// Eliptico
					registro.setEjeMayor(almacenamiento.getEjeMayor());
					registro.setIdUnidadEjeMayor(almacenamiento.getIdUnidadEjeMayor());
					registro.setEjeMenor(almacenamiento.getEjeMenor());
					registro.setIdUnidadEjeMenor(almacenamiento.getIdUnidadEjeMenor());
					registro.setProfundidad(almacenamiento.getProfundidad());
					registro.setIdUnidadProfundidad(almacenamiento.getIdUnidadProfundidad());

					registro.setLongitud(null);
					registro.setIdUnidadMedidaLongitud(null);
					registro.setDiametro(null);
					registro.setIdUnidadMedidaDiametro(null);
					registro.setAlto(null);
					registro.setIdUnidadAlto(null);
					registro.setAncho(null);
					registro.setIdUnidadAncho(null);
					registro.setLado(null);
					registro.setIdUnidadLado(null);
				} else if (almacenamiento.getIdTipoTanque().equals(tipoTanqueRectangularLst.get(0).getIdMaestroColumna())) {
					// Rectangular
					registro.setAlto(almacenamiento.getAlto());
					registro.setIdUnidadAlto(almacenamiento.getIdUnidadAlto());
					registro.setAncho(almacenamiento.getAncho());
					registro.setIdUnidadAncho(almacenamiento.getIdUnidadAncho());
					registro.setProfundidad(almacenamiento.getProfundidad());
					registro.setIdUnidadProfundidad(almacenamiento.getIdUnidadProfundidad());

					registro.setLongitud(null);
					registro.setIdUnidadMedidaLongitud(null);
					registro.setDiametro(null);
					registro.setIdUnidadMedidaDiametro(null);
					registro.setEjeMayor(null);
					registro.setIdUnidadEjeMayor(null);
					registro.setEjeMenor(null);
					registro.setIdUnidadEjeMenor(null);
					registro.setLado(null);
					registro.setIdUnidadLado(null);
				} else if (almacenamiento.getIdTipoTanque().equals(tipoTanqueCuadradoLst.get(0).getIdMaestroColumna())) {
					// Cuadrado
					registro.setLado(almacenamiento.getLado());
					registro.setIdUnidadLado(almacenamiento.getIdUnidadLado());
					registro.setProfundidad(almacenamiento.getProfundidad());
					registro.setIdUnidadProfundidad(almacenamiento.getIdUnidadProfundidad());

					registro.setLongitud(null);
					registro.setIdUnidadMedidaLongitud(null);
					registro.setDiametro(null);
					registro.setIdUnidadMedidaDiametro(null);
					registro.setEjeMayor(null);
					registro.setIdUnidadEjeMayor(null);
					registro.setEjeMenor(null);
					registro.setIdUnidadEjeMenor(null);
					registro.setAlto(null);
					registro.setIdUnidadAlto(null);
					registro.setAncho(null);
					registro.setIdUnidadAncho(null);
				}

	            registro.setIdMaterial(almacenamiento.getIdMaterial());
	            registro.setEspesor(almacenamiento.getEspesor());
	            registro.setIdUnidadEspesor(almacenamiento.getIdUnidadEspesor());
	            registro.setIdPared(almacenamiento.getIdPared());
	            registro.setProteccionPintura(almacenamiento.getProteccionPintura());
	            registro.setProteccionCatodica(almacenamiento.getProteccionCatodica());
	            registro.setProteccionRevestimiento(almacenamiento.getProteccionRevestimiento());
	            registro.setTuberiaEnterrada(almacenamiento.getTuberiaEnterrada());
				// REQF-002 - BITMINDS - Fin
        	}
        	List<PghCompartimiento> lista = listarPghCompartimiento(almacenamiento);
        	if(registro.getIdUbicacionTanque() != null){
        		List<MaestroColumnaDTO> lstUbicacionTanqueEnSuperficie = maestroColumnaServiceNeg.findByIdMaestroColumna(registro.getIdUbicacionTanque());
        		Set<String> setApliPruebaHermeticidad = getSetAplicaPruebaHermeticidad();
        		if(setApliPruebaHermeticidad != null && setApliPruebaHermeticidad.size() > 0){
        			if(!setApliPruebaHermeticidad.contains(lstUbicacionTanqueEnSuperficie.get(0).getCodigo())){
        				for(PghCompartimiento pghCompartimiento : lista){
                			pghCompartimiento.setFechaProxPruebHermeticidad(null);
                			pghCompartimiento.setDatosAuditoria(usuario);
                			crudService.update(pghCompartimiento);
                			syncCompartimientoTemp(pghCompartimiento, usuario);
                		}
        			}
        		}
        	}
            crudService.update(registro);
            
            syncAlmacenamientoTemp(registro, usuario);
            
			retorno.put("Almacenamiento",AlmacenamientoBuilder.toAlmacenamientoDto(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("error actualizarAlmacenamientoTanque",ex);
        }
		return retorno;
	}
	
	private PghAlmacenamientoTemp syncAlmacenamientoTemp(PghAlmacenamiento registro, UsuarioDTO usuario){
		PghAlmacenamientoTemp temporal = null;
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idAlmacenamiento", registro.getIdAlmacenamiento());
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		
		List<PghAlmacenamientoTemp> temporales = crudService.findByNamedQuery("PghAlmacenamientoTemp.findUltimoByIdAlmacenamiento", parameters);
		if( temporales.isEmpty() ){
    		temporal = AlmacenamientoBuilder.getPghAlmacenamientoTemp(registro);
            temporal.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghAlmacenamientoTemp.getNuevoItem"));
            temporal.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
            temporal.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
            temporal.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
            crudService.create(temporal);
		}else{
			temporal = AlmacenamientoBuilder.refreshPghAlmacenamientoTemp(temporales.get(0), registro);
            temporal.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
            temporal.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
            temporal.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
			temporal.setDatosAuditoria(usuario);
			crudService.merge(temporal);
		}
		return temporal;
	}

	
	private PghAlmacenamientoHermTemp syncAlmacenamientoUpdateTemp(PghAlmacenamiento registro, UsuarioDTO usuario, Long idItem){
		
		if (registro == null) {
		    throw new IllegalArgumentException("El registro no puede ser nulo");
		}
		PghAlmacenamientoHermTemp temporal = null;
		temporal = new PghAlmacenamientoHermTemp();

		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idItem", idItem);
		//parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		
		List<PghAlmacenamientoHermTemp> temporales = crudService.findByNamedQuery("PghAlmacenamientoHermTemp.findUltimoByIdAlmacenamiento", parameters);
			temporal = AlmacenamientoBuilder.refreshPghAlmacenamientoUptTemp(temporales.get(0), registro);

            temporal.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
            temporal.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
            temporal.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
			temporal.setDatosAuditoria(usuario);
			crudService.update(temporal);
//		}
		return temporal;
	}

	@Override
	@Transactional
	public AlmacenamientoDTO eliminarAlmacenamientoTanque(Long idAlmacenamiento, String estado, UsuarioDTO usuario, boolean eliminarCompartimiento) {
		AlmacenamientoDTO retorno = null;
        try{
        	PghAlmacenamiento registro = crudService.find(idAlmacenamiento, PghAlmacenamiento.class);
            registro.setEstado(estado);
            registro.setDatosAuditoria(usuario);
            crudService.update(registro);
            syncAlmacenamientoTemp(registro, usuario);
            
            retorno = AlmacenamientoBuilder.toAlmacenamientoDto(registro);
            
            if(eliminarCompartimiento){
            	CompartimientoDTO filtro = new CompartimientoDTO();
            	AlmacenamientoDTO almacenamiento = new AlmacenamientoDTO();
            	almacenamiento.setIdAlmacenamiento(idAlmacenamiento);
            	filtro.setIdAlmacenamiento(almacenamiento);
            	for(CompartimientoDTO compartimiento : listarCompartimientos(filtro)){
                    eliminarCompartimientoTanque(compartimiento, estado, usuario,true);
            	}
            }
        }catch(Exception ex){
            LOG.error("error eliminarAlmacenamientoTanque",ex);
        }
        return retorno;
	}
	
	@Override
	@Transactional
	public AlmacenamientoHerTempDTO eliminarAlmacenamientoTanqueTemp(Long idItem, String estado, UsuarioDTO usuario, boolean eliminarCompartimiento) {
		AlmacenamientoHerTempDTO retorno = null;
        try{
        	PghAlmacenamientoHermTemp registro = crudService.find(idItem, PghAlmacenamientoHermTemp.class);
            registro.setEstado(estado);
            registro.setDatosAuditoria(usuario);
            crudService.update(registro);
            //syncAlmacenamientoTemp(registro, usuario);
            
            retorno = AlmacenamientoBuilder.toAlmacenamientoTempDto(registro);
            
            if(eliminarCompartimiento){
            	CompartimientoDTO filtro = new CompartimientoDTO();
            	AlmacenamientoDTO almacenamiento = new AlmacenamientoDTO();
            	almacenamiento.setIdAlmacenamiento(idItem);
            	filtro.setIdAlmacenamiento(almacenamiento);
            	for(CompartimientoDTO compartimiento : listarCompartimientos(filtro)){
                    eliminarCompartimientoTanque(compartimiento, estado, usuario,true);
            	}
            }
        }catch(Exception ex){
            LOG.error("error eliminarAlmacenamientoTanque",ex);
        }
        return retorno;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public List<CompartimientoDTO> listarCompartimientos(CompartimientoDTO compartimientoDTO) {
		LOG.info("listarCompartimientos");
        List<CompartimientoDTO> listado=null;
        try{
        	Query query = getFindQueryCompartimiento(compartimientoDTO);
        	listado= CompartimientoBuilder.toListCompartimientoDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarCompartimientos",e);
        }
        return procesarFechaHermeticidad(listado, compartimientoDTO);
	}
	
	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public List<CompartimientoTempDTO> listarCompartimientosTemp(CompartimientoTempDTO compartimientoDTO) {
		LOG.info("listarCompartimientos");
        List<CompartimientoTempDTO> listado=null;
        try{
        	Query query = getFindQueryCompartimientoTemp(compartimientoDTO);
        	listado= CompartimientoBuilder.toListCompartimientoDtoTemp(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarCompartimientos",e);
        }
        return procesarFechaHermeticidadTemp(listado, compartimientoDTO);
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public List<CompartimientoTempDTO> listarCompartimientosTempByIdAlmacen(CompartimientoTempDTO compartimientoDTO) {
		LOG.info("listarCompartimientos");
        List<CompartimientoTempDTO> listado=null;
        try{
        	Query query = getFindQueryCompartimientoTemp(compartimientoDTO);
        	listado= CompartimientoBuilder.toListCompartimientoDtoTemp(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarCompartimientos",e);
        }
        return procesarFechaHermeticidadTemp(listado, compartimientoDTO);
	}
	
	
	@Transactional
	private List<CompartimientoDTO> procesarFechaHermeticidad(List<CompartimientoDTO> lista, CompartimientoDTO almacenamiento){
		List<CompartimientoDTO> resultado = new ArrayList<CompartimientoDTO>();
		try{
			Set<String> setAplicaPruebaHermeticidad = getSetAplicaPruebaHermeticidad();
			PghCompartimiento compart = null;
			GenericBeanDTO generic = null;
			PghAlmacenamiento registro = crudService.find(almacenamiento.getIdAlmacenamiento().getIdAlmacenamiento(), PghAlmacenamiento.class);
			List<MaestroColumnaDTO>  listaUbicacionTanque = maestroColumnaServiceNeg.findByIdMaestroColumna(registro.getIdUbicacionTanque());
			MaestroColumnaDTO ubicacionTanque = listaUbicacionTanque.get(0);
			String flag = gob.osinergmin.siguoweb.util.Constantes.VALOR_NO;
			if(setAplicaPruebaHermeticidad.contains(ubicacionTanque.getCodigo())){
				flag = gob.osinergmin.siguoweb.util.Constantes.VALOR_SI;
			}
			for(CompartimientoDTO compartimientoDTO :lista){
				if(compartimientoDTO.getIdCompartimientoSifonHacia() != null){
					compart = crudService.find(compartimientoDTO.getIdCompartimientoSifonHacia(), PghCompartimiento.class);
					generic = compart.getGenericBeanDTO();
					compartimientoDTO.setComponenteAlmacenamientoSifon(generic.getLabel());
				}
				if(flag.equals(gob.osinergmin.siguoweb.util.Constantes.VALOR_NO)){
					compartimientoDTO.setFechaProxPruebHermeticidadDDMMYYYY("NO APLICA");
				}
				resultado.add(compartimientoDTO);
			}
		}catch(Exception e){
			return lista;
		}
		return resultado;
	}
	
	@Transactional
	private List<CompartimientoTempDTO> procesarFechaHermeticidadTemp(List<CompartimientoTempDTO> lista, CompartimientoTempDTO almacenamiento){
		List<CompartimientoTempDTO> resultado = new ArrayList<CompartimientoTempDTO>();
		try{
			Set<String> setAplicaPruebaHermeticidad = getSetAplicaPruebaHermeticidad();
			PghAlmacenamiento registro =null;
			PghAlmacenamientoHermTemp registro2 =null;
			List<MaestroColumnaDTO>  listaUbicacionTanque = null;
			PghCompartimientoTemp compart = null;
			GenericBeanDTO generic = null;
			if (almacenamiento.getIdAlmacenamiento().getIdAlmacenamiento() != null) {
				 registro = crudService.find(almacenamiento.getIdAlmacenamiento().getIdAlmacenamiento(), PghAlmacenamiento.class);
				 listaUbicacionTanque = maestroColumnaServiceNeg.findByIdMaestroColumna(registro.getIdUbicacionTanque());

			}else {
				 registro2 = crudService.find(almacenamiento.getIdAlmacenamiento().getIdItem(), PghAlmacenamientoHermTemp.class);
				 listaUbicacionTanque = maestroColumnaServiceNeg.findByIdMaestroColumna(registro2.getIdUbicacionTanque());

			}
			MaestroColumnaDTO ubicacionTanque = listaUbicacionTanque.get(0);
			String flag = gob.osinergmin.siguoweb.util.Constantes.VALOR_NO;
			if(setAplicaPruebaHermeticidad.contains(ubicacionTanque.getCodigo())){
				flag = gob.osinergmin.siguoweb.util.Constantes.VALOR_SI;
			}
			for(CompartimientoTempDTO compartimientoDTO :lista){
				if(compartimientoDTO.getIdCompartimientoSifonHacia() != null){
					compart = crudService.find(compartimientoDTO.getIdCompartimientoSifonHacia(), PghCompartimientoTemp.class);
					generic = compart.getGenericBeanDTO();
					compartimientoDTO.setComponenteAlmacenamientoSifon(generic.getLabel());
				}
				if(flag.equals(gob.osinergmin.siguoweb.util.Constantes.VALOR_NO)){
					//compartimientoDTO.setFechaProxPruebHermeticidadDDMMYYYY("NO APLICA");
				}
				resultado.add(compartimientoDTO);
			}
		}catch(Exception e){
			return lista;
		}
		return resultado;
	}
	
	@Override
	@Transactional
	public Set<String> getSetAplicaPruebaHermeticidad(){
		Set<String> set = new HashSet<String>();
		List<MaestroColumnaDTO> lstTipoInstalacionAplicaPruebaHermeticidad = maestroColumnaServiceNeg.findByDominioAplicacion(gob.osinergmin.siguoweb.util.Constantes.TIPO_INSTALACION_APLICA_PRUEBA_HERMETICIDAD, gob.osinergmin.siguoweb.util.Constantes.APPLICACION);
		for(MaestroColumnaDTO aplicaPruebaHermeticidad : lstTipoInstalacionAplicaPruebaHermeticidad){
			set.add(aplicaPruebaHermeticidad.getCodigo());
		}
		return set;
	}
	
	private Query getFindQueryCompartimiento(CompartimientoDTO filtro){
		LOG.info("getFindQueryCompartimiento");
        Query query=null;
        
		try{
			if(filtro.getIdAlmacenamiento().getIdAlmacenamiento()!=null && 
					!filtro.getIdAlmacenamiento().getIdAlmacenamiento().equals("")){
                query = crudService.getEm().createNamedQuery(PghCompartimiento.FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO);
            }
			
			if(filtro.getIdAlmacenamiento().getIdAlmacenamiento()!=null && 
					!filtro.getIdAlmacenamiento().getIdAlmacenamiento().equals("")){
				query.setParameter("estado", "1");
	        	query.setParameter("idAlmacenamiento",filtro.getIdAlmacenamiento().getIdAlmacenamiento());
	        }
			
		}catch(Exception e){
			LOG.error("Error getFindQueryCompartimiento: "+e.getMessage());
		}
		
		return query;
	}

	private Query getFindQueryCompartimientoTemp(CompartimientoTempDTO filtro){
		LOG.info("getFindQueryCompartimiento");
        Query query=null;
        
		try{
			if(filtro.getIdAlmacenamiento().getIdItem()!=null && 
					!filtro.getIdAlmacenamiento().getIdItem().equals("")){                
                query = crudService.getEm().createNamedQuery(PghCompartimientoHermTemp.FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO);
				query.setParameter("estado", "1");
	        	query.setParameter("idAlmacenamientoItem",filtro.getIdAlmacenamiento().getIdItem());
            }
			
			if(filtro.getIdAlmacenamiento().getIdAlmacenamiento()!=null && 
					!filtro.getIdAlmacenamiento().getIdAlmacenamiento().equals("")){                
				query = crudService.getEm().createNamedQuery(PghCompartimientoHermTemp.FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO_BY_ID_ALMACENAMIENTO);
				query.setParameter("estado", "1");
	        	query.setParameter("idAlmacenamiento",filtro.getIdAlmacenamiento().getIdAlmacenamiento());
	        }
			
		}catch(Exception e){
			LOG.error("Error getFindQueryCompartimiento: "+e.getMessage());
		}
		
		return query;
	}
	// REQF-002 - BITMINDS - Inicio
	@Override
	@Transactional
	public void updateTanqueClTipoEstado(
			CompartimientoDTO compartimientoDto, ProductoXCompartimientoDTO productoXCompartimientoDto, UsuarioDTO usuarioDto) {
		List<PghCompartimiento> pghCompartimientoLst = null;
		PghAlmacenamiento pghAlmacenamiento = null;
		if (compartimientoDto != null) {
			pghAlmacenamiento =
					crudService.find(compartimientoDto.getIdAlmacenamiento().getIdAlmacenamiento(), PghAlmacenamiento.class);
			pghCompartimientoLst = pghAlmacenamiento.getPghCompartimientoList();
		} else if (productoXCompartimientoDto != null) {
			PghCompartimiento pghCompartimiento =
					crudService.find(productoXCompartimientoDto.getIdCompartimiento(), PghCompartimiento.class);
			pghAlmacenamiento = pghCompartimiento.getIdAlmacenamiento();
			pghCompartimientoLst = pghAlmacenamiento.getPghCompartimientoList();
		}
		List<MaestroColumnaDTO> tipoEstadoProductoOperativoLst =
				maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
						gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
						gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
						gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_OPERATIVO);

		List<MaestroColumnaDTO> tipoEstadoTanClOperativoLst =
				maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
						gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_TANCL,
						gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
						gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_TANCL_OPERATIVO);

		List<MaestroColumnaDTO> tipoEstadoTanClOperativoParcialLst =
				maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
						gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_TANCL,
						gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
						gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_TANCL_OPERATIVOPARCIAL);

		List<MaestroColumnaDTO> tipoEstadoTanClInoperativoLst =
				maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
						gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_TANCL,
						gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
						gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_TANCL_INOPERATIVO);

		int compartimientosEstadoZero = 0;
		int compartimientoEstadoActivo = 0;
		int compartimientoSinProductos = 0;
		int compartimientoProductoActivo = 0;
		int compartimientoProductoInactivo = 0;
		int compartimientoProductoEstadoZero = 0;
		for (PghCompartimiento pghCompartimiento: pghCompartimientoLst) {
			if (pghCompartimiento.getEstado().equals(ConstantesWeb.CONSTANTE_INACTIVO)) {
				compartimientosEstadoZero++;
			} else {
				compartimientoEstadoActivo++;
				if (pghCompartimiento.getPghProductoXCompartimientoList().size() == 0) {
					compartimientoSinProductos++;
				} else {
					List<PghProductoXCompartimiento> pghProductoXCompartimientoLst =
							pghCompartimiento.getPghProductoXCompartimientoList();
					for (PghProductoXCompartimiento pghProductoXCompartimiento : pghProductoXCompartimientoLst) {
						if (pghProductoXCompartimiento.getEstado().equals(ConstantesWeb.CONSTANTE_INACTIVO)) {
							compartimientoProductoEstadoZero++;
						} else {
							if(pghProductoXCompartimiento.getIdTipoEstado()!= null) {
							if (pghProductoXCompartimiento.getIdTipoEstado().equals(tipoEstadoProductoOperativoLst.get(0).getIdMaestroColumna())) {
								compartimientoProductoActivo++;
							} else {
								compartimientoProductoInactivo++;
							}
 						}
					}
							
					}
				}
			}
		}
		if (pghCompartimientoLst.size() == compartimientosEstadoZero) {
			pghAlmacenamiento.setIdTipoEstado(new MdiMaestroColumna(tipoEstadoTanClInoperativoLst.get(0).getIdMaestroColumna()));
		} else {
			if (compartimientoEstadoActivo == compartimientoSinProductos) {
				pghAlmacenamiento.setIdTipoEstado(new MdiMaestroColumna(tipoEstadoTanClInoperativoLst.get(0).getIdMaestroColumna()));
			} else {
				if (compartimientoEstadoActivo == compartimientoProductoActivo) {
					pghAlmacenamiento.setIdTipoEstado(new MdiMaestroColumna(tipoEstadoTanClOperativoLst.get(0).getIdMaestroColumna()));
				} else {
					if (compartimientoEstadoActivo == compartimientoProductoInactivo) {
						pghAlmacenamiento.setIdTipoEstado(new MdiMaestroColumna(tipoEstadoTanClInoperativoLst.get(0).getIdMaestroColumna()));
					} else {
						pghAlmacenamiento.setIdTipoEstado(new MdiMaestroColumna(tipoEstadoTanClOperativoParcialLst.get(0).getIdMaestroColumna()));
					}
				}
			}
		}
		pghAlmacenamiento.setDatosAuditoria(usuarioDto);
		crudService.update(pghAlmacenamiento);
		syncAlmacenamientoTemp(pghAlmacenamiento, usuarioDto);
	}
	// REQF-002 - BITMINDS - Fin

	@Override
	@Transactional
	public Map<String, Object> guardarCompartimientoTanque(CompartimientoDTO compartimiento, UsuarioDTO usuario){
		LOG.info("Neg guardarCompartimientoTanque");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			retorno=actualizarAlmacenamientoTanque(compartimiento.getIdAlmacenamiento(), usuario);
			PghCompartimiento registro = CompartimientoBuilder.getPghCompartimiento(compartimiento);
        	registro.setDatosAuditoria(usuario);
        	registro.setFechaActualizacion(new Date());
        	registro.setFechaCreacion(new Date());
//        	registro.setUsuarioCreacion(usuario.getCodigo());
//        	registro.setUsuarioActualizacion(usuario.getCodigo());
//        	registro.setTerminalCreacion(usuario.getTerminal());
//        	registro.setTerminalActualizacion(usuario.getTerminal());

        	registro.setEstado(ConstantesWeb.ESTADO_ACTIVO);
        	// REQF-002 - BITMINDS - Inicio
			List<MaestroColumnaDTO> tipoEstadoProductoInoperativoLst =
					maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
							gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
							gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
							gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_INOPERATIVO);
			registro.setIdTipoEstado(
			        new MdiMaestroColumna(tipoEstadoProductoInoperativoLst.get(0).getIdMaestroColumna()));
			// REQF-002 - BITMINDS - Fin
			synchronized (this) {
				BigInteger numeroCompartimiento = getNumeroCompartimiento(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
				registro.setNumero(numeroCompartimiento);
				registro = crudService.create(registro);
				
				syncCompartimientoTemp(registro, usuario);
				
				retorno.put("Compartimiento",CompartimientoBuilder.toCompartimientoDto(registro));
			}
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("error guardarCompartimientoTanque",ex);
        }
		return retorno;
	}
	
	@SuppressWarnings("unchecked")
	@Transactional
	private BigInteger getNumeroCompartimiento(Long idAlmacenamiento){
		BigInteger respuesta = BigInteger.ZERO;
		StringBuilder sqlNativeQuery = new StringBuilder();
		sqlNativeQuery.append("SELECT ");
		sqlNativeQuery.append("COUNT(0)+1, MAX(C.NUMERO)+1 ");
		sqlNativeQuery.append("FROM ");
		sqlNativeQuery.append("PGH_COMPARTIMIENTO C ");
		sqlNativeQuery.append("WHERE ");
		sqlNativeQuery.append("C.ID_ALMACENAMIENTO  = :idAlmacenamiento ");
		sqlNativeQuery.append("AND C.ESTADO = '1' ");
		List<Object[]> lstObj = crudService.findByNativeQuery(sqlNativeQuery.toString(), QueryParameter.with("idAlmacenamiento", idAlmacenamiento).parameters());
		if(lstObj != null && lstObj.size() >0){
			Object[] arrObj = lstObj.get(0);
		    if(arrObj[0] != null ){
		    	if(arrObj[1] != null){
		    		respuesta = new BigInteger(arrObj[1].toString());
		    	}else{
		    		respuesta = new BigInteger(arrObj[0].toString());
		    	}
		    }
		}
		return respuesta;
	}
	
	@Override
	@Transactional
	public Map<String, Object> actualizarCompartimientoTanque(CompartimientoDTO compartimiento, UsuarioDTO usuario) {
		LOG.info("Neg actualizarCompartimientoTanque");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			retorno=actualizarAlmacenamientoTanque(compartimiento.getIdAlmacenamiento(), usuario);
			PghCompartimiento registro = crudService.find(compartimiento.getIdCompartimiento(), PghCompartimiento.class);
        	registro.setDatosAuditoria(usuario);
        	
        	MdiUnidadMedida unidad = new MdiUnidadMedida();
        	unidad.setIdUnidadMedida(compartimiento.getIdUnidMediCompartimiento().getIdUnidadMedida());
        	registro.setIdUnidMediCompartimiento(unidad);
        	registro.setNumero(compartimiento.getNumero());
        	registro.setExclusivo(compartimiento.getExclusivo());
        	registro.setSistemaRecVapores(compartimiento.getSistemaRecVapores());
        	registro.setCapacidad(compartimiento.getCapacidad());
        	registro.setFechaProxPruebHermeticidad(compartimiento.getFechaProxPruebHermeticidad());
        	registro.setIdCompartimientoSifonHacia(compartimiento.getIdCompartimientoSifonHacia());
        	
        	// REQF-002 - BTIMINDS - Inicio
			if (compartimiento.getIdTipoEstado() != null) {
				registro.setIdTipoEstado(new MdiMaestroColumna(compartimiento.getIdTipoEstado().getIdMaestroColumna()));
			} else {
				List<MaestroColumnaDTO> tipoEstadoProductoInoperativoLst =
						maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
								gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
								gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
								gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_INOPERATIVO);
				registro.setIdTipoEstado(
						new MdiMaestroColumna(tipoEstadoProductoInoperativoLst.get(0).getIdMaestroColumna()));
			}
			// REQF-002 - BTIMINDS - Fin
            crudService.update(registro);
            
            syncCompartimientoTemp(registro, usuario);
             
			retorno.put("Compartimiento",CompartimientoBuilder.toCompartimientoDto(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("error actualizarCompartimientoTanque",ex);
        }
		return retorno;
	}
	
	private PghCompartimientoTemp syncCompartimientoTemp(PghCompartimiento registro, UsuarioDTO usuario){
		PghCompartimientoTemp result = null;
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idCompartimiento", registro.getIdCompartimiento());
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		
		List<PghCompartimientoTemp> temporales = crudService.findByNamedQuery("PghCompartimientoTemp.findUltimoByIdCompartimiento", parameters);
		if( temporales.isEmpty() ){
			PghAlmacenamientoTemp almacenamientoTemporal = getAlmacenamientoTemporal(registro.getIdAlmacenamiento().getIdAlmacenamiento(), usuario);
		
			result = CompartimientoBuilder.getPghCompartimientoTemp(registro);
	        result.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghCompartimientoTemp.getNuevoItem"));
	        result.setIdAlmacenamientoItem(almacenamientoTemporal.getIdItem());
	        result.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
	        result.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
	        result.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
			if( registro.getIdCompartimientoSifonHacia() != null ){
				PghCompartimientoTemp compartimientoSifonHacia = getCompartimientoTemporal(registro.getIdCompartimientoSifonHacia(), usuario);
				result.setIdCompartimientoSifonHacia(compartimientoSifonHacia.getIdItem());
			}
	        crudService.create(result);
		}else{
			result = CompartimientoBuilder.refreshPghCompartimientoTemp(temporales.get(0), registro);
	        result.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
	        result.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
	        result.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
			result.setDatosAuditoria(usuario);
			if( registro.getIdCompartimientoSifonHacia() != null ){
				PghCompartimientoTemp compartimientoSifonHacia = getCompartimientoTemporal(registro.getIdCompartimientoSifonHacia(), usuario);
				result.setIdCompartimientoSifonHacia(compartimientoSifonHacia.getIdItem());
			}
			crudService.merge(result);
		}
		return result;
	}

	private PghCompartimientoHermTemp syncCompartimientoUpdateTemp(PghCompartimiento registro, UsuarioDTO usuario, Long idItem){
		PghCompartimientoHermTemp result = null;
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idItem", idItem);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		
		List<PghCompartimientoHermTemp> temporales = crudService.findByNamedQuery("PghCompartimientoHermTemp.findUltimoByIdCompartimiento", parameters);
			
			if (temporales.get(0).getIdCompartimiento() == null) {
				temporales.get(0).setIdCompartimiento(registro.getIdCompartimiento());
			}
		
			result = CompartimientoBuilder.refreshPghCompartimientoUpdateTemp(temporales.get(0), registro);
			result.setIdTipoEstado(temporales.get(0).getIdTipoEstado());
	        result.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
	        result.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
	        result.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
			result.setDatosAuditoria(usuario);
			if( registro.getIdCompartimientoSifonHacia() != null ){
				PghCompartimientoTemp compartimientoSifonHacia = getCompartimientoTemporalUpdate(registro.getIdCompartimientoSifonHacia(), usuario);
				result.setIdCompartimientoSifonHacia(compartimientoSifonHacia.getIdItem());
			}
			crudService.update(result);
		
		return result;
	}

	private PghAlmacenamientoTemp getAlmacenamientoTemporal(Long idAlmacenamiento, UsuarioDTO usuario){
		PghAlmacenamientoTemp almacenamientoTemporal = null;
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idAlmacenamiento", idAlmacenamiento);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		List<PghAlmacenamientoTemp> almacenamientoTemporales = crudService.findByNamedQuery("PghAlmacenamientoTemp.findUltimoByIdAlmacenamiento", parameters);
		if( almacenamientoTemporales.isEmpty() ){
			PghAlmacenamiento almacenamiento = crudService.find(idAlmacenamiento, PghAlmacenamiento.class);
			almacenamientoTemporal = syncAlmacenamientoTemp(almacenamiento, usuario);
		}else{
			almacenamientoTemporal = almacenamientoTemporales.get(0);
		}
		return almacenamientoTemporal;
	}
	
	private PghCompartimientoTemp getCompartimientoTemporal(Long idCompartimiento, UsuarioDTO usuario){
		PghCompartimientoTemp result = null;
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idCompartimiento", idCompartimiento);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		List<PghCompartimientoTemp> temporales = crudService.findByNamedQuery("PghCompartimientoTemp.findUltimoByIdCompartimiento", parameters);
		if( temporales.isEmpty() ){
			PghCompartimiento compartimiento = crudService.find(idCompartimiento, PghCompartimiento.class);
			result = syncCompartimientoTemp(compartimiento, usuario);
		}else{
			result = temporales.get(0);
		}
		return result;
	}
	
	private PghCompartimientoTemp getCompartimientoTemporalUpdate(Long idItem, UsuarioDTO usuario){
		PghCompartimientoTemp result = null;
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idCompartimiento", idItem);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		List<PghCompartimientoTemp> temporales = crudService.findByNamedQuery("PghCompartimientoTemp.findUltimoByIdCompartimiento", parameters);
		
		
		if( temporales.isEmpty() ){
			PghCompartimiento compartimiento = crudService.find(idItem, PghCompartimiento.class);
			result = syncCompartimientoTemp(compartimiento, usuario);
		}else{
			result = temporales.get(0);
		}
		return result;
	}
	
	@Override
	@Transactional
	public CompartimientoDTO eliminarCompartimientoTanque(CompartimientoDTO compartimiento, String estado, UsuarioDTO usuario, boolean eliminarProducto) {
		CompartimientoDTO retorno = null;
        try{
        	actualizarAlmacenamientoTanque(compartimiento.getIdAlmacenamiento(), usuario);
        	PghCompartimiento registro = crudService.find(compartimiento.getIdCompartimiento(), PghCompartimiento.class);
            registro.setEstado(estado);
            registro.setDatosAuditoria(usuario);
            registro.setIdCompartimientoSifonHacia(null);
            crudService.update(registro);
            syncCompartimientoTemp(registro, usuario);
            
            retorno = CompartimientoBuilder.toCompartimientoDto(registro);
            if(eliminarProducto){
            	ProductoXCompartimientoDTO filtro = new ProductoXCompartimientoDTO();
            	filtro.setIdCompartimiento(compartimiento.getIdCompartimiento());
            	for(ProductoXCompartimientoDTO productoXCompartimiento : listarProductosXCompartimiento(filtro)){
                    eliminarProductoXCompartimiento(productoXCompartimiento.getIdProductoXCompartimiento(), ConstantesWeb.CONSTANTE_INACTIVO, usuario);
            	}
            }
        }catch(Exception ex){
            LOG.error("error eliminarCompartimientoTanque",ex);
        }
        return retorno;
		
	}
	
	@Override
	@Transactional
	public CompartimientoTempDTO eliminarCompartimientoTanqueTemp(CompartimientoTempDTO compartimiento, String estado, UsuarioDTO usuario, boolean eliminarProducto) {
		CompartimientoTempDTO retorno = null;
        try{
        	actualizarAlmacenamientoTanqueTemp(compartimiento.getIdAlmacenamiento(), usuario);
        	PghCompartimientoHermTemp registro = crudService.find(compartimiento.getIdItem(), PghCompartimientoHermTemp.class);
            registro.setEstado(estado);
            registro.setDatosAuditoria(usuario);
            registro.setIdCompartimientoSifonHacia(null);
            crudService.update(registro);
            //syncCompartimientoTemp(registro, usuario);
            
            retorno = CompartimientoBuilder.toCompartimientoDtoTemp(registro);
            if(eliminarProducto){
            	ProductoXCompartimientoDTO filtro = new ProductoXCompartimientoDTO();
            	filtro.setIdCompartimiento(compartimiento.getIdCompartimiento());
            	for(ProductoXCompartimientoDTO productoXCompartimiento : listarProductosXCompartimiento(filtro)){
                    eliminarProductoXCompartimiento(productoXCompartimiento.getIdProductoXCompartimiento(), ConstantesWeb.CONSTANTE_INACTIVO, usuario);
            	}
            }
        }catch(Exception ex){
            LOG.error("error eliminarCompartimientoTanque",ex);
        }
        return retorno;
		
	}
	
	@Override
	@Transactional
	public List<ProductoXCompartimientoDTO> listarProductosXCompartimiento(ProductoXCompartimientoDTO productoXCompartimiento) {
		LOG.info("listarTanques");
        List<ProductoXCompartimientoDTO> listado=null;
        try{
        	Query query = getFindQueryProductoXCompartimiento(productoXCompartimiento);
            
        	listado= ProductoXCompartimientoBuilder.toListProductosXCompartimientoDto(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarProductosXCompartimiento",e);
        }
        return listado;
	}
	
	@Override
	@Transactional
	public List<ProductoXCompartimientoTempDTO> listarProductosXCompartimientoTemp(ProductoXCompartimientoTempDTO productoXCompartimiento) {
		LOG.info("listarTanques");
        List<ProductoXCompartimientoTempDTO> listado=null;
        try{
        	Query query = getFindQueryProductoXCompartimientoTemp(productoXCompartimiento);
            
        	listado= ProductoXCompartimientoBuilder.toListProductosXCompartimientoDtoTemp(query.getResultList());
        }catch(Exception e){
            LOG.error("error en listarProductosXCompartimiento",e);
        }
        return listado;
	}
	
	@Override
	@Transactional
	public ProductoXCompartimientoTempDTO getProductosXCompartimientoTemp(ProductoXCompartimientoTempDTO productoXCompartimiento) {
		LOG.info("listarTanques");
        ProductoXCompartimientoTempDTO listado=null;
        try{
        	Query query = getFindQueryProductoXCompartimientoTemp(productoXCompartimiento);
        	
        	List<PghProductoXCompartimientoTemp> resultados = query.getResultList();

	        if (!resultados.isEmpty()) {
	        	listado = ProductoXCompartimientoBuilder.toListProductosXCompartimientoUptDtoTemp(resultados.get(0));
	        } else {
	            LOG.warn("No se encontraron resultados para el ID: " + productoXCompartimiento);
	        }
	        
        }catch(Exception e){
            LOG.error("error en listarProductosXCompartimiento",e);
        }
        return listado;
	}
	
	
	private Query getFindQueryProductoXCompartimiento(ProductoXCompartimientoDTO filtro){
		LOG.info("getFindQueryProductoXCompartimiento");
        Query query=null;
        
		try{
			if(filtro.getIdCompartimiento()!=null && !filtro.getIdCompartimiento().equals("")){
                query = crudService.getEm().createNamedQuery("PghProductoXCompartimiento.findByCompartimientoProducto");
            }
			
			if(filtro.getIdCompartimiento()!=null && !filtro.getIdCompartimiento().equals("")){
	        	query.setParameter("idCompartimiento",filtro.getIdCompartimiento());
	        }
			
		}catch(Exception e){
			LOG.error("Error getFindQueryProductoXCompartimiento: "+e.getMessage());
		}
		
		return query;
	}

	private Query getFindQueryProductoXCompartimientoTemp(ProductoXCompartimientoTempDTO filtro){
		LOG.info("getFindQueryProductoXCompartimientoTemp");
        Query query=null;
        
		try{
			if(filtro.getIdItem()!=null && !filtro.getIdItem().equals("")){
                query = crudService.getEm().createNamedQuery("PghProductoXCompartimientoTemp.findByCompartimientoProducto");
            }
			
			if(filtro.getIdItem()!=null && !filtro.getIdItem().equals("")){
	        	query.setParameter("idCompartimientoItem",filtro.getIdItem());
	        }
			
			if(filtro.getCompartimiento().getIdItem()!=null && !filtro.getCompartimiento().getIdItem().equals("")){
                query = crudService.getEm().createNamedQuery("PghProductoXCompartimientoTemp.findUltimoByIdCompartimientoItem");
	        	query.setParameter("idCompartimientoItem",filtro.getCompartimiento().getIdItem());
            }
			
			
		}catch(Exception e){
			LOG.error("Error getFindQueryProductoXCompartimientoTemp: "+e.getMessage());
		}
		
		return query;
	}

	@Override
	@Transactional
	public Map<String, Object> guardarProductoXCompartimiento(ProductoXCompartimientoDTO productoXCompartimiento, 
			Long idProductoXCompartimientoExistente, UsuarioDTO usuario) {
		LOG.info("Neg guardarProductoXCompartimiento");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			if(idProductoXCompartimientoExistente!=null){
				eliminarProductoXCompartimiento(idProductoXCompartimientoExistente, ConstantesWeb.CONSTANTE_INACTIVO, usuario);
			}
			PghProductoXCompartimiento registro = ProductoXCompartimientoBuilder.getPghProductoXCompartimiento(productoXCompartimiento);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(ConstantesWeb.ESTADO_ACTIVO);
        	// REQF-002 - BITMINDS - Inicio
			List<MaestroColumnaDTO> tipoEstadoProductoOperativoLst =
					maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
							gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
							gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
							gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_OPERATIVO);
        	registro.setIdTipoEstado(tipoEstadoProductoOperativoLst.get(0).getIdMaestroColumna());
            // REQF-002 - BITMINDS - Fin
        	crudService.create(registro);
        	
        	syncProductoXCompartimientoTemp(registro, usuario);
        		
			retorno.put("ProductoXCompartimiento",ProductoXCompartimientoBuilder.toProductoXCompartimientoDto(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("error guardarProductoXCompartimiento",ex);
        }
		return retorno;
	}
	
	@Transactional
	public Map<String, Object> guardarProductoXCompartimientoTemp(ProductoXCompartimientoDTO productoXCompartimiento, 
			Long idProductoXCompartimientoExistente, UsuarioDTO usuario) {
		LOG.info("Neg guardarProductoXCompartimiento");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			if(idProductoXCompartimientoExistente!=null){
				eliminarProductoXCompartimiento(idProductoXCompartimientoExistente, ConstantesWeb.CONSTANTE_INACTIVO, usuario);
			}
			PghProductoXCompartimiento registro = ProductoXCompartimientoBuilder.getPghProductoXCompartimiento(productoXCompartimiento);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(ConstantesWeb.ESTADO_ACTIVO);
        	// REQF-002 - BITMINDS - Inicio
			List<MaestroColumnaDTO> tipoEstadoProductoOperativoLst =
					maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
							gob.osinergmin.siguoweb.util.Constantes.DOMINIO_TIPO_ESTADO_PRODUCTO,
							gob.osinergmin.siguoweb.util.Constantes.APPLICACION,
							gob.osinergmin.siguoweb.util.Constantes.CODIGO_TIPO_ESTADO_PRODUCTO_OPERATIVO);
        	registro.setIdTipoEstado(tipoEstadoProductoOperativoLst.get(0).getIdMaestroColumna());
            // REQF-002 - BITMINDS - Fin
        	crudService.create(registro);
        	
        	syncProductoXCompartimientoTemp(registro, usuario);
        		
			retorno.put("ProductoXCompartimiento",ProductoXCompartimientoBuilder.toProductoXCompartimientoDto(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("error guardarProductoXCompartimiento",ex);
        }
		return retorno;
	}
	
	// REQF-002 - BITMINDS - Inicio
	@Override
	@Transactional
	public Map<String, Object> updateProductoXCompartimiento(
			CompartimientoDTO compartimientoDto, UsuarioDTO usuarioDto, ProductoXCompartimientoDTO productoXCompartimientoDto){
		Map<String, Object> resultado = new HashMap<String, Object>();
		try{
			PghProductoXCompartimiento pghProductoXCompartimiento =
					crudService.find(productoXCompartimientoDto.getIdProductoXCompartimiento(), PghProductoXCompartimiento.class);
			pghProductoXCompartimiento.setIdTipoEstado(productoXCompartimientoDto.getIdTipoEstado());
			pghProductoXCompartimiento.setDatosAuditoria(usuarioDto);
			crudService.update(pghProductoXCompartimiento);
			
			syncProductoXCompartimientoTemp(pghProductoXCompartimiento, usuarioDto);
			
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
		}catch(Exception ex){
			resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("Error - updateProductoXCompartimiento",ex);
        }
		return resultado;
	};
	
	private void syncProductoXCompartimientoTemp(PghProductoXCompartimiento productoXCompartimiento, UsuarioDTO usuarioDto){
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idProductoXCompartimiento", productoXCompartimiento.getIdProductoXCompartimiento());
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		List<PghProductoXCompartimientoTemp> temporales = crudService.findByNamedQuery("PghProductoXCompartimientoTemp.findUltimoByIdProductoCompartimiento", parameters);
		if( temporales.isEmpty() ){
			parameters = new HashMap<String, Object>();
			parameters.put("idCompartimiento", productoXCompartimiento.getIdCompartimiento().getIdCompartimiento());
			parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
			PghCompartimientoTemp compartimientoTemporal = (PghCompartimientoTemp) crudService.findByNamedQuerySingleResult("PghCompartimientoTemp.findUltimoByIdCompartimiento", parameters);

			PghProductoXCompartimientoTemp temporal = CompartimientoBuilder.getPghProductoXCompartimientoTemp(productoXCompartimiento);
	        temporal.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghProductoXCompartimientoTemp.getNuevoItem"));
	        temporal.getIdCompartimiento().setIdCompartimiento(compartimientoTemporal.getIdCompartimiento());
	        temporal.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
	        temporal.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
	        temporal.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
	        crudService.create(temporal);
		}else{
			PghProductoXCompartimientoTemp temporal = CompartimientoBuilder.refreshPghProductoXCompartimientoTemp(temporales.get(0), productoXCompartimiento);
			temporal.setDatosAuditoria(usuarioDto);
			temporal.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
			temporal.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
			temporal.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI);
			crudService.update(temporal);
		}
	}
	
	@SuppressWarnings("unchecked")
	private void syncProductoXCompartimientoUpdateTemp(PghProductoXCompartimiento productoXCompartimiento, CompartimientoTempDTO compartimiento, UsuarioDTO usuarioDto){
		List<PghProductoXCompartimientoTemp> temporales =null;
		//for (ProductoXCompartimientoTempDTO pro :  compartimiento) {
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("idCompartimientoItem", compartimiento.getIdItem());
			//parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
			temporales = crudService.findByNamedQuery("PghProductoXCompartimientoTemp.findUltimoByIdCompartimientoItem", parameters);

		//}

			PghProductoXCompartimientoTemp temporal = CompartimientoBuilder.refreshPghProductoXCompartimientoTemp(temporales.get(0), productoXCompartimiento);
			temporal.setDatosAuditoria(usuarioDto);
			temporal.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
			temporal.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
			temporal.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI);
			crudService.update(temporal);
		
	}
	
	// REQF-002 - BITMINDS - Fin
	@Override
	@Transactional
	public ProductoXCompartimientoDTO eliminarProductoXCompartimiento(Long idProductoXCompartimiento, 
			String estado,UsuarioDTO usuario) {
		ProductoXCompartimientoDTO retorno = null;
        try{
        	PghProductoXCompartimiento registro = crudService.find(idProductoXCompartimiento, PghProductoXCompartimiento.class);
            registro.setEstado(estado);
            registro.setDatosAuditoria(usuario);
            crudService.update(registro);
            syncProductoXCompartimientoTemp(registro, usuario);
            
            retorno = ProductoXCompartimientoBuilder.toProductoXCompartimientoDto(registro);
            if(registro.getIdCompartimiento() != null){
            	PghCompartimiento compartimiento = crudService.find(registro.getIdCompartimiento().getIdCompartimiento(), PghCompartimiento.class);
            	compartimiento.setDatosAuditoria(usuario);
            	compartimiento.setIdCompartimientoSifonHacia(null);
            	crudService.update(compartimiento);
            	syncCompartimientoTemp(compartimiento, usuario);
            }
        }catch(Exception ex){
            LOG.error("error eliminarCompartimientoTanque",ex);
        }
        return retorno;
	}
	/* OSINE_SFS-598 - RSIS 11 - Fin */
	
	@Override
	@Transactional(rollbackFor=AlmacenamientoException.class)
	public Long guardarAlmacenamiento(AlmacenamientoViewDTO almacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
		LOG.info("inicio guardarAlmacenamiento");
		Long idAlmacenamiento = null;
		try{
			PghAlmacenamiento mdiAlmacenamiento = AlmacenamientoBuilder.getPghAlmacenamiento(almacenamiento);
			mdiAlmacenamiento.setEstado("1");
			mdiAlmacenamiento.setDatosAuditoria(usuario);			
			mdiAlmacenamiento = crudService.create(mdiAlmacenamiento);
			idAlmacenamiento = mdiAlmacenamiento.getIdAlmacenamiento();
			LOG.info("fin guardarAlmacenamiento");
		}catch(Exception ex){
			LOG.error("error guardarAlmacenamiento", ex);
			throw new AlmacenamientoException(ex);
		}
		return idAlmacenamiento;
	}

	@Override
	@Transactional(rollbackFor=AlmacenamientoException.class)
	public Long editarAlmacenamiento(AlmacenamientoViewDTO almacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
		LOG.info("inicio editarAlmacenamiento");
		Long idAlmacenamiento = null;
		try{
			PghAlmacenamiento mdiAlmStored = crudService.find(almacenamiento.getIdAlmacenamiento(),PghAlmacenamiento.class);
			if(mdiAlmStored==null){
				throw new AlmacenamientoException("No existe almacenamiento con id = "+almacenamiento.getIdAlmacenamiento());
			}
			PghAlmacenamiento mdiAlmacenamiento = AlmacenamientoBuilder.getPghAlmacenamientoMerged(almacenamiento,mdiAlmStored);
			mdiAlmacenamiento.setEstado("1");
			mdiAlmacenamiento.setDatosAuditoria(usuario);
			mdiAlmacenamiento = crudService.update(mdiAlmacenamiento);
			idAlmacenamiento = mdiAlmacenamiento.getIdAlmacenamiento();

			LOG.info("fin editarAlmacenamiento");
		}catch(AlmacenamientoException ex){
			LOG.error("error editarAlmacenamiento", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error editarAlmacenamiento", ex);
			throw new AlmacenamientoException(ex);
		}
		return idAlmacenamiento;
	}

//eliminado logico
//	@Override
//	@Transactional(rollbackFor=AlmacenamientoException.class)
//	public Long eliminarAlmacenamiento(Long idAlmacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
//		LOG.info("inicio eliminarAlmacenamiento");		
//		try{
//			PghAlmacenamiento mdiAlmacenmiento = crudService.find(idAlmacenamiento, PghAlmacenamiento.class);
//			if(mdiAlmacenmiento!=null){
//				mdiAlmacenmiento.setEstado("0");
//				mdiAlmacenmiento.setDatosAuditoria(usuario);
//				mdiAlmacenmiento = crudService.update(mdiAlmacenmiento);
//				for(PghCompartimiento pghComItem : mdiAlmacenmiento.getPghCompartimientoList()){
//					pghComItem.setEstado("0");
//					pghComItem.setDatosAuditoria(usuario);
//					pghComItem = crudService.update(pghComItem);
//					for(PghProductoXCompartimiento pghProdComItem : pghComItem.getPghProductoXCompartimientoList()){
//						pghProdComItem.setEstado("0");
//						pghProdComItem.setDatosAuditoria(usuario);
//						pghProdComItem = crudService.update(pghProdComItem);
//					}
//				}
//				
//				idAlmacenamiento = mdiAlmacenmiento.getIdAlmacenamiento();
//			}else{
//				throw new AlmacenamientoException("id almacenamiento no encontrado");
//			}
//			LOG.info("fin eliminarAlmacenamiento");
//		}catch(AlmacenamientoException ex){
//			LOG.error("error eliminarAlmacenamiento", ex);
//			throw ex;
//		}catch(Exception ex){
//			LOG.error("error eliminarAlmacenamiento", ex);
//			throw new AlmacenamientoException(ex);
//		}
//		return idAlmacenamiento;
//	}
	
	@Override
	@Transactional(rollbackFor=AlmacenamientoException.class)
	public Long eliminarAlmacenamiento(Long idAlmacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
		LOG.info("inicio eliminarAlmacenamiento");		
		try{
			PghAlmacenamiento mdiAlmacenmiento = crudService.find(idAlmacenamiento, PghAlmacenamiento.class);
			if(mdiAlmacenmiento!=null){
				mdiAlmacenmiento.setEstado("0");
				mdiAlmacenmiento.setDatosAuditoria(usuario);
				mdiAlmacenmiento = crudService.update(mdiAlmacenmiento);
				for(PghCompartimiento pghComItem : mdiAlmacenmiento.getPghCompartimientoList()){
					pghComItem.setEstado("0");
					pghComItem.setDatosAuditoria(usuario);
					pghComItem = crudService.update(pghComItem);
					for(PghProductoXCompartimiento pghProdComItem : pghComItem.getPghProductoXCompartimientoList()){
						pghProdComItem.setEstado("0");
						pghProdComItem.setDatosAuditoria(usuario);
						pghProdComItem = crudService.update(pghProdComItem);
					}
				}
				
				idAlmacenamiento = mdiAlmacenmiento.getIdAlmacenamiento();
			}else{
				throw new AlmacenamientoException("id almacenamiento no encontrado");
			}
			LOG.info("fin eliminarAlmacenamiento");
		}catch(AlmacenamientoException ex){
			LOG.error("error eliminarAlmacenamiento", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error eliminarAlmacenamiento", ex);
			throw new AlmacenamientoException(ex);
		}
		return idAlmacenamiento;
	}

	@Override
	@Transactional(rollbackFor=AlmacenamientoException.class)
	public CompartimientoViewDTO guardarCompartimiento(CompartimientoViewDTO compartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
		LOG.info("inicio guardarCompartimiento");
		CompartimientoViewDTO compView = null;
		try{
			//gudarmos el nuevo compartimiento
			PghCompartimiento mdiCompartimiento = CompartimientoBuilder.getPghCompartimiento(compartimiento);
			mdiCompartimiento.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
			mdiCompartimiento.setDatosAuditoria(usuario);			
			mdiCompartimiento = crudService.create(mdiCompartimiento);			
			//guardamos los productos
			if(!CollectionUtils.isEmpty(compartimiento.getListaProductos())){
				compartimiento.setIdCompartimiento(mdiCompartimiento.getIdCompartimiento());
				List<PghProductoXCompartimiento> listaProdComp = ProductoCompartimientoWSBuilder.getListaPghProductoXCompartimiento(compartimiento.getListaProductos());
				for(PghProductoXCompartimiento pghProdItem : listaProdComp){
					/* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
					/*if(pghProdItem.getPghProductoXCompartimientoPK()!=null){
						pghProdItem.getPghProductoXCompartimientoPK().setIdCompartimiento(compartimiento.getIdCompartimiento());
					}*/
					/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
					pghProdItem.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
					pghProdItem.setDatosAuditoria(usuario);
					crudService.create(pghProdItem);
				}
			}
			//actualizamos la capacidad del almacenamiento
			BigDecimal capacidad = new BigDecimal("0");
			PghAlmacenamiento almStored = mdiCompartimiento.getIdAlmacenamiento();
			for(PghCompartimiento pghCompStored : almStored.getPghCompartimientoList()){
				if("1".equals(pghCompStored.getEstado())){
					capacidad = capacidad.add(pghCompStored.getCapacidad());					
				}
			}
			almStored.setCapacidad(capacidad);
			almStored.setDatosAuditoria(usuario);
			crudService.merge(almStored);			
			//buscamos los compartimientos añadidos
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("idCompartimiento", mdiCompartimiento.getIdCompartimiento());
			parameters.put("estado", "1");
			List<PghProductoXCompartimiento> listaProdComp = crudService.findByNamedQuery("PghProductoXCompartimiento.findByCompartimiento", parameters);
			//convertimos compartimeintos a vista
			List<ProductoCompartimientoViewDTO> listaProdCompView = ProductoCompartimientoWSBuilder.getListaProductoCompartimientoBO(listaProdComp);
			compView = CompartimientoBuilder.getCompartimientoBO(mdiCompartimiento);
			compView.setListaProductos(listaProdCompView);
			///////////////////////////////////////////////////////
			///Guardar Espejo Auditoria
			guardarEspejoCompartimiento(mdiCompartimiento,listaProdComp);
			///////////////////////////////////////////////////////
			LOG.info("fin guardarCompartimiento");
		}catch(Exception ex){
			LOG.error("error guardarCompartimiento", ex);
			throw new AlmacenamientoException(ex);
		}
		return compView;
	}

	@Override
	@Transactional(rollbackFor=AlmacenamientoException.class)
	public CompartimientoViewDTO guardarCompartimientoTemp(CompartimientoTempDTO compartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
		LOG.info("inicio guardarCompartimiento");
		CompartimientoViewDTO compView = null;
		try{
			//gudarmos el nuevo compartimiento
			PghCompartimiento mdiCompartimiento = CompartimientoBuilder.getPghCompartimientoTemp(compartimiento);
			mdiCompartimiento.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
			mdiCompartimiento.setDatosAuditoria(usuario);			
			mdiCompartimiento = crudService.create(mdiCompartimiento);			
			//guardamos los productos
			
			if(!CollectionUtils.isEmpty(compartimiento.getProductoXCompartimientoList())){
				compartimiento.setIdCompartimiento(mdiCompartimiento.getIdCompartimiento());
				List<PghProductoXCompartimiento> listaProdComp = ProductoCompartimientoWSBuilder.getListaPghProductoXCompartimientoTemp(compartimiento.getProductoXCompartimientoList());
				for(PghProductoXCompartimiento pghProdItem : listaProdComp){
					/* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
					/*if(pghProdItem.getPghProductoXCompartimientoPK()!=null){
						pghProdItem.getPghProductoXCompartimientoPK().setIdCompartimiento(compartimiento.getIdCompartimiento());
					}*/
					/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
					pghProdItem.setEstado(gob.osinergmin.siguoweb.util_old.Constantes.CONSTANTE_BOOLEANO_TRUE);
					pghProdItem.setDatosAuditoria(usuario);
					crudService.create(pghProdItem);
				}
			}
			//actualizamos la capacidad del almacenamiento
			BigDecimal capacidad = new BigDecimal("0");
			PghAlmacenamiento almStored = mdiCompartimiento.getIdAlmacenamiento();
			for(PghCompartimiento pghCompStored : almStored.getPghCompartimientoList()){
				if("1".equals(pghCompStored.getEstado())){
					capacidad = capacidad.add(pghCompStored.getCapacidad());					
				}
			}
			almStored.setCapacidad(capacidad);
			almStored.setDatosAuditoria(usuario);
			crudService.merge(almStored);			
			//buscamos los compartimientos añadidos
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("idCompartimiento", mdiCompartimiento.getIdCompartimiento());
			parameters.put("estado", "1");
			List<PghProductoXCompartimiento> listaProdComp = crudService.findByNamedQuery("PghProductoXCompartimiento.findByCompartimiento", parameters);
			//convertimos compartimeintos a vista
			List<ProductoCompartimientoViewDTO> listaProdCompView = ProductoCompartimientoWSBuilder.getListaProductoCompartimientoBO(listaProdComp);
			compView = CompartimientoBuilder.getCompartimientoBO(mdiCompartimiento);
			compView.setListaProductos(listaProdCompView);
			///////////////////////////////////////////////////////
			///Guardar Espejo Auditoria
			guardarEspejoCompartimiento(mdiCompartimiento,listaProdComp);
			///////////////////////////////////////////////////////
			LOG.info("fin guardarCompartimiento");
		}catch(Exception ex){
			LOG.error("error guardarCompartimiento", ex);
			throw new AlmacenamientoException(ex);
		}
		return compView;
	}
	@Transactional(rollbackFor=AlmacenamientoException.class)
	private void guardarEspejoCompartimiento(PghCompartimiento compartimiento, List<PghProductoXCompartimiento> listaProductoCompartimiento){
	    AudCompartimiento audCompartimiento = new AudCompartimiento();
	    audCompartimiento.setIdCompartimiento(compartimiento.getIdCompartimiento());
	    audCompartimiento.setCapacidad(compartimiento.getCapacidad());
	    audCompartimiento.setExclusivo(compartimiento.getExclusivo());
	    audCompartimiento.setSistemaRecVapores(compartimiento.getSistemaRecVapores());
	    audCompartimiento.setEstado(compartimiento.getEstado());
	    audCompartimiento.setIdAlmacenamiento(compartimiento.getIdAlmacenamiento().getIdAlmacenamiento());
	    audCompartimiento.setFechaCreacion(compartimiento.getFechaCreacion());
	    audCompartimiento.setUsuarioCreacion(compartimiento.getUsuarioCreacion());
	    audCompartimiento.setTerminalCreacion(compartimiento.getTerminalCreacion());
	    
	    String cadIdProducto = "";
	    for (PghProductoXCompartimiento pghProductoXCompartimiento : listaProductoCompartimiento) {
	    /* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
		//cadIdProducto += pghProductoXCompartimiento.getPghProductoXCompartimientoPK().getIdProducto()+",";
		/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
	    }
	    String productos = obtenerProductosCompartimiento (cadIdProducto);
	    audCompartimiento.setProductos(productos);
	    crudService.create(audCompartimiento);
	}
	
	private String obtenerProductosCompartimiento(String cadIdProducto){
	    String productos = "";
	    if(!cadIdProducto.isEmpty()){
		cadIdProducto = cadIdProducto.substring(0, cadIdProducto.length()-1);
		
		ProductoFilter filtroProducto = new ProductoFilter();
		filtroProducto.setCadIdProducto(cadIdProducto);
		ObtenerProductosInRO peticion = new ObtenerProductosInRO();
		peticion.setFiltroProducto(filtroProducto);
		ObtenerProductosOutRO response = productoEndpoint.buscarProducto(peticion);
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		    List<ProductoDTO> listaProductoDTO = response.getListaProducto();
		    for (ProductoDTO productoDTO : listaProductoDTO) {
			productos += productoDTO.getNombreLargo()+", ";
		    }
		}
		productos = productos.substring(0, productos.length()-2);
	    }
	    return productos;
	}
	
	@Override
	@Transactional(rollbackFor=AlmacenamientoException.class)
	public CompartimientoViewDTO editarCompartimiento(CompartimientoViewDTO compartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
		LOG.info("inicio editarCompartimiento");
		CompartimientoViewDTO compView = null;
		try{
		    //////////////////////////////
		    PghCompartimiento compartimientoAntiguo = crudService.find(compartimiento.getIdCompartimiento(), PghCompartimiento.class);
		    CompartimientoViewDTO compartimientoAntiguoViewDTO = CompartimientoBuilder.getCompartimientoBO(compartimientoAntiguo);
		    /////////////////////
			//editamos el compartimiento
			PghCompartimiento mdiCompartimiento = CompartimientoBuilder.getPghCompartimiento(compartimiento);
			mdiCompartimiento.setEstado("1");
			mdiCompartimiento.setDatosAuditoria(usuario);			
			mdiCompartimiento = crudService.update(mdiCompartimiento);

			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("idCompartimiento", compartimiento.getIdCompartimiento());
			parameters.put("estado", "1");			
			List<PghProductoXCompartimiento> listaProdComs = crudService.findByNamedQuery("PghProductoXCompartimiento.findByCompartimiento",parameters);
			
			for(PghProductoXCompartimiento pghProdCom : listaProdComs){
				crudService.delete(pghProdCom);
			}
			
//			//borramos los antiguos productos
//			Query query = crudService.getEm().createNamedQuery("PghProductoXCompartimiento.deleteByCompartimiento");
//			query.setParameter("idCompartimiento", mdiCompartimiento.getIdCompartimiento());
//			query.executeUpdate();										
			
			//guardamos los productos
			if(!CollectionUtils.isEmpty(compartimiento.getListaProductos())){
				compartimiento.setIdCompartimiento(mdiCompartimiento.getIdCompartimiento());
				List<PghProductoXCompartimiento> listaProdComp = ProductoCompartimientoWSBuilder.getListaPghProductoXCompartimiento(compartimiento.getListaProductos());
				for(PghProductoXCompartimiento pghProdItem : listaProdComp){
					/* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
					/*if(pghProdItem.getPghProductoXCompartimientoPK()!=null){
						pghProdItem.getPghProductoXCompartimientoPK().setIdCompartimiento(compartimiento.getIdCompartimiento());
					}
					if(mdiCompartimiento!=null){
						pghProdItem.setPghCompartimiento(mdiCompartimiento);
					}*/
					/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
					pghProdItem.setEstado("1");
					pghProdItem.setDatosAuditoria(usuario);
					crudService.create(pghProdItem);
				}
			}		
			mdiCompartimiento = crudService.find(mdiCompartimiento.getIdCompartimiento(), PghCompartimiento.class);
			//actualizamos la capacidad del almacenamiento
			BigDecimal capacidad = new BigDecimal("0");
			PghAlmacenamiento almStored = mdiCompartimiento.getIdAlmacenamiento();
			for(PghCompartimiento pghCompStored : almStored.getPghCompartimientoList()){
				if("1".equals(pghCompStored.getEstado())){
					capacidad = capacidad.add(pghCompStored.getCapacidad());					
				}
			}
			almStored.setCapacidad(capacidad);
			almStored.setDatosAuditoria(usuario);
			crudService.update(almStored);			
			//buscamos los compartimientos añadidos
			parameters = new HashMap<String, Object>();
			parameters.put("idCompartimiento", mdiCompartimiento.getIdCompartimiento());
			parameters.put("estado", "1");	
			List<PghProductoXCompartimiento> listaProdComp = crudService.findByNamedQuery("PghProductoXCompartimiento.findByCompartimiento", parameters);
			//convertimos compartimeintos a vista
			List<ProductoCompartimientoViewDTO> listaProdCompView = ProductoCompartimientoWSBuilder.getListaProductoCompartimientoBO(listaProdComp);
			compView = CompartimientoBuilder.getCompartimientoBO(mdiCompartimiento);
			compView.setListaProductos(listaProdCompView);						

			///////////////////////////////////////////////////////
			//
			CompartimientoViewDTO compartimientoActualViewDTO = CompartimientoBuilder.getCompartimientoBO(mdiCompartimiento);
			guardarTrazabilidadCompartimiento(compartimientoAntiguoViewDTO,compartimientoActualViewDTO,listaProdComs,listaProdComp);
			///////////////////////////////////////////////////////
			LOG.info("fin guardarCompartimiento");
			
			//hasta aqui
			
			
			//convertimos compartimientos a vista
//			compView = CompartimientoWSBuilder.getCompartimientoBO(mdiCompartimiento);
//			PINDB = productos de compartimiento
//			PINDBA = productos de compartimeinto activos
//			PINDBI = productos de compartimiento inactivos
//			PINDB = PINDBA + PINDBI
//			NLP = nueva lista de productos
//
//			productos a insertar = NLP - PINDB
//			productos a editar a 0 = PINDBA-NLP
//			productos a editar a 1 = PINDBI y NLP
//			Set<Long> PINDB = new HashSet<Long>();
//			Set<Long> PINDBA = new HashSet<Long>();
//			Set<Long> PINDBI = new HashSet<Long>();
//			Set<Long> NLP = new HashSet<Long>();						
			
//			for(PghProductoXCompartimiento pghProd : mdiCompartimiento.getPghProductoXCompartimientoList()){
//				PINDB.add(pghProd.getPghProductoXCompartimientoPK().getIdProducto());
//				if(pghProd.getEstado().equals("1")){
//					PINDBA.add(pghProd.getPghProductoXCompartimientoPK().getIdProducto());
//				}else{
//					PINDBI.add(pghProd.getPghProductoXCompartimientoPK().getIdProducto());
//				}
//			}
//			for(ProductoCompartimientoViewDTO cmView : compartimiento.getListaProductos()){
//				NLP.add(cmView.getProducto().getIdProducto());
//			}
			//convertimos a hashmap los productos resultantes
//			Map<Long, ProductoCompartimientoViewDTO> pcmap = new HashMap<Long, ProductoCompartimientoViewDTO>();
//			for(ProductoCompartimientoViewDTO pmcItem : compartimiento.getListaProductos()){
//				pcmap.put(pmcItem.getIdCompartimiento(), pmcItem);
//			}
			//recorremos NLP
//			for(Long idProd : NLP){
//				//guardar nuevo
//				if(!PINDB.contains(idProd)){ //NLP - PINDB
//					PghProductoXCompartimiento pghProdCom = ProductoCompartimientoWSBuilder.getPghProductoXCompartimiento(pcmap.get(idProd));
//					pghProdCom.setEstado("0");
//					pghProdCom.setDatosAuditoria(usuario);
//					crudService.create(pghProdCom);
//				}						
//			}		
			
			LOG.info("fin editarCompartimiento");
		}catch(Exception ex){
			LOG.error("error editarCompartimiento", ex);
			throw new AlmacenamientoException(ex);
		}
		return compView;
	}
	
	@Transactional(rollbackFor=AlmacenamientoException.class)
	private void guardarTrazabilidadCompartimiento(CompartimientoViewDTO compartimientoAntiguo, CompartimientoViewDTO compartimientoActual, List<PghProductoXCompartimiento> listaProdCompAnt, List<PghProductoXCompartimiento> listaProdCompAct){
	    if(!compartimientoAntiguo.getExclusivo().equals(compartimientoActual.getExclusivo())){
		AudTrazabilidad audTrazabilidad = new AudTrazabilidad();
		audTrazabilidad.setNomTabla("PGH_COMPARTIMIENTO");
		audTrazabilidad.setRefId(compartimientoAntiguo.getIdCompartimiento());
		audTrazabilidad.setFechaModificacion(compartimientoActual.getFechaActualizacion());
		audTrazabilidad.setUsuarioModificador(compartimientoActual.getUsuarioActualizacion());
		audTrazabilidad.setNomColumna("EXCLUSIVO");
		audTrazabilidad.setTipoCambio("CAMBIO EXCLUSIVO");
		audTrazabilidad.setDatoAnterior(compartimientoAntiguo.getExclusivo());
		audTrazabilidad.setDatoActual(compartimientoActual.getExclusivo());
		crudService.create(audTrazabilidad);
	    }
	    if(!compartimientoAntiguo.getCapacidad().equals(compartimientoActual.getCapacidad())){
		AudTrazabilidad audTrazabilidad = new AudTrazabilidad();
		audTrazabilidad.setNomTabla("PGH_COMPARTIMIENTO");
		audTrazabilidad.setRefId(compartimientoAntiguo.getIdCompartimiento());
		audTrazabilidad.setFechaModificacion(compartimientoActual.getFechaActualizacion());
		audTrazabilidad.setUsuarioModificador(compartimientoActual.getUsuarioActualizacion());
		audTrazabilidad.setNomColumna("CAPACIDAD");
		audTrazabilidad.setTipoCambio("CAMBIO CAPACIDAD");
		audTrazabilidad.setDatoAnterior(compartimientoAntiguo.getCapacidad().toString());
		audTrazabilidad.setDatoActual(compartimientoActual.getCapacidad().toString());
		crudService.create(audTrazabilidad);
	    }
	    if(!compartimientoAntiguo.getSrv().equals(compartimientoActual.getSrv())){
		AudTrazabilidad audTrazabilidad = new AudTrazabilidad();
		audTrazabilidad.setNomTabla("PGH_COMPARTIMIENTO");
		audTrazabilidad.setRefId(compartimientoAntiguo.getIdCompartimiento());
		audTrazabilidad.setFechaModificacion(compartimientoActual.getFechaActualizacion());
		audTrazabilidad.setUsuarioModificador(compartimientoActual.getUsuarioActualizacion());
		audTrazabilidad.setNomColumna("SISTEMA_REC_VAPORES");
		audTrazabilidad.setTipoCambio("CAMBIO SISTEMA REFRIGERACION VAPORES");
		audTrazabilidad.setDatoAnterior(compartimientoAntiguo.getSrv());
		audTrazabilidad.setDatoActual(compartimientoActual.getSrv());
		crudService.create(audTrazabilidad);
	    }
	    Map<Long, Long> mapProductos = new HashMap<Long, Long>();
	    for (PghProductoXCompartimiento pghProductoXCompartimientoAnterior : listaProdCompAnt) {
	    /* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
		//Long idProducto = pghProductoXCompartimientoAnterior.getPghProductoXCompartimientoPK().getIdProducto();
		//mapProductos.put(idProducto,idProducto);
		/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
	    }
	    for (PghProductoXCompartimiento pghProductoXCompartimientoActual : listaProdCompAct) {
	    /* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
		/*Long idProducto = pghProductoXCompartimientoActual.getPghProductoXCompartimientoPK().getIdProducto(); 
		if(mapProductos.get(idProducto) != null){
		    mapProductos.remove(idProducto);
		}else{
		    mapProductos.put(idProducto,idProducto);    
		}*/
		/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
	    }
	    if(!mapProductos.isEmpty()){
		String productosAnteriores = "";
		String productosActuales = "";
		/* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
		/*String cadIdProducto = "";
		for (PghProductoXCompartimiento pghProductoXCompartimiento : listaProdCompAnt) {
		    cadIdProducto += pghProductoXCompartimiento.getPghProductoXCompartimientoPK().getIdProducto()+",";
		}
		if(!cadIdProducto.isEmpty()){
		    productosAnteriores = obtenerProductosCompartimiento(cadIdProducto);
		}
		
		cadIdProducto = "";
		for (PghProductoXCompartimiento pghProductoXCompartimiento : listaProdCompAct) {
		    cadIdProducto += pghProductoXCompartimiento.getPghProductoXCompartimientoPK().getIdProducto()+",";
		}
		if(!cadIdProducto.isEmpty()){
		    productosActuales = obtenerProductosCompartimiento(cadIdProducto);
		}*/
		/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
		AudTrazabilidad audTrazabilidad = new AudTrazabilidad();
		audTrazabilidad.setNomTabla("PGH_COMPARTIMIENTO");
		audTrazabilidad.setRefId(compartimientoAntiguo.getIdCompartimiento());
		audTrazabilidad.setFechaModificacion(compartimientoActual.getFechaActualizacion());
		audTrazabilidad.setUsuarioModificador(compartimientoActual.getUsuarioActualizacion());
		audTrazabilidad.setNomColumna("PRODUCTOS");
		audTrazabilidad.setTipoCambio("CAMBIO PRODUCTOS");
		audTrazabilidad.setDatoAnterior(productosAnteriores);
		audTrazabilidad.setDatoActual(productosActuales);
		crudService.create(audTrazabilidad);
	    }
	}

	//eliminar logico
//	@Override
//	@Transactional(rollbackFor=AlmacenamientoException.class)
//	public Long eliminarCompartimiento(Long idCompartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
//		LOG.info("inicio eliminarCompartimiento");
//		//Long idCompReturn = null;
//		try{
//			PghCompartimiento pghComp = crudService.find(idCompartimiento, PghCompartimiento.class);
//			if(pghComp!=null){
//				pghComp.setEstado("0");
//				pghComp.setDatosAuditoria(usuario);
//				pghComp = crudService.update(pghComp);
//				for(PghProductoXCompartimiento pghProdCom : pghComp.getPghProductoXCompartimientoList()){
//					pghProdCom.setEstado("0");
//					pghProdCom.setDatosAuditoria(usuario);					
//					crudService.update(pghProdCom);
//				}
//				PghAlmacenamiento almaStored = pghComp.getIdAlmacenamiento();
//				BigDecimal capacidad = new BigDecimal("0");
//				for(PghCompartimiento pghComStored : almaStored.getPghCompartimientoList()){
//					if("1".equals(pghComStored.getEstado())){
//						capacidad = capacidad.add(pghComStored.getCapacidad());
//					}					
//				}
//				almaStored.setCapacidad(capacidad);
//				almaStored.setDatosAuditoria(usuario);
//				crudService.update(almaStored);
//			}
//		}catch(Exception ex){
//			LOG.error("error eliminarCompartimiento", ex);
//			throw new AlmacenamientoException(ex);
//		}
//		return idCompartimiento;
//	}
	
	@Override
	@Transactional(rollbackFor=AlmacenamientoException.class)
	public Long eliminarCompartimiento(Long idCompartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
		LOG.info("inicio eliminarCompartimiento");
		try{
			Long idAlmacenamiento = null;
			PghCompartimiento pghComp = crudService.find(idCompartimiento, PghCompartimiento.class);
			if(pghComp!=null){
				idAlmacenamiento = pghComp.getIdAlmacenamiento().getIdAlmacenamiento();
				for(PghProductoXCompartimiento pghProdCom : pghComp.getPghProductoXCompartimientoList()){
					crudService.delete(pghProdCom);
				}
				crudService.delete(pghComp);
				crudService.getEm().flush();
				PghAlmacenamiento almaStored = crudService.find(idAlmacenamiento, PghAlmacenamiento.class);
				BigDecimal capacidad = new BigDecimal("0");
				for(PghCompartimiento pghComStored : almaStored.getPghCompartimientoList()){
					if("1".equals(pghComStored.getEstado())){
						capacidad = capacidad.add(pghComStored.getCapacidad());
					}					
				}
				almaStored.setCapacidad(capacidad);
				almaStored.setDatosAuditoria(usuario);
				crudService.update(almaStored);
			}
		}catch(Exception ex){
			LOG.error("error eliminarCompartimiento", ex);
			throw new AlmacenamientoException(ex);
		}
		return idCompartimiento;
	}	
	
	@Override
	@Transactional
	public CompartimientoDTO getCompartimientoById(Long idCompartimiento){
		CompartimientoDTO compartimientoDTO = null;
		PghCompartimiento registro = crudService.find(idCompartimiento, PghCompartimiento.class);
		compartimientoDTO = CompartimientoBuilder.toCompartimientoDto(registro);
		return compartimientoDTO;
	}
	
	@Transactional
	public CompartimientoTempDTO getCompartimientoByIdTemp(Long idCompartimiento){
		CompartimientoTempDTO compartimientoDTO = null;
		PghCompartimientoHermTemp registro = crudService.find(idCompartimiento, PghCompartimientoHermTemp.class);
		compartimientoDTO = CompartimientoBuilder.toCompartimientoDtoTemp(registro);
		return compartimientoDTO;
	}
	
	@Override
	@Transactional
	public CompartimientoTempDTO getCompartimientoByIdCompTemp(Long idCompartimiento) {
		
	    if (idCompartimiento == null) {
	        throw new IllegalArgumentException("El ID del compartimiento no puede ser nulo.");
	    }

	    CompartimientoTempDTO compartimientoDTO = null;

	    try {
	        Query query = getFindQueryCompartimientoByIdCompartimiento(idCompartimiento);
	        List<PghCompartimientoHermTemp> resultados = query.getResultList();

	        if (!resultados.isEmpty()) {
	    		compartimientoDTO = CompartimientoBuilder.toCompartimientoDtoTemp(resultados.get(0));
	        } else {
	            LOG.warn("No se encontraron resultados para el ID: " + idCompartimiento);
	        }
	    } catch (Exception e) {
	        LOG.error("Error al obtener el compartimiento por ID: " + idCompartimiento, e);
	        throw new RuntimeException("Error al consultar el compartimiento", e);
	    }

	    return compartimientoDTO;
	}
	
	@Override
	@Transactional
	public CompartimientoTempDTO getCompartimientoByIdItemTemp(Long idCompartimiento) {
		
	    if (idCompartimiento == null) {
	        throw new IllegalArgumentException("El ID del compartimiento no puede ser nulo.");
	    }

	    CompartimientoTempDTO compartimientoDTO = null;

	    try {
	        Query query = getFindQueryCompartimientoByIdItem(idCompartimiento);
	        List<PghCompartimientoHermTemp> resultados = query.getResultList();

	        if (!resultados.isEmpty()) {
	    		compartimientoDTO = CompartimientoBuilder.toCompartimientoDtoTemp(resultados.get(0));
	        } else {
	            LOG.warn("No se encontraron resultados para el ID: " + idCompartimiento);
	        }
	    } catch (Exception e) {
	        LOG.error("Error al obtener el compartimiento por ID: " + idCompartimiento, e);
	        throw new RuntimeException("Error al consultar el compartimiento", e);
	    }

	    return compartimientoDTO;
	}

	private Query getFindQueryCompartimientoByIdItem(Long idItem) {
	    if (idItem == null) {
	        throw new IllegalArgumentException("El ID del compartimiento no puede ser nulo.");
	    }

	    Query query = null;

	    try {
	        query = crudService.getEm().createNamedQuery("PghCompartimientoHermTemp.findByIdItem");
	        query.setParameter("idItem", idItem);
	    } catch (Exception e) {
	        LOG.error("Error al crear la consulta para el ID del compartimiento: " + idItem, e);
	        throw new RuntimeException("Error al construir la consulta", e);
	    }

	    return query;
	}

	private Query getFindQueryCompartimientoByIdCompartimiento(Long idCompartimiento) {
	    if (idCompartimiento == null) {
	        throw new IllegalArgumentException("El ID del compartimiento no puede ser nulo.");
	    }

	    Query query = null;

	    try {
	        query = crudService.getEm().createNamedQuery("PghCompartimientoHermTemp.findByIdAlmacenamiento");
	        query.setParameter("idAlmacenamientoItem", idCompartimiento);
	    } catch (Exception e) {
	        LOG.error("Error al crear la consulta para el ID del compartimiento: " + idCompartimiento, e);
	        throw new RuntimeException("Error al construir la consulta", e);
	    }

	    return query;
	}


	@SuppressWarnings("unchecked")
	@Transactional
	private List<PghCompartimiento> listarPghCompartimiento(AlmacenamientoDTO almacenamientoDTO) {
		LOG.info("listarCompartimientos");
        List<PghCompartimiento> listado = null;
        try{
        	Query query = getFindQueryCompartimientoAlmacenamiento(almacenamientoDTO);
        	listado= query.getResultList();
        }catch(Exception e){
            LOG.error("error en listarCompartimientos",e);
        }
        return listado;
	}
	
	@SuppressWarnings("unchecked")
	@Transactional
	private List<PghCompartimientoHermTemp> listarPghCompartimientoTemp(AlmacenamientoHerTempDTO almacenamientoDTO) {
		LOG.info("listarCompartimientos");
        List<PghCompartimientoHermTemp> listado = null;
        try{
        	Query query = getFindQueryCompartimientoAlmacenamientoTemp(almacenamientoDTO);
        	listado= query.getResultList();
        }catch(Exception e){
            LOG.error("error en listarCompartimientos",e);
        }
        return listado;
	}
	
	private Query getFindQueryCompartimientoAlmacenamientoTemp(AlmacenamientoHerTempDTO almacenamientoDTO) {
		LOG.info("getFindQueryCompartimiento");
        Query query=null;
        
		try{
			if(almacenamientoDTO.getIdAlmacenamiento()!=null && !almacenamientoDTO.getIdAlmacenamiento().equals("")){
                query = crudService.getEm().createNamedQuery("PghCompartimientoHer.findByUnidad");
            }
			
			if(almacenamientoDTO.getIdAlmacenamiento() != null && !almacenamientoDTO.getIdAlmacenamiento().equals("")){
				query.setParameter("estado", "1");
	        	query.setParameter("idAlmacenamiento",almacenamientoDTO.getIdAlmacenamiento());
	        }
		}catch(Exception e){
			LOG.error("Error getFindQueryCompartimientoAlmacenamiento: "+e.getMessage());
		}
		
		return query;
	}

	private Query getFindQueryCompartimientoAlmacenamiento(AlmacenamientoDTO filtro){
		LOG.info("getFindQueryCompartimiento");
        Query query=null;
        
		try{
			if(filtro.getIdAlmacenamiento()!=null && !filtro.getIdAlmacenamiento().equals("")){
                query = crudService.getEm().createNamedQuery("PghCompartimiento.findByUnidad");
            }
			
			if(filtro.getIdAlmacenamiento() != null && !filtro.getIdAlmacenamiento().equals("")){
				query.setParameter("estado", "1");
	        	query.setParameter("idAlmacenamiento",filtro.getIdAlmacenamiento());
	        }
		}catch(Exception e){
			LOG.error("Error getFindQueryCompartimientoAlmacenamiento: "+e.getMessage());
		}
		
		return query;
	}
	
	@Override
	@Transactional
	public AlmacenamientoDTO getAlmacenamientoById(Long idAlmacenamiento){
		AlmacenamientoDTO almacenamientoDTO = null;
		PghAlmacenamiento registro = crudService.find(idAlmacenamiento, PghAlmacenamiento.class);
		almacenamientoDTO = AlmacenamientoBuilder.toAlmacenamientoDto(registro);
		return almacenamientoDTO;
	}
	
	@Override
	@Transactional
	public AlmacenamientoHerTempDTO getAlmacenamientoByIdTemp(Long idAlmacenamiento){
		AlmacenamientoHerTempDTO almacenamientoDTO = null;
		PghAlmacenamientoHermTemp registro = crudService.find(idAlmacenamiento, PghAlmacenamientoHermTemp.class);
		almacenamientoDTO = AlmacenamientoBuilder.toAlmacenamientoTempDto(registro);
		return almacenamientoDTO;
	}
	
}
