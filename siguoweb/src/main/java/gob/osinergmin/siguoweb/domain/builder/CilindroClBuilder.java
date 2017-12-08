package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.CilindroClDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghCilindroCl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class CilindroClBuilder {
    private static final Logger LOG = LoggerFactory.getLogger(CilindroClBuilder.class);

    public static List<CilindroClDTO> getCilindroClDtoLst(List<PghCilindroCl> pghCilindroClLst) {
        List<CilindroClDTO> cilindroClDtoLst = new ArrayList<CilindroClDTO>();
        try {
            for(PghCilindroCl pghCilindroCl : pghCilindroClLst) {
                CilindroClDTO cilindroClDto = new CilindroClDTO();
                cilindroClDto = getCilindroClDto(pghCilindroCl);
                cilindroClDtoLst.add(cilindroClDto);
            }
        } catch(Exception ex) {
            LOG.error("Error - CilindroClBuilder - getCilindroClDtoLst", ex);
        }
        return cilindroClDtoLst;
    }

    public static CilindroClDTO getCilindroClDto(PghCilindroCl pghCilindroCl) {
        CilindroClDTO cilindroClDto = null;
        if (pghCilindroCl != null) {
            cilindroClDto = new CilindroClDTO();
            cilindroClDto.setIdCilindroCl(pghCilindroCl.getIdCilindroCl());

            UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
            unidadSupervisadaDTO.setIdUnidadSupervisada(pghCilindroCl.getIdUnidadSupervisada().getIdUnidadSupervisada());
            cilindroClDto.setIdUnidadSupervisada(unidadSupervisadaDTO);

            cilindroClDto.setCapacidad(pghCilindroCl.getCapacidad());

            ProductoDTO productoDto = new ProductoDTO();
            productoDto.setIdProducto(pghCilindroCl.getIdProducto().getIdProducto());
            productoDto.setCodigo(pghCilindroCl.getIdProducto().getCodigo());
            productoDto.setNombreCorto(pghCilindroCl.getIdProducto().getNombreCorto());
            productoDto.setNombreLargo(pghCilindroCl.getIdProducto().getNombreLargo());
            cilindroClDto.setIdProducto(productoDto);

            cilindroClDto.setEstado(pghCilindroCl.getEstado());

            MaestroColumnaDTO maestroColumnaDto = new MaestroColumnaDTO();
            maestroColumnaDto.setIdMaestroColumna(pghCilindroCl.getIdTipoEstado().getIdMaestroColumna());
            maestroColumnaDto.setCodigo(pghCilindroCl.getIdTipoEstado().getCodigo());
            maestroColumnaDto.setDescripcion(pghCilindroCl.getIdTipoEstado().getDescripcion());
            maestroColumnaDto.setDominio(pghCilindroCl.getIdTipoEstado().getDominio());
            cilindroClDto.setIdTipoEstado(maestroColumnaDto);
        }
        return cilindroClDto;
    }

    public static PghCilindroCl getPghCilindroCl(CilindroClDTO cilindroClDto) {
        PghCilindroCl pghCilindroCl = null;
        if (cilindroClDto != null) {
            pghCilindroCl = new PghCilindroCl();
            if(cilindroClDto.getIdCilindroCl() != null) {
                pghCilindroCl.setIdCilindroCl(cilindroClDto.getIdCilindroCl());
            }
            pghCilindroCl.setIdUnidadSupervisada(
                    new MdiUnidadSupervisada(cilindroClDto.getIdUnidadSupervisada().getIdUnidadSupervisada()));
            pghCilindroCl.setCapacidad(cilindroClDto.getCapacidad());
            pghCilindroCl.setIdProducto(
                    new MdiProducto(cilindroClDto.getIdProducto().getIdProducto()));
            pghCilindroCl.setEstado(cilindroClDto.getEstado());
            pghCilindroCl.setIdTipoEstado(
                    new MdiMaestroColumna(cilindroClDto.getIdTipoEstado().getIdMaestroColumna()));
        }
        return pghCilindroCl;
    }
}
