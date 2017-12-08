package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.*;
import gob.osinergmin.siguoweb.domain.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class CilindroGnvBuilder {

    private static final Logger LOG = LoggerFactory.getLogger(CilindroGnvModuloBuilder.class);

    public static List<CilindroGnvDTO> getCilindroGnvDtoLst(
            List<PghCilindroGnv> pghCilindroGnvLst, List<PghCilindroGnvModulo> pghCilindroGnvModuloLst) {
        List<CilindroGnvDTO> cilindroGnvDtoLst = new ArrayList<CilindroGnvDTO>();
        try {
            int moduloCount = 1;
            for (PghCilindroGnvModulo pghCilindroGnvModulo : pghCilindroGnvModuloLst) {
                for (PghCilindroGnv pghCilindroGnv : pghCilindroGnvLst) {
                    if (pghCilindroGnvModulo.getIdModulo() == pghCilindroGnv.getIdModulo().getIdModulo()) {
                        CilindroGnvDTO cilindroGnvDto = new CilindroGnvDTO();
                        cilindroGnvDto = getCilindroGnvDto(pghCilindroGnv);
                        cilindroGnvDto.setModuloFmt("Módulo " + String.format("%03d", moduloCount));
                        cilindroGnvDtoLst.add(cilindroGnvDto);
                    }
                }
                moduloCount++;
            }
        }catch(Exception ex) {
            LOG.error("Error - CilindroGnvBuilder - getCilindroGnvDtoLst", ex);
        }
        return cilindroGnvDtoLst;
    }

    public static CilindroGnvDTO getCilindroGnvDto(PghCilindroGnv pghCilindroGnv) {
        CilindroGnvDTO cilindroGnvDto = null;
        if (pghCilindroGnv != null) {
            cilindroGnvDto = new CilindroGnvDTO();
            if (pghCilindroGnv.getIdCilindroGnv() != null) {
                cilindroGnvDto.setIdCilindroGnv(pghCilindroGnv.getIdCilindroGnv());
            }
            if (pghCilindroGnv.getIdModulo() != null) {
                CilindroGnvModuloDTO cilindroGnvModuloDto = new CilindroGnvModuloDTO();
                cilindroGnvModuloDto.setIdModulo(pghCilindroGnv.getIdModulo().getIdModulo());
                cilindroGnvDto.setIdModulo(cilindroGnvModuloDto);
            }
            if (pghCilindroGnv.getIdUnidadSupervisada() != null) {
                UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
                unidadSupervisadaDTO.setIdUnidadSupervisada(pghCilindroGnv.getIdUnidadSupervisada().getIdUnidadSupervisada());
                cilindroGnvDto.setIdUnidadSupervisada(unidadSupervisadaDTO);
            }
            if (pghCilindroGnv.getNumeroSerie() != null) {
                cilindroGnvDto.setNumeroSerie(pghCilindroGnv.getNumeroSerie());
            }
            if (pghCilindroGnv.getEstado() != null) {
                cilindroGnvDto.setEstado(pghCilindroGnv.getEstado());
            }
            if (pghCilindroGnv.getIdTipoEstado() != null) {
                MaestroColumnaDTO maestroColumnaDto01 = new MaestroColumnaDTO();
                maestroColumnaDto01.setIdMaestroColumna(pghCilindroGnv.getIdTipoEstado().getIdMaestroColumna());
                maestroColumnaDto01.setCodigo(pghCilindroGnv.getIdTipoEstado().getCodigo());
                maestroColumnaDto01.setDescripcion(pghCilindroGnv.getIdTipoEstado().getDescripcion());
                maestroColumnaDto01.setDominio(pghCilindroGnv.getIdTipoEstado().getDominio());
                cilindroGnvDto.setIdTipoEstado(maestroColumnaDto01);
            }
            if (pghCilindroGnv.getFechaInstalacion() != null) {
                cilindroGnvDto.setFechaInstalacion(pghCilindroGnv.getFechaInstalacion());
            }
            if (pghCilindroGnv.getIdMesFabricacion() != null) {
                MaestroColumnaDTO maestroColumnaDto02 = new MaestroColumnaDTO();
                maestroColumnaDto02.setIdMaestroColumna(pghCilindroGnv.getIdMesFabricacion().getIdMaestroColumna());
                maestroColumnaDto02.setCodigo(pghCilindroGnv.getIdMesFabricacion().getCodigo());
                maestroColumnaDto02.setDescripcion(pghCilindroGnv.getIdMesFabricacion().getDescripcion());
                maestroColumnaDto02.setDominio(pghCilindroGnv.getIdMesFabricacion().getDominio());
                cilindroGnvDto.setIdMesFabricacion(maestroColumnaDto02);
            }
            if (pghCilindroGnv.getAnioFabricacion() != null) {
                cilindroGnvDto.setAnioFabricacion(pghCilindroGnv.getAnioFabricacion());
            }
            if (pghCilindroGnv.getIdTipoCilindro() != null) {
                MaestroColumnaDTO maestroColumnaDto03 = new MaestroColumnaDTO();
                maestroColumnaDto03.setIdMaestroColumna(pghCilindroGnv.getIdTipoCilindro().getIdMaestroColumna());
                maestroColumnaDto03.setCodigo(pghCilindroGnv.getIdTipoCilindro().getCodigo());
                maestroColumnaDto03.setDescripcion(pghCilindroGnv.getIdTipoCilindro().getDescripcion());
                maestroColumnaDto03.setDominio(pghCilindroGnv.getIdTipoCilindro().getDominio());
                cilindroGnvDto.setIdTipoCilindro(maestroColumnaDto03);
            }
            if (pghCilindroGnv.getIdTipoMaterial() != null) {
                MaestroColumnaDTO maestroColumnaDto04 = new MaestroColumnaDTO();
                maestroColumnaDto04.setIdMaestroColumna(pghCilindroGnv.getIdTipoMaterial().getIdMaestroColumna());
                maestroColumnaDto04.setCodigo(pghCilindroGnv.getIdTipoMaterial().getCodigo());
                maestroColumnaDto04.setDescripcion(pghCilindroGnv.getIdTipoMaterial().getDescripcion());
                maestroColumnaDto04.setDominio(pghCilindroGnv.getIdTipoMaterial().getDominio());
                cilindroGnvDto.setIdTipoMaterial(maestroColumnaDto04);
            }
            if (pghCilindroGnv.getCapacidad() != null) {
                cilindroGnvDto.setCapacidad(pghCilindroGnv.getCapacidad());
            }
            if (pghCilindroGnv.getIdUmCapacidad() != null) {
                UnidadMedidaDTO unidadMedidaDto = new UnidadMedidaDTO();
                unidadMedidaDto.setIdUnidadMedida(pghCilindroGnv.getIdUmCapacidad().getIdUnidadMedida());
                unidadMedidaDto.setNombreLargo(pghCilindroGnv.getIdUmCapacidad().getDescripcion());
                unidadMedidaDto.setNombreCorto(pghCilindroGnv.getIdUmCapacidad().getAbreviatura());
                cilindroGnvDto.setIdUmCapacidad(unidadMedidaDto);
            }
            if (pghCilindroGnv.getEmpresaCertificadora() != null) {
                cilindroGnvDto.setEmpresaCertificadora(pghCilindroGnv.getEmpresaCertificadora());
            }
            if (pghCilindroGnv.getNormaDisenio() != null) {
                cilindroGnvDto.setNormaDisenio(pghCilindroGnv.getNormaDisenio());
            }
            if (pghCilindroGnv.getEmpresaCertificadoraReprueba() != null) {
                cilindroGnvDto.setEmpresaCertificadoraReprueba(pghCilindroGnv.getEmpresaCertificadoraReprueba());
            }
            if (pghCilindroGnv.getFechaReprueba() != null) {
                cilindroGnvDto.setFechaReprueba(pghCilindroGnv.getFechaReprueba());
            }
            if (pghCilindroGnv.getPresionReprueba() != null) {
                cilindroGnvDto.setPresionReprueba(pghCilindroGnv.getPresionReprueba());
            }
            if (pghCilindroGnv.getIdTipoResultado() != null) {
                MaestroColumnaDTO maestroColumnaDto05 = new MaestroColumnaDTO();
                maestroColumnaDto05.setIdMaestroColumna(pghCilindroGnv.getIdTipoResultado().getIdMaestroColumna());
                maestroColumnaDto05.setCodigo(pghCilindroGnv.getIdTipoResultado().getCodigo());
                maestroColumnaDto05.setDescripcion(pghCilindroGnv.getIdTipoResultado().getDescripcion());
                maestroColumnaDto05.setDominio(pghCilindroGnv.getIdTipoResultado().getDominio());
                cilindroGnvDto.setIdTipoResultado(maestroColumnaDto05);
            }
            if (pghCilindroGnv.getIdPaisFabricacion() != null) {
                MaestroColumnaDTO maestroColumnaDto06 = new MaestroColumnaDTO();
                maestroColumnaDto06.setIdMaestroColumna(pghCilindroGnv.getIdPaisFabricacion().getIdMaestroColumna());
                maestroColumnaDto06.setCodigo(pghCilindroGnv.getIdPaisFabricacion().getCodigo());
                maestroColumnaDto06.setDescripcion(pghCilindroGnv.getIdPaisFabricacion().getDescripcion());
                maestroColumnaDto06.setDominio(pghCilindroGnv.getIdPaisFabricacion().getDominio());
                cilindroGnvDto.setIdPaisFabricacion(maestroColumnaDto06);
            }
            if (pghCilindroGnv.getFechaProximaReprueba() != null) {
                cilindroGnvDto.setFechaProximaReprueba(pghCilindroGnv.getFechaProximaReprueba());
            }
            if (cilindroGnvDto.getIdMesFabricacion() != null && cilindroGnvDto.getAnioFabricacion() != null) {
                cilindroGnvDto.setMesAnioFabricacionFmt(
                        cilindroGnvDto.getIdMesFabricacion().getCodigo() + " - " + cilindroGnvDto.getAnioFabricacion());
            } else if (cilindroGnvDto.getIdMesFabricacion() != null) {
                cilindroGnvDto.setMesAnioFabricacionFmt(cilindroGnvDto.getIdMesFabricacion().getCodigo());
            } else if (cilindroGnvDto.getAnioFabricacion() != null) {
                cilindroGnvDto.setMesAnioFabricacionFmt(cilindroGnvDto.getAnioFabricacion().toString());
            }
            if (cilindroGnvDto.getCapacidad() != null && cilindroGnvDto.getIdUmCapacidad() != null) {
                cilindroGnvDto.setCapacidadFmt(
                        cilindroGnvDto.getCapacidad() + " " + cilindroGnvDto.getIdUmCapacidad().getNombreCorto());
            }
        }
        return cilindroGnvDto;
    }

    public static PghCilindroGnv getPghCilindroGnv(CilindroGnvDTO cilindroGnvDto) {
        PghCilindroGnv  pghCilindroGnv = null;
        if (cilindroGnvDto != null) {
            pghCilindroGnv = new PghCilindroGnv();
            if(cilindroGnvDto.getIdCilindroGnv() != null) {
                pghCilindroGnv.setIdCilindroGnv(cilindroGnvDto.getIdCilindroGnv());
            }
            pghCilindroGnv.setIdModulo(
                    new PghCilindroGnvModulo(cilindroGnvDto.getIdModulo().getIdModulo()));
            pghCilindroGnv.setIdUnidadSupervisada(
                    new MdiUnidadSupervisada(cilindroGnvDto.getIdUnidadSupervisada().getIdUnidadSupervisada()));
            pghCilindroGnv.setNumeroSerie(cilindroGnvDto.getNumeroSerie().toUpperCase());
            pghCilindroGnv.setEstado(cilindroGnvDto.getEstado());
            if (cilindroGnvDto.getIdTipoEstado().getIdMaestroColumna() != null) {
                pghCilindroGnv.setIdTipoEstado(
                        new MdiMaestroColumna(cilindroGnvDto.getIdTipoEstado().getIdMaestroColumna()));
            }
            pghCilindroGnv.setFechaInstalacion(cilindroGnvDto.getFechaInstalacion());
            if (cilindroGnvDto.getIdMesFabricacion().getIdMaestroColumna() != null) {
                pghCilindroGnv.setIdMesFabricacion(
                        new MdiMaestroColumna(cilindroGnvDto.getIdMesFabricacion().getIdMaestroColumna()));
            }
            pghCilindroGnv.setAnioFabricacion(cilindroGnvDto.getAnioFabricacion());
            if (cilindroGnvDto.getIdPaisFabricacion().getIdMaestroColumna() != null) {
                pghCilindroGnv.setIdPaisFabricacion(
                        new MdiMaestroColumna(cilindroGnvDto.getIdPaisFabricacion().getIdMaestroColumna()));
            }
            pghCilindroGnv.setIdTipoCilindro(
                    new MdiMaestroColumna(cilindroGnvDto.getIdTipoCilindro().getIdMaestroColumna()));
            pghCilindroGnv.setIdTipoMaterial(
                    new MdiMaestroColumna(cilindroGnvDto.getIdTipoMaterial().getIdMaestroColumna()));
            pghCilindroGnv.setCapacidad(cilindroGnvDto.getCapacidad());
            if(cilindroGnvDto.getIdUmCapacidad() != null) {
                pghCilindroGnv.setIdUmCapacidad(
                        new MdiUnidadMedida(cilindroGnvDto.getIdUmCapacidad().getIdUnidadMedida()));
            }
            pghCilindroGnv.setEmpresaCertificadora(cilindroGnvDto.getEmpresaCertificadora());
            pghCilindroGnv.setNormaDisenio(cilindroGnvDto.getNormaDisenio());
            pghCilindroGnv.setEmpresaCertificadoraReprueba(cilindroGnvDto.getEmpresaCertificadoraReprueba());
            pghCilindroGnv.setFechaReprueba(cilindroGnvDto.getFechaReprueba());
            pghCilindroGnv.setPresionReprueba(cilindroGnvDto.getPresionReprueba());
            if (cilindroGnvDto.getIdTipoResultado().getIdMaestroColumna() != null) {
                pghCilindroGnv.setIdTipoResultado(
                        new MdiMaestroColumna(cilindroGnvDto.getIdTipoResultado().getIdMaestroColumna()));
            }
            pghCilindroGnv.setFechaProximaReprueba(cilindroGnvDto.getFechaProximaReprueba());
        }
        return pghCilindroGnv;
    }
}
