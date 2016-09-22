/**
* Resumen
* Objeto			: IslaServiceImpl.java
* Descripción		: Objeto con las implementaciones del service de Islas.
* PR de Creación	: OSINE_SFS-598-RSIS15.
* Autor				: Cristian Gonzalez.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
	
package gob.osinergmin.siguoweb.service.impl;
import gob.osinergmin.mdicommon.domain.dto.DetalleIslaDTO;
import gob.osinergmin.mdicommon.domain.dto.DetalleIslaProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.IslaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaFilter;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.IslaFilter;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.PghDetalleIsla;
import gob.osinergmin.siguoweb.domain.PghIsla;
import gob.osinergmin.siguoweb.domain.builder.DetalleIslaBuilder;
import gob.osinergmin.siguoweb.domain.builder.IslaBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DetalleIslaProductoService;
import gob.osinergmin.siguoweb.service.DetalleIslaService;
import gob.osinergmin.siguoweb.service.IslaService;
import gob.osinergmin.siguoweb.service.exception.IslaException;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
	
	@Service("IslaService")
	public class IslaServiceImpl implements IslaService {
	
		private static final Logger LOG = LoggerFactory.getLogger(IslaServiceImpl.class);
		
		@Inject
		private CrudService crud;
		
		@Inject
		private DetalleIslaService detalleislaservice;
		
		@Inject
		private DetalleIslaProductoService detalleIslaProductoService;
		
		@Inject
		private UnidadMedidaService unidadMedidaService;
		
		@Override
		@Transactional(readOnly=true)
		public List<IslaDTO> listarIslas(IslaFilter isla) throws IslaException{
			LOG.info("Inicio listarislas");
			List<IslaDTO> listado = new ArrayList<IslaDTO>();
	        try{
	        	Query query = getFindQuery(isla);
	        	listado= IslaBuilder.toListIslaDTO(query.getResultList());
	        }catch(Exception e){
	            LOG.error("error en listar islas",e);
	            throw new IslaException(e.getMessage(),e);
	        }
	        return listado;
		}
		
		private Query getFindQuery(IslaFilter filtro) throws IslaException{
			LOG.info("getFindQuery");
	        Query query=null;
			try {
				if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
	                query = crud.getEm().createNamedQuery("PghIsla.findByIdUnidadSupervisada");
	                query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada().getIdUnidadSupervisada());
	            }
				if(filtro.getIdIsla()!=null){
					query = crud.getEm().createNamedQuery("PghIsla.findByIdIsla");
					query.setParameter("idIsla",filtro.getIdIsla());
				}
			}catch(Exception e){
				LOG.error("Error getFindQuery: "+e.getMessage());
				throw new IslaException(e.getMessage(),e);
			}			
			return query;
		}

		@Override
		@Transactional(rollbackFor=IslaException.class)
		public Map<String, Object> guardarIsla(IslaDTO isla, UsuarioDTO usuario) throws IslaException{
			LOG.info("guardar Isla");
			Map<String, Object> retorno = new HashMap<String, Object>();
			try {
				PghIsla pghisla = IslaBuilder.getPghIsla(isla);
				pghisla.setDatosAuditoria(usuario);
				pghisla.setEstado(Constantes.CONSTANTE_ACTIVO);
				crud.create(pghisla);
				retorno.put("Isla", IslaBuilder.toIslaDTO(pghisla));
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
				retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
			} catch (Exception e) {
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
				retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
				throw new IslaException(e.getMessage(),e);
			}			
			return retorno;
		}
	
		@Override
		@Transactional
		public IslaDTO eliminarIsla(Long idIsla, UsuarioDTO usuario, boolean eliminarDetalle) throws IslaException {
			IslaDTO islaDTO = null;
			try {
				PghIsla pghisla = crud.find(idIsla, PghIsla.class);
				pghisla.setEstado(Constantes.CONSTANTE_INACTIVO);
				pghisla.setDatosAuditoria(usuario);
				crud.update(pghisla);
				islaDTO = IslaBuilder.toIslaDTO(pghisla);
				if(eliminarDetalle){
					DetalleIslaFilter filtroDetalle = new DetalleIslaFilter();
					IslaDTO isladto = new IslaDTO();
					isladto.setIdIsla(idIsla);
					filtroDetalle.setIdIsla(isladto);
					for(DetalleIslaDTO detalleIsla : detalleislaservice.findDetalleIsla(filtroDetalle) ){
						detalleislaservice.eliminarDetalleIsla(detalleIsla.getIdDetalleIsla(), usuario);
					}
				}
			} catch (Exception e) {
				LOG.error("Error al eliminar isla");
				throw new IslaException(e.getMessage(),e);
			}
			return islaDTO;
		}
	
		@Override
		@Transactional(rollbackFor=IslaException.class)
		public Map<String, Object> actualizarIsla(IslaDTO isla, UsuarioDTO usuario, boolean auxiliarTipoDespacho) throws IslaException {
			Map<String, Object> retorno = new HashMap<String, Object>();
			Long cantidad_mangueras_dispensador=0L;
			Long cantidad_mangueras_surtidor=0L;
			Long cantidad_mangueras_total=0L;
			try {
				PghIsla pghisla=IslaBuilder.getPghIsla(isla);
				/*setear los datos de Isla*/
				pghisla.setDatosAuditoria(usuario);
				pghisla=crud.update(pghisla);				

				/*SI PASA DE DOS LADOS A UN LADO.*/
				/*Los siguientes pasos son:*/
				if(isla.getAtiende().toUpperCase().equals(Constantes.TEXTO_LADO1.toUpperCase())){
					/*VALIDAR SI TIENE TIPOS DE DESPACHO(DETALLE ISLA) Y PRODUCTOS ASOCIADOS*/
					DetalleIslaFilter filtroDetalleIsla = new DetalleIslaFilter();
					filtroDetalleIsla.setIdIsla(isla);
					List<DetalleIslaDTO> listaDetalle= detalleislaservice.findDetalleIsla(filtroDetalleIsla);
					//Verifica Existencia de Isla Detalle
					boolean auxValidaProducto=false;
					if(listaDetalle!=null && listaDetalle.size()>0 && !auxiliarTipoDespacho){
						for(DetalleIslaDTO detalleIsla: detalleislaservice.findDetalleIsla(filtroDetalleIsla)){
							DetalleIslaProductoFilter filtroProducto2 = new DetalleIslaProductoFilter();
							   filtroProducto2.setIdDetalle(detalleIsla);
							   List<DetalleIslaProductoDTO> listaProducto= detalleIslaProductoService.findDetalleIslaProducto(filtroProducto2);
							   if(listaProducto!=null && listaProducto.size()>0){
								   auxValidaProducto=true;
							   }
						}
						if(auxValidaProducto){
							retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);	
				            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_UPD_DETALLE_PRODUCTOS);
						}else{
							retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);	
				            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_UPD_ISLAS_DETALLE);
						}						
					}else{
						DetalleIslaFilter filtroDetalle = new DetalleIslaFilter();
						IslaDTO islaDto2 = new IslaDTO();
						islaDto2.setIdIsla(isla.getIdIsla());
						filtroDetalle.setIdIsla(islaDto2);
						for(DetalleIslaDTO detalleIsla : detalleislaservice.findDetalleIsla(filtroDetalle)){
							PghDetalleIsla pghDetalle = DetalleIslaBuilder.getPghDetalleIsla(detalleIsla);
							/*1. Seteando las cantidades de Mangueras del Lado 2 con valor "0"*/
							pghDetalle.setNroManguerasLado2(new Long(0));
							crud.update(pghDetalle);
							/*Fin Setear cantidades Mangueras del Lado 2*/
							/*2. Inicio Eliminando los productos*/
							DetalleIslaProductoFilter filtroProducto = new DetalleIslaProductoFilter();
							filtroProducto.setIdDetalle(detalleIsla);
							List<DetalleIslaProductoDTO> listaProducto = detalleIslaProductoService.findDetalleIslaProducto(filtroProducto);
							if(listaProducto!=null && listaProducto.size()>0){
								DetalleIslaProductoFilter filtroProducto2 = new DetalleIslaProductoFilter();
								DetalleIslaDTO detalleIslaDto2 = new DetalleIslaDTO();
								detalleIslaDto2.setIdDetalleIsla(detalleIsla.getIdDetalleIsla());
								filtroProducto2.setIdDetalle(detalleIslaDto2);
								for(DetalleIslaProductoDTO detalleProducto : detalleIslaProductoService.findDetalleIslaProducto(filtroProducto2)){
									detalleIslaProductoService.eliminarProducto(detalleProducto.getIdDetalleIslaXProducto(), usuario);
								}
							}
							/*Fin Eliminando los productos*/
						}
						/*3. Recalculando la cantidad de Mangueras de Islas*/
						PghIsla pghIsland = new PghIsla();
						pghIsland.setIdIsla(isla.getIdIsla());
						PghDetalleIsla pghDetalleIsland = new PghDetalleIsla();
						pghDetalleIsland.setIdIsla(pghIsland);
						cantidad_mangueras_dispensador=detalleislaservice.findCantidadMangueras_TipoDespachoActivos(pghDetalleIsland,Constantes.DESCRIPCION_SURTIDOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
						cantidad_mangueras_surtidor=detalleislaservice.findCantidadMangueras_TipoDespachoActivos(pghDetalleIsland,Constantes.DESCRIPCION_DISPENSADOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
						cantidad_mangueras_total=cantidad_mangueras_dispensador+cantidad_mangueras_surtidor;
						PghIsla pghIslaUpd = crud.find(pghDetalleIsland.getIdIsla().getIdIsla(), PghIsla.class);
						pghIslaUpd.setNroMangueras(cantidad_mangueras_total);
						pghIslaUpd.setDatosAuditoria(usuario);
						crud.update(pghisla);
						/*Fin Recalculando*/
						retorno.put("Isla", IslaBuilder.toIslaDTO(pghisla));
						retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS );
						retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
					}
				}else{
					/*3. Recalculando la cantidad de Mangueras de Islas*/
					PghIsla pghIsland = new PghIsla();
					pghIsland.setIdIsla(isla.getIdIsla());
					PghDetalleIsla pghDetalleIsland = new PghDetalleIsla();
					pghDetalleIsland.setIdIsla(pghIsland);
					cantidad_mangueras_dispensador=detalleislaservice.findCantidadMangueras_TipoDespachoActivos(pghDetalleIsland,Constantes.DESCRIPCION_SURTIDOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
					cantidad_mangueras_surtidor=detalleislaservice.findCantidadMangueras_TipoDespachoActivos(pghDetalleIsland,Constantes.DESCRIPCION_DISPENSADOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
					cantidad_mangueras_total=cantidad_mangueras_dispensador+cantidad_mangueras_surtidor;
					PghIsla pghIslaUpd = crud.find(pghDetalleIsland.getIdIsla().getIdIsla(), PghIsla.class);
					pghIslaUpd.setNroMangueras(cantidad_mangueras_total);
					pghIslaUpd.setDatosAuditoria(usuario);
					crud.update(pghisla);
					/*Fin Recalculando*/
					retorno.put("Isla", IslaBuilder.toIslaDTO(pghisla));
					retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS );
					retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
				}
			} catch (Exception e) {
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR );
				retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
				LOG.error("Error al Actualizar ",e);
				throw new IslaException(e.getMessage(),e);
			}
			return retorno;
		}
	}	