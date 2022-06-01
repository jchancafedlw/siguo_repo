package gob.osinergmin.siguoweb.service.impl;


import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.PghCilindroGnc;
import gob.osinergmin.siguoweb.domain.PghCilindroGncModulo;
import gob.osinergmin.siguoweb.domain.PghCilindroGncModuloTemp;
import gob.osinergmin.siguoweb.domain.PghCilindroGncTmp;
import gob.osinergmin.siguoweb.domain.builder.CilindroGncBuilder;
import gob.osinergmin.siguoweb.dto.CilindroGncDTO;
import gob.osinergmin.siguoweb.service.CilindroGncModuloService;
import gob.osinergmin.siguoweb.service.CilindroGncService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CilindroGncServiceImpl implements CilindroGncService {
    private static final Logger LOG = LoggerFactory.getLogger(CilindroGncServiceImpl.class);
    @Inject
    private CrudService crudService;
    @Inject
    private CilindroGncModuloService cilindroGncModuloService;

    @Override
    @Transactional(readOnly = true)
    public List<CilindroGncDTO> getAll(Long idUnidadSupervisada) {
        List<CilindroGncDTO> cilindroGncDtoLst = new ArrayList<CilindroGncDTO>();
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idUnidadSupervisada", idUnidadSupervisada);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            List<PghCilindroGnc> pghCilindroGncLst = new ArrayList<PghCilindroGnc>();
            List<PghCilindroGncModulo> pghCilindroGncModuloLst = new ArrayList<PghCilindroGncModulo>();
            pghCilindroGncLst = crudService.findByNamedQuery("PghCilindroGnc.findByIdUnidadSupervisada", parameters);
            pghCilindroGncModuloLst = crudService.findByNamedQuery("PghCilindroGncModulo.findByIdUnidadSupervisada", parameters);
            cilindroGncDtoLst = CilindroGncBuilder.getCilindroGncDtoLst(pghCilindroGncLst, pghCilindroGncModuloLst);
        }catch(Exception ex) {
            LOG.error("Error - getAll CilindroGnc", ex);
        }
        return cilindroGncDtoLst;
    }

    @Override
    @Transactional(readOnly = true)
    public CilindroGncDTO getById(CilindroGncDTO cilindroGncDto) {
        CilindroGncDTO resultado = new CilindroGncDTO();
        try {
            PghCilindroGnc pghCilindroGnc = crudService.find(cilindroGncDto.getIdCilindroGnc(), PghCilindroGnc.class);
            resultado =  CilindroGncBuilder.getCilindroGncDto(pghCilindroGnc);
        } catch(Exception ex) {
            LOG.error("Error - getById CilindroGnc: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    @Transactional
    public void create(CilindroGncDTO cilindroGncDto, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGncServiceImpl - create - Inicio");
        
            PghCilindroGnc pghCilindroGnc = CilindroGncBuilder.getPghCilindroGnc(cilindroGncDto);
            pghCilindroGnc.setDatosAuditoria(usuarioDto);
            pghCilindroGnc.setEstado(Constantes.CONSTANTE_ACTIVO);
        pghCilindroGnc.setNumero(obtenerNuevoNumeroCilindro(cilindroGncDto.getIdUnidadSupervisada().getIdUnidadSupervisada()));
            crudService.create(pghCilindroGnc);
        
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idModulo", cilindroGncDto.getIdModulo().getIdModulo());
		PghCilindroGncModuloTemp pghCilindroGncModuloTemp = (PghCilindroGncModuloTemp) crudService.findByNamedQuerySingleResult("PghCilindroGncModuloTemp.findByIdModulo", parameters);
		
        PghCilindroGncTmp pghCilindroGncTmp = CilindroGncBuilder.getPghCilindroGncTemp(pghCilindroGnc);
        pghCilindroGncTmp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghCilindroGncTmp.getNuevoItem"));
        pghCilindroGncTmp.setIdModuloTemp(pghCilindroGncModuloTemp.getIdItem());
        pghCilindroGncTmp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO);
        pghCilindroGncTmp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
        pghCilindroGncTmp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
        crudService.create(pghCilindroGncTmp);
        
        LOG.info("CilindroGncServiceImpl - create - Fin");
    }

    @Override
    @Transactional
    public void update(CilindroGncDTO cilindroGncDto, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGncServiceImpl - update - Inicio");

            PghCilindroGnc pghCilindroGnc = CilindroGncBuilder.getPghCilindroGnc(cilindroGncDto);
            pghCilindroGnc.setDatosAuditoria(usuarioDto);
            pghCilindroGnc.setEstado(Constantes.CONSTANTE_ACTIVO);
            crudService.update(pghCilindroGnc);
        
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idCilindroGnc", cilindroGncDto.getIdCilindroGnc());
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		List<PghCilindroGncTmp> temporales = crudService.findByNamedQuery("PghCilindroGncTmp.findUltimoByIdCilindroGnc", parameters);
		if( !temporales.isEmpty() ){
			PghCilindroGncTmp temporal = CilindroGncBuilder.refreshPghCilindroGncTemp(temporales.get(0), pghCilindroGnc);
			temporal.setDatosAuditoria(usuarioDto);
			crudService.update(temporal);
		}else{
	        PghCilindroGncTmp pghCilindroGncTmp = CilindroGncBuilder.getPghCilindroGncTemp(pghCilindroGnc);
	        pghCilindroGncTmp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghCilindroGncTmp.getNuevoItem"));
	        pghCilindroGncTmp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO);
	        pghCilindroGncTmp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
	        pghCilindroGncTmp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
	        crudService.create(pghCilindroGncTmp);
        }
		
        LOG.info("CilindroGncServiceImpl - update - Fin");
    }

    @Override
    @Transactional
    public void delete(Long idCilindroGnc, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGncServiceImpl - delete - Inicio");

            PghCilindroGnc pghCilindroGnc = crudService.find(idCilindroGnc, PghCilindroGnc.class);
            pghCilindroGnc.setDatosAuditoria(usuarioDto);
            pghCilindroGnc.setEstado(Constantes.CONSTANTE_INACTIVO);
            crudService.update(pghCilindroGnc);
        
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idCilindroGnc", idCilindroGnc);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		List<PghCilindroGncTmp> temporales = crudService.findByNamedQuery("PghCilindroGncTmp.findUltimoByIdCilindroGnc", parameters);
        if( !temporales.isEmpty() ){
			PghCilindroGncTmp temporal = temporales.get(0);
			temporal.setDatosAuditoria(usuarioDto);
			temporal.setEstado(Constantes.CONSTANTE_INACTIVO);
			crudService.update(temporal);
        }

        LOG.info("CilindroGncServiceImpl - delete - Fin");
    }
    
	@Override
	@Transactional(readOnly = true)
	public BigInteger obtenerNuevoNumeroCilindro(Long idUnidadSupervisada) {
        Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("idUnidadSupervisada", idUnidadSupervisada);
        parameters.put("estado", Constantes.CONSTANTE_ACTIVO);

		return (BigInteger) crudService.findByNamedQuerySingleResult("PghCilindroGnc.getNuevoNumero", parameters);
    }
}
