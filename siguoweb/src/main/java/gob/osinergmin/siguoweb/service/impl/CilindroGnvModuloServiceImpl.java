package gob.osinergmin.siguoweb.service.impl;


import gob.osinergmin.mdicommon.domain.dto.CilindroGnvModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.PghCilindroGnv;
import gob.osinergmin.siguoweb.domain.PghCilindroGnvModulo;
import gob.osinergmin.siguoweb.domain.builder.CilindroGnvModuloBuilder;
import gob.osinergmin.siguoweb.service.CilindroGnvModuloService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CilindroGnvModuloServiceImpl implements CilindroGnvModuloService{

    private static final Logger LOG = LoggerFactory.getLogger(CilindroGnvModuloServiceImpl.class);
    @Inject
    private CrudService crudService;

    @Override
    @Transactional (readOnly = true)
    public List<CilindroGnvModuloDTO> getAll(Long idUnidadSupervisada) {
        List<CilindroGnvModuloDTO> cilindroGnvModuloDtoLst = new ArrayList<CilindroGnvModuloDTO>();
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idUnidadSupervisada", idUnidadSupervisada);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            List<PghCilindroGnvModulo> pghCilindroGnvModuloLst = new ArrayList<PghCilindroGnvModulo>();
            List<PghCilindroGnv> pghCilindroGnvLst = new ArrayList<PghCilindroGnv>();
            pghCilindroGnvModuloLst = crudService.findByNamedQuery("PghCilindroGnvModulo.findByIdUnidadSupervisada", parameters);
            pghCilindroGnvLst = crudService.findByNamedQuery("PghCilindroGnv.findByIdUnidadSupervisada", parameters);
            cilindroGnvModuloDtoLst = CilindroGnvModuloBuilder.getCilindroGnvModuloDtoLst(pghCilindroGnvModuloLst, pghCilindroGnvLst);
        } catch(Exception ex){
            LOG.error("Error - getAll CilindroGnvModulo", ex);
        }
        return cilindroGnvModuloDtoLst;
    }

    @Override
    @Transactional (readOnly = true)
    public CilindroGnvModuloDTO getById(Long idModulo) {
        CilindroGnvModuloDTO resultado = new CilindroGnvModuloDTO();
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idModulo", idModulo);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            List<PghCilindroGnv> pghCilindroGnvLst = new ArrayList<PghCilindroGnv>();
            PghCilindroGnvModulo pghCilindroGnvModulo = crudService.find(idModulo, PghCilindroGnvModulo.class);
            pghCilindroGnvLst = crudService.findByNamedQuery("PghCilindroGnv.findByIdModulo", parameters);
            resultado = CilindroGnvModuloBuilder.getCilindroGnvModuloDto(pghCilindroGnvModulo, pghCilindroGnvLst);
        } catch (Exception ex) {
            LOG.error("Error - getById CilindroGnvModulo: ", ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> create(CilindroGnvModuloDTO cilindroGnvModuloDto, UsuarioDTO usuarioDto) {
        LOG.info("BMC - CilindroGnvModuloServiceImpl.java - create CilindroGnvModulo - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
           	if( cilindroGnvModuloDto.getIdModulo() == null ){
        		BigInteger numero = obtenerNuevoNumero(cilindroGnvModuloDto.getIdUnidadSupervisada().getIdUnidadSupervisada());
        		cilindroGnvModuloDto.setNumero(numero);
        	}
            PghCilindroGnvModulo pghCilindroGnvModulo = CilindroGnvModuloBuilder.getPghCilindroGnvModulo(cilindroGnvModuloDto);
            pghCilindroGnvModulo.setDatosAuditoria(usuarioDto);
            crudService.create(pghCilindroGnvModulo);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("Error - create CilindroGnvModulo",ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> delete(Long idModulo, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGnvModuloServiceImpl - delete CilindroGnvModulo - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            CilindroGnvModuloDTO cilindroGnvModuloDto = getById(idModulo);
            if (!cilindroGnvModuloDto.getNumeroCilindros().equals(BigInteger.valueOf(0))) {
                resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE_CILINDROGNV);
                return resultado;
            }
            PghCilindroGnvModulo pghCilindroGnvModulo =
                    crudService.find(idModulo, PghCilindroGnvModulo.class);
            pghCilindroGnvModulo.setDatosAuditoria(usuarioDto);
            pghCilindroGnvModulo.setEstado(Constantes.CONSTANTE_INACTIVO);
            crudService.update(pghCilindroGnvModulo);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        }catch(Exception ex){
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            LOG.error("Error - delete CilindroGnvModulo", ex);
        }
        return resultado;
    }
    
	@Override
	public BigInteger obtenerNuevoNumero(Long idUnidadSupervisada) {
        Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("idUnidadSupervisada", idUnidadSupervisada);
        parameters.put("estado", Constantes.CONSTANTE_ACTIVO);

		return (BigInteger) crudService.findByNamedQuerySingleResult("PghCilindroGnvModulo.getNuevoNumero", parameters);
	}
}
