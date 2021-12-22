package gob.osinergmin.siguoweb.service.impl;


import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.PghCilindroGnc;
import gob.osinergmin.siguoweb.domain.PghCilindroGncModulo;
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
    @Transactional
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
    public CilindroGncModuloDTO getById(Long idModulo) {
        CilindroGncModuloDTO resultado = new CilindroGncModuloDTO();
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idModulo", idModulo);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            List<PghCilindroGnc> pghCilindroGncLst = new ArrayList<PghCilindroGnc>();
            PghCilindroGncModulo pghCilindroGncModulo = crudService.find(idModulo, PghCilindroGncModulo.class);
            pghCilindroGncLst = crudService.findByNamedQuery("PghCilindroGnc.findByIdModulo", parameters);
            resultado = CilindroGncModuloBuilder.getCilindroGncModuloDto(pghCilindroGncModulo, pghCilindroGncLst);
        } catch (Exception ex) {
            LOG.error("Error - getById CilindroGncModulo: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> create(CilindroGncModuloDTO cilindroGncModuloDto, UsuarioDTO usuarioDto) {
        LOG.info("BMC - CilindroGncModuloServiceImpl.java - create CilindroGncModulo - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            PghCilindroGncModulo pghCilindroGncModulo = CilindroGncModuloBuilder.getPghCilindroGncModulo(cilindroGncModuloDto);
            pghCilindroGncModulo.setDatosAuditoria(usuarioDto);
            crudService.create(pghCilindroGncModulo);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("Error - create CilindroGncModulo",ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> delete(Long idModulo, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGncModuloServiceImpl - delete CilindroGncModulo - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            CilindroGncModuloDTO cilindroGncModuloDto = getById(idModulo);
            if (!cilindroGncModuloDto.getNumeroCilindros().equals(BigInteger.valueOf(0))) {
                resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE_CILINDROGNV);
                return resultado;
            }
            PghCilindroGncModulo pghCilindroGncModulo =
                    crudService.find(idModulo, PghCilindroGncModulo.class);
            pghCilindroGncModulo.setDatosAuditoria(usuarioDto);
            pghCilindroGncModulo.setEstado(Constantes.CONSTANTE_INACTIVO);
            crudService.update(pghCilindroGncModulo);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        }catch(Exception ex){
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            LOG.error("Error - delete CilindroGncModulo", ex);
        }
        return resultado;
    }
}
