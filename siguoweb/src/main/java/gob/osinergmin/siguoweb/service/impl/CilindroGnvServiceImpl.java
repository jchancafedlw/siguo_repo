package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.dto.CilindroGnvModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.PghCilindroGnv;
import gob.osinergmin.siguoweb.domain.PghCilindroGnvModulo;
import gob.osinergmin.siguoweb.domain.builder.CilindroGnvBuilder;
import gob.osinergmin.siguoweb.dto.CilindroGnvDTO;
import gob.osinergmin.siguoweb.service.CilindroGnvModuloService;
import gob.osinergmin.siguoweb.service.CilindroGnvService;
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
public class CilindroGnvServiceImpl implements CilindroGnvService {
    private static final Logger LOG = LoggerFactory.getLogger(CilindroGnvServiceImpl.class);
    @Inject
    private CrudService crudService;
    @Inject
    private CilindroGnvModuloService cilindroGnvModuloService;
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    @Inject
    private UnidadMedidaService unidadMedidaServiceNeg;

    @Override
    @Transactional (readOnly = true)
    public List<CilindroGnvDTO> getAll(Long idUnidadSupervisada) {
        List<CilindroGnvDTO> cilindroGnvDtoLst = new ArrayList<CilindroGnvDTO>();
        try {
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("idUnidadSupervisada", idUnidadSupervisada);
            parameters.put("estado", Constantes.CONSTANTE_ACTIVO);
            List<PghCilindroGnv> pghCilindroGnvLst = new ArrayList<PghCilindroGnv>();
            List<PghCilindroGnvModulo> pghCilindroGnvModuloLst = new ArrayList<PghCilindroGnvModulo>();
            pghCilindroGnvLst = crudService.findByNamedQuery("PghCilindroGnv.findByIdUnidadSupervisada", parameters);
            pghCilindroGnvModuloLst = crudService.findByNamedQuery("PghCilindroGnvModulo.findByIdUnidadSupervisada", parameters);
            cilindroGnvDtoLst = CilindroGnvBuilder.getCilindroGnvDtoLst(pghCilindroGnvLst, pghCilindroGnvModuloLst);
        }catch(Exception ex) {
            LOG.error("Error - getAll CilindroGnv", ex);
        }
        return cilindroGnvDtoLst;
    }

    @Override
    @Transactional (readOnly = true)
    public CilindroGnvDTO getById(CilindroGnvDTO cilindroGnvDto) {
        CilindroGnvDTO resultado = new CilindroGnvDTO();
        try {
            PghCilindroGnv pghCilindroGnv = crudService.find(cilindroGnvDto.getIdCilindroGnv(), PghCilindroGnv.class);
            resultado =  CilindroGnvBuilder.getCilindroGnvDto(pghCilindroGnv);
        } catch(Exception ex) {
            LOG.error("Error - getById CilindroGnv: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> create(CilindroGnvDTO cilindroGnvDto, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGnvServiceImpl - create CilindroGnv - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            CilindroGnvModuloDTO cilindroGnvModuloDto = new CilindroGnvModuloDTO();
            cilindroGnvModuloDto = cilindroGnvModuloService.getById(cilindroGnvDto.getIdModulo().getIdModulo());
            List<MaestroColumnaDTO> maestroColumnaDTO =
                    maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
                            Constantes.DOMINIO_CANT_MAX_CIL_X_MOD_CILGNV,
                            Constantes.APPLICACION,
                            Constantes.CODIGO_CANT_MAX_CIL_X_MOD_CILGNV);
            BigInteger cantMaxCilXMod = new BigInteger(maestroColumnaDTO.get(0).getDescripcion());
            if (cilindroGnvModuloDto.getNumeroCilindros().equals(cantMaxCilXMod)) {
                resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE_CILINDROGNV);
                return resultado;
            }
            PghCilindroGnv pghCilindroGnv = CilindroGnvBuilder.getPghCilindroGnv(cilindroGnvDto);
            pghCilindroGnv.setDatosAuditoria(usuarioDto);
            pghCilindroGnv.setEstado(Constantes.CONSTANTE_ACTIVO);
            pghCilindroGnv.setNumero(obtenerNuevoNumero(cilindroGnvDto.getIdUnidadSupervisada().getIdUnidadSupervisada()));

            List<MaestroColumnaDTO> tipoEstadoCilGnvOperativoLst =
                    maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
                            Constantes.DOMINIO_TIPO_ESTADO_CILGNV,
                            Constantes.APPLICACION,
                            Constantes.CODIGO_TIPO_ESTADO_CILGNV_OPERATIVO);
            pghCilindroGnv.setIdTipoEstado(
                    new MdiMaestroColumna(tipoEstadoCilGnvOperativoLst.get(0).getIdMaestroColumna()));

            List<UnidadMedidaDTO> unidadMedidaCilGnv =
                    unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(
                            Constantes.ABREVIATURA_UNIDAD_MEDIDA_CILGNV);
            pghCilindroGnv.setIdUmCapacidad(new MdiUnidadMedida(unidadMedidaCilGnv.get(0).getIdUnidadMedida()));

            crudService.create(pghCilindroGnv);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        }catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            LOG.error("Error - create CilindroGnv", ex);
        }
        return resultado;
    }

    @Override
    @Transactional (readOnly = false)
    public Map<String, Object> update(CilindroGnvDTO cilindroGnvDto, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGnvServiceImpl - update CilindroGnv - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            PghCilindroGnv pghCilindroGnv = CilindroGnvBuilder.getPghCilindroGnv(cilindroGnvDto);
            pghCilindroGnv.setDatosAuditoria(usuarioDto);
            pghCilindroGnv.setEstado(Constantes.CONSTANTE_ACTIVO);

            List<UnidadMedidaDTO> unidadMedidaCilGnv =
                    unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(
                            Constantes.ABREVIATURA_UNIDAD_MEDIDA_CILGNV);
            pghCilindroGnv.setIdUmCapacidad(new MdiUnidadMedida(unidadMedidaCilGnv.get(0).getIdUnidadMedida()));
            crudService.merge(pghCilindroGnv);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
        }catch(Exception ex) {
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            LOG.error("Error - update CilindroGnv", ex);
        }
        return resultado;
    }

    @Override
    @Transactional
    public Map<String, Object> delete(Long idCilindroGnv, UsuarioDTO usuarioDto) {
        LOG.info("CilindroGnvServiceImpl - delete CilindroGnv - Inicio");
        Map<String, Object> resultado = new HashMap<String, Object>();
        try {
            PghCilindroGnv pghCilindroGnv = crudService.find(idCilindroGnv, PghCilindroGnv.class);
            pghCilindroGnv.setDatosAuditoria(usuarioDto);
            pghCilindroGnv.setEstado(Constantes.CONSTANTE_INACTIVO);
            crudService.update(pghCilindroGnv);
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        }catch(Exception ex){
            resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            LOG.error("Error - delete CilindroGnv", ex);
        }
        return resultado;
    }
    
	@Override
	public BigInteger obtenerNuevoNumero(Long idUnidadSupervisada) {
        Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("idUnidadSupervisada", idUnidadSupervisada);
        parameters.put("estado", Constantes.CONSTANTE_ACTIVO);

		return (BigInteger) crudService.findByNamedQuerySingleResult("PghCilindroGnv.getNuevoNumero", parameters);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Long> obtenerUnidadesSupervisadasCilindrosGnv() {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		return crudService.findByNamedQuery("PghCilindroGnv.findUnidadesSupervisadas", parameters);
	}
}
