/**
* Resumen		
* Objeto			: UnidadOrganicaServiceImpl.java
* Descripción		: Clase Service Implement UnidadOrganicaServiceImpl
* Fecha de Creación	: 26/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.impl;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadesOrganicasInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadesOrganicasOutRO;
import gob.osinergmin.mdicommon.domain.ui.UnidadOrganicaFilter;
import gob.osinergmin.mdicommon.remote.UnidadOrganicaEndpoint;
import gob.osinergmin.siguoweb.domain.builder.UnidadOrganicaBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.UnidadOrganicaService;
import gob.osinergmin.siguoweb.service.exception.UnidadOrganicaException;
import gob.osinergmin.siguoweb.util.Constantes;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("UnidadOrganicaServiceSiguo")
@Transactional
public class UnidadOrganicaServiceImpl implements UnidadOrganicaService {
    private static final org.slf4j.Logger LOG = LoggerFactory.getLogger(UnidadOrganicaServiceImpl.class);
        
    @Inject
    private CrudService crud;
    @Inject
    private UnidadOrganicaEndpoint unidadOrganica;
    
    @Override
    public List<UnidadOrganicaDTO> obtenerListadoUnidadOrganica(UnidadOrganicaFilter filtro) throws UnidadOrganicaException {
        ObtenerUnidadesOrganicasInRO request = new ObtenerUnidadesOrganicasInRO();
        filtro.setEstado(Constantes.CONSTANTE_ACTIVO);
        request.setFiltro(filtro);
        
        ObtenerUnidadesOrganicasOutRO response=null;
        response= unidadOrganica.obtenerListadoUnidadOrganica(request);  
        if(response.getCodigoResultado().equals(BaseConstantesOutBean.SUCCESS)) {
           LOG.info("cuenta lista Division (Unidad Organica): "+response.getContador().intValue());
        }
        if( response.getContador().intValue()>0) {
           return response.getListado();     
        }else{
           return null;
        }
    }
    
    @Override
    public Long obtenerIdUnidadOrganicaByIdEntidad(Long idEntidad) {
        Long retorno=null;
        try{        
        	UnidadOrganicaDTO unidOrga=new UnidadOrganicaDTO();
            if(idEntidad!=null && idEntidad.equals(Constantes.ID_ENTIDAD_GFHL)){
                unidOrga=obtenerListadoUnidadOrganica(new UnidadOrganicaFilter(Constantes.UNIDAD_ORGANICA_COD_DEP_SIGA_GFHL,Constantes.UNIDAD_ORGANICA_SIGLA_GFHL)).get(0);
            }else if(idEntidad!=null && idEntidad.equals(Constantes.ID_ENTIDAD_GO)){
                unidOrga=obtenerListadoUnidadOrganica(new UnidadOrganicaFilter(Constantes.UNIDAD_ORGANICA_COD_DEP_SIGA_GO,Constantes.UNIDAD_ORGANICA_SIGLA_GO)).get(0);            
            }
            LOG.info("--->idEntidad="+idEntidad+" idUnidOrga="+unidOrga.getIdUnidadOrganica());
            retorno=unidOrga.getIdUnidadOrganica();
        }catch(Exception e){
            LOG.error("Error obtenerIdUnidadOrganicaByIdEntidadSesion"+e);
        }        
        return retorno;
    }
    	
	@Override
    public List<UnidadOrganicaDTO> findUnidadOrganica(UnidadOrganicaFilter filtro) throws UnidadOrganicaException {
        
        List<UnidadOrganicaDTO> listado=new ArrayList<UnidadOrganicaDTO>();
        try{
            Query query = getFindQuery(filtro);
            listado = UnidadOrganicaBuilder.toListUnidadOrganicaDto(query.getResultList());
        }catch(Exception e){
            LOG.error("Exception en find, locadorServiceImpl");
            LOG.error(e.getMessage());
        }
        return listado;
    }
    
    private Query getFindQuery(UnidadOrganicaFilter filtro) {
        Query query;
        
        if(filtro.getIdUnidadOrganica()!=null){
            query = crud.getEm().createNamedQuery("MdiUnidadOrganica.findByIdUnidadOrganica");
        }else if(filtro.getIdUnidadOrganicaSuperior()!=null){
            query = crud.getEm().createNamedQuery("MdiUnidadOrganica.findByIdUnidadOrganicaSuperior");
        }else{
            query = crud.getEm().createNamedQuery("MdiUnidadOrganica.findAll");
        }
        
        if (filtro.getIdUnidadOrganicaSuperior()!= null) {
            query.setParameter("idUnidadOrganicaSuperior",filtro.getIdUnidadOrganicaSuperior());
        }
        if (filtro.getIdUnidadOrganica()!= null) {
            query.setParameter("idUnidadOrganica",filtro.getIdUnidadOrganica());
        }        
        return query;
    }
}
