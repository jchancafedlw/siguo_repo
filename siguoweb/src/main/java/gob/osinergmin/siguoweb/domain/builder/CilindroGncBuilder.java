package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.*;
import gob.osinergmin.siguoweb.dto.CilindroGncDTO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

public class CilindroGncBuilder {

    private static final Logger LOG = LoggerFactory.getLogger(CilindroGncModuloBuilder.class);

    public static List<CilindroGncDTO> getCilindroGncDtoLst(
            List<PghCilindroGnc> pghCilindroGncLst, List<PghCilindroGncModulo> pghCilindroGncModuloLst) {
        List<CilindroGncDTO> cilindroGncDtoLst = new ArrayList<CilindroGncDTO>();
        try {
            for (PghCilindroGncModulo pghCilindroGncModulo : pghCilindroGncModuloLst) {
            	int numeroModulo = pghCilindroGncModulo.getNumero() == null ? 0: pghCilindroGncModulo.getNumero().intValue();
                for (PghCilindroGnc pghCilindroGnc : pghCilindroGncLst) {
                    if (pghCilindroGncModulo.getIdModulo() == pghCilindroGnc.getIdModulo().getIdModulo()) {
                        CilindroGncDTO cilindroGncDto = new CilindroGncDTO();
                        cilindroGncDto = getCilindroGncDto(pghCilindroGnc);
                        cilindroGncDto.setModuloFmt("M\u00F3dulo " + String.format("%03d", numeroModulo));
                        cilindroGncDtoLst.add(cilindroGncDto);
                    }
                }
            }
        }catch(Exception ex) {
            LOG.error("Error - CilindroGncBuilder - getCilindroGncDtoLst", ex);
        }
        return cilindroGncDtoLst;
    }

    public static CilindroGncDTO getCilindroGncDto(PghCilindroGnc pghCilindroGnc) {
        CilindroGncDTO cilindroGncDto = null;
        if (pghCilindroGnc != null) {
            cilindroGncDto = new CilindroGncDTO();
            if (pghCilindroGnc.getIdCilindroGnc() != null) {
                cilindroGncDto.setIdCilindroGnc(pghCilindroGnc.getIdCilindroGnc());
            }
            if (pghCilindroGnc.getIdModulo() != null) {
                CilindroGncModuloDTO cilindroGncModuloDto = new CilindroGncModuloDTO();
                cilindroGncModuloDto.setIdModulo(pghCilindroGnc.getIdModulo().getIdModulo());
                cilindroGncDto.setIdModulo(cilindroGncModuloDto);
            }
            if (pghCilindroGnc.getIdUnidadSupervisada() != null) {
                UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
                unidadSupervisadaDTO.setIdUnidadSupervisada(pghCilindroGnc.getIdUnidadSupervisada().getIdUnidadSupervisada());
                cilindroGncDto.setIdUnidadSupervisada(unidadSupervisadaDTO);
            }
            if (pghCilindroGnc.getNumero() != null) {
            	cilindroGncDto.setNumero(pghCilindroGnc.getNumero());
            }
            if (pghCilindroGnc.getNumeroSerie() != null) {
                cilindroGncDto.setNumeroSerie(pghCilindroGnc.getNumeroSerie());
            }
            if (pghCilindroGnc.getEstado() != null) {
                cilindroGncDto.setEstado(pghCilindroGnc.getEstado());
            }
            if (pghCilindroGnc.getIdTipoEstado() != null) {
                MaestroColumnaDTO maestroColumnaDto01 = new MaestroColumnaDTO();
                maestroColumnaDto01.setIdMaestroColumna(pghCilindroGnc.getIdTipoEstado().getIdMaestroColumna());
                maestroColumnaDto01.setCodigo(pghCilindroGnc.getIdTipoEstado().getCodigo());
                maestroColumnaDto01.setDescripcion(pghCilindroGnc.getIdTipoEstado().getDescripcion());
                maestroColumnaDto01.setDominio(pghCilindroGnc.getIdTipoEstado().getDominio());
                cilindroGncDto.setIdTipoEstado(maestroColumnaDto01);
            }
            if (pghCilindroGnc.getFechaInstalacion() != null) {
                cilindroGncDto.setFechaInstalacion(pghCilindroGnc.getFechaInstalacion());
            }
            if (pghCilindroGnc.getIdTipoCilindro() != null) {
                MaestroColumnaDTO maestroColumnaDto03 = new MaestroColumnaDTO();
                maestroColumnaDto03.setIdMaestroColumna(pghCilindroGnc.getIdTipoCilindro().getIdMaestroColumna());
                maestroColumnaDto03.setCodigo(pghCilindroGnc.getIdTipoCilindro().getCodigo());
                maestroColumnaDto03.setDescripcion(pghCilindroGnc.getIdTipoCilindro().getDescripcion());
                maestroColumnaDto03.setDominio(pghCilindroGnc.getIdTipoCilindro().getDominio());
                cilindroGncDto.setIdTipoCilindro(maestroColumnaDto03);
            }
            if (pghCilindroGnc.getIdTipoMaterial() != null) {
                MaestroColumnaDTO maestroColumnaDto04 = new MaestroColumnaDTO();
                maestroColumnaDto04.setIdMaestroColumna(pghCilindroGnc.getIdTipoMaterial().getIdMaestroColumna());
                maestroColumnaDto04.setCodigo(pghCilindroGnc.getIdTipoMaterial().getCodigo());
                maestroColumnaDto04.setDescripcion(pghCilindroGnc.getIdTipoMaterial().getDescripcion());
                maestroColumnaDto04.setDominio(pghCilindroGnc.getIdTipoMaterial().getDominio());
                cilindroGncDto.setIdTipoMaterial(maestroColumnaDto04);
            }
            if (pghCilindroGnc.getCapacidad() != null) {
                cilindroGncDto.setCapacidad(pghCilindroGnc.getCapacidad());
            }
            if (pghCilindroGnc.getIdUmCapacidad() != null) {
                UnidadMedidaDTO unidadMedidaDto = new UnidadMedidaDTO();
                unidadMedidaDto.setIdUnidadMedida(pghCilindroGnc.getIdUmCapacidad().getIdUnidadMedida());
                unidadMedidaDto.setNombreLargo(pghCilindroGnc.getIdUmCapacidad().getDescripcion());
                unidadMedidaDto.setNombreCorto(pghCilindroGnc.getIdUmCapacidad().getAbreviatura());
                cilindroGncDto.setIdUmCapacidad(unidadMedidaDto);
            }
            if (pghCilindroGnc.getEmpresaCertificadora() != null) {
                cilindroGncDto.setEmpresaCertificadora(pghCilindroGnc.getEmpresaCertificadora());
            }
            if (pghCilindroGnc.getNormaDisenio() != null) {
                cilindroGncDto.setNormaDisenio(pghCilindroGnc.getNormaDisenio());
            }
            if (pghCilindroGnc.getEmpresaCertificadoraReprueba() != null) {
                cilindroGncDto.setEmpresaCertificadoraReprueba(pghCilindroGnc.getEmpresaCertificadoraReprueba());
            }
            if (pghCilindroGnc.getFechaReprueba() != null) {
                cilindroGncDto.setFechaReprueba(pghCilindroGnc.getFechaReprueba());
            }
            if (pghCilindroGnc.getPresionReprueba() != null) {
                cilindroGncDto.setPresionReprueba(pghCilindroGnc.getPresionReprueba());
            }
            if (pghCilindroGnc.getIdTipoResultado() != null) {
                MaestroColumnaDTO maestroColumnaDto05 = new MaestroColumnaDTO();
                maestroColumnaDto05.setIdMaestroColumna(pghCilindroGnc.getIdTipoResultado().getIdMaestroColumna());
                maestroColumnaDto05.setCodigo(pghCilindroGnc.getIdTipoResultado().getCodigo());
                maestroColumnaDto05.setDescripcion(pghCilindroGnc.getIdTipoResultado().getDescripcion());
                maestroColumnaDto05.setDominio(pghCilindroGnc.getIdTipoResultado().getDominio());
                cilindroGncDto.setIdTipoResultado(maestroColumnaDto05);
            }
            if (pghCilindroGnc.getIdPaisFabricacion() != null) {
                MaestroColumnaDTO maestroColumnaDto06 = new MaestroColumnaDTO();
                maestroColumnaDto06.setIdMaestroColumna(pghCilindroGnc.getIdPaisFabricacion().getIdMaestroColumna());
                maestroColumnaDto06.setCodigo(pghCilindroGnc.getIdPaisFabricacion().getCodigo());
                maestroColumnaDto06.setDescripcion(pghCilindroGnc.getIdPaisFabricacion().getDescripcion());
                maestroColumnaDto06.setDominio(pghCilindroGnc.getIdPaisFabricacion().getDominio());
                cilindroGncDto.setIdPaisFabricacion(maestroColumnaDto06);
            }
            cilindroGncDto.setNombreFabricante(pghCilindroGnc.getNombreFabricante());
            if (pghCilindroGnc.getFechaProximaReprueba() != null) {
                cilindroGncDto.setFechaProximaReprueba(pghCilindroGnc.getFechaProximaReprueba());
            }
            if (cilindroGncDto.getCapacidad() != null && cilindroGncDto.getIdUmCapacidad() != null) {
                cilindroGncDto.setCapacidadFmt(
                        cilindroGncDto.getCapacidad() + " " + cilindroGncDto.getIdUmCapacidad().getNombreCorto());
            }
            if(pghCilindroGnc.getFechaCertificacionFabricacion() != null){
            	cilindroGncDto.setFechaCertificacionFabricacion(pghCilindroGnc.getFechaCertificacionFabricacion());
            }
            if(pghCilindroGnc.getIdUnidadPresionReprueba() != null){
            	cilindroGncDto.setIdUnidadPresionReprueba(pghCilindroGnc.getIdUnidadPresionReprueba());
            }
            
            cilindroGncDto.setPresionTrabajo(pghCilindroGnc.getPresionTrabajo());
            cilindroGncDto.setIdUnidadPresionTrabajo(pghCilindroGnc.getIdUnidadPresionTrabajo());
            cilindroGncDto.setNroExpedienteIngreso(pghCilindroGnc.getNroExpedienteIngreso());
        }
        return cilindroGncDto;
    }

    public static PghCilindroGnc getPghCilindroGnc(CilindroGncDTO cilindroGncDto) {
        PghCilindroGnc  pghCilindroGnc = null;
        if (cilindroGncDto != null) {
            pghCilindroGnc = new PghCilindroGnc();
            if(cilindroGncDto.getIdCilindroGnc() != null) {
                pghCilindroGnc.setIdCilindroGnc(cilindroGncDto.getIdCilindroGnc());
            }
            pghCilindroGnc.setIdModulo(
                    new PghCilindroGncModulo(cilindroGncDto.getIdModulo().getIdModulo()));
            pghCilindroGnc.setIdUnidadSupervisada(
                    new MdiUnidadSupervisada(cilindroGncDto.getIdUnidadSupervisada().getIdUnidadSupervisada()));
            pghCilindroGnc.setNumero(cilindroGncDto.getNumero());
            pghCilindroGnc.setNumeroSerie(cilindroGncDto.getNumeroSerie().toUpperCase());
            pghCilindroGnc.setEstado(cilindroGncDto.getEstado());
            if (cilindroGncDto.getIdTipoEstado().getIdMaestroColumna() != null) {
                pghCilindroGnc.setIdTipoEstado(
                        new MdiMaestroColumna(cilindroGncDto.getIdTipoEstado().getIdMaestroColumna()));
            }
            pghCilindroGnc.setFechaInstalacion(cilindroGncDto.getFechaInstalacion());
            
            if(cilindroGncDto.getFechaCertificacionFabricacion() != null){
            	pghCilindroGnc.setFechaCertificacionFabricacion(cilindroGncDto.getFechaCertificacionFabricacion());
            }
            pghCilindroGnc.setNombreFabricante(cilindroGncDto.getNombreFabricante());
            if (cilindroGncDto.getIdPaisFabricacion().getIdMaestroColumna() != null) {
                pghCilindroGnc.setIdPaisFabricacion(
                        new MdiMaestroColumna(cilindroGncDto.getIdPaisFabricacion().getIdMaestroColumna()));
            }
            pghCilindroGnc.setIdTipoCilindro(
                    new MdiMaestroColumna(cilindroGncDto.getIdTipoCilindro().getIdMaestroColumna()));
            pghCilindroGnc.setIdTipoMaterial(
                    new MdiMaestroColumna(cilindroGncDto.getIdTipoMaterial().getIdMaestroColumna()));
            pghCilindroGnc.setCapacidad(cilindroGncDto.getCapacidad());
            if(cilindroGncDto.getIdUmCapacidad() != null) {
                pghCilindroGnc.setIdUmCapacidad(
                        new MdiUnidadMedida(cilindroGncDto.getIdUmCapacidad().getIdUnidadMedida()));
            }
            pghCilindroGnc.setEmpresaCertificadora(cilindroGncDto.getEmpresaCertificadora());
            pghCilindroGnc.setNormaDisenio(cilindroGncDto.getNormaDisenio());
            pghCilindroGnc.setEmpresaCertificadoraReprueba(cilindroGncDto.getEmpresaCertificadoraReprueba());
            pghCilindroGnc.setFechaReprueba(cilindroGncDto.getFechaReprueba());
            pghCilindroGnc.setPresionReprueba(cilindroGncDto.getPresionReprueba());
            if (cilindroGncDto.getIdTipoResultado().getIdMaestroColumna() != null) {
                pghCilindroGnc.setIdTipoResultado(
                        new MdiMaestroColumna(cilindroGncDto.getIdTipoResultado().getIdMaestroColumna()));
            }
            pghCilindroGnc.setFechaProximaReprueba(cilindroGncDto.getFechaProximaReprueba());
            pghCilindroGnc.setIdUnidadPresionReprueba(cilindroGncDto.getIdUnidadPresionReprueba());
            
            pghCilindroGnc.setPresionTrabajo(cilindroGncDto.getPresionTrabajo());
            pghCilindroGnc.setIdUnidadPresionTrabajo(cilindroGncDto.getIdUnidadPresionTrabajo());
            pghCilindroGnc.setNroExpedienteIngreso(cilindroGncDto.getNroExpedienteIngreso());
        }
        return pghCilindroGnc;
    }
    
    public static PghCilindroGncTmp getPghCilindroGncTemp(PghCilindroGnc domain) {
    	PghCilindroGncTmp result = new PghCilindroGncTmp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
    public static PghCilindroGncTmp refreshPghCilindroGncTemp(PghCilindroGncTmp target, PghCilindroGnc domain) {
    	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return target;
    }
}