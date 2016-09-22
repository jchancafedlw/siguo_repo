package gob.osinergmin.siguoweb.service.impl;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.CoordenadaFilter;
import gob.osinergmin.mdicommon.domain.ui.DireccionUnidadSupervisadaFilter;
import gob.osinergmin.mdicommon.domain.ui.UbigeoFilter;
import gob.osinergmin.siguoweb.domain.MdiDirccionUnidadSuprvisada;
import gob.osinergmin.siguoweb.domain.builder.DireccionUnidadSupervisadaBuilder;
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.siguoweb.service.CoordenadaService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DireccionUnidadSupervisadaService;
import gob.osinergmin.siguoweb.service.PuntoService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.exception.DireccionUnidadSupervisadaException;
import gob.osinergmin.siguoweb.util.Constantes;

@Service
public class DireccionUnidadSupervisadaServiceImpl implements DireccionUnidadSupervisadaService{
	 private static final Logger log = LoggerFactory.getLogger(DireccionUnidadSupervisadaServiceImpl.class);
		
	@Inject
	private CrudService crudService;
	
	@Inject
	private CoordenadaService coordenadaService;
	
	@Inject
	private PuntoService puntoService;
	
	@Inject
	private UbigeoService ubigeoService;

	@Override
	@Transactional(readOnly=true)
	public List<DireccionUnidadSupervisadaDTO> findDireccionUnidadSupervisada(DireccionUnidadSupervisadaFilter filtro) throws DireccionUnidadSupervisadaException {
		log.info("inicio findDireccionUnidadSupervisada");
		Query query=null;
		List<DireccionUnidadSupervisadaDTO> listado=null;
        try{
        	if(filtro.getIdDirccionUnidadSuprvisada()!=null){
        		query = crudService.getEm().createNamedQuery("MdiDirccionUnidadSuprvisada.findByIdDirccionUnidadSuprvisada");
        	}
        	else if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdTipoDireccion()==null){
        		query = crudService.getEm().createNamedQuery("MdiDirccionUnidadSuprvisada.findByIdUnidadSupervisada");
        	}
        	else if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdTipoDireccion()!=null){
        		query = crudService.getEm().createNamedQuery("MdiDirccionUnidadSuprvisada.findByIdTipoDireccion"); 
        	}
        	else {
            	query = crudService.getEm().createNamedQuery("MdiDirccionUnidadSuprvisada.findAll");
            }        
            
            if(filtro.getIdDirccionUnidadSuprvisada()!=null){
    			query.setParameter("idDirccionUnidadSuprvisada", filtro.getIdDirccionUnidadSuprvisada());
    		} 
            if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdTipoDireccion()==null){
            	query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
            }   
            else if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdTipoDireccion()!=null){
            	query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
            	query.setParameter("idTipoDireccion", filtro.getIdTipoDireccion());
            } 
            listado = getUbigeo(DireccionUnidadSupervisadaBuilder.toListDireccionUnidadSupervisadaDtO(query.getResultList()));            
            
        } catch(Exception e){
            log.error("Error findDireccionUnidadSupervisada: " + e.getMessage());
            throw new DireccionUnidadSupervisadaException(e);
        }
		return listado;
	}
	
	@Override
	@Transactional(rollbackFor=DireccionUnidadSupervisadaException.class)
	public DireccionUnidadSupervisadaDTO guardarDireccionUnidadSupervisada(DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO, UsuarioDTO usuarioDTO) throws DireccionUnidadSupervisadaException {
		log.info("inicio guardarDireccionUnidadSupervisada");
		try{
			MdiDirccionUnidadSuprvisada mdiDirccionUnidadSuprvisada=DireccionUnidadSupervisadaBuilder.getMdiDirccionUnidadSuprvisada(direccionUnidadSupervisadaDTO);
			mdiDirccionUnidadSuprvisada.setDatosAuditoria(usuarioDTO);
			mdiDirccionUnidadSuprvisada=crudService.create(mdiDirccionUnidadSuprvisada);
			direccionUnidadSupervisadaDTO=DireccionUnidadSupervisadaBuilder.toDireccionUnidadSupervisadaDto(mdiDirccionUnidadSuprvisada);
			log.info("fin guardarDireccionUnidadSupervisada");
		} catch(Exception e){
			log.error("error guardarDireccionUnidadSupervisada", e);
			throw new DireccionUnidadSupervisadaException(e);
		}
		return direccionUnidadSupervisadaDTO;
	}
	
	@Override
	@Transactional(rollbackFor=DireccionUnidadSupervisadaException.class)
	public DireccionUnidadSupervisadaDTO actualizarDireccionUnidadSupervisada(DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO, UsuarioDTO usuarioDTO) throws DireccionUnidadSupervisadaException {
		log.info("inicio actualizarDireccionUnidadSupervisada");
		try{
			MdiDirccionUnidadSuprvisada mdiDirccionUnidadSuprvisada=DireccionUnidadSupervisadaBuilder.getMdiDirccionUnidadSuprvisada(direccionUnidadSupervisadaDTO);
			mdiDirccionUnidadSuprvisada.setDatosAuditoria(usuarioDTO);
			mdiDirccionUnidadSuprvisada=crudService.update(mdiDirccionUnidadSuprvisada);
			direccionUnidadSupervisadaDTO=DireccionUnidadSupervisadaBuilder.toDireccionUnidadSupervisadaDto(mdiDirccionUnidadSuprvisada);
			log.info("fin actualizarDireccionUnidadSupervisada");
		} catch(Exception e){
			log.error("error actualizarDireccionUnidadSupervisada", e);
			throw new DireccionUnidadSupervisadaException(e);
		}
		return direccionUnidadSupervisadaDTO;
	}
	
	@Override
	@Transactional(rollbackFor=DireccionUnidadSupervisadaException.class)
	public Boolean eliminarDireccionUnidadSupervisada(Long idDirccionUnidadSuprvisada, UsuarioDTO usuario) throws DireccionUnidadSupervisadaException {
		log.info("inicio eliminarDireccionUnidadSupervisada");
		try{
			if(idDirccionUnidadSuprvisada!=null){
				MdiDirccionUnidadSuprvisada registro=new MdiDirccionUnidadSuprvisada();
				registro=crudService.find(idDirccionUnidadSuprvisada, MdiDirccionUnidadSuprvisada.class);
				registro.setEstado(Constantes.CONSTANTE_INACTIVO);
				registro.setDatosAuditoria(usuario);
				crudService.update(registro);
				return true;
			}
		} catch(Exception e){
			log.error("error eliminarDireccionUnidadSupervisada", e);
			throw new DireccionUnidadSupervisadaException(e);
		}
		return false;
	}
	
	@Override
	@Transactional(rollbackFor=DireccionUnidadSupervisadaException.class)
	public Boolean eliminarDireccionUnidadSupervisadaAll(Long idDirccionUnidadSuprvisada, UsuarioDTO usuarioDTO) throws DireccionUnidadSupervisadaException {
		log.info("inicio eliminarDireccionUnidadSupervisadaAll");
		boolean retorno=false;
		try{
			CoordenadaFilter filtroCoordenada=new CoordenadaFilter();
            DireccionUnidadSupervisadaFilter filtro=new DireccionUnidadSupervisadaFilter();
            
            filtroCoordenada.setIdDireccionUniSup(idDirccionUnidadSuprvisada);
            filtro.setIdDirccionUnidadSuprvisada(idDirccionUnidadSuprvisada);
            List<CoordenadaDTO> CoordenadaList=coordenadaService.findCoordenada(filtroCoordenada);
            if(CoordenadaList!=null && CoordenadaList.size()!=0){
            	for(CoordenadaDTO coordenadaDTO: CoordenadaList){
            		List<PuntoDTO> puntoList=coordenadaDTO.getListaPuntos();
            		coordenadaService.eliminarCoordenada(coordenadaDTO.getIdCoordenada(), usuarioDTO);
            		if(puntoList!=null && puntoList.size()!=0){
            			for(PuntoDTO puntoDTO: puntoList){
            				puntoService.eliminarPunto(puntoDTO.getIdPunto(), usuarioDTO);
            			}
            		}
            	}
            }             
        	eliminarDireccionUnidadSupervisada(idDirccionUnidadSuprvisada, usuarioDTO);
        	retorno=true;
		} catch(Exception e){
			log.error("error eliminarDireccionUnidadSupervisadaAll", e);
			throw new DireccionUnidadSupervisadaException(e);
		}
		return retorno;
	}
	
	@Override
	@Transactional(rollbackFor=DireccionUnidadSupervisadaException.class)
	public DireccionUnidadSupervisadaDTO actualizarDireccionUnidadSupervisadaAll(String accion, DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO, UsuarioDTO usuarioDTO) throws DireccionUnidadSupervisadaException {
		log.info("inicio actualizarCabeceraDetalleValvulaActuacion");
		List<PuntoDTO> puntoList=new ArrayList<PuntoDTO>();
		DireccionUnidadSupervisadaDTO direccionDTO=new DireccionUnidadSupervisadaDTO();
		try {
			
			if(accion.equals(Constantes.ACCION_NUEVO)){
				direccionDTO=guardarDireccionUnidadSupervisada(direccionUnidadSupervisadaDTO, usuarioDTO);
				if(direccionDTO!=null && direccionDTO.getIdDirccionUnidadSuprvisada()!=null){
					if(direccionUnidadSupervisadaDTO.getListaCoordenadas()!=null){
						List<CoordenadaDTO> coordenadaNuevaList=new ArrayList<CoordenadaDTO>();
						for(CoordenadaDTO coordenadaDTO : direccionUnidadSupervisadaDTO.getListaCoordenadas()){
							puntoList=coordenadaDTO.getListaPuntos();
							coordenadaDTO.setIdDireccionUniSup(direccionDTO.getIdDirccionUnidadSuprvisada());
							coordenadaDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
							coordenadaDTO=coordenadaService.guardarCoordenada(coordenadaDTO, usuarioDTO);	
							
							if(puntoList!=null){	
								List<PuntoDTO> puntoNuevaList=new ArrayList<PuntoDTO>();
								for(PuntoDTO puntoDTO : puntoList){
									puntoDTO.setIdCoordenada(coordenadaDTO.getIdCoordenada());
									puntoDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
									puntoDTO=puntoService.guardarPunto(puntoDTO, usuarioDTO);
									puntoNuevaList.add(puntoDTO);
								}
								coordenadaDTO.setListaPuntos(puntoNuevaList);
							}
							coordenadaNuevaList.add(coordenadaDTO);
						}
						direccionDTO.setListaCoordenadas(coordenadaNuevaList);
					}
				}				
			} else if (accion.equals(Constantes.ACCION_MODIFICAR)){			
				direccionDTO=actualizarDireccionUnidadSupervisada(direccionUnidadSupervisadaDTO, usuarioDTO);
				if(direccionUnidadSupervisadaDTO.getListaCoordenadas()!=null){
					List<CoordenadaDTO> coordenadaNuevaList=new ArrayList<CoordenadaDTO>();					
					for(CoordenadaDTO coordenadaDTO : direccionUnidadSupervisadaDTO.getListaCoordenadas()){
						puntoList=coordenadaDTO.getListaPuntos();
						if(coordenadaDTO.getIdCoordenada()!=null){
							coordenadaDTO=coordenadaService.actualizarCoordenada(coordenadaDTO, usuarioDTO);	
						} else {
							coordenadaDTO.setIdDireccionUniSup(direccionDTO.getIdDirccionUnidadSuprvisada());
							coordenadaDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
							coordenadaDTO=coordenadaService.guardarCoordenada(coordenadaDTO, usuarioDTO);	
						}																	
						if(puntoList!=null){	
							List<PuntoDTO> puntoNuevaList=new ArrayList<PuntoDTO>();
							for(PuntoDTO puntoDTO : puntoList){
								if(puntoDTO.getIdPunto()!=null){
									puntoDTO=puntoService.actualizarPunto(puntoDTO, usuarioDTO);
									puntoNuevaList.add(puntoDTO);
								} else {
									puntoDTO.setIdCoordenada(coordenadaDTO.getIdCoordenada());
									puntoDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
									puntoDTO=puntoService.guardarPunto(puntoDTO, usuarioDTO);
									puntoNuevaList.add(puntoDTO);
								}
							}
							coordenadaDTO.setListaPuntos(puntoNuevaList);
						}
						coordenadaNuevaList.add(coordenadaDTO);
					}
					direccionDTO.setListaCoordenadas(coordenadaNuevaList);
				}				
			}			
			log.info("fin actualizarDireccionUnidadSupervisadaAll");
		} catch(Exception e){
			log.error("error actualizarDireccionUnidadSupervisadaAll", e);
			throw new DireccionUnidadSupervisadaException(e);
		}
		return direccionDTO;
	}
	
	public List<DireccionUnidadSupervisadaDTO> getUbigeo(List<DireccionUnidadSupervisadaDTO> listado){
		List<DireccionUnidadSupervisadaDTO> retorno=new ArrayList<DireccionUnidadSupervisadaDTO>();
		if(listado!=null){
			for(DireccionUnidadSupervisadaDTO direccionDTO:listado){
				if(direccionDTO.getDepartamento()!=null && direccionDTO.getDepartamento().getIdDepartamento()!=null &&
						direccionDTO.getProvincia()!=null && direccionDTO.getProvincia().getIdProvincia()!=null &&
						direccionDTO.getDistrito()!=null && direccionDTO.getDistrito().getIdDistrito()!=null){
					UbigeoFilter filtroDep=new UbigeoFilter(direccionDTO.getDepartamento().getIdDepartamento(), "00", "00");
					UbigeoFilter filtroProv=new UbigeoFilter(direccionDTO.getDepartamento().getIdDepartamento(), direccionDTO.getProvincia().getIdProvincia(), "00");
					UbigeoFilter filtroDist=new UbigeoFilter(direccionDTO.getDepartamento().getIdDepartamento(), direccionDTO.getProvincia().getIdProvincia(), direccionDTO.getDistrito().getIdDistrito());
					List<UbigeoDTO>ubigeoDepList=ubigeoService.findByIdUbigeoPK(filtroDep);
					List<UbigeoDTO>ubigeoProvList=ubigeoService.findByIdUbigeoPK(filtroProv);
					List<UbigeoDTO>ubigeoDistList=ubigeoService.findByIdUbigeoPK(filtroDist);
					if(ubigeoDepList!=null && ubigeoDepList.size()!=0){
						UbigeoDTO depDTO=ubigeoDepList.get(0);
						direccionDTO.setDepartamento(depDTO);
					}
					if(ubigeoProvList!=null && ubigeoProvList.size()!=0){
						UbigeoDTO provDTO=ubigeoProvList.get(0);
						direccionDTO.setProvincia(provDTO);
					}
					if(ubigeoDistList!=null && ubigeoDistList.size()!=0){
						UbigeoDTO distDTO=ubigeoDistList.get(0);
						direccionDTO.setDistrito(distDTO);
					}				
				}
				retorno.add(direccionDTO);
			}
		}
		return retorno;
	}
}
