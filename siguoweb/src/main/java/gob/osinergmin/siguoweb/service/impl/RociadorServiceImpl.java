/**
* Resumen
* Objeto			: RociadorServiceImpl.java
* Descripción		: Clase ServiceImpl RociadorServiceImpl
* Fecha de Creación : 16/08/2016.
* PR de Creación	: OSINE_SFS-598.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.service.impl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.persistence.Query;

import org.jfree.util.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.RociadorDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.RociadorFilter;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghRociador;
import gob.osinergmin.siguoweb.domain.builder.MaestroColumnaBuilder;
import gob.osinergmin.siguoweb.domain.builder.RociadorBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.RociadorService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.RociadorException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

@Service("rociadorService")
public class RociadorServiceImpl implements RociadorService{

	private static final Logger LOG = LoggerFactory.getLogger(RociadorServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Inject
	private UnidadMedidaService unidadMedidaService;
	
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaService;
	
	@Override
	@Transactional(rollbackFor=RociadorException.class)
	public Map<String, Object> guardarRociador(RociadorDTO rociadorDTO, UsuarioDTO usuarioDTO, String ubicacion) throws RociadorException {
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
			Long idUbicacion1 = 0L;
			Long idUbicacion2 = 0L;
			Long idTemperatura = null;
			MdiMaestroColumna cuarto = new MdiMaestroColumna();
			MdiMaestroColumna plataforma = new MdiMaestroColumna();
			
			List<UnidadMedidaDTO> listaUnidadMedida=unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_TEMPERATURA);
			if(listaUnidadMedida!=null && listaUnidadMedida.size()!=0){
				UnidadMedidaDTO unidadDTO=listaUnidadMedida.get(0);
				if(unidadDTO.getIdUnidadMedida()!=null){
					idTemperatura=unidadDTO.getIdUnidadMedida();
				}
			}
			
			if(ubicacion.equals("cuarto")){
					List<MaestroColumnaDTO> maestroUbicacionRociador=maestroColumnaService.findByDominioAplicacionDescripcion(Constantes.DOMINIO_UBICACION_ROCIADOR , Constantes.APPLICACION, Constantes.CUARTO_BOMBAS_CONTRA_INCENDIO);
					if(maestroUbicacionRociador!=null && maestroUbicacionRociador.size()!=0){
						idUbicacion1 = maestroUbicacionRociador.get(0).getIdMaestroColumna();
					}
				   cuarto.setIdMaestroColumna(idUbicacion1);
			}else if(ubicacion.equals("plataforma")){
					List<MaestroColumnaDTO> maestroUbicacionRociador=maestroColumnaService.findByDominioAplicacionDescripcion( Constantes.DOMINIO_UBICACION_ROCIADOR , Constantes.APPLICACION, Constantes.PLATAFORMA_ENVASADO);
					if(maestroUbicacionRociador!=null && maestroUbicacionRociador.size()!=0){
						plataforma = MaestroColumnaBuilder.getMdiMaestroColumna(maestroUbicacionRociador.get(0));
						if(plataforma!=null){
							 idUbicacion2 = plataforma.getIdMaestroColumna();		  
						}
					}					
					plataforma.setIdMaestroColumna(idUbicacion2);
			}else if(ubicacion.equals("ambos")){
					List<MaestroColumnaDTO> maestroUbicacionRociador=maestroColumnaService.findByDominioAplicacionDescripcion(Constantes.DOMINIO_UBICACION_ROCIADOR , Constantes.APPLICACION, Constantes.CUARTO_BOMBAS_CONTRA_INCENDIO);
					if(maestroUbicacionRociador!=null && maestroUbicacionRociador.size()!=0){
						idUbicacion1 = maestroUbicacionRociador.get(0).getIdMaestroColumna();
					}
					maestroUbicacionRociador=maestroColumnaService.findByDominioAplicacionDescripcion(Constantes.DOMINIO_UBICACION_ROCIADOR , Constantes.APPLICACION, Constantes.PLATAFORMA_ENVASADO);
					if(maestroUbicacionRociador!=null && maestroUbicacionRociador.size()!=0){
						idUbicacion2 = maestroUbicacionRociador.get(0).getIdMaestroColumna();
					}				   
				   cuarto.setIdMaestroColumna(idUbicacion1);
				   plataforma.setIdMaestroColumna(idUbicacion2);
			}
			
			PghRociador pghRociador = RociadorBuilder.toPghRociador(rociadorDTO);
			int cont = 0;
			if(pghRociador!=null) {
				pghRociador.setEstado(Constantes.CONSTANTE_ACTIVO);
				pghRociador.setDatosAuditoria(usuarioDTO); 
				if(cont==0){
					if(rociadorDTO.getIdTipoUbicacionRociador()!=null && rociadorDTO.getIdTipoUbicacionRociador().getCodigo().equals(Constantes.CODIGO_UBICACION_ROCIADOR_CUARTO_BOMBAS_CONTRA_INCENDIO)){
						pghRociador.setIdTipoUbicacionRociador(cuarto);
					} else if (rociadorDTO.getIdTipoUbicacionRociador()!=null && rociadorDTO.getIdTipoUbicacionRociador().getCodigo().equals(Constantes.CODIGO_UBICACION_ROCIADOR_PLATAFORMA_ENVASADO)){
						pghRociador.setIdTipoUbicacionRociador(plataforma);
					}
					/*if(cuarto.getIdMaestroColumna()!=null){
						pghRociador.setIdTipoUbicacionRociador(cuarto);
						pghRociador.setIdUnidadMedidaTemperatura(idTemperatura);
						
					}else if(plataforma.getIdMaestroColumna()!=null){
						pghRociador.setIdTipoUbicacionRociador(plataforma);
						pghRociador.setIdUnidadMedidaTemperatura(idTemperatura);
					}*/
				}else if(cont==1){
					pghRociador.setIdTipoUbicacionRociador(plataforma);
					pghRociador.setIdUnidadMedidaTemperatura(idTemperatura);
					pghRociador.setEstado(Constantes.ESTADO_ACTIVO);
					//pghRociador.setEstadoUbicacion(Constantes.ESTADO_ACTIVO);
				}
										
				pghRociador=crudService.create(pghRociador);
				cont++;
				
			}
			if(pghRociador!=null){
				retorno.put("rociador", RociadorBuilder.toRociadorTDO(pghRociador));
			} else {
				retorno.put("rociador", new RociadorDTO());
			}
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
		} catch (Exception e) {
			LOG.error("Error en guardarRociador", e);
			throw new RociadorException(e);
		}
		return retorno;
	}

	
	private Query getFindQueryRociador(RociadorFilter rociadorFilter){
		Query query = null;
		try {
			if(rociadorFilter.getIdUnidadSupervisadaDTO()!=null && rociadorFilter.getIdUnidadSupervisadaDTO().getIdUnidadSupervisada()!=null){
				//Lista todos los rociadores con estadoUbicacion=1
				query = crudService.getEm().createNamedQuery("PghRociador.findByUnidadSupervisada");
				query.setParameter("idUnidadSupervisada", rociadorFilter.getIdUnidadSupervisadaDTO().getIdUnidadSupervisada());
				LOG.info("pruebaaaa");
			} else if(rociadorFilter.getIdRociador()!=null){
				query = crudService.getEm().createNamedQuery("PghRociador.findByIdRociador");
				query.setParameter("idRociador", rociadorFilter.getIdRociador());
			}
		} catch (Exception e) {
			LOG.error("Error en getFindQueryRociador", e);
		}		
		return query;
	}
	
	@Override
	@Transactional(rollbackFor=RociadorException.class)
	public Map<String, Object> actualizarRociador(RociadorDTO rociadorDTO, UsuarioDTO usuarioDTO) throws RociadorException{
		Map<String, Object> retorno = new HashMap<String, Object>();
		PghRociador pghRociador = crudService.find(rociadorDTO.getIdRociador(), PghRociador.class);
		try {
			List<UnidadMedidaDTO> unidadMedidaTemp=unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_TEMPERATURA);
			if(unidadMedidaTemp!=null && unidadMedidaTemp.size()!=0){
				UnidadMedidaDTO unidadMedida=unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_TEMPERATURA).get(0);
				if(unidadMedida!=null && unidadMedida.getIdUnidadMedida()!=null){
					Long idTemperatura = unidadMedidaService.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_TEMPERATURA).get(0).getIdUnidadMedida();
					pghRociador.setIdUnidadMedidaTemperatura(idTemperatura);
				}
			}			
			pghRociador.setEstadoUbicacion(rociadorDTO.getEstadoUbicacion());
			pghRociador.setCantidad(rociadorDTO.getCantidad());
			pghRociador.setDatosAuditoria(usuarioDTO);
			pghRociador.setFactorK(rociadorDTO.getFactorK());
			pghRociador.setTemperatura(rociadorDTO.getTemperatura());
			pghRociador.setMarca(rociadorDTO.getMarca());
			
			if(rociadorDTO.getIdTipoUbicacionRociador()!=null &&  rociadorDTO.getIdTipoUbicacionRociador().getIdMaestroColumna()!=null && rociadorDTO.getEstadoUbicacion().equals(Constantes.CONSTANTE_ACTIVO)){
				MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
				maestroColumna.setIdMaestroColumna(rociadorDTO.getIdTipoUbicacionRociador().getIdMaestroColumna());
				pghRociador.setIdTipoUbicacionRociador(maestroColumna);
			} 
 			if(rociadorDTO.getIdColorBulbo()!=null && rociadorDTO.getIdColorBulbo().getIdMaestroColumna()!=null && rociadorDTO.getEstadoUbicacion().equals(Constantes.CONSTANTE_ACTIVO)){
				MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
				maestroColumna.setIdMaestroColumna(rociadorDTO.getIdColorBulbo().getIdMaestroColumna());
				pghRociador.setIdColorBulbo(maestroColumna);
			} else {
				pghRociador.setIdColorBulbo(null);
			}
			crudService.update(pghRociador);
			retorno.put("rociador", RociadorBuilder.toRociadorTDO(pghRociador) );
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
		} catch (Exception e) {
			LOG.error("Error en guardarRociador", e);
			throw new RociadorException(e);
		}
		return retorno;
	}

	@Override
	@Transactional(rollbackFor=RociadorException.class)
	public RociadorDTO eliminarRociador(Long idRociador, UsuarioDTO usuarioDTO)  throws RociadorException {
		RociadorDTO rociadorDTO = null;
		PghRociador pghRociador = crudService.find(idRociador, PghRociador.class);
		try {
			pghRociador.setEstado(Constantes.ESTADO_INACTIVO);
			pghRociador.setDatosAuditoria(usuarioDTO);
			crudService.update(pghRociador);
			rociadorDTO = RociadorBuilder.toRociadorTDO(pghRociador);
		} catch (Exception e) {
			LOG.error("Error en eliminarRociador ", e.getMessage());
			throw new RociadorException(e);
		}
		return rociadorDTO;
	}

	@Override
	@Transactional(readOnly=true)
	public List<RociadorDTO> listarRociador(RociadorFilter rociadorFilter) throws RociadorException {
		List<RociadorDTO> lista = null;
		try {
			 if ((rociadorFilter.getIdUnidadSupervisadaDTO()!=null && rociadorFilter.getIdUnidadSupervisadaDTO().getIdUnidadSupervisada()!=null) ||
					 (rociadorFilter.getIdRociador()!=null)) {
				 Query query = getFindQueryRociador(rociadorFilter);
				 List<PghRociador> listaPghRociadors = query.getResultList();
				 if( listaPghRociadors!=null && listaPghRociadors.size()>0){
					 lista = RociadorBuilder.toListRociadorDTO(listaPghRociadors);
				 }
			}			
		} catch (Exception e) {
			LOG.error("Error en  listarRociador ", e.getMessage());
			throw new RociadorException(e);
		}
		return lista;
	}

	@Override
	@Transactional(readOnly=true)
	public List<RociadorDTO> findRociador(RociadorFilter filtro) throws RociadorException {
		LOG.info("inicio findRociador");
		Query query=null;
		List<RociadorDTO> listado=null;
        try{
        	if(filtro.getIdRociador()!=null){
        		query = crudService.getEm().createNamedQuery("PghRociador.findByIdRociador");
        	}
        	else if(filtro.getIdUnidadSupervisadaDTO()!=null && filtro.getIdUnidadSupervisadaDTO().getIdUnidadSupervisada()!=null){
        		query = crudService.getEm().createNamedQuery("PghRociador.findByIdUnidadSupervisada");
        	}	
        	else {
            	query = crudService.getEm().createNamedQuery("PghRociador.findAll");
            }        
            
            if(filtro.getIdRociador()!=null){
    			query.setParameter("idRociador", filtro.getIdRociador());
    		} 
            if(filtro.getIdUnidadSupervisadaDTO()!=null && filtro.getIdUnidadSupervisadaDTO().getIdUnidadSupervisada()!=null){
            	query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisadaDTO().getIdUnidadSupervisada());
            }   
            listado = RociadorBuilder.toListRociadorDTO(query.getResultList());
        } catch(Exception e){
        	LOG.error("Error findRociador: " + e);
            throw new RociadorException(e);
        }
		return listado;
	}	
}
