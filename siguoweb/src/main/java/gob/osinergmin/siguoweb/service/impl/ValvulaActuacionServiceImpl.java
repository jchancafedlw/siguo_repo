/**
* Resumen		
* Objeto			: ValvulaActuacionServiceImpl.java
* Descripción		: Clase del modelo de dominio ValvulaActuacionServiceImpl
* Fecha de Creación	: 23/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 04
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import gob.osinergmin.siguoweb.domain.PghValvulaActuacion;
import gob.osinergmin.siguoweb.domain.PghValvulaSistemaApertura;
import gob.osinergmin.siguoweb.domain.builder.ValvulaActuacionBuilder;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.mdicommon.domain.dto.DetalleValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaSistemaAperturaDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleValvulaActuacionFilter;
import gob.osinergmin.mdicommon.domain.ui.ValvulaActuacionFilter;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DetalleValvulaActuacionService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.ValvulaActuacionService;
import gob.osinergmin.siguoweb.service.ValvulaSistemaAperturaService;
import gob.osinergmin.siguoweb.service.exception.ValvulaActuacionException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

@Service
public class ValvulaActuacionServiceImpl implements ValvulaActuacionService{
	
	private static final Logger log = LoggerFactory.getLogger(ValvulaActuacionServiceImpl.class);
	
	@Inject
	private CrudService crudService;
	
	@Inject 
	private ValvulaSistemaAperturaService valvulaSistemaAperturaService;
	
	@Inject 
	private DetalleValvulaActuacionService detalleValvulaActuacionService;
	
	@Inject
	private MaestroColumnaService maestroColumnaService;
	

	@Override
	@Transactional(readOnly=true)
	public List<ValvulaActuacionDTO> findValvulaActuacion(ValvulaActuacionFilter filtro) throws ValvulaActuacionException {
		log.info("inicio findValvulaActuacion");
		Query query=null;
		List<ValvulaActuacionDTO> listado=null;
        try{
        	if(filtro.getIdValvulaActuacion()!=null && filtro.isSistemaAperturaAll()){
        		query = crudService.getEm().createNamedQuery("PghValvulaActuacion.findByIdValvulaActuacionAll");
        	}
        	if(filtro.getIdValvulaActuacion()!=null){
            	query = crudService.getEm().createNamedQuery("PghValvulaActuacion.findByIdValvulaActuacion");
            } 
        	else if(filtro.getIdUnidadSupervisada()!=null){
        		query = crudService.getEm().createNamedQuery("PghValvulaActuacion.findByIdUnidadSupervisada");
        	}	
        	else {
            	query = crudService.getEm().createNamedQuery("PghValvulaActuacion.findAll");
            }        
            
            if(filtro.getIdValvulaActuacion()!=null){
    			query.setParameter("idValvulaActuacion", filtro.getIdValvulaActuacion());
    		} 
            if(filtro.getIdUnidadSupervisada()!=null){
            	query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
            }   
            
            listado = ValvulaActuacionBuilder.toListValvulaActuacionDto(query.getResultList());
        } catch(Exception e){
            log.error("Error findValvulaActuacion: " + e.getMessage());
            throw new ValvulaActuacionException(e);
        }
		return listado;
	}
	
	@Override
	@Transactional(rollbackFor=ValvulaActuacionException.class)
	public Boolean eliminarValvulaActuacion(Long idValvulaActuacion, UsuarioDTO usuario) throws ValvulaActuacionException {
		log.info("inicio eliminarValvulaActuacion");
		try{
			if(idValvulaActuacion!=null){
				PghValvulaActuacion registro=new PghValvulaActuacion();
				registro=crudService.find(idValvulaActuacion, PghValvulaActuacion.class);
				registro.setEstado(Constantes.CONSTANTE_INACTIVO);
				registro.setDatosAuditoria(usuario);
				crudService.update(registro);
				return true;
			}
		} catch(Exception e){
			log.error("error eliminarValvulaActuacion", e);
			throw new ValvulaActuacionException(e);
		}
		return false;
	}
	
	@Override
	@Transactional(rollbackFor=ValvulaActuacionException.class)
	public ValvulaActuacionDTO guardarValvulaActuacion(ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO UsuarioDTO) throws ValvulaActuacionException {
		log.info("inicio guardarValvulaActuacion");
		try{
			PghValvulaActuacion pghValvulaActuacion=ValvulaActuacionBuilder.getPghValvulaActuacion(valvulaActuacionDTO);
			pghValvulaActuacion.setDatosAuditoria(UsuarioDTO);
			pghValvulaActuacion=crudService.create(pghValvulaActuacion);
			valvulaActuacionDTO=ValvulaActuacionBuilder.toValvulaActuacionDto(pghValvulaActuacion, null);
			log.info("fin guardarValvulaActuacion");
		} catch(Exception e){
			log.error("error guardarValvulaActuacion", e);
			throw new ValvulaActuacionException(e);
		}
		return valvulaActuacionDTO;
	}

	@Override
	@Transactional(rollbackFor=ValvulaActuacionException.class)
	public ValvulaActuacionDTO guardarValvulaActuacionSistemaApertura(ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO UsuarioDTO) throws ValvulaActuacionException {
		log.info("inicio guardarValvulaActuacionSistemaApertura");
		try{
			List<PghValvulaSistemaApertura> pghSistemaAperturaList=new ArrayList<PghValvulaSistemaApertura>();
			PghValvulaActuacion pghValvulaActuacion=ValvulaActuacionBuilder.getPghValvulaActuacion(valvulaActuacionDTO);
			pghValvulaActuacion.setDatosAuditoria(UsuarioDTO);
			List<PghValvulaSistemaApertura> sistemaAperturaList=pghValvulaActuacion.getPghValvulaSistemaAperturaList();
			pghValvulaActuacion.setPghValvulaSistemaAperturaList(null);
			pghValvulaActuacion=crudService.create(pghValvulaActuacion);
			if(sistemaAperturaList!=null){
				for(PghValvulaSistemaApertura registro:sistemaAperturaList){
					registro.setIdValvulaActuacion(pghValvulaActuacion);
					registro.setDatosAuditoria(UsuarioDTO);
					registro=crudService.create(registro);
					pghSistemaAperturaList.add(registro);
				}
			}
			pghValvulaActuacion.setPghValvulaSistemaAperturaList(pghSistemaAperturaList);
			valvulaActuacionDTO=ValvulaActuacionBuilder.toValvulaActuacionDto(pghValvulaActuacion, null);
			log.info("fin guardarValvulaActuacionSistemaApertura");
		} catch(Exception e){
			log.error("error guardarValvulaActuacionSistemaApertura", e);
			throw new ValvulaActuacionException(e);
		}
		return valvulaActuacionDTO;
	}
	
	@Override
	@Transactional(rollbackFor=ValvulaActuacionException.class)
	public ValvulaActuacionDTO actualizarValvulaActuacion(ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO UsuarioDTO) throws ValvulaActuacionException {
		log.info("inicio actualizarActuacion");
		try {
			PghValvulaActuacion pghValvulaActuacion=ValvulaActuacionBuilder.getPghValvulaActuacion(valvulaActuacionDTO);
			pghValvulaActuacion.setDatosAuditoria(UsuarioDTO);			
			pghValvulaActuacion=crudService.update(pghValvulaActuacion);			
			valvulaActuacionDTO=ValvulaActuacionBuilder.toValvulaActuacionDto(pghValvulaActuacion, null);
			log.info("fin actualizarActuacion");
		} catch(Exception e){
			log.error("error actualizarActuacion", e);
			throw new ValvulaActuacionException(e);
		}
		return valvulaActuacionDTO;
	}
	
	@Override
	@Transactional(rollbackFor=ValvulaActuacionException.class)
	public ValvulaActuacionDTO actualizarValvulaActuacionSistemaApertura(ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO usuarioDTO) throws ValvulaActuacionException {
		log.info("inicio actualizarValvulaActuacionDetalle");
		Map<String, Object> retorno = new HashMap<String, Object>();
        List<ValvulaSistemaAperturaDTO> sistemasAperturaAntiguaList = new ArrayList<ValvulaSistemaAperturaDTO>();
        List<ValvulaSistemaAperturaDTO> sistemasAperturaNuevaList = new ArrayList<ValvulaSistemaAperturaDTO>();
        List<ValvulaSistemaAperturaDTO> sistemasAperturaList = new ArrayList<ValvulaSistemaAperturaDTO>();
		try {
			//update Valvula Actuacion
        	boolean existe=false;
   		 	if(valvulaActuacionDTO!=null && valvulaActuacionDTO.getIdValvulaActuacion()!=null){
   		 		sistemasAperturaNuevaList=valvulaActuacionDTO.getSistemasAperturaList();
   		 		ValvulaActuacionFilter filtro=new ValvulaActuacionFilter();
   		 		filtro.setIdValvulaActuacion(valvulaActuacionDTO.getIdValvulaActuacion());
   		 		filtro.setSistemaAperturaAll(true);
   		 		List<ValvulaActuacionDTO> listaValvulaActuacion=findValvulaActuacion(filtro);
   		 		if(listaValvulaActuacion!=null && listaValvulaActuacion.size()!=0){
   		 			ValvulaActuacionDTO registro=listaValvulaActuacion.get(0);
   		 			sistemasAperturaAntiguaList=registro.getSistemasAperturaList();
   		 			registro.setSistemasAperturaList(null);
   		 			registro.setIdUnidadSupervisada(valvulaActuacionDTO.getIdUnidadSupervisada());
   		 			registro.setIdValvulaActuacion(valvulaActuacionDTO.getIdValvulaActuacion());
   		 			registro.setMarca(valvulaActuacionDTO.getMarca());
   		 			registro.setModelo(valvulaActuacionDTO.getModelo());
   		 			registro.setUbicacion(valvulaActuacionDTO.getUbicacion());
   		 			registro.setIdSistemaActivacion(valvulaActuacionDTO.getIdSistemaActivacion());
   		 			registro.setUbicacionPulsadores(valvulaActuacionDTO.getUbicacionPulsadores());
   		 			valvulaActuacionDTO=actualizarValvulaActuacion(registro, usuarioDTO);
   		 			//update SistemaApertura
   		 			for(ValvulaSistemaAperturaDTO nuevoSistemaApertura:sistemasAperturaNuevaList){
   		 				ValvulaSistemaAperturaDTO sistemaApertura=new ValvulaSistemaAperturaDTO();
   		 				existe=false;
   		 				for(ValvulaSistemaAperturaDTO antiguoSistemaApertura:sistemasAperturaAntiguaList){
   		 					if(nuevoSistemaApertura.getTipoApertura()!=null && antiguoSistemaApertura.getTipoApertura()!=null && 
   		 							nuevoSistemaApertura.getTipoApertura().getIdMaestroColumna()!=null && antiguoSistemaApertura.getTipoApertura().getIdMaestroColumna()!=null){
   		 						if(nuevoSistemaApertura.getTipoApertura().getIdMaestroColumna().toString().equals(antiguoSistemaApertura.getTipoApertura().getIdMaestroColumna().toString())){
   		 							existe=true;
   		 							sistemaApertura=antiguoSistemaApertura;
   		 							break;
   		 						}
   		 					}
   		 				}
   		 				if(!existe){
   		 					nuevoSistemaApertura.setEstado(Constantes.CONSTANTE_ACTIVO);
   		 					nuevoSistemaApertura=valvulaSistemaAperturaService.guardarValvulaSistemaApertura(nuevoSistemaApertura, usuarioDTO);
   		 					sistemasAperturaList.add(nuevoSistemaApertura);
   		 				} else {
   		 					if(sistemaApertura.getEstado().equals(Constantes.CONSTANTE_INACTIVO)){
   		 						sistemaApertura.setEstado(Constantes.CONSTANTE_ACTIVO);
   		 						valvulaSistemaAperturaService.actualizarValvulaSistemaApertura(sistemaApertura, usuarioDTO);
   		 					}
   		 				}
   		 			}
   		 			//update Sistema Apertura
   		 			for(ValvulaSistemaAperturaDTO antiguoSistemaApertura:sistemasAperturaAntiguaList){
   		 				existe=false;
   		 				for(ValvulaSistemaAperturaDTO nuevoSistemaApertura:sistemasAperturaNuevaList){	
   		 					if(nuevoSistemaApertura.getTipoApertura()!=null && antiguoSistemaApertura.getTipoApertura()!=null && 
   		 							nuevoSistemaApertura.getTipoApertura().getIdMaestroColumna()!=null && antiguoSistemaApertura.getTipoApertura().getIdMaestroColumna()!=null){
   		 						if(nuevoSistemaApertura.getTipoApertura().getIdMaestroColumna().toString().equals(antiguoSistemaApertura.getTipoApertura().getIdMaestroColumna().toString())){
   		 							existe=true;
   		 							break;
   		 						}
   		 					}
   		 				}
   		 				if(!existe){
   		 					if(antiguoSistemaApertura.getEstado().equals(Constantes.CONSTANTE_ACTIVO)){
   		 						antiguoSistemaApertura.setEstado(Constantes.CONSTANTE_INACTIVO);
   		 						valvulaSistemaAperturaService.actualizarValvulaSistemaApertura(antiguoSistemaApertura, usuarioDTO);
   		 					}
   		 					
   		 				}
   		 			}
   		 			valvulaActuacionDTO.setSistemasAperturaList(sistemasAperturaList);
   	            	retorno.put("valvula", valvulaActuacionDTO);
   		 			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
   		 			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
   		 			
   		 		}
   		 	}
			log.info("fin actualizarValvulaActuacionDetalle");
		} catch(Exception e){
			log.error("error actualizarValvulaActuacionDetalle", e);
			throw new ValvulaActuacionException(e);
		}
		return valvulaActuacionDTO;
	} 
	
	@Override
	@Transactional(rollbackFor=ValvulaActuacionException.class)
	public ValvulaActuacionDTO actualizarCabeceraDetalleValvulaActuacion(String accion, ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO usuarioDTO) throws ValvulaActuacionException {
		log.info("inicio actualizarCabeceraDetalleValvulaActuacion");
		List<DetalleValvulaActuacionDTO> detalleValvulaActuacionList=new ArrayList<DetalleValvulaActuacionDTO>();
		List<DetalleValvulaActuacionDTO> detalleValvulaActuacionNuevaList=new ArrayList<DetalleValvulaActuacionDTO>();
		ValvulaActuacionDTO valvulaDTO=new ValvulaActuacionDTO();
		try {
			detalleValvulaActuacionList=valvulaActuacionDTO.getDetalleValvulaActuacionList();
			if(accion.equals(Constantes.ACCION_NUEVO)){
				valvulaDTO=guardarValvulaActuacionSistemaApertura(valvulaActuacionDTO, usuarioDTO);
			} else if (accion.equals(Constantes.ACCION_MODIFICAR)){
				valvulaDTO=actualizarValvulaActuacionSistemaApertura(valvulaActuacionDTO, usuarioDTO);
				//Eliminar logicamente los detalles de valvula si es que selecciono otra opcion que no sea RADIADOR_PILOTO
				List<MaestroColumnaViewDTO> listaSistemaActivacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_SISTEMA_ACTIVACION);
				for(MaestroColumnaViewDTO maestro : listaSistemaActivacion) {
					if(maestro.getIdMaestroColumna().toString().equals(valvulaDTO.getIdSistemaActivacion().toString()) && !maestro.getCodigo().equals(Constantes.CODIGO_SISTEMA_ACTIVACION_RADIADOR_PILOTO)){
						DetalleValvulaActuacionFilter filtro = new DetalleValvulaActuacionFilter();
						filtro.setIdValvulaActuacion(valvulaDTO.getIdValvulaActuacion());
						List<DetalleValvulaActuacionDTO> detalleValvulaList = detalleValvulaActuacionService.findDetalleValvulaActuacion(filtro);
						for(DetalleValvulaActuacionDTO detalle : detalleValvulaList) {
							detalleValvulaActuacionService.eliminarDetalleValvulaActuacion(detalle.getIdDetalleValvulaActuacion(), usuarioDTO);
						}
						break;
					}
				}
			}
			if(valvulaDTO!=null && detalleValvulaActuacionList!=null && detalleValvulaActuacionList.size()!=0){
				for(DetalleValvulaActuacionDTO detalle:detalleValvulaActuacionList){
					detalle.setIdValvulaActuacion(valvulaDTO.getIdValvulaActuacion());
					detalle.setEstado(Constantes.CONSTANTE_ACTIVO);
					if(accion.equals(Constantes.ACCION_NUEVO) && detalle.getIdDetalleValvulaActuacion()==null){
						detalle=detalleValvulaActuacionService.guardarDetalleValvulaActuacion(detalle, usuarioDTO);
					} else if (accion.equals(Constantes.ACCION_MODIFICAR)){
						if(detalle.getIdDetalleValvulaActuacion()==null){
							detalle=detalleValvulaActuacionService.guardarDetalleValvulaActuacion(detalle, usuarioDTO);
						} else {
							detalle=detalleValvulaActuacionService.actualizarDetalleValvulaActuacion(detalle, usuarioDTO);
						}
					}
					detalleValvulaActuacionNuevaList.add(detalle);
				}
			} 
			valvulaDTO.setDetalleValvulaActuacionList(detalleValvulaActuacionNuevaList);
			log.info("fin actualizarCabeceraDetalleValvulaActuacion");
		} catch(Exception e){
			log.error("error actualizarCabeceraDetalleValvulaActuacion", e);
			throw new ValvulaActuacionException(e);
		}
		return valvulaDTO;
	}
}
