/**
* Resumen		
* Objeto			: EmpresaBanderaServiceImpl.java
* Descripción		: Clase Service Implement EmpresaBanderaServiceImpl
* Fecha de Creación	: 15/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 07
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.service.impl;
import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.EmpresaBanderaFilter;
import gob.osinergmin.siguoweb.domain.PghEmpresaBandera;
import gob.osinergmin.siguoweb.domain.builder.EmpresaBanderaBuilder;
import gob.osinergmin.siguoweb.dto.EmpresaBanderaDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.EmpresaBanderaService;
import gob.osinergmin.siguoweb.service.exception.EmpresaBanderaException;

@Service("EmpresaBanderaService")
public class EmpresaBanderaServiceImpl implements EmpresaBanderaService {
	 private static final Logger log = LoggerFactory.getLogger(EmpresaBanderaServiceImpl.class);
	
	@Inject
	private CrudService crudService;

	@Override
	@Transactional(rollbackFor=EmpresaBanderaException.class)
	public EmpresaBanderaDTO guardarEmpresaBandera(EmpresaBanderaDTO empresa, UsuarioDTO usuario) throws EmpresaBanderaException {
		log.info("inicio guardarEmpresaBandera");
		try{
			PghEmpresaBandera pghEmpresaBandera = EmpresaBanderaBuilder.getPghEmpresaBandera(empresa);
			pghEmpresaBandera.setDatosAuditoria(usuario);			
			pghEmpresaBandera = crudService.create(pghEmpresaBandera);
			empresa = EmpresaBanderaBuilder.toEmpresaBanderaDto(pghEmpresaBandera);
			log.info("fin guardarEmpresaBandera");
		}catch(Exception ex){
			log.error("error guardarEmpresaBandera", ex);
			throw new EmpresaBanderaException(ex);
		}
		return empresa;
	}

	@Override
	@Transactional(rollbackFor=EmpresaBanderaException.class)
	public EmpresaBanderaDTO actualizarEmpresaBandera(EmpresaBanderaDTO empresa, UsuarioDTO usuario) throws EmpresaBanderaException {
		log.info("inicio actualizarEmpresaBandera");
		try{
			PghEmpresaBandera pghEmpresaBandera = EmpresaBanderaBuilder.getPghEmpresaBandera(empresa);
			pghEmpresaBandera.setDatosAuditoria(usuario);
			pghEmpresaBandera = crudService.update(pghEmpresaBandera);
			empresa = EmpresaBanderaBuilder.toEmpresaBanderaDto(pghEmpresaBandera);
			log.info("fin actualizarEmpresaBandera");
		}catch(Exception ex){
			log.error("error actualizarEmpresaBandera", ex);
			throw new EmpresaBanderaException(ex);
		}
		return empresa;
	}

	@Override
	@Transactional(readOnly=true)
	public List<EmpresaBanderaDTO> findEmpresaBandera(EmpresaBanderaFilter filtro) throws EmpresaBanderaException {
		log.info("inicio findEmpresaBandera");
		Query query=null;
		List<EmpresaBanderaDTO> listado=null;
        try{        	
        	if(filtro.isFlagFindQueryEmpresaBandera()){
        		query = getFindQueryEmpresaBandera(filtro);
        	}
        	else if(filtro.getIdEmpresaBandera()!=null){
            	query = crudService.getEm().createNamedQuery("PghEmpresaBandera.findByIdEmpresaBandera");
            	
            } else {
            	query = crudService.getEm().createNamedQuery("PghEmpresaBandera.findAll");
            }        
            
        	if(filtro.isFlagNotInIdUnidadSupervisada()){
        		if(filtro.getIdUnidadSupervisada()!=null){
        			query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
        		}
        	} else if(filtro.getIdUnidadSupervisada()!=null) {
        		query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
        	} 
            if(filtro.getIdEmpresaBandera()!=null){
            	query.setParameter("idEmpresaBandera",filtro.getIdEmpresaBandera());
            }    
            if(filtro.getRzonScial()!=null){
    			query.setParameter("rzonScial", "%"+filtro.getRzonScial().toUpperCase() + "%");
    		}
    		if(filtro.getRuc()!=null){
    			query.setParameter("ruc", "%"+filtro.getRuc().toUpperCase() + "%");
    		}
    		if(filtro.getDepartamento()!=null && filtro.getDepartamento().getIdDepartamento()!=null){
    			query.setParameter("idDepartamento", filtro.getDepartamento().getIdDepartamento());
    		}
    		if(filtro.getProvincia()!=null && filtro.getProvincia().getIdProvincia()!=null){
    			query.setParameter("idProvincia", filtro.getProvincia().getIdProvincia());
    		
    		}
    		if(filtro.getDistrito()!=null && filtro.getDistrito().getIdDistrito()!=null){
    			query.setParameter("idDistrito", filtro.getDistrito().getIdDistrito());
    		}
            listado=EmpresaBanderaBuilder.toListEmpresaBanderaDto(query.getResultList());
        } catch(Exception e){
            log.error("Error findEmpresaBandera: " + e.getMessage());
            throw new EmpresaBanderaException(e);
        }
		return listado;
	}	
	
	private Query getFindQueryEmpresaBandera(EmpresaBanderaFilter filtro){
		log.info("inicio getFindQueryEmpresaBandera");
		String queryString = "";
		StringBuilder jpql = new StringBuilder();
		
		jpql.append("SELECT p FROM PghEmpresaBandera p WHERE p.estado = '1' "); 
		if(filtro.isFlagNotInIdUnidadSupervisada()){
			jpql.append(" AND p.idEmpresaBandera NOT IN (SELECT pg.idEmpresaBandera FROM PghUnidSupEmprBandera pg  WHERE pg.idUnidadSupervisada=:idUnidadSupervisada AND pg.estado = '1') ");
		}
				 
		if(filtro.getIdEmpresaBandera()!=null){
			jpql.append(" AND p.idEmpresaBandera = :idEmpresaBandera ");
		}
		if(filtro.getRzonScial()!=null){
			jpql.append(" AND p.rzonScial LIKE :rzonScial ");
		}
		if(filtro.getRuc()!=null){
			jpql.append(" AND p.ruc LIKE :ruc ");
		}
		if(filtro.getDepartamento()!=null && filtro.getDepartamento().getIdDepartamento()!=null){
			jpql.append(" AND p.idDepartamento = :idDepartamento ");
		}
		if(filtro.getProvincia()!=null && filtro.getProvincia().getIdProvincia()!=null){
			jpql.append(" AND p.idProvincia = :idProvincia ");
		}
		if(filtro.getDistrito()!=null && filtro.getDistrito().getIdDistrito()!=null){
			jpql.append("AND p.idDistrito = :idDistrito ");
		}
		jpql.append(" ORDER BY p.rzonScial "); 
	    queryString = jpql.toString();	    
	    
	    log.info("query getFindQueryEmpresaBandera: " + queryString);
		Query query = crudService.getEm().createQuery(queryString);

		return query;
	}
}
