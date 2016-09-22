/**
* Resumen                        
* Objeto              : DetalleValvulaActuacionServiceImpl.java
* Descripción         : Clase ServiceImpl DetalleValvulaActuacionServiceImpl
* Fecha de Creación   : 22/07/2016
* PR de Creación      : RSIS26
* Autor               : mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------
* RSIS26            	   26/07/2016      mdiosesf              
*
*/
package gob.osinergmin.siguoweb.service.impl;
import java.util.List;
import gob.osinergmin.siguoweb.domain.PghDetalleValvulaActuacion;
import gob.osinergmin.siguoweb.domain.builder.DetalleValvulaActuacionBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.DetalleValvulaActuacionService;
import gob.osinergmin.siguoweb.service.exception.DetalleValvulaActuacionException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.mdicommon.domain.dto.DetalleValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleValvulaActuacionFilter;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("DetalleValvulaActuacionService")
public class DetalleValvulaActuacionServiceImpl implements DetalleValvulaActuacionService {
	 private static final Logger log = LoggerFactory.getLogger(DetalleValvulaActuacionServiceImpl.class);
	@Inject
	CrudService crudService;
	
	@Override
	@Transactional(rollbackFor=DetalleValvulaActuacionException.class)
	public DetalleValvulaActuacionDTO guardarDetalleValvulaActuacion(DetalleValvulaActuacionDTO detalle, UsuarioDTO usuario) throws DetalleValvulaActuacionException {
		log.info("inicio guardarDetalleValvulaActuacion");
		try{
			PghDetalleValvulaActuacion pghDetalleValvulaActuacion = DetalleValvulaActuacionBuilder.getDetalleValvulaActuacion(detalle);
			pghDetalleValvulaActuacion.setEstado(Constantes.CONSTANTE_ACTIVO);
			pghDetalleValvulaActuacion.setDatosAuditoria(usuario);			
			pghDetalleValvulaActuacion = crudService.create(pghDetalleValvulaActuacion);
			detalle = DetalleValvulaActuacionBuilder.toDetalleValvulaActuacionDto(pghDetalleValvulaActuacion);
			log.info("fin guardarDetalleValvulaActuacion");
		}catch(Exception ex){
			log.error("error guardarDetalleValvulaActuacion", ex);
			throw new DetalleValvulaActuacionException(ex);
		}
		return detalle;
	}
	
	@Override
	@Transactional(rollbackFor=DetalleValvulaActuacionException.class)
	public DetalleValvulaActuacionDTO actualizarDetalleValvulaActuacion(DetalleValvulaActuacionDTO detalle, UsuarioDTO usuario) throws DetalleValvulaActuacionException {
		log.info("inicio actualizarDetalleValvulaActuacion");
		try{
			PghDetalleValvulaActuacion pghDetalleValvulaActuacion = DetalleValvulaActuacionBuilder.getDetalleValvulaActuacion(detalle);
			pghDetalleValvulaActuacion.setDatosAuditoria(usuario);			
			pghDetalleValvulaActuacion = crudService.update(pghDetalleValvulaActuacion);
			detalle = DetalleValvulaActuacionBuilder.toDetalleValvulaActuacionDto(pghDetalleValvulaActuacion);
			log.info("fin actualizarDetalleValvulaActuacion");
		}catch(Exception ex){
			log.error("error actualizarDetalleValvulaActuacion", ex);
			throw new DetalleValvulaActuacionException(ex);
		}
		return detalle;
	}
	
	@Override
	@Transactional(rollbackFor=DetalleValvulaActuacionException.class)
	public Boolean eliminarDetalleValvulaActuacion(Long idDetalleValvulaActuacion, UsuarioDTO usuario) throws DetalleValvulaActuacionException{
		log.info("inicio eliminarDetalleValvulaActuacion");
		try{
			if(idDetalleValvulaActuacion!=null){
				PghDetalleValvulaActuacion registro=new PghDetalleValvulaActuacion();
				registro=crudService.find(idDetalleValvulaActuacion, PghDetalleValvulaActuacion.class);
				registro.setEstado(Constantes.CONSTANTE_INACTIVO);
				registro.setDatosAuditoria(usuario);
				crudService.update(registro);
				return true;
			}
		} catch(Exception e){
			log.error("error eliminarDetalleValvulaActuacion", e);
			throw new DetalleValvulaActuacionException(e);
		}
		return false;
	}

	@Override
	@Transactional(readOnly=true)
	public List<DetalleValvulaActuacionDTO> findDetalleValvulaActuacion(DetalleValvulaActuacionFilter filtro) throws DetalleValvulaActuacionException {
		log.info("inicio findDetalleValvulaActuacion");
		Query query=null;
		List<DetalleValvulaActuacionDTO> listado=null;
        try{
        	if(filtro.getIdDetalleValvulaActuacion()!=null){
            	query = crudService.getEm().createNamedQuery("PghDetalleValvulaActuacion.findByIdDetalleValvulaActuacion");
            } 
        	else if(filtro.getIdValvulaActuacion()!=null){
        		query = crudService.getEm().createNamedQuery("PghDetalleValvulaActuacion.findByIdValvulaActuacion");
        	}	
        	else {
            	query = crudService.getEm().createNamedQuery("PghDetalleValvulaActuacion.findAll");
            }        
            
            if(filtro.getIdDetalleValvulaActuacion()!=null){
    			query.setParameter("idDetalleValvulaActuacion", filtro.getIdDetalleValvulaActuacion());
    		} 
            if(filtro.getIdValvulaActuacion()!=null){
            	query.setParameter("idValvulaActuacion", filtro.getIdValvulaActuacion());
            }   
            
            listado = DetalleValvulaActuacionBuilder.toListDetalleValvulaActuacionDto(query.getResultList());
        } catch(Exception e){
            log.error("Error findDetalleValvulaActuacion: " + e.getMessage());
            throw new DetalleValvulaActuacionException(e);
        }
		return listado;
	}
	
	@Override
	@Transactional(readOnly=true)
	public List<DetalleValvulaActuacionDTO> findTanqueDetalleValvulaActuacion(DetalleValvulaActuacionFilter filtro) throws DetalleValvulaActuacionException {
		log.info("inicio findTanqueDetalleValvulaActuacion");
		Query query=null;
		String queryString = "";
		List<DetalleValvulaActuacionDTO> listado=null;
        try{
            StringBuilder jpql = new StringBuilder();
            jpql.append("SELECT t.ID_TANQUE, t.SERIE, t.ID_TIPO_INSTALACION, ti.DESCRIPCION AS DESCRIP_TIPO_INSTALACION, ti.CODIGO AS COD_TIPO_INSTALACION, ti.DOMINIO AS DOMINIO_TIPO_INSTALACION, "
            		+ "t.ID_TIPO_TANQUE, tt.DESCRIPCION AS DESCRIP_TIPO_TANQUE, tt.CODIGO AS COD_TIPO_TANQUE, tt.DOMINIO AS DOMINIO_TIPO_TANQUE, t.ESTADO AS ESTADO_TANQUE, "
            		+ "dva.ID_DETALLE_VALVULA_ACTUACION, dva.ID_VALVULA_ACTUACION, dva.ROCIADOR_PILOTO, dva.CANTIDAD, dva.MARCA, dva.ID_COLOR_BULBO, dva.TEMPERATURA, "
            		+ "dva.FACTOR_K, dva.ID_UNIDAD_MEDIDA_TEMPERATURA, dva.ESTADO AS ESTADO_DETALLE_VALVULA, dva.ID_TANQUE AS ID_TANQUE_DETALLE, t.NUMERO "
            		+ "FROM PGH_TANQUE t LEFT JOIN "
            		+ "(SELECT * FROM PGH_DETALLE_VALVULA_ACTUACION dva WHERE  ");
            if(filtro.getIdValvulaActuacion()!=null){
            	jpql.append("dva.ID_VALVULA_ACTUACION= :idValvulaActuacion AND ");
            } else {
            	jpql.append("dva.ID_VALVULA_ACTUACION=null AND ");
            }
            jpql.append("dva.ESTADO='1') dva ON t.ID_TANQUE = dva.ID_TANQUE "
            		+ "LEFT JOIN MDI_MAESTRO_COLUMNA ti ON ti.ID_MAESTRO_COLUMNA=t.ID_TIPO_INSTALACION "
            		+ "LEFT JOIN MDI_MAESTRO_COLUMNA tt ON tt.ID_MAESTRO_COLUMNA=t.ID_TIPO_TANQUE "
            		+ "WHERE t.ESTADO='1' ");
            if(filtro.getIdUnidadSupervisada()!=null){
            	jpql.append(" AND t.ID_UNIDAD_SUPERVISADA = :idUnidadSupervisada ");
            } 
            jpql.append("ORDER BY t.NUMERO ");
            queryString = jpql.toString();
            query = this.crudService.getEm().createNativeQuery(queryString);
            if(filtro.getIdUnidadSupervisada()!=null){
                query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
            }
            if(filtro.getIdValvulaActuacion()!=null){
                query.setParameter("idValvulaActuacion",filtro.getIdValvulaActuacion());
            } 
    		listado = DetalleValvulaActuacionBuilder.toListoObjectDetalleValvulaActuacionDto(query.getResultList());
        } catch(Exception e){
            log.error("Error findTanqueDetalleValvulaActuacion: " + e);
            throw new DetalleValvulaActuacionException(e);
        }
		return listado;
	}
}
