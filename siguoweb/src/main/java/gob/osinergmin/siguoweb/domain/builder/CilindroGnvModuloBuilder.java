package gob.osinergmin.siguoweb.domain.builder;


import gob.osinergmin.mdicommon.domain.dto.ActividadDTO;
import gob.osinergmin.mdicommon.domain.dto.CilindroGnvModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiActividad;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghCilindroGnv;
import gob.osinergmin.siguoweb.domain.PghCilindroGnvModulo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class CilindroGnvModuloBuilder {
    private static final Logger LOG = LoggerFactory.getLogger(CilindroGnvModuloBuilder.class);

    public static List<CilindroGnvModuloDTO> getCilindroGnvModuloDtoLst(
            List<PghCilindroGnvModulo> pghCilindroGnvModuloLst, List<PghCilindroGnv> pghCilindroGnvLst) {
        List<CilindroGnvModuloDTO> cilindroGnvModuloDtoLst = new ArrayList<CilindroGnvModuloDTO>();
        int moduloCount = 1;
        try {
            for (PghCilindroGnvModulo pghCilindroGnvModulo : pghCilindroGnvModuloLst) {

                CilindroGnvModuloDTO cilindroGnvModuloDto = new CilindroGnvModuloDTO();
                cilindroGnvModuloDto = getCilindroGnvModuloDto(pghCilindroGnvModulo, null);

                cilindroGnvModuloDto.setNumeroFmt("Módulo " + String.format("%03d", moduloCount));
                moduloCount++;

                BigInteger numeroCilindros = BigInteger.valueOf(0);
                BigDecimal capacidadTotal = BigDecimal.valueOf(0);
                for (PghCilindroGnv pghCilindroGnv : pghCilindroGnvLst) {
                    if (pghCilindroGnv.getIdModulo().getIdModulo() == pghCilindroGnvModulo.getIdModulo()) {
                        numeroCilindros = numeroCilindros.add(BigInteger.valueOf(1));
                        capacidadTotal = capacidadTotal.add(pghCilindroGnv.getCapacidad());
                    }
                }
                cilindroGnvModuloDto.setNumeroCilindros(numeroCilindros);
                cilindroGnvModuloDto.setCapacidadTotal(capacidadTotal);

                cilindroGnvModuloDtoLst.add(cilindroGnvModuloDto);
            }
        }catch(Exception ex) {
            LOG.error("Error - CilindroGnvModuloBuilder - getCilindroGnvModuloDtoLst", ex);
        }
        return cilindroGnvModuloDtoLst;
    }

    public static CilindroGnvModuloDTO getCilindroGnvModuloDto(
            PghCilindroGnvModulo pghCilindroGnvModulo, List<PghCilindroGnv> pghCilindroGnvLst) {
        CilindroGnvModuloDTO cilindroGnvModuloDto = null;
        if (pghCilindroGnvModulo != null) {
            cilindroGnvModuloDto = new CilindroGnvModuloDTO();

            cilindroGnvModuloDto.setIdModulo(pghCilindroGnvModulo.getIdModulo());

            UnidadSupervisadaDTO unidadSupervisadaDto = new UnidadSupervisadaDTO();
            unidadSupervisadaDto.setIdUnidadSupervisada(pghCilindroGnvModulo.getIdUnidadSupervisada().getIdUnidadSupervisada());
            cilindroGnvModuloDto.setIdUnidadSupervisada(unidadSupervisadaDto);

            ActividadDTO actividadDto = new ActividadDTO();
            actividadDto.setIdActividad(pghCilindroGnvModulo.getIdActividad().getIdActividad());
            cilindroGnvModuloDto.setIdActividad(actividadDto);

            MaestroColumnaDTO maestroColumnaDto = new MaestroColumnaDTO();
            maestroColumnaDto.setIdMaestroColumna(pghCilindroGnvModulo.getIdTipoCilindro().getIdMaestroColumna());
            maestroColumnaDto.setCodigo(pghCilindroGnvModulo.getIdTipoCilindro().getCodigo());
            maestroColumnaDto.setDescripcion(pghCilindroGnvModulo.getIdTipoCilindro().getDescripcion());
            maestroColumnaDto.setDominio(pghCilindroGnvModulo.getIdTipoCilindro().getDominio());
            cilindroGnvModuloDto.setIdTipoCilindro(maestroColumnaDto);

            cilindroGnvModuloDto.setEstado(pghCilindroGnvModulo.getEstado());

            if (pghCilindroGnvLst != null) {
                BigInteger numeroCilindros = BigInteger.valueOf(0);
                BigDecimal capacidadTotal = BigDecimal.valueOf(0);
                for (PghCilindroGnv pghCilindroGnv : pghCilindroGnvLst) {
                    numeroCilindros = numeroCilindros.add(BigInteger.valueOf(1));
                    capacidadTotal = capacidadTotal.add(pghCilindroGnv.getCapacidad());
                }
                cilindroGnvModuloDto.setNumeroCilindros(numeroCilindros);
                cilindroGnvModuloDto.setCapacidadTotal(capacidadTotal);
            }
        }
        return cilindroGnvModuloDto;
    }

    public static PghCilindroGnvModulo getPghCilindroGnvModulo(CilindroGnvModuloDTO cilindroGnvModuloDTO) {
        PghCilindroGnvModulo pghCilindroGnvModulo = null;
        if (cilindroGnvModuloDTO != null) {
            pghCilindroGnvModulo = new PghCilindroGnvModulo();
            pghCilindroGnvModulo.setIdUnidadSupervisada(
                    new MdiUnidadSupervisada(cilindroGnvModuloDTO.getIdUnidadSupervisada().getIdUnidadSupervisada()));
            pghCilindroGnvModulo.setIdActividad(
                    new MdiActividad(cilindroGnvModuloDTO.getIdActividad().getIdActividad()));
            pghCilindroGnvModulo.setNumero(
                    cilindroGnvModuloDTO.getNumero());
            pghCilindroGnvModulo.setIdTipoCilindro(
                    new MdiMaestroColumna(cilindroGnvModuloDTO.getIdTipoCilindro().getIdMaestroColumna()));
            pghCilindroGnvModulo.setEstado(cilindroGnvModuloDTO.getEstado());
        }
        return pghCilindroGnvModulo;
    }
}
