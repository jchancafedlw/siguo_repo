package gob.osinergmin.siguoweb.service.impl;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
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

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerProductosInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerProductosOutRO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.mdicommon.remote.ProductoEndpoint;
import gob.osinergmin.siguoweb.domain.AudCompartimiento;
import gob.osinergmin.siguoweb.domain.AudTrazabilidad;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimiento;
import gob.osinergmin.siguoweb.domain.builder.AlmacenamientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.CompartimientoBuilder;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoCompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.AlmacenamientoService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.builderWS.ProductoCompartimientoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.ProductoWSBuilder;
import gob.osinergmin.siguoweb.service.exception.AlmacenamientoException;
import gob.osinergmin.siguoweb.util_old.Constantes;

@Service
public class AlmacenamientoServiceImpl implements AlmacenamientoService{
	
	private static final Logger LOG = LoggerFactory.getLogger(AlmacenamientoServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Inject
	private ProductoEndpoint productoEndpoint;
	
	@Override
	@Transactional(rollbackFor=AlmacenamientoException.class)
	public Long guardarAlmacenamiento(AlmacenamientoViewDTO almacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException {
		LOG.info("inicio guardarAlmacenamiento");
		Long idAlmacenamiento = null;
		try{
			PghAlmacenamiento mdiAlmacenamiento = AlmacenamientoBuilder.getPghAlmacenamiento(almacenamiento);
			mdiAlmacenamiento.setEstado("1");			
//			if(mdiAlmacenamiento.getSistemaRecVapores()==null){
//				mdiAlmacenamiento.setSistemaRecVapores(Constantes.CONSTANTE_NEGACION);
//			}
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
			mdiCompartimiento.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			mdiCompartimiento.setDatosAuditoria(usuario);			
			mdiCompartimiento = crudService.create(mdiCompartimiento);			
			//guardamos los productos
			if(!CollectionUtils.isEmpty(compartimiento.getListaProductos())){
				compartimiento.setIdCompartimiento(mdiCompartimiento.getIdCompartimiento());
				List<PghProductoXCompartimiento> listaProdComp = ProductoCompartimientoWSBuilder.getListaPghProductoXCompartimiento(compartimiento.getListaProductos());
				for(PghProductoXCompartimiento pghProdItem : listaProdComp){
					if(pghProdItem.getPghProductoXCompartimientoPK()!=null){
						pghProdItem.getPghProductoXCompartimientoPK().setIdCompartimiento(compartimiento.getIdCompartimiento());
					}
					pghProdItem.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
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
			crudService.update(almStored);			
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
		cadIdProducto += pghProductoXCompartimiento.getPghProductoXCompartimientoPK().getIdProducto()+",";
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
					if(pghProdItem.getPghProductoXCompartimientoPK()!=null){
						pghProdItem.getPghProductoXCompartimientoPK().setIdCompartimiento(compartimiento.getIdCompartimiento());
					}
					if(mdiCompartimiento!=null){
						pghProdItem.setPghCompartimiento(mdiCompartimiento);
					}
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
		Long idProducto = pghProductoXCompartimientoAnterior.getPghProductoXCompartimientoPK().getIdProducto(); 
		mapProductos.put(idProducto,idProducto);
	    }
	    for (PghProductoXCompartimiento pghProductoXCompartimientoActual : listaProdCompAct) {
		Long idProducto = pghProductoXCompartimientoActual.getPghProductoXCompartimientoPK().getIdProducto(); 
		if(mapProductos.get(idProducto) != null){
		    mapProductos.remove(idProducto);
		}else{
		    mapProductos.put(idProducto,idProducto);    
		}
	    }
	    if(!mapProductos.isEmpty()){
		String productosAnteriores = "";
		String productosActuales = "";
		String cadIdProducto = "";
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
		}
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

}
