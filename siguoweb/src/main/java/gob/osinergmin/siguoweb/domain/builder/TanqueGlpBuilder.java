package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueGlpDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.PghTanqueGlp;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Convierte de PghAlmacenamiento a AlmacenamientoViewDTO y viceversa
 * @author Bitminds Consultor SAC
 *
 */
public class TanqueGlpBuilder {
	
	private static final Logger log = LoggerFactory.getLogger(TanqueGlpBuilder.class);
	
	public static List<TanqueGlpDTO> getTanqueGlpDTOLst(List<PghTanqueGlp> pghTanqueGlpLst){
		TanqueGlpDTO tanqueGlpDTO;
		List<TanqueGlpDTO> resultado = new ArrayList<TanqueGlpDTO>();
	    if(pghTanqueGlpLst != null){
	    	for (PghTanqueGlp pghTanqueGlp : pghTanqueGlpLst) {
	    		tanqueGlpDTO = getTanqueGlpDTO(pghTanqueGlp);
	    		resultado.add(tanqueGlpDTO);
            }
	    }
	    return resultado;
	}
	
	public static TanqueGlpDTO getTanqueGlpDTO(PghTanqueGlp pghTanqueGlp){
		TanqueGlpDTO tanqueGlpDTO = null;
		if(pghTanqueGlp != null) {
			tanqueGlpDTO = new TanqueGlpDTO();
			if (pghTanqueGlp.getIdTanqueGlp() != null) {
				tanqueGlpDTO.setIdTanqueGlp(pghTanqueGlp.getIdTanqueGlp());
			}
			tanqueGlpDTO.setIdUnidadSupervisada(pghTanqueGlp.getIdUnidadSupervisada());
			if (pghTanqueGlp.getNumero() != null) {
				tanqueGlpDTO.setNumero(pghTanqueGlp.getNumero());
			}
			tanqueGlpDTO.setNumeroSerie(pghTanqueGlp.getNumeroSerie());
			tanqueGlpDTO.setEstado(pghTanqueGlp.getEstado());
			if (pghTanqueGlp.getFechaInstalacion() != null) {
				tanqueGlpDTO.setFechaInstalacion(pghTanqueGlp.getFechaInstalacion());
			}
			tanqueGlpDTO.setCapacidadTotal(pghTanqueGlp.getCapacidadTotal());
			if (pghTanqueGlp.getAnioFabricacion() != null) {
				tanqueGlpDTO.setAnioFabricacion(pghTanqueGlp.getAnioFabricacion());
			}
			if (pghTanqueGlp.getNombreFabricante() != null) {
				tanqueGlpDTO.setNombreFabricante(pghTanqueGlp.getNombreFabricante());
			}
			tanqueGlpDTO.setIdTipoTanque(pghTanqueGlp.getIdTipoTanque());
			if (pghTanqueGlp.getLongitud() != null) {
				tanqueGlpDTO.setLongitud(pghTanqueGlp.getLongitud());
			}
			if (pghTanqueGlp.getIdUmLongitud() != null) {
				tanqueGlpDTO.setIdUmLongitud(pghTanqueGlp.getIdUmLongitud());
			}
			if (pghTanqueGlp.getDiametroExterior() != null) {
				tanqueGlpDTO.setDiametroExterior(pghTanqueGlp.getDiametroExterior());
			}
			if (pghTanqueGlp.getIdUmDiametroExterior() != null) {
				tanqueGlpDTO.setIdUmDiametroExterior(pghTanqueGlp.getIdUmDiametroExterior());
			}
			tanqueGlpDTO.setIdTipoAcero(pghTanqueGlp.getIdTipoAcero());
			if (pghTanqueGlp.getEspesor() != null) {
				tanqueGlpDTO.setEspesor(pghTanqueGlp.getEspesor());
			}
			if (pghTanqueGlp.getIdUmEspesor() != null) {
				tanqueGlpDTO.setIdUmEspesor(pghTanqueGlp.getIdUmEspesor());
			}
			if (pghTanqueGlp.getEspesorCabezal() != null) {
				tanqueGlpDTO.setEspesorCabezal(pghTanqueGlp.getEspesorCabezal());
			}
			if (pghTanqueGlp.getIdUmEspesorCabezal() != null) {
				tanqueGlpDTO.setIdUmEspesorCabezal(pghTanqueGlp.getIdUmEspesorCabezal());
			}
			tanqueGlpDTO.setIdTipoInstalacion(pghTanqueGlp.getIdTipoInstalacion());
			tanqueGlpDTO.setIdNormaDisenioFabricacion(pghTanqueGlp.getIdNormaDisenioFabricacion());
			if (pghTanqueGlp.getPorcentajeRadiografiado() != null) {
				tanqueGlpDTO.setPorcentajeRadiografiado(pghTanqueGlp.getPorcentajeRadiografiado());
			}
			if (pghTanqueGlp.getPresionPruebaHidrostat() != null) {
				tanqueGlpDTO.setPresionPruebaHidrostat(pghTanqueGlp.getPresionPruebaHidrostat());
			}
			if (pghTanqueGlp.getMaxPresionTrabajoAdmisible() != null) {
				tanqueGlpDTO.setMaxPresionTrabajoAdmisible(pghTanqueGlp.getMaxPresionTrabajoAdmisible());
			}
			tanqueGlpDTO.setFechaCertificacion(pghTanqueGlp.getFechaCertificacion());
			if (pghTanqueGlp.getIdTipoCertificador() != null) {
				tanqueGlpDTO.setIdTipoCertificador(pghTanqueGlp.getIdTipoCertificador());
			}
			if (pghTanqueGlp.getNombreCertificador() != null) {
				tanqueGlpDTO.setNombreCertificador(pghTanqueGlp.getNombreCertificador());
			}
			if (pghTanqueGlp.getNumeroCertificado() != null) {
				tanqueGlpDTO.setNumeroCertificado(pghTanqueGlp.getNumeroCertificado());
			}
			tanqueGlpDTO.setEquipamentoTanque01(pghTanqueGlp.getEquipamentoTanque01());
			tanqueGlpDTO.setEquipamentoTanque02(pghTanqueGlp.getEquipamentoTanque02());
			tanqueGlpDTO.setEquipamentoTanque03(pghTanqueGlp.getEquipamentoTanque03());
			tanqueGlpDTO.setEquipamentoTanque04(pghTanqueGlp.getEquipamentoTanque04());
			tanqueGlpDTO.setEquipamentoTanque05(pghTanqueGlp.getEquipamentoTanque05());
			tanqueGlpDTO.setEquipamentoTanque06(pghTanqueGlp.getEquipamentoTanque06());
			if(pghTanqueGlp.getIdMesFabricacion()!=null){
				MaestroColumnaDTO maestroColumnaDTO = new MaestroColumnaDTO();
				maestroColumnaDTO.setIdMaestroColumna(pghTanqueGlp.getIdMesFabricacion().getIdMaestroColumna());
				maestroColumnaDTO.setDescripcion(pghTanqueGlp.getIdMesFabricacion().getDescripcion());
				maestroColumnaDTO.setCodigo(pghTanqueGlp.getIdMesFabricacion().getCodigo());
				maestroColumnaDTO.setDominio(pghTanqueGlp.getIdMesFabricacion().getDominio());
				tanqueGlpDTO.setIdMesFabricacion(maestroColumnaDTO);
			}
			if(pghTanqueGlp.getIdTipoEstado() != null){
				MaestroColumnaDTO maestroColumnaDTO = new MaestroColumnaDTO();
				maestroColumnaDTO.setIdMaestroColumna(pghTanqueGlp.getIdTipoEstado().getIdMaestroColumna());
				maestroColumnaDTO.setDescripcion(pghTanqueGlp.getIdTipoEstado().getDescripcion());
				maestroColumnaDTO.setCodigo(pghTanqueGlp.getIdTipoEstado().getCodigo());
				maestroColumnaDTO.setDominio(pghTanqueGlp.getIdTipoEstado().getDominio());	
				tanqueGlpDTO.setIdTipoEstado(maestroColumnaDTO);
			}
			if(pghTanqueGlp.getIdUmCapacidadTotal() != null){
				UnidadMedidaDTO unidadMedidaDto  = new UnidadMedidaDTO();
				unidadMedidaDto.setIdUnidadMedida(pghTanqueGlp.getIdUmCapacidadTotal().getIdUnidadMedida());
				tanqueGlpDTO.setIdUmCapacidadTotal(unidadMedidaDto);
			}
			if (tanqueGlpDTO.getIdMesFabricacion() != null && tanqueGlpDTO.getAnioFabricacion() != null) {
				tanqueGlpDTO.setMesAnioFabricacionFmtd(
						tanqueGlpDTO.getIdMesFabricacion().getCodigo() + " - " + tanqueGlpDTO.getAnioFabricacion());
			} else if (tanqueGlpDTO.getIdMesFabricacion() != null) {
				tanqueGlpDTO.setMesAnioFabricacionFmtd(tanqueGlpDTO.getIdMesFabricacion().getCodigo());
			} else if (tanqueGlpDTO.getAnioFabricacion() != null) {
				tanqueGlpDTO.setMesAnioFabricacionFmtd(tanqueGlpDTO.getAnioFabricacion().toString());
			}
			if (pghTanqueGlp.getCapacidadTotal() != null && pghTanqueGlp.getIdUmCapacidadTotal() != null) {
				tanqueGlpDTO.setCapacidadTotalFmtd(
						pghTanqueGlp.getCapacidadTotal() + " " + pghTanqueGlp.getIdUmCapacidadTotal().getAbreviatura());
			}
			tanqueGlpDTO.setIdOrganismoInspeccionAcreditadoInacal(pghTanqueGlp.getIdOrganismoInspeccionAcreditadoInacal());
		}
		return tanqueGlpDTO;
	}
	
	public static PghTanqueGlp getPghTanqueGlp(TanqueGlpDTO tanqueGlpDTO){
		PghTanqueGlp pghTanqueGlp = null;
		if(tanqueGlpDTO!=null){
			pghTanqueGlp = new PghTanqueGlp();
			if (tanqueGlpDTO.getIdTanqueGlp() != null) {
				pghTanqueGlp.setIdTanqueGlp(tanqueGlpDTO.getIdTanqueGlp());
			}
			pghTanqueGlp.setIdUnidadSupervisada(tanqueGlpDTO.getIdUnidadSupervisada());
			if (tanqueGlpDTO.getNumero() != null) {
				pghTanqueGlp.setNumero(tanqueGlpDTO.getNumero());
			}
			pghTanqueGlp.setNumeroSerie(tanqueGlpDTO.getNumeroSerie().toUpperCase());
			pghTanqueGlp.setEstado(tanqueGlpDTO.getEstado());
			if (tanqueGlpDTO.getFechaInstalacion() != null) {
				pghTanqueGlp.setFechaInstalacion(tanqueGlpDTO.getFechaInstalacion());
			}
			pghTanqueGlp.setCapacidadTotal(tanqueGlpDTO.getCapacidadTotal());
			if (tanqueGlpDTO.getAnioFabricacion() != null) {
				pghTanqueGlp.setAnioFabricacion(tanqueGlpDTO.getAnioFabricacion());
			}
			if (tanqueGlpDTO.getNombreFabricante() != null) {
				pghTanqueGlp.setNombreFabricante(tanqueGlpDTO.getNombreFabricante());
			}
			pghTanqueGlp.setIdTipoTanque(tanqueGlpDTO.getIdTipoTanque());
			if (tanqueGlpDTO.getLongitud() != null) {
				pghTanqueGlp.setLongitud(tanqueGlpDTO.getLongitud());
			}
			if (tanqueGlpDTO.getIdUmLongitud() != null) {
				pghTanqueGlp.setIdUmLongitud(tanqueGlpDTO.getIdUmLongitud());
			}
			if (tanqueGlpDTO.getDiametroExterior() != null) {
				pghTanqueGlp.setDiametroExterior(tanqueGlpDTO.getDiametroExterior());
			}
			if (tanqueGlpDTO.getIdUmDiametroExterior() != null) {
				pghTanqueGlp.setIdUmDiametroExterior(tanqueGlpDTO.getIdUmDiametroExterior());
			}
			pghTanqueGlp.setIdTipoAcero(tanqueGlpDTO.getIdTipoAcero());
			if (tanqueGlpDTO.getEspesor() != null) {
				pghTanqueGlp.setEspesor(tanqueGlpDTO.getEspesor());
			}
			if (tanqueGlpDTO.getIdUmEspesor() != null) {
				pghTanqueGlp.setIdUmEspesor(tanqueGlpDTO.getIdUmEspesor());
			}
			if (tanqueGlpDTO.getEspesorCabezal() != null) {
				pghTanqueGlp.setEspesorCabezal(tanqueGlpDTO.getEspesorCabezal());
			}
			if (tanqueGlpDTO.getIdUmEspesorCabezal() != null) {
				pghTanqueGlp.setIdUmEspesorCabezal(tanqueGlpDTO.getIdUmEspesorCabezal());
			}
			pghTanqueGlp.setIdTipoInstalacion(tanqueGlpDTO.getIdTipoInstalacion());
			pghTanqueGlp.setIdNormaDisenioFabricacion(tanqueGlpDTO.getIdNormaDisenioFabricacion());
			if (tanqueGlpDTO.getPorcentajeRadiografiado() != null) {
				pghTanqueGlp.setPorcentajeRadiografiado(tanqueGlpDTO.getPorcentajeRadiografiado());
			}
			if (tanqueGlpDTO.getPresionPruebaHidrostat() != null) {
				pghTanqueGlp.setPresionPruebaHidrostat(tanqueGlpDTO.getPresionPruebaHidrostat());
			}
			if (tanqueGlpDTO.getMaxPresionTrabajoAdmisible() != null) {
				pghTanqueGlp.setMaxPresionTrabajoAdmisible(tanqueGlpDTO.getMaxPresionTrabajoAdmisible());
			}
			pghTanqueGlp.setFechaCertificacion(tanqueGlpDTO.getFechaCertificacion());
			if (tanqueGlpDTO.getIdTipoCertificador() != null) {
				pghTanqueGlp.setIdTipoCertificador(tanqueGlpDTO.getIdTipoCertificador());
			}
			if (tanqueGlpDTO.getNombreCertificador() != null) {
				pghTanqueGlp.setNombreCertificador(tanqueGlpDTO.getNombreCertificador());
			}
			if (tanqueGlpDTO.getNumeroCertificado() != null) {
				pghTanqueGlp.setNumeroCertificado(tanqueGlpDTO.getNumeroCertificado());
			}
			pghTanqueGlp.setEquipamentoTanque01(tanqueGlpDTO.getEquipamentoTanque01());
			pghTanqueGlp.setEquipamentoTanque02(tanqueGlpDTO.getEquipamentoTanque02());
			pghTanqueGlp.setEquipamentoTanque03(tanqueGlpDTO.getEquipamentoTanque03());
			pghTanqueGlp.setEquipamentoTanque04(tanqueGlpDTO.getEquipamentoTanque04());
			pghTanqueGlp.setEquipamentoTanque05(tanqueGlpDTO.getEquipamentoTanque05());
			pghTanqueGlp.setEquipamentoTanque06(tanqueGlpDTO.getEquipamentoTanque06());

			if(tanqueGlpDTO.getIdMesFabricacion().getIdMaestroColumna() != null) {
				MdiMaestroColumna maestro = new MdiMaestroColumna();
				maestro.setIdMaestroColumna(tanqueGlpDTO.getIdMesFabricacion().getIdMaestroColumna());
				maestro.setDescripcion(tanqueGlpDTO.getIdMesFabricacion().getDescripcion());
				maestro.setCodigo(tanqueGlpDTO.getIdMesFabricacion().getCodigo());
				maestro.setDominio(tanqueGlpDTO.getIdMesFabricacion().getDominio());
				pghTanqueGlp.setIdMesFabricacion(maestro);
			}
			if(tanqueGlpDTO.getIdTipoEstado().getIdMaestroColumna() != null) {
				MdiMaestroColumna mdiMaestroColumna = new MdiMaestroColumna();
				mdiMaestroColumna.setIdMaestroColumna(tanqueGlpDTO.getIdTipoEstado().getIdMaestroColumna());
				mdiMaestroColumna.setDescripcion(tanqueGlpDTO.getIdTipoEstado().getDescripcion());
				mdiMaestroColumna.setCodigo(tanqueGlpDTO.getIdTipoEstado().getCodigo());
				mdiMaestroColumna.setDominio(tanqueGlpDTO.getIdTipoEstado().getDominio());	
				pghTanqueGlp.setIdTipoEstado(mdiMaestroColumna);
			}
			if(tanqueGlpDTO.getIdUmCapacidadTotal().getIdUnidadMedida() != null){
				MdiUnidadMedida mdiUnidadMedida  = new MdiUnidadMedida();
				mdiUnidadMedida.setIdUnidadMedida(tanqueGlpDTO.getIdUmCapacidadTotal().getIdUnidadMedida());
				pghTanqueGlp.setIdUmCapacidadTotal(mdiUnidadMedida);
			}
			pghTanqueGlp.setIdOrganismoInspeccionAcreditadoInacal(tanqueGlpDTO.getIdOrganismoInspeccionAcreditadoInacal());
		}
		return pghTanqueGlp;
	}
}
