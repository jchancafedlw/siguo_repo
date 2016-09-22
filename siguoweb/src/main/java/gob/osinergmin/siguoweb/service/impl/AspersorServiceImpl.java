/**
* Resumen		
* Objeto			: AspersorServiceImpl.java
* Descripción		: Clase del modelo de dominio AspersorServiceImpl
* Fecha de Creación	: 21/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 27
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.impl;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.dto.AspersorDTO;
import gob.osinergmin.mdicommon.domain.ui.AspersorFilter;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.domain.PghAspersor;
import gob.osinergmin.siguoweb.domain.PghRociador;
import gob.osinergmin.siguoweb.domain.PghTanque;
import gob.osinergmin.siguoweb.domain.builder.AspersorBuilder;
import gob.osinergmin.siguoweb.service.AspersorService;
import gob.osinergmin.siguoweb.service.exception.AspersorException;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.service.exception.TanqueException;
import gob.osinergmin.siguoweb.util.Constantes;

@Service
public class AspersorServiceImpl implements AspersorService{
	private static final Logger log = LoggerFactory.getLogger(AspersorServiceImpl.class);
	
	@Inject	
	private CrudService crudService;
	
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
	
	@Override
	@Transactional(readOnly=true)
	public List<AspersorDTO> findAspersor(AspersorFilter filtro) throws AspersorException {
		log.info("inicio findAspersor");
		Query query=null;
		List<AspersorDTO> listado=null;
        try{
        	if(filtro.getIdAspersor()!=null){
        		query = crudService.getEm().createNamedQuery("PghAspersor.findByIdAspersor");
        	}
        	else if(filtro.getIdUnidadSupervisada()!=null){
        		query = crudService.getEm().createNamedQuery("PghAspersor.findByIdUnidadSupervisada");
        	}	
        	else {
            	query = crudService.getEm().createNamedQuery("PghAspersor.findAll");
            }        
            
            if(filtro.getIdAspersor()!=null){
    			query.setParameter("idAspersor", filtro.getIdAspersor());
    		} 
            if(filtro.getIdUnidadSupervisada()!=null){
            	query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
            }   
            listado = AspersorBuilder.toListAspersorDto(query.getResultList());
        } catch(Exception e){
            log.error("Error findAspersor: " + e);
            throw new AspersorException(e);
        }
		return listado;
	}

	@Override
	@Transactional(rollbackFor=AspersorException.class)
	public AspersorDTO guardarAspersor(AspersorDTO aspersorDTO, UsuarioDTO usuarioDTO) throws AspersorException {
		log.info("inicio guardarAspersor");
		try{
			//buscamos el aspersor para actualizarlo si es que esta registrado	
			PghAspersor paDb = null;
			if(aspersorDTO.getEstado()!=null &&
			   aspersorDTO.getTipoUbicacionAspersor()!=null && 
			   aspersorDTO.getTipoUbicacionAspersor().getIdMaestroColumna()!=null &&
			   aspersorDTO.getIdUnidadSupervisada()!=null){
				Query q = null;
				if(aspersorDTO.getTanque()!=null && aspersorDTO.getTanque().getIdTanque()!=null){
					q = crudService.getEm().createQuery("select p from PghAspersor p where p.idUnidadSupervisada=:idUnidadSupervisada and p.idTanque.idTanque =:idTanque and p.estado = '1' ");
					q.setParameter("idUnidadSupervisada", aspersorDTO.getIdUnidadSupervisada());
					q.setParameter("idTanque", aspersorDTO.getTanque().getIdTanque());
					
				}else{
					q = crudService.getEm().createQuery("select p from PghAspersor p where p.estado = '1' and p.idUnidadSupervisada=:idUnidadSupervisada and p.idTipoUbicacionAspersor.idMaestroColumna=:idTipoUbicacionAspersor ");				
					q.setParameter("idUnidadSupervisada", aspersorDTO.getIdUnidadSupervisada());
					q.setParameter("idTipoUbicacionAspersor", aspersorDTO.getTipoUbicacionAspersor().getIdMaestroColumna());
				}
				List<PghAspersor> listaADbs = q.getResultList();
				if(!CollectionUtils.isEmpty(listaADbs)){
					paDb = listaADbs.get(0);
				}
			}
			PghAspersor pghAspersor = null;
			if(paDb!=null){
				//actualizar
				pghAspersor =AspersorBuilder.getPghAspersor(aspersorDTO, paDb);
				pghAspersor.setDatosAuditoria(usuarioDTO);
				pghAspersor=crudService.update(pghAspersor);
			}else{				
				pghAspersor =AspersorBuilder.getPghAspersor(aspersorDTO);
				pghAspersor.setDatosAuditoria(usuarioDTO);
				pghAspersor=crudService.create(pghAspersor);
			}						
			aspersorDTO=AspersorBuilder.toAspersorDto(pghAspersor);
			log.info("fin guardarAspersor");
			/*
			PghAspersor pghAspersor=AspersorBuilder.getPghAspersor(aspersorDTO);
			pghAspersor.setDatosAuditoria(usuarioDTO);
			pghAspersor=crudService.create(pghAspersor);
			aspersorDTO=AspersorBuilder.toAspersorDto(pghAspersor);
			*/
			log.info("fin guardarAspersor");
		} catch(Exception e){
			log.error("error guardarAspersor", e);
			throw new AspersorException(e);
		}
		return aspersorDTO;
	}

	@Override
	@Transactional(rollbackFor=AspersorException.class)
	public Boolean eliminarAspersor(Long idAspersor, UsuarioDTO usuario) throws AspersorException {
		log.info("inicio eliminarAspersor");
		try{
			if(idAspersor!=null){
				PghAspersor registro=new PghAspersor();
				registro=crudService.find(idAspersor, PghAspersor.class);
				registro.setEstado(Constantes.CONSTANTE_INACTIVO);
				registro.setDatosAuditoria(usuario);
				crudService.update(registro);
				return true;
			}
		} catch(Exception e){
			log.error("error eliminarAspersor", e);
			throw new AspersorException(e);
		}
		return false;
	}

	@Override
	@Transactional(rollbackFor=AspersorException.class)
	public AspersorDTO actualizarAspersor(AspersorDTO aspersorDTO, UsuarioDTO usuarioDTO) throws AspersorException {
		log.info("inicio actualizarAspersor");
		try {
			PghAspersor pghAspersor=AspersorBuilder.getPghAspersor(aspersorDTO);			
			pghAspersor.setDatosAuditoria(usuarioDTO);			
			pghAspersor=crudService.update(pghAspersor);			
			aspersorDTO=AspersorBuilder.toAspersorDto(pghAspersor);
			log.info("fin actualizarAspersor");
		} catch(Exception e){
			log.error("error actualizarAspersor", e);
			throw new AspersorException(e);
		}
		return aspersorDTO;
	}
	
	@Override
	@Transactional(readOnly=true)
	public List<AspersorDTO> findTanqueAspersor(AspersorFilter filtro) throws AspersorException {
		log.info("inicio findTanqueAspersor");
		Query query=null;
		String queryString = "";
		List<AspersorDTO> listado=null;
        try{
            StringBuilder jpql = new StringBuilder();
            jpql.append("SELECT t.ID_TANQUE, t.SERIE, t.ID_TIPO_INSTALACION, ti.DESCRIPCION AS DESCRIP_TIPO_INSTALACION, ti.CODIGO AS COD_TIPO_INSTALACION, ti.DOMINIO AS DOMINIO_TIPO_INSTALACION, "
            		+ "t.ID_TIPO_TANQUE, tt.DESCRIPCION AS DESCRIP_TIPO_TANQUE, tt.CODIGO AS COD_TIPO_TANQUE, tt.DOMINIO AS DOMINIO_TIPO_TANQUE, t.ESTADO AS ESTADO_TANQUE, "
            		+ "asper.ID_ASPERSOR, asper.ESTADO, asper.ID_UNIDAD_SUPERVISADA AS ID_UNIDAD_SUPERVISADA_ASPERSOR, asper.ID_TIPO_UBICACION_ASPERSOR, "
            		+ "asper.ESTADO_UBICACION, asper.ID_TANQUE AS ID_TANQUE_ASPERSOR, asper.ESTADO_ASPERSOR, asper.CANTIDAD, asper.MARCA, asper.FACTOR_K, t.NUMERO "
            		+ "FROM PGH_TANQUE t LEFT JOIN PGH_ASPERSOR asper ON t.ID_TANQUE = asper.ID_TANQUE AND (asper.ESTADO='1' OR asper.ESTADO IS NULL) ");
            
            if(filtro.getIdAspersor()!=null){
            	jpql.append(" AND asper.ID_ASPERSOR = :idAspersor ");
            } 
            jpql.append("LEFT JOIN MDI_MAESTRO_COLUMNA ti ON ti.ID_MAESTRO_COLUMNA=t.ID_TIPO_INSTALACION "
            		+ "LEFT JOIN MDI_MAESTRO_COLUMNA tt ON tt.ID_MAESTRO_COLUMNA=t.ID_TIPO_TANQUE "
            		+ " WHERE t.ESTADO='1' "); 
            		//+ " AND (asper.ESTADO='1' OR asper.ESTADO IS NULL) ");

            if(filtro.getIdUnidadSupervisada()!=null){
            	jpql.append(" AND t.ID_UNIDAD_SUPERVISADA = :idUnidadSupervisada ");
            } 
            jpql.append("ORDER BY t.NUMERO ");
            queryString = jpql.toString();
            query = this.crudService.getEm().createNativeQuery(queryString);
            if(filtro.getIdUnidadSupervisada()!=null){
                query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
            }
            if(filtro.getIdAspersor()!=null){
               query.setParameter("idAspersor",filtro.getIdAspersor());
            } 
    		listado = AspersorBuilder.toListoObjectAspersorDto(query.getResultList());
        } catch(Exception e){
            log.error("Error findTanqueAspersor: " + e);
            throw new AspersorException(e);
        }
		return listado;
	}
	
	@Override
	@Transactional(readOnly=true)
	public List<AspersorDTO> getListaTipoTanqueDisponible(AspersorFilter aspersorFilter) throws AspersorException, TanqueException {		
		List<AspersorDTO> listaTipoTanqueDisponibles = new ArrayList<AspersorDTO>();
		if(aspersorFilter!=null){
			List<AspersorDTO> listaTotalTanque = this.findTanqueAspersor(aspersorFilter);
			for (AspersorDTO aspersorDTO : listaTotalTanque) {
				if(aspersorDTO.getTanque()!=null && aspersorDTO.getTanque().getIdTanque()!=null && aspersorFilter.getIdUnidadSupervisada()!=null){
					aspersorFilter.setIdTanque(aspersorDTO.getTanque().getIdTanque());
					if (!estaEnListaTipoTanque(aspersorFilter)) {
						aspersorDTO.setCantidad(null);
						aspersorDTO.setMarca(new String());
						aspersorDTO.setFactork(null);
						listaTipoTanqueDisponibles.add(aspersorDTO);
					}
				}
			}
		}
		return listaTipoTanqueDisponibles;
	}
	
	@Override
	@Transactional
	public boolean estaEnListaTipoTanque(AspersorFilter filtro) throws AspersorException {
		List<PghAspersor>  listaAspersores = new ArrayList<PghAspersor>();
		StringBuilder jpql = new StringBuilder();
		boolean valor=false;
		try{
			jpql.append("SELECT p FROM PghAspersor p WHERE  p.estado = '1' and p.estadoUbicacion = '1' ");
			if(filtro.getIdTanque()!=null){
				jpql.append("and p.idTanque.idTanque = :idTanque ");
			}
			if(filtro.getIdUnidadSupervisada()!=null){
				jpql.append("and p.idUnidadSupervisada = :idUnidadSupervisada ");
			}			
			
			String queryString = jpql.toString();			
			Query query = crudService.getEm().createQuery(queryString);
			
			if(filtro.getIdTanque()!=null){
				query.setParameter("idTanque", filtro.getIdTanque());
			}
			if(filtro.getIdUnidadSupervisada()!=null){
				query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
			}
			
			listaAspersores = query.getResultList();
			if(listaAspersores!=null && listaAspersores.size()!=0){
				valor=true;
			}
		} catch(Exception e){
            log.error("Error estaEnListaTipoTanque: " + e);
            throw new AspersorException(e);
        }
		return valor;		
	}

	@Override
	@Transactional
	public List<AspersorDTO> findAspersorActivos(AspersorFilter filtro) throws AspersorException {
		List<AspersorDTO> lista = new ArrayList<AspersorDTO>();
		StringBuilder jpql = new StringBuilder();
		try{
			jpql.append("SELECT p FROM PghAspersor p WHERE  p.estado = '1' and  p.estadoUbicacion = '1' ");
			if(filtro.getIdUnidadSupervisada()!=null){
				jpql.append("and p.idUnidadSupervisada = :idUnidadSupervisada ");
			}
			
			String queryString = jpql.toString();			
			Query query = crudService.getEm().createQuery(queryString);
			
			if(filtro.getIdUnidadSupervisada()!=null){
				query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
			}		
						
			List<PghAspersor> listaPghAspersor = query.getResultList();
			if(listaPghAspersor!=null && listaPghAspersor.size()!=0){
				lista = AspersorBuilder.toListAspersorDto(listaPghAspersor);
			}			
		} catch(Exception e){
            log.error("Error findAspersorActivos: " + e);
            throw new AspersorException(e);
        }
		return lista;
	}
	
	@Override
	@Transactional(readOnly=true)
	public List<MaestroColumnaDTO> getTipoUbicacionDisponibles(Long idUnidadSupervisada) throws MaestroColumnaException, AspersorException {	
		List<MaestroColumnaDTO> listaTipoUbicacionDispobles = new ArrayList<MaestroColumnaDTO>();
		List<MaestroColumnaDTO> listaTotalTipoUbicacion = maestroColumnaServiceNeg.findByAllDominioAplicacion(Constantes.DOMINIO_UBICACION_ASPERSOR, Constantes.APPLICACION);
		for (MaestroColumnaDTO maestroColumnaDTO : listaTotalTipoUbicacion) {
			AspersorFilter filtro=new AspersorFilter();
			filtro.setIdUnidadSupervisada(idUnidadSupervisada);
			filtro.setTipoUbicacionAspersor(maestroColumnaDTO.getIdMaestroColumna());
			filtro.setCodigoTipoUbicacionAspersor(maestroColumnaDTO.getCodigo());
			if(!estaEnListaUbicacionAlmacenada(filtro)){
				listaTipoUbicacionDispobles.add(maestroColumnaDTO);
			}
		}
		return listaTipoUbicacionDispobles;
	}
	
	@Override
	@Transactional(readOnly=true)
	public boolean estaEnListaUbicacionAlmacenada(AspersorFilter filtro) throws AspersorException {  
		List<PghAspersor>  listaAspersor = new ArrayList<PghAspersor>();
		List<PghTanque>  listaTanque = new ArrayList<PghTanque>();
		StringBuilder jpql = new StringBuilder();
		StringBuilder jpql1 = new StringBuilder();
		boolean valor=false;
		try{
			// PghAspersor
			jpql.append("SELECT p FROM PghAspersor p WHERE  p.estado = '1' and p.estadoUbicacion = '1' ");
			if(filtro.getIdUnidadSupervisada()!=null){
				jpql.append("and p.idUnidadSupervisada = :idUnidadSupervisada ");
			}
			if(filtro.getTipoUbicacionAspersor()!=null){
				jpql.append("and p.idTipoUbicacionAspersor.idMaestroColumna = :idTipoUbicacion ");
			}
			
			String queryString = jpql.toString();			
			Query query = crudService.getEm().createQuery(queryString);
			
			if(filtro.getIdUnidadSupervisada()!=null){
				query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
			}
			if(filtro.getTipoUbicacionAspersor()!=null){
				query.setParameter("idTipoUbicacion", filtro.getTipoUbicacionAspersor());
			}
			listaAspersor = query.getResultList();
			// PghTanque			
			jpql1.append("SELECT p FROM PghTanque p WHERE  p.estado = '1' ");
			if(filtro.getIdUnidadSupervisada()!=null){
				jpql1.append("and p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada ");
			}
			String queryString1=jpql1.toString();			
			Query query1 = crudService.getEm().createQuery(queryString1);
			
			if(filtro.getIdUnidadSupervisada()!=null){
				query1.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
			}
			listaTanque = query1.getResultList();
			
			if(listaAspersor!=null && listaAspersor.size()!=0){
				PghAspersor pghAspersor=listaAspersor.get(0);
				if(pghAspersor.getIdTipoUbicacionAspersor()!=null && pghAspersor.getIdTipoUbicacionAspersor().getCodigo()!=null && pghAspersor.getIdTipoUbicacionAspersor().getCodigo().equals(Constantes.CODIGO_UBICACION_ASPERSOR_TANQUE)){
					//Verificar si existe mas de un tanque para Mostrar titulo de Tipo Ubicacion
					valor=true;
					if(listaAspersor.size()>0){						
						if(listaTanque!=null && listaTanque.size()!=0){
							if(listaTanque.size()==listaAspersor.size()){
								valor=true;
							} else {
								valor=false;
							}
						} else {
							valor=true;
						}						
					}
				} else {
					valor=false;
					if(pghAspersor!=null){
						valor=true;
					} 
				}				
			} else {
				if(filtro.getCodigoTipoUbicacionAspersor().equals(Constantes.CODIGO_UBICACION_ASPERSOR_TANQUE)){
					if(listaTanque!=null && listaTanque.size()!=0){
						valor=false;
					} else				
						valor=true;					
				} 				
			}
		} catch(Exception e){
            log.error("Error estaEnListaUbicacionAlmacenada: " + e);
            throw new AspersorException(e);
        }
		return valor;
	}	
}
