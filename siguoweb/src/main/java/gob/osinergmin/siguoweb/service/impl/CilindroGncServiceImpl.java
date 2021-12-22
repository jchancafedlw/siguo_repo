package gob.osinergmin.siguoweb.service.impl;


import gob.osinergmin.mdicommon.domain.dto.CilindroGncDTO;
import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.PghCilindroGnc;
import gob.osinergmin.siguoweb.domain.PghCilindroGncModulo;
import gob.osinergmin.siguoweb.domain.builder.CilindroGncBuilder;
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CilindroGncServiceImpl implements CilindroGncService {
    private static final Logger LOG = LoggerFactory.getLogger(CilindroGncServiceImpl.class);
    @Inject
    private CrudService crudService;
    @Inject
    private CilindroGncModuloService cilindroGncModuloService;
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    @Inject
    private UnidadMedidaService unidadMedidaServiceNeg;

    @Override
    @Transactional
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
    @Transactional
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
    public Map<String, Object> create(CilindroGncDTO cilindroGncDto, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGncServiceImpl - create CilindroGnc - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            CilindroGncModuloDTO cilindroGncModuloDto = new CilindroGncModuloDTO();
            cilindroGncModuloDto = cilindroGncModuloService.getById(cilindroGncDto.getIdModulo().getIdModulo());
            List<MaestroColumnaDTO> maestroColumnaDTO =
                    maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
                            Constantes.DOMINIO_CANT_MAX_CIL_X_MOD_CILGNV,
                            Constantes.APPLICACION,
                            Constantes.CODIGO_CANT_MAX_CIL_X_MOD_CILGNV);
            BigInteger cantMaxCilXMod = new BigInteger(maestroColumnaDTO.get(0).getDescripcion());
            if (cilindroGncModuloDto.getNumeroCilindros().equals(cantMaxCilXMod)) {
                resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE_CILINDROGNC);
                return resultado;
            }
            PghCilindroGnc pghCilindroGnc = CilindroGncBuilder.getPghCilindroGnc(cilindroGncDto);
            pghCilindroGnc.setDatosAuditoria(usuarioDto);
            pghCilindroGnc.setEstado(Constantes.CONSTANTE_ACTIVO);

            List<MaestroColumnaDTO> tipoEstadoCilGncOperativoLst =
                    maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
                            Constantes.DOMINIO_TIPO_ESTADO_CILGNV,
                            Constantes.APPLICACION,
                            Constantes.CODIGO_TIPO_ESTADO_CILGNV_OPERATIVO);
            pghCilindroGnc.setIdTipoEstado(
                    new MdiMaestroColumna(tipoEstadoCilGncOperativoLst.get(0).getIdMaestroColumna()));

            List<UnidadMedidaDTO> unidadMedidaCilGnc =
                    unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(
                            Constantes.ABREVIATURA_UNIDAD_MEDIDA_CILGNV);
            pghCilindroGnc.setIdUmCapacidad(new MdiUnidadMedida(unidadMedidaCilGnc.get(0).getIdUnidadMedida()));

            crudService.create(pghCilindroGnc);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("Error - create CilindroGnc", ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> update(CilindroGncDTO cilindroGncDto, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGncServiceImpl - update CilindroGnc - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            PghCilindroGnc pghCilindroGnc = CilindroGncBuilder.getPghCilindroGnc(cilindroGncDto);
            pghCilindroGnc.setDatosAuditoria(usuarioDto);
            pghCilindroGnc.setEstado(Constantes.CONSTANTE_ACTIVO);

            List<UnidadMedidaDTO> unidadMedidaCilGnc =
                    unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(
                            Constantes.ABREVIATURA_UNIDAD_MEDIDA_CILGNV);
            pghCilindroGnc.setIdUmCapacidad(new MdiUnidadMedida(unidadMedidaCilGnc.get(0).getIdUnidadMedida()));
            crudService.update(pghCilindroGnc);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        }catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("Error - update CilindroGnc", ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> delete(Long idCilindroGnc, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGncServiceImpl - delete CilindroGnc - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            PghCilindroGnc pghCilindroGnc = crudService.find(idCilindroGnc, PghCilindroGnc.class);
            pghCilindroGnc.setDatosAuditoria(usuarioDto);
            pghCilindroGnc.setEstado(Constantes.CONSTANTE_INACTIVO);
            crudService.update(pghCilindroGnc);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        }catch(Exception ex){
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            LOG.error("Error - delete CilindroGnc", ex);
        }
        return resultado;
    }
}
