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
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaFilter;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.IslaFilter;
import gob.osinergmin.siguoweb.domain.PghDetalleIsla;
import gob.osinergmin.siguoweb.domain.PghIsla;
import gob.osinergmin.siguoweb.domain.builder.DetalleIslaBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DetalleIslaProductoService;
import gob.osinergmin.siguoweb.service.DetalleIslaService;
import gob.osinergmin.siguoweb.service.IslaService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaException;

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

import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
	@Service("DetalleIslaService")
	
	public class DetalleIslaServiceImpl implements DetalleIslaService {
	
		private static final Logger LOG = LoggerFactory.getLogger(DetalleIslaServiceImpl.class);
		
		@Autowired
		private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
		
		@Autowired
		private IslaService islaService;
		
		@Autowired
		private DetalleIslaProductoService detalleIslaProductoService;
		
		@Inject
		private  CrudService crud;
		
		@Inject
		private UnidadMedidaService unidadMedidaService;
		
		private Query getFindQuery(IslaFilter filtro) throws DetalleIslaException{
			LOG.info("getFindQuery");
	        Query query=null;
			try {				
				if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
	                query = crud.getEm().createNamedQuery("PghIsla.findByIdUnidadSupervisada");
	            }
				if(filtro.getIdIsla()!=null){
					query = crud.getEm().createNamedQuery("PghIsla.findByIdIsla");
				}
				if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
		        	query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada().getIdUnidadSupervisada());
		        }
				if(filtro.getIdIsla()!=null){
		        	query.setParameter("idIsla",filtro.getIdIsla());
		        }
			}catch(Exception e){
				LOG.error("Error getFindQuery: "+e.getMessage());
				throw new DetalleIslaException(e.getMessage(),e);
			}			
			return query;
		}

		@Override
		@Transactional(rollbackFor=DetalleIslaException.class)
		public Map<String, Object> guardarDetalleIsla(DetalleIslaDTO detalle, UsuarioDTO usuario) throws DetalleIslaException {
			LOG.info("guardar Detalle Isla--->"+detalle);
			Map<String, Object> retorno = new HashMap<String, Object>();
			Long cantidad_surtidores=0L;
			Long cantidad_dispensadores=0L;
			Long cantidad_mangueras_dispensador=0L;
			Long cantidad_mangueras_surtidor=0L;
			Long cantidad_mangueras_total=0L;
			try {
				PghDetalleIsla pghdetalle = DetalleIslaBuilder.getPghDetalleIsla(detalle);
				pghdetalle.setDatosAuditoria(usuario);
				crud.create(pghdetalle);
				/*Actualizar cantidades*/
				cantidad_surtidores=findCantidadTipoDespachoActivos(pghdetalle,Constantes.DESCRIPCION_SURTIDOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_dispensadores=findCantidadTipoDespachoActivos(pghdetalle,Constantes.DESCRIPCION_DISPENSADOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_dispensador=findCantidadMangueras_TipoDespachoActivos(pghdetalle,Constantes.DESCRIPCION_SURTIDOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_surtidor=findCantidadMangueras_TipoDespachoActivos(pghdetalle,Constantes.DESCRIPCION_DISPENSADOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_total=cantidad_mangueras_dispensador+cantidad_mangueras_surtidor;
				
				PghIsla pghisla = crud.find(pghdetalle.getIdIsla().getIdIsla(), PghIsla.class);
				pghisla.setNroDispensadores(cantidad_dispensadores);
				pghisla.setNroSurtidores(cantidad_surtidores);
				pghisla.setNroMangueras(cantidad_mangueras_total);
				pghisla.setDatosAuditoria(usuario);
				
				crud.update(pghisla);
				
				retorno.put("detalleIsla", DetalleIslaBuilder.toDetalleIslaDTO(pghdetalle));
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
				retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
			} catch (Exception e) {
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
				retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
				LOG.error("error en guardarDetalleIsla, "+e.getMessage(),e);
				throw new DetalleIslaException(e.getMessage(),e);
		    }			
			return retorno;
		}

		
		@Transactional(readOnly=true)
		public Long findCantidadTipoDespachoActivos(PghDetalleIsla pghdetalle, String descripcion_tipodespacho, String aplicacion, String dominio)throws DetalleIslaException{
			List<DetalleIslaDTO> retorno = null;
			Long idmaestro=0L;
			Long cantidad=0L;
			try{
				List<PghDetalleIsla> listaDetalleIsla = null;
				Map<String, Object>parameters = new HashMap<String, Object>();
				List<MaestroColumnaDTO> dato =new ArrayList<MaestroColumnaDTO>();
				dato=maestroColumnaServiceNeg.findByDominioAplicacionDescripcion(dominio,aplicacion,descripcion_tipodespacho);
				idmaestro = dato.get(0).getIdMaestroColumna();
				
				parameters.put("idtipodespacho",idmaestro);
				parameters.put("idisla",pghdetalle.getIdIsla().getIdIsla());
				
				listaDetalleIsla = crud.findByNamedQuery("PghDetalleIsla.findCantidadTipoDespachoActivos",parameters);
				
				if(listaDetalleIsla!=null && listaDetalleIsla.size()>0){
					retorno = DetalleIslaBuilder.getDetalleIslaDTOList(listaDetalleIsla);
					cantidad=(long) retorno.size();
				}else{
					cantidad= new Long(0);
				}
			}catch(Exception ex){
				LOG.info("error findCantidadTipoDespachoActivos",ex);
				throw new DetalleIslaException(ex.getMessage(),ex);
			}
			return cantidad;
		}
		
		@Transactional(readOnly=true)
		public Long findCantidadMangueras_TipoDespachoActivos(PghDetalleIsla pghdetalle, String descripcion_tipodespacho, String aplicacion, String dominio) throws DetalleIslaException{			
			List<DetalleIslaDTO> retorno = null;
			Long idmaestro=0L;
			Long total_mangueras=0L;
			try{
				List<PghDetalleIsla> listaDetalleIsla = null;
				Map<String, Object>parameters = new HashMap<String, Object>();
				List<MaestroColumnaDTO> dato =new ArrayList<MaestroColumnaDTO>();
				dato=maestroColumnaServiceNeg.findByDominioAplicacionDescripcion(dominio,aplicacion,descripcion_tipodespacho);
				idmaestro = dato.get(0).getIdMaestroColumna();
				
				parameters.put("idtipodespacho",idmaestro);
				parameters.put("idisla",pghdetalle.getIdIsla().getIdIsla());
				
				listaDetalleIsla = crud.findByNamedQuery("PghDetalleIsla.findCantidadTipoDespachoActivos",parameters);
				
				if(listaDetalleIsla!=null && listaDetalleIsla.size()>0){
		            for(PghDetalleIsla detalle : listaDetalleIsla) {
		            	total_mangueras=total_mangueras+detalle.getNroManguerasLado1()+detalle.getNroManguerasLado2();
		            }
		        }
			}catch(Exception ex){
				LOG.info("error findCantidadMangueras_TipoDespachoActivos",ex);
				throw new DetalleIslaException(ex.getMessage(),ex);
			}
			return total_mangueras;
		}
		
		@Override
		@Transactional(readOnly=true)
		public List<DetalleIslaDTO> findDetalleIsla(DetalleIslaFilter filtro) throws DetalleIslaException {
			LOG.info("inicio findDetalleIsla");
			Query query=null;
			List<DetalleIslaDTO> listado = new ArrayList<DetalleIslaDTO>();
	        try{
	        	if(filtro.getIdIsla()!=null && filtro.getIdIsla().getIdIsla()!=null){
	        		query = crud.getEm().createNamedQuery("PghDetalleIsla.findByIdDetallexIdIsla");
	        		query.setParameter("idIsla", filtro.getIdIsla().getIdIsla());
	            }else if(filtro.getIdDetalleIsla()!=null){
	            	query = crud.getEm().createNamedQuery("PghDetalleIsla.findByIdDetalleIsla");
	            	query.setParameter("idDetalleIsla", filtro.getIdDetalleIsla());
	            } else {
	            	query = crud.getEm().createNamedQuery("PghDetalleIsla.findAll");
	            }        
	            listado=DetalleIslaBuilder.toListDetalleIslaDTO(query.getResultList());
	            return listado;
	        } catch(Exception e){
	            LOG.error("Error findDetalleIsla: " + e.getMessage());
	        }
			return listado;
		}
		
		@Override
		@Transactional(rollbackFor=DetalleIslaException.class)
		public Map<String, Object> actualizarDetalleIsla(DetalleIslaDTO detalle, UsuarioDTO usuario) throws DetalleIslaException{
			Map<String, Object> retorno = new HashMap<String, Object>();
			Long cantidad_surtidores=0L;
			Long cantidad_dispensadores=0L;
			Long cantidad_mangueras_dispensador=0L;
			Long cantidad_mangueras_surtidor=0L;
			Long cantidad_mangueras_total=0L;
			try {
				PghDetalleIsla pghdetalle = DetalleIslaBuilder.getPghDetalleIsla(detalle);
				pghdetalle.setDatosAuditoria(usuario);
				
				pghdetalle=crud.update(pghdetalle);
				
				/*actualizando cantidades en isla*/
				cantidad_surtidores=findCantidadTipoDespachoActivos(pghdetalle,Constantes.DESCRIPCION_SURTIDOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_dispensadores=findCantidadTipoDespachoActivos(pghdetalle,Constantes.DESCRIPCION_DISPENSADOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_dispensador=findCantidadMangueras_TipoDespachoActivos(pghdetalle,Constantes.DESCRIPCION_SURTIDOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_surtidor=findCantidadMangueras_TipoDespachoActivos(pghdetalle,Constantes.DESCRIPCION_DISPENSADOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_total=cantidad_mangueras_dispensador+cantidad_mangueras_surtidor;
				
				PghIsla pghisla = crud.find(pghdetalle.getIdIsla().getIdIsla(), PghIsla.class);
				pghisla.setNroDispensadores(cantidad_dispensadores);
				pghisla.setNroSurtidores(cantidad_surtidores);
				pghisla.setNroMangueras(cantidad_mangueras_total);
				pghisla.setDatosAuditoria(usuario);
				
				crud.update(pghisla);
				
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS );
				retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
			} catch (Exception e) {
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR );
				retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
				LOG.error("Error al Actualizar ",e);
			}
			return retorno;
		}
		
		@Override
		@Transactional(rollbackFor=DetalleIslaException.class)
		public DetalleIslaDTO eliminarDetalleIsla(Long idDetalleIsla, UsuarioDTO usuario) throws DetalleIslaException {
			DetalleIslaDTO detalleislaDTO = null;
			LOG.error("Entrando al eliminar Detalle Isla");
			Long cantidad_surtidores=0L;
			Long cantidad_dispensadores=0L;
			Long cantidad_mangueras_dispensador=0L;
			Long cantidad_mangueras_surtidor=0L;
			Long cantidad_mangueras_total=0L;
			Query query=null;
			try {
				PghDetalleIsla pghdetalle = crud.find(idDetalleIsla, PghDetalleIsla.class);
				pghdetalle.setEstado(Constantes.CONSTANTE_INACTIVO);
				pghdetalle.setDatosAuditoria(usuario);
				crud.update(pghdetalle);
				detalleislaDTO = DetalleIslaBuilder.toDetalleIslaDTO(pghdetalle);			
				
				/*recalculando actualizando todos los datos*/
				
				PghDetalleIsla pghdetalleisla = new PghDetalleIsla();
				PghIsla pghislita = new PghIsla();
				pghislita.setIdIsla(detalleislaDTO.getIdIsla().getIdIsla());
				pghdetalleisla.setIdIsla(pghislita);
				
				cantidad_surtidores=findCantidadTipoDespachoActivos(pghdetalleisla,Constantes.DESCRIPCION_SURTIDOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_dispensadores=findCantidadTipoDespachoActivos(pghdetalleisla,Constantes.DESCRIPCION_DISPENSADOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_dispensador=findCantidadMangueras_TipoDespachoActivos(pghdetalleisla,Constantes.DESCRIPCION_SURTIDOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_surtidor=findCantidadMangueras_TipoDespachoActivos(pghdetalleisla,Constantes.DESCRIPCION_DISPENSADOR, Constantes.APPLICACION, Constantes.DOMINIO_TIPO_DESPACHO);
				cantidad_mangueras_total=cantidad_mangueras_dispensador+cantidad_mangueras_surtidor;
				
				PghIsla pghisla2 = crud.find(pghdetalleisla.getIdIsla().getIdIsla(), PghIsla.class);
				pghisla2.setNroDispensadores(cantidad_dispensadores);
				pghisla2.setNroSurtidores(cantidad_surtidores);
				pghisla2.setNroMangueras(cantidad_mangueras_total);
				pghisla2.setDatosAuditoria(usuario);
				
				crud.update(pghisla2);
				
				/*Eliminando los productos*/
				DetalleIslaProductoFilter filtroProducto = new DetalleIslaProductoFilter();
				DetalleIslaDTO detalleIslaDto = new DetalleIslaDTO();
				detalleIslaDto.setIdDetalleIsla(idDetalleIsla);
				filtroProducto.setIdDetalle(detalleIslaDto);
				List<DetalleIslaProductoDTO> listaProducto = detalleIslaProductoService.findDetalleIslaProducto(filtroProducto);
				if(listaProducto!=null && listaProducto.size()>0){
					DetalleIslaProductoFilter filtroProducto2 = new DetalleIslaProductoFilter();
					DetalleIslaDTO detalleIslaDto2 = new DetalleIslaDTO();
					detalleIslaDto2.setIdDetalleIsla(idDetalleIsla);
					filtroProducto2.setIdDetalle(detalleIslaDto2);
					for(DetalleIslaProductoDTO detalleProducto : detalleIslaProductoService.findDetalleIslaProducto(filtroProducto2)){
						detalleIslaProductoService.eliminarProducto(detalleProducto.getIdDetalleIslaXProducto(), usuario);
					}
				}
				
			} catch (Exception e) {
				LOG.info("error al eliminar Detalle Isla",e);
				throw new DetalleIslaException(e.getMessage(),e);
			}
			return detalleislaDTO;
		}
		
	}