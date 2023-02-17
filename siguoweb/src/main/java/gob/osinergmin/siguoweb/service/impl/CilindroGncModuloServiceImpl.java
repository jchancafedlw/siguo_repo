package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.PghCilindroGnc;
import gob.osinergmin.siguoweb.domain.PghCilindroGncModulo;
import gob.osinergmin.siguoweb.domain.PghCilindroGncModuloTemp;
import gob.osinergmin.siguoweb.domain.builder.CilindroGncModuloBuilder;
import gob.osinergmin.siguoweb.service.CilindroGncModuloService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import javax.persistence.Query;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CilindroGncModuloServiceImpl implements CilindroGncModuloService{

    private static final Logger LOG = LoggerFactory.getLogger(CilindroGncModuloServiceImpl.class);
    @Inject
    private CrudService crudService;

    @Override
    @Transactional(readOnly = true)
    public List<CilindroGncModuloDTO> getAll(Long idUnidadSupervisada) {
        List<CilindroGncModuloDTO> cilindroGncModuloDtoLst = new ArrayList<CilindroGncModuloDTO>();
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idUnidadSupervisada", idUnidadSupervisada);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            List<PghCilindroGncModulo> pghCilindroGncModuloLst = new ArrayList<PghCilindroGncModulo>();
            List<PghCilindroGnc> pghCilindroGncLst = new ArrayList<PghCilindroGnc>();
            pghCilindroGncModuloLst = crudService.findByNamedQuery("PghCilindroGncModulo.findByIdUnidadSupervisada", parameters);
            pghCilindroGncLst = crudService.findByNamedQuery("PghCilindroGnc.findByIdUnidadSupervisada", parameters);
            cilindroGncModuloDtoLst = CilindroGncModuloBuilder.getCilindroGncModuloDtoLst(pghCilindroGncModuloLst, pghCilindroGncLst);
        } catch(Exception ex){
            LOG.error("Error - getAll CilindroGncModulo", ex);
        }
        return cilindroGncModuloDtoLst;
    }

    @Override
    @Transactional(readOnly = true)
    public CilindroGncModuloDTO getById(Long idModulo) {
        CilindroGncModuloDTO resultado = null;
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idModulo", idModulo);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            PghCilindroGncModulo pghCilindroGncModulo = crudService.find(idModulo, PghCilindroGncModulo.class);
            List<PghCilindroGnc> pghCilindroGncLst = crudService.findByNamedQuery("PghCilindroGnc.findByIdModulo", parameters);
            resultado = CilindroGncModuloBuilder.getCilindroGncModuloDto(pghCilindroGncModulo, pghCilindroGncLst);
        } catch (Exception ex) {
            LOG.error("Error - getById CilindroGncModulo: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    @Transactional
    public void create(CilindroGncModuloDTO cilindroGncModuloDto, UsuarioDTO usuarioDto) {
        LOG.info("BMC - CilindroGncModuloServiceImpl - create - Inicio");
        
        	if( cilindroGncModuloDto.getIdModulo() == null ){
        		BigInteger numero = obtenerNuevoNumero(cilindroGncModuloDto.getIdUnidadSupervisada().getIdUnidadSupervisada());
        		cilindroGncModuloDto.setNumero(numero);
        	}
    	
            PghCilindroGncModulo pghCilindroGncModulo = CilindroGncModuloBuilder.getPghCilindroGncModulo(cilindroGncModuloDto);
        pghCilindroGncModulo.setEstado(Constantes.CONSTANTE_ACTIVO);
            pghCilindroGncModulo.setDatosAuditoria(usuarioDto);
            crudService.create(pghCilindroGncModulo);
       
        PghCilindroGncModuloTemp pghCilindroGncModuloTemp = CilindroGncModuloBuilder.getPghCilindroGncModuloTemp(pghCilindroGncModulo);
        pghCilindroGncModuloTemp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghCilindroGncModuloTemp.getNuevoItem"));
        pghCilindroGncModuloTemp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO);
        pghCilindroGncModuloTemp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
        pghCilindroGncModuloTemp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
        crudService.create(pghCilindroGncModuloTemp);
        
        LOG.info("BMC - CilindroGncModuloServiceImpl - create - Fin");
    }

    @Override
    @Transactional
    public void delete(Long idModulo, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGncModuloServiceImpl - delete - Inicio");
        
        Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("idModulo", idModulo);
        List<PghCilindroGncModuloTemp> temporales = crudService.findByNamedQuery("PghCilindroGncModuloTemp.findByIdModulo", parameters);
        for( PghCilindroGncModuloTemp temporal: temporales ){
        	temporal.setDatosAuditoria(usuarioDto);
        	temporal.setEstado(Constantes.CONSTANTE_INACTIVO);
        	crudService.update(temporal);
            }

        PghCilindroGncModulo pghCilindroGncModulo = crudService.find(idModulo, PghCilindroGncModulo.class);
            pghCilindroGncModulo.setDatosAuditoria(usuarioDto);
            pghCilindroGncModulo.setEstado(Constantes.CONSTANTE_INACTIVO);
            crudService.update(pghCilindroGncModulo);

        LOG.info("CilindroGncModuloServiceImpl - delete - Inicio");
    }

	@Override
	@Transactional(readOnly = true)
	public BigInteger obtenerNuevoNumero(Long idUnidadSupervisada) {
        Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("idUnidadSupervisada", idUnidadSupervisada);
        parameters.put("estado", Constantes.CONSTANTE_ACTIVO);

		return (BigInteger) crudService.findByNamedQuerySingleResult("PghCilindroGncModulo.getNuevoNumero", parameters);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existeModuloVacio(Long idUnidadSupervisada) {
		boolean result = false;
		
		List<CilindroGncModuloDTO> cilindroGncModuloDtoLst = getAll(idUnidadSupervisada);
		for(CilindroGncModuloDTO cilindroGncModuloDTO : cilindroGncModuloDtoLst){
			if(cilindroGncModuloDTO.getNumeroCilindros().longValue() == 0){
				result = true;
				break;
			}
		}
		return result;
	}
}
