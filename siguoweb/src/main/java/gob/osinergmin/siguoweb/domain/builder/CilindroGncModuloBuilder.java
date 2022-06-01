package gob.osinergmin.siguoweb.domain.builder;


import gob.osinergmin.mdicommon.domain.dto.ActividadDTO;
import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiActividad;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghCilindroGnc;
import gob.osinergmin.siguoweb.domain.PghCilindroGncModulo;
import gob.osinergmin.siguoweb.domain.PghCilindroGncModuloTemp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class CilindroGncModuloBuilder {
    private static final Logger LOG = LoggerFactory.getLogger(CilindroGncModuloBuilder.class);

    public static List<CilindroGncModuloDTO> getCilindroGncModuloDtoLst(List<PghCilindroGncModulo> pghCilindroGncModuloLst, List<PghCilindroGnc> pghCilindroGncLst) {
        List<CilindroGncModuloDTO> cilindroGncModuloDtoLst = new ArrayList<CilindroGncModuloDTO>();
        try {
            for (PghCilindroGncModulo pghCilindroGncModulo : pghCilindroGncModuloLst) {

            	int numeroModulo = pghCilindroGncModulo.getNumero() == null ? 0: pghCilindroGncModulo.getNumero().intValue();
            	
                CilindroGncModuloDTO cilindroGncModuloDto = new CilindroGncModuloDTO();
                cilindroGncModuloDto = getCilindroGncModuloDto(pghCilindroGncModulo, null);
                cilindroGncModuloDto.setNumeroFmt("M\u00F3dulo " + String.format("%03d", numeroModulo));

                BigInteger numeroCilindros = BigInteger.valueOf(0);
                BigDecimal capacidadTotal = BigDecimal.valueOf(0);
                for (PghCilindroGnc pghCilindroGnc : pghCilindroGncLst) {
                    if (pghCilindroGnc.getIdModulo().getIdModulo() == pghCilindroGncModulo.getIdModulo()) {
                        numeroCilindros = numeroCilindros.add(BigInteger.valueOf(1));
                        if( pghCilindroGnc.getCapacidad() != null ){
                            capacidadTotal = capacidadTotal.add(pghCilindroGnc.getCapacidad());	
                        }
                    }
                }
                cilindroGncModuloDto.setNumeroCilindros(numeroCilindros);
                cilindroGncModuloDto.setCapacidadTotal(capacidadTotal);

                cilindroGncModuloDtoLst.add(cilindroGncModuloDto);
            }
        }catch(Exception ex) {
            LOG.error("Error - CilindroGncModuloBuilder - getCilindroGncModuloDtoLst", ex);
        }
        return cilindroGncModuloDtoLst;
    }

    public static CilindroGncModuloDTO getCilindroGncModuloDto(
            PghCilindroGncModulo pghCilindroGncModulo, List<PghCilindroGnc> pghCilindroGncLst) {
        CilindroGncModuloDTO cilindroGncModuloDto = null;
        if (pghCilindroGncModulo != null) {
            cilindroGncModuloDto = new CilindroGncModuloDTO();

            cilindroGncModuloDto.setIdModulo(pghCilindroGncModulo.getIdModulo());

            UnidadSupervisadaDTO unidadSupervisadaDto = new UnidadSupervisadaDTO();
            unidadSupervisadaDto.setIdUnidadSupervisada(pghCilindroGncModulo.getIdUnidadSupervisada().getIdUnidadSupervisada());
            cilindroGncModuloDto.setIdUnidadSupervisada(unidadSupervisadaDto);

            ActividadDTO actividadDto = new ActividadDTO();
            actividadDto.setIdActividad(pghCilindroGncModulo.getIdActividad().getIdActividad());
            cilindroGncModuloDto.setIdActividad(actividadDto);

            MaestroColumnaDTO maestroColumnaDto = new MaestroColumnaDTO();
            maestroColumnaDto.setIdMaestroColumna(pghCilindroGncModulo.getIdTipoCilindro().getIdMaestroColumna());
            maestroColumnaDto.setCodigo(pghCilindroGncModulo.getIdTipoCilindro().getCodigo());
            maestroColumnaDto.setDescripcion(pghCilindroGncModulo.getIdTipoCilindro().getDescripcion());
            maestroColumnaDto.setDominio(pghCilindroGncModulo.getIdTipoCilindro().getDominio());
            cilindroGncModuloDto.setIdTipoCilindro(maestroColumnaDto);
            cilindroGncModuloDto.setNumero(pghCilindroGncModulo.getNumero());
            cilindroGncModuloDto.setEstado(pghCilindroGncModulo.getEstado());

            if (pghCilindroGncLst != null) {
                BigInteger numeroCilindros = BigInteger.valueOf(0);
                BigDecimal capacidadTotal = BigDecimal.valueOf(0);
                for (PghCilindroGnc pghCilindroGnc : pghCilindroGncLst) {
                    numeroCilindros = numeroCilindros.add(BigInteger.valueOf(1));
                    if( pghCilindroGnc.getCapacidad() != null ){
                    capacidadTotal = capacidadTotal.add(pghCilindroGnc.getCapacidad());
                }
                }
                cilindroGncModuloDto.setNumeroCilindros(numeroCilindros);
                cilindroGncModuloDto.setCapacidadTotal(capacidadTotal);
            }
        }
        return cilindroGncModuloDto;
    }

    public static PghCilindroGncModulo getPghCilindroGncModulo(CilindroGncModuloDTO cilindroGncModuloDTO) {
        PghCilindroGncModulo pghCilindroGncModulo = null;
        if (cilindroGncModuloDTO != null) {
            pghCilindroGncModulo = new PghCilindroGncModulo();
            pghCilindroGncModulo.setIdUnidadSupervisada(
                    new MdiUnidadSupervisada(cilindroGncModuloDTO.getIdUnidadSupervisada().getIdUnidadSupervisada()));
            pghCilindroGncModulo.setIdActividad(
                    new MdiActividad(cilindroGncModuloDTO.getIdActividad().getIdActividad()));
            pghCilindroGncModulo.setNumero(
                    cilindroGncModuloDTO.getNumero());
            pghCilindroGncModulo.setIdTipoCilindro(
                    new MdiMaestroColumna(cilindroGncModuloDTO.getIdTipoCilindro().getIdMaestroColumna()));
            pghCilindroGncModulo.setEstado(cilindroGncModuloDTO.getEstado());
        }
        return pghCilindroGncModulo;
    }
    
    public static PghCilindroGncModuloTemp getPghCilindroGncModuloTemp(PghCilindroGncModulo domain) {
    	PghCilindroGncModuloTemp result = new PghCilindroGncModuloTemp();
    	result.setIdModulo(domain.getIdModulo());
    	result.setIdUnidadSupervisada(domain.getIdUnidadSupervisada().getIdUnidadSupervisada());
    	result.setIdActividad(domain.getIdActividad().getIdActividad());
    	result.setNumero(domain.getNumero());
    	result.setIdTipocilindro(domain.getIdTipoCilindro().getIdMaestroColumna());
    	result.setEstado(domain.getEstado());
    	result.setUsuarioCreacion(domain.getUsuarioCreacion());
    	result.setFechaCreacion(domain.getFechaCreacion());
    	result.setTerminalCreacion(domain.getTerminalCreacion());
    	result.setUsuarioActualizacion(domain.getUsuarioActualizacion());
    	result.setFechaActualizacion(domain.getFechaActualizacion());
    	result.setTerminalActualizacion(domain.getTerminalActualizacion());
        return result;
    }
}
