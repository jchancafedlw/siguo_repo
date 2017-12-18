package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.dto.CilindroClDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghCilindroCl;
import gob.osinergmin.siguoweb.domain.builder.CilindroClBuilder;
import gob.osinergmin.siguoweb.service.CilindroClService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CilindroClServiceImpl implements CilindroClService{
    private static final Logger LOG = LoggerFactory.getLogger(CilindroClServiceImpl.class);
    @Inject
    private CrudService crudService;
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;

    @Override
    @Transactional
    public List<CilindroClDTO> getAll(Long idUnidadSupervisada) {
        List<CilindroClDTO> cilindroClDTOLst = new ArrayList<CilindroClDTO>();
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idUnidadSupervisada", idUnidadSupervisada);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            List<PghCilindroCl> pghCilindroClLst = new ArrayList<PghCilindroCl>();
            pghCilindroClLst = crudService.findByNamedQuery("PghCilindroCl.findByIdUnidadSupervisada", parameters);
            cilindroClDTOLst = CilindroClBuilder.getCilindroClDtoLst(pghCilindroClLst);
        } catch(Exception ex) {
            LOG.error("Error - getAll CilindroCl", ex);
        }
        return cilindroClDTOLst;
    }

    @Override
    @Transactional
    public CilindroClDTO getById(CilindroClDTO cilindroClDto) {
        CilindroClDTO resultado = new CilindroClDTO();
        try {
            PghCilindroCl pghCilindroCl = crudService.find(cilindroClDto.getIdCilindroCl(), PghCilindroCl.class);
            resultado = CilindroClBuilder.getCilindroClDto(pghCilindroCl);
        } catch(Exception ex) {
            LOG.error("Error - getById CilindroCl: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> create(CilindroClDTO cilindroClDto, UsuarioDTO usuarioDto) {
        LOG.info("CilindroClServiceImpl - create CilindroCl - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            PghCilindroCl pghCilindroCl = CilindroClBuilder.getPghCilindroCl(cilindroClDto);
            pghCilindroCl.setDatosAuditoria(usuarioDto);
            pghCilindroCl.setEstado(Constantes.CONSTANTE_ACTIVO);

            List<MaestroColumnaDTO> tipoEstadoCilClOperativoLst =
                    maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
                            Constantes.DOMINIO_TIPO_ESTADO_CILCL,
                            Constantes.APPLICACION,
                            Constantes.CODIGO_TIPO_ESTADO_CILCL_OPERATIVO);
            pghCilindroCl.setIdTipoEstado(
                    new MdiMaestroColumna(tipoEstadoCilClOperativoLst.get(0).getIdMaestroColumna()));
            crudService.create(pghCilindroCl);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("Error - create CilindroCl",ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> update(CilindroClDTO cilindroClDto, UsuarioDTO usuarioDto) {
        LOG.info("CilindroClServiceImpl - update CilindroCl - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            PghCilindroCl pghCilindroCl = CilindroClBuilder.getPghCilindroCl(cilindroClDto);
            pghCilindroCl.setDatosAuditoria(usuarioDto);
            pghCilindroCl.setEstado(Constantes.CONSTANTE_ACTIVO);
            crudService.update(pghCilindroCl);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        } catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("Error - update CilindroCl", ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> delete(Long idCilindroCl, UsuarioDTO usuarioDto) {
        LOG.info("CilindroClServiceImpl - delete CilindroCl - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            PghCilindroCl pghCilindroCl = crudService.find(idCilindroCl, PghCilindroCl.class);
            pghCilindroCl.setDatosAuditoria(usuarioDto);
            pghCilindroCl.setEstado(Constantes.CONSTANTE_INACTIVO);
            crudService.update(pghCilindroCl);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);

        } catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            LOG.error("Error - delete CilindroCl", ex);
        }
        return resultado;
    }
}
