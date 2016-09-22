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
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaFilter;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.IslaFilter;
import gob.osinergmin.siguoweb.domain.PghDetalleIsla;
import gob.osinergmin.siguoweb.domain.PghDetalleIslaXProducto;
import gob.osinergmin.siguoweb.domain.PghIsla;
import gob.osinergmin.siguoweb.domain.builder.DetalleIslaBuilder;
import gob.osinergmin.siguoweb.domain.builder.DetalleIslaProductoBuilder;
import gob.osinergmin.siguoweb.domain.builder.IslaBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DetalleIslaProductoService;
import gob.osinergmin.siguoweb.service.DetalleIslaService;
import gob.osinergmin.siguoweb.service.IslaService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaException;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaProductoException;
import gob.osinergmin.siguoweb.service.exception.IslaException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.persistence.Query;

//import oracle.jdbc.OracleTypes;

import org.jfree.util.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.ThrowsAdvice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
	

	@Service("DetalleIslaProductoService")
	public class DetalleIslaProductoServiceImpl implements DetalleIslaProductoService{
	
		private static final Logger LOG = LoggerFactory.getLogger(DetalleIslaProductoServiceImpl.class);
		
		@Autowired
		private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
		
		@Autowired
		private DetalleIslaService detalleIslaService;
		
		@Inject
		private  CrudService crud;
		
		@Inject
		private UnidadMedidaService unidadMedidaService;
		
		@Override
		@Transactional(readOnly=true)
		public List<DetalleIslaProductoDTO> findDetalleIslaProducto(DetalleIslaProductoFilter filtro) throws DetalleIslaProductoException{
			LOG.info("inicio findDetalleIslaProducto");
			Query query=null;
			List<DetalleIslaProductoDTO> listado=null;
	        try{
	        	//BUSCO POR IDDETALLEISLA
	        	if(filtro.getIdDetalle()!=null && filtro.getIdDetalle().getIdDetalleIsla()!=null){
	        		query = crud.getEm().createNamedQuery("PghDetalleIslaXProducto.findByIdDetalleProductoxIdDetalleIsla");
	        		query.setParameter("idDetalle", filtro.getIdDetalle().getIdDetalleIsla());
	        	//BUSCO POR ID DEL DETALLEISLAPRODUCTO
	        	}else if(filtro.getIdDetalleIslaxProducto()!=null){
	            	query = crud.getEm().createNamedQuery("PghDetalleIslaXProducto.findByIdDetalleIslaXProducto");
	            	query.setParameter("idDetalleIslaXProducto", filtro.getIdDetalleIslaxProducto());
	            //BUSCO POR IDISLA
	            } else if(filtro.getIdDetalle()!=null && filtro.getIdDetalle().getIdIsla()!=null && filtro.getIdDetalle().getIdIsla().getIdIsla()!=null){
	            	query = crud.getEm().createNamedQuery("PghDetalleIslaXProducto.findByIdDetalleProductoxIdIsla");
	            	query.setParameter("idIsla", filtro.getIdDetalle().getIdIsla().getIdIsla());
	            }
	        	//BUSCO TODOS LOS PRODUCTOS
	            else { 
	            	query = crud.getEm().createNamedQuery("PghDetalleIslaXProducto.findAll");
	            }        
	        	listado=DetalleIslaProductoBuilder.toListDetalleIslaProductoDTOs(query.getResultList());
	        	
	        } catch(Exception e){
	            throw new DetalleIslaProductoException(e.getMessage(),e);
	        }
			return listado;
		}


		@Override
		@Transactional
		public Map<String, Object> guardarDetalleIslaProducto(DetalleIslaProductoDTO detalleIslaProductoDTO, UsuarioDTO usuarioDTO) throws DetalleIslaProductoException  {
			Map<String, Object> retorno = new HashMap<String, Object>();
			Long cantidad_mangueras_lado1_permitidas=0L;
			Long cantidad_mangueras_lado2_permitidas=0L;
			Long cantidad_productos_lado1_actual=0L;
			Long cantidad_productos_lado2_actual=0L;
			String codigo_lado;
			try {
				if(detalleIslaProductoDTO!=null){
					PghDetalleIslaXProducto pghDetalleIslaXProducto = DetalleIslaProductoBuilder.toPghDetalleIslaProductoDTO(detalleIslaProductoDTO);			
					pghDetalleIslaXProducto.setEstado(Constantes.ESTADO_ACTIVO);
					pghDetalleIslaXProducto.setDatosAuditoria(usuarioDTO);
					
					cantidad_mangueras_lado1_permitidas= findCantidadManguerasLado1Permitidas(pghDetalleIslaXProducto.getIdDetalleIsla().getIdDetalleIsla());
					cantidad_mangueras_lado2_permitidas= findCantidadManguerasLado2Permitidas(pghDetalleIslaXProducto.getIdDetalleIsla().getIdDetalleIsla());
					
					cantidad_productos_lado1_actual= findCantidadProductosAsociadosbyLado(pghDetalleIslaXProducto.getIdDetalleIsla().getIdDetalleIsla(),Constantes.CODIGO_LADO1);
					cantidad_productos_lado2_actual= findCantidadProductosAsociadosbyLado(pghDetalleIslaXProducto.getIdDetalleIsla().getIdDetalleIsla(),Constantes.CODIGO_LADO2);
					
					LOG.info("cantidad_mangueras_lado1_permitidas "+cantidad_mangueras_lado1_permitidas);
					LOG.info("cantidad_mangueras_lado2_permitidas "+cantidad_mangueras_lado2_permitidas);
					LOG.info("cantidad_productos_lado1_actual "+cantidad_productos_lado1_actual);
					LOG.info("cantidad_productos_lado2_actual "+cantidad_productos_lado2_actual);
					
					/*IMPORTANTE LA CANTIDAD DE PRODUCTOS NO DEBE EXCEDER LA CANTIDAD DE MANGUERAS DEL LADO*/
					List<MaestroColumnaDTO> dato =new ArrayList<MaestroColumnaDTO>();
					dato=maestroColumnaServiceNeg.findByIdMaestroColumna(pghDetalleIslaXProducto.getIdLado().getIdMaestroColumna());
					if(dato!=null && dato.size()>0){
						codigo_lado = dato.get(0).getCodigo();
					}else{
						codigo_lado="";
					}
					LOG.info("codigo_lado: "+codigo_lado);
					if(codigo_lado!=null){
						if(codigo_lado.equals(Constantes.CODIGO_LADO1)){
							if(cantidad_mangueras_lado1_permitidas>cantidad_productos_lado1_actual){
								crud.create(pghDetalleIslaXProducto);
								retorno.put("DetalleIslaProductoDTO", DetalleIslaProductoBuilder.toDetalleIslaProductoDTO(pghDetalleIslaXProducto));
								retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
								retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
							}else{
								retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);
								retorno.put(ConstantesWeb.VV_MENSAJE, "En Lado 1: Solo se puede ingresar "+cantidad_mangueras_lado1_permitidas+" productos");
							}
						}
						if(codigo_lado.equals(Constantes.CODIGO_LADO2)){
							if(cantidad_mangueras_lado2_permitidas>cantidad_productos_lado2_actual){
								crud.create(pghDetalleIslaXProducto);
								retorno.put("DetalleIslaProductoDTO", DetalleIslaProductoBuilder.toDetalleIslaProductoDTO(pghDetalleIslaXProducto));
								retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
								retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
							}else{
								retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);
								retorno.put(ConstantesWeb.VV_MENSAJE, "En Lado 2: Solo se puede ingresar "+cantidad_mangueras_lado2_permitidas+" productos");
							}
						}
					}
				}
			} catch (Exception e) {
				retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
				retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
				LOG.error("Error en guardarDetalleIslaProducto",e);
				throw new DetalleIslaProductoException(e.getMessage(), e);
			}	
			return retorno;
		}
		
		@Transactional(readOnly=true)
		public Long findCantidadManguerasLado1Permitidas(Long idDetalleIsla) throws DetalleIslaProductoException{			
			Long total_mangueras_lado1=0L;
			try{
				Map<String, Object>parameters = new HashMap<String, Object>();
				List<PghDetalleIsla> listaDetalle = new ArrayList<PghDetalleIsla>();
				parameters.put("idDetalleIsla", idDetalleIsla);
				listaDetalle = crud.findByNamedQuery("PghDetalleIsla.findByIdDetalleIsla",parameters);
				if(listaDetalle!=null && listaDetalle.size()>0){
					total_mangueras_lado1=listaDetalle.get(0).getNroManguerasLado1();
				}else
				{
					total_mangueras_lado1=0L;
				}
			}catch(Exception ex){
				LOG.info("error findCantidadManguerasLado1Permitidas",ex);
				throw new DetalleIslaProductoException(ex.getMessage(),ex);
			}
			return total_mangueras_lado1;
		}
		
		@Transactional(readOnly=true)
		public Long findCantidadManguerasLado2Permitidas(Long idDetalleIsla) throws DetalleIslaProductoException{			
			Long total_mangueras_lado2=0L;
			try{
				Map<String, Object>parameters = new HashMap<String, Object>();
				List<PghDetalleIsla> listaDetalle = new ArrayList<PghDetalleIsla>();
				parameters.put("idDetalleIsla", idDetalleIsla);
				listaDetalle = crud.findByNamedQuery("PghDetalleIsla.findByIdDetalleIsla",parameters);
				if(listaDetalle!=null && listaDetalle.size()>0){
					total_mangueras_lado2=listaDetalle.get(0).getNroManguerasLado2();
				}else
				{
					total_mangueras_lado2=0L;
				}
			}catch(Exception ex){
				LOG.info("error findCantidadManguerasLado2Permitidas",ex);
				throw new DetalleIslaProductoException(ex.getMessage(),ex);
			}
			return total_mangueras_lado2;
		}
	
		@Transactional(readOnly=true)
		public Long findCantidadProductosAsociadosbyLado(Long idDetalleIsla,String CodigoLado) throws DetalleIslaProductoException{			
			List<DetalleIslaDTO> retorno = null;
			Long idmaestro=0L;
			Long total_productos_asociados_activos=0L;
			try{
				List<PghDetalleIslaXProducto> listaDetalleIslaProducto = new ArrayList<PghDetalleIslaXProducto>();
				Map<String, Object>parameters = new HashMap<String, Object>();
				List<MaestroColumnaDTO> dato =new ArrayList<MaestroColumnaDTO>();
				dato=maestroColumnaServiceNeg.findByDominioAplicacionCodigo(Constantes.DOMINIO_LADO,Constantes.APPLICACION,CodigoLado);
				if(dato!=null && dato.size()>0){
					idmaestro = dato.get(0).getIdMaestroColumna();
				}else{
					idmaestro=0L;
				}
				parameters.put("idLado",idmaestro);
				parameters.put("idDetalleIsla",idDetalleIsla);
				listaDetalleIslaProducto = crud.findByNamedQuery("PghDetalleIslaXProducto.findByIdCantidadProductosAsocidadoxIdDetalleLado",parameters);
				
				if(listaDetalleIslaProducto!=null && listaDetalleIslaProducto.size()>0){
		            for(PghDetalleIslaXProducto detalle : listaDetalleIslaProducto) {
		            	total_productos_asociados_activos=total_productos_asociados_activos+1;
		            }
		        }
			}catch(Exception ex){
				LOG.info("error findCantidadProductosAsociadosLado1",ex);
				throw new DetalleIslaProductoException(ex.getMessage(),ex);
			}
			return total_productos_asociados_activos;
		}
		
		
		@Override
		@Transactional
		public DetalleIslaProductoDTO eliminarProducto(Long idProducto, UsuarioDTO usuario) throws DetalleIslaProductoException {
			DetalleIslaProductoDTO detalleproductoDTO = null;
			try {
				PghDetalleIslaXProducto pghProducto = crud.find(idProducto, PghDetalleIslaXProducto.class);
				pghProducto.setEstado(Constantes.CONSTANTE_INACTIVO);
				pghProducto.setDatosAuditoria(usuario);
				crud.update(pghProducto);
				detalleproductoDTO = DetalleIslaProductoBuilder.toDetalleIslaProductoDTO(pghProducto);
				
			} catch (Exception e) {
				LOG.error("Error al eliminarProducto");
				throw new DetalleIslaProductoException(e.getMessage(),e);
			}
			
			return detalleproductoDTO;
		}
	
	}