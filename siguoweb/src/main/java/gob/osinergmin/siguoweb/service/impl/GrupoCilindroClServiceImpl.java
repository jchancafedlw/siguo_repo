package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.dto.GrupoCilindroClDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.PghGrupoCilindroCl;
import gob.osinergmin.siguoweb.domain.builder.GrupoCilindroClBuilder;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.GrupoCilindroClService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GrupoCilindroClServiceImpl implements GrupoCilindroClService{
    private static final Logger LOG = LoggerFactory.getLogger(GrupoCilindroClServiceImpl.class);
    @Inject
    private CrudService crudService;

    @SuppressWarnings("unchecked")
	@Override
    @Transactional
    public List<GrupoCilindroClDTO> getAll(Long idUnidadSupervisada) {
        List<GrupoCilindroClDTO> grupoCilindroClDTOLst = new ArrayList<GrupoCilindroClDTO>();
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idUnidadSupervisada", idUnidadSupervisada);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            List<PghGrupoCilindroCl> pghGrupoCilindroClLst = new ArrayList<PghGrupoCilindroCl>();
            pghGrupoCilindroClLst = crudService.findByNamedQuery("PghGrupoCilindroCl.findByIdUnidadSupervisada", parameters);
            grupoCilindroClDTOLst = GrupoCilindroClBuilder.getGrupoCilindroClDtoLst(pghGrupoCilindroClLst);
        } catch(Exception ex) {
            LOG.error("Error - getAll CilindroCl", ex);
        }
        return grupoCilindroClDTOLst;
    }

    @Override
    @Transactional
    public GrupoCilindroClDTO getById(GrupoCilindroClDTO grupoCilindroClDto) {
    	GrupoCilindroClDTO resultado = new GrupoCilindroClDTO();
        try {
        	PghGrupoCilindroCl pghGrupoCilindroCl = crudService.find(grupoCilindroClDto.getIdGrupoCilindroCl(), PghGrupoCilindroCl.class);
            resultado = GrupoCilindroClBuilder.getGrupoCilindroClDto(pghGrupoCilindroCl);
        } catch(Exception ex) {
            LOG.error("Error - getById GrupoCilindroClDTO: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> create(GrupoCilindroClDTO grupoCilindroClDTO, UsuarioDTO usuarioDto) {
        LOG.info("GrupoCilindroClServiceImpl - create GrupoCilindroCl - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
        	grupoCilindroClDTO.setCapacidadTotal(grupoCilindroClDTO.getCapacidad()*grupoCilindroClDTO.getCantidad());
            PghGrupoCilindroCl pghGrupoCilindroCl = GrupoCilindroClBuilder.getPghGrupoCilindroCl(grupoCilindroClDTO);
            pghGrupoCilindroCl.setDatosAuditoria(usuarioDto);
            pghGrupoCilindroCl.setEstado(Constantes.CONSTANTE_ACTIVO);
            crudService.create(pghGrupoCilindroCl);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("Error - create GrupoCilindroCl",ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> update(GrupoCilindroClDTO grupoCilindroClDto, UsuarioDTO usuarioDto) {
        LOG.info("GrupoCilindroClServiceImpl - update GrupoCilindroCl - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
        	grupoCilindroClDto.setCapacidadTotal(grupoCilindroClDto.getCapacidad()*grupoCilindroClDto.getCantidad());
            PghGrupoCilindroCl pghGrupoCilindroCl = GrupoCilindroClBuilder.getPghGrupoCilindroCl(grupoCilindroClDto);
            pghGrupoCilindroCl.setDatosAuditoria(usuarioDto);
            pghGrupoCilindroCl.setEstado(Constantes.CONSTANTE_ACTIVO);
            crudService.update(pghGrupoCilindroCl);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        } catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("Error - update GrupoCilindroCl", ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> delete(Long idCilindroCl, UsuarioDTO usuarioDto) {
        LOG.info("GrupoCilindroClServiceImpl - delete GrupoCilindroCl - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
        	PghGrupoCilindroCl pghGrupoCilindroCl = crudService.find(idCilindroCl, PghGrupoCilindroCl.class);
        	pghGrupoCilindroCl.setDatosAuditoria(usuarioDto);
        	pghGrupoCilindroCl.setEstado(Constantes.CONSTANTE_INACTIVO);
            crudService.update(pghGrupoCilindroCl);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);

        } catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            LOG.error("Error - delete GrupoCilindroCl", ex);
        }
        return resultado;
    }
    
}
