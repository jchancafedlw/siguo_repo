package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghPermisoRicMasivo;
import gob.osinergmin.siguoweb.domain.builder.PermisoRicMasivoBuilder;
import gob.osinergmin.siguoweb.dto.ExportarExcelPermisoEvpDTO;
import gob.osinergmin.siguoweb.dto.FiltroPermisoRicMasivo;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.PermisoRicMasivoDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.PermisoRicMasivoService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ExportarExcelPermisoEvp;

import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("permisoRicMasivoService")
public class PermisoRicMasivoServiceImpl implements PermisoRicMasivoService{
	private static final Logger LOG = LoggerFactory.getLogger(PermisoRicMasivoServiceImpl.class);
	
	@Inject
	private CrudService crud;

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public List<PermisoRicMasivoDTO> obtenerDatosPermisoRicMasivo(FiltroPermisoRicMasivo filtro) {
		List<PermisoRicMasivoDTO> lista = new ArrayList<PermisoRicMasivoDTO>();
		Query query = crud.getEm().createNamedQuery("PghPermisoRicMasivo.findByUnidadSupervisadaEstado");
		query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
		query.setParameter("estado", filtro.getEstado());
		List<PghPermisoRicMasivo> resultQuery = query.getResultList();
		if( resultQuery!=null && resultQuery.size() > 0){
			lista = PermisoRicMasivoBuilder.toListPermisoRicMasivoDto(resultQuery);
		}
		
		return lista;
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public PermisoRicMasivoDTO inactivar(PermisoRicMasivoDTO permisoRicMasivoDTO, UsuarioDTO usuarioDTO) throws Exception {
		PermisoRicMasivoDTO retorno = null;
		try {
			List<PghPermisoRicMasivo> listPghPermisoRicMasivo = null;
			PghPermisoRicMasivo pghPermisoRicMasivo = null;
			Query query = null;
			query = crud.getEm().createNamedQuery("PghPermisoRicMasivo.findIdPermisoRicMasivo");
			query.setParameter("idPermisoRicMasivo", permisoRicMasivoDTO.getIdPermisoRicMasivo());
			listPghPermisoRicMasivo = (List<PghPermisoRicMasivo>)query.getResultList();
			if(listPghPermisoRicMasivo != null && listPghPermisoRicMasivo.size() > 0){
				pghPermisoRicMasivo = listPghPermisoRicMasivo.get(0);
				pghPermisoRicMasivo.setEstado(Constantes.ESTADO_INACTIVO);
				pghPermisoRicMasivo.setFechaFin(GregorianCalendar.getInstance().getTime());
				pghPermisoRicMasivo.setJustificacionAnulacion(permisoRicMasivoDTO.getJustificacionAnulacion());
				pghPermisoRicMasivo.setDatosAuditoria(usuarioDTO);
				pghPermisoRicMasivo = crud.update(pghPermisoRicMasivo);
				retorno = PermisoRicMasivoBuilder.toPermisoRicMasivoDto(pghPermisoRicMasivo);
			}
		} catch (Exception e) {
			LOG.error("",e);
		}
		return retorno;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public List<UnidadSupervisadaDTO> listarUnidadSupervisada(FiltroPermisoRicMasivo filtro) {
		List<UnidadSupervisadaDTO> lista = new ArrayList<UnidadSupervisadaDTO>();
		UnidadSupervisadaDTO unidadSupervisadaDTO = null; 
		StringBuilder sb = new StringBuilder();
		sb.append("Select us From MdiUnidadSupervisada us ");
		sb.append("Where ");
		sb.append("us.estado = :estado ");
		if(filtro.getRazonSocial() != null && !filtro.getRazonSocial().trim().equals("")){
			sb.append("And UPPER(us.nombreUnidad) like :nombreUnidad ");
		}
		sb.append(" And Not Exists (Select 0 From PghPermisoRicMasivo prm");
		sb.append("					Where ");
		sb.append("						  us.idUnidadSupervisada = prm.idUnidadSupervisada");
		sb.append("						  And prm.estado = :estado");
		sb.append(")");
		Query query = crud.getEm().createQuery(sb.toString());
		query.setParameter("estado", Constantes.ESTADO_ACTIVO);
		if(filtro.getRazonSocial() != null && !filtro.getRazonSocial().trim().equals("")){
			query.setParameter("nombreUnidad", '%'+filtro.getRazonSocial().trim().toUpperCase()+'%');
		}
		List<MdiUnidadSupervisada> resultQuery = query.getResultList();
		if( resultQuery!=null && resultQuery.size() > 0){
			for(MdiUnidadSupervisada maestro : resultQuery){
				unidadSupervisadaDTO = new UnidadSupervisadaDTO();
				unidadSupervisadaDTO.setIdUnidadSupervisada(maestro.getIdUnidadSupervisada());
				unidadSupervisadaDTO.setNombreUnidad(maestro.getNombreUnidad());
				unidadSupervisadaDTO.setCodigoOsinergmin(maestro.getCodigoOsinergmin());
				lista.add(unidadSupervisadaDTO);
			}
		}
		return lista;
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public List<GenericBeanDTO> listarUnidadSupervisadaPermiso(String busquedaLike) {
		List<GenericBeanDTO> lista = new ArrayList<GenericBeanDTO>();
		GenericBeanDTO genericBeanDTO = null;
		
		StringBuilder sb = new StringBuilder();
		sb.append("Select Distinct new PghPermisoRicMasivo(prm.idUnidadSupervisada.idUnidadSupervisada, prm.idUnidadSupervisada.codigoOsinergmin, prm.idUnidadSupervisada.nombreUnidad )");
		sb.append("From PghPermisoRicMasivo prm ");
		sb.append("Where ");
		sb.append("(UPPER(prm.idUnidadSupervisada.nombreUnidad) like :busquedaLike ");
		sb.append("OR prm.idUnidadSupervisada.codigoOsinergmin like :busquedaLike )");
		
		Query query = crud.getEm().createQuery(sb.toString());
		if(busquedaLike == null){
			busquedaLike = "";
		}
		query.setParameter("busquedaLike", '%'+busquedaLike.trim().toUpperCase()+'%');
		List<PghPermisoRicMasivo> resultQuery = query.getResultList();
		String codigoOsinergmin = "";
		if( resultQuery!=null && resultQuery.size() > 0){
			for(PghPermisoRicMasivo maestro : resultQuery){
				genericBeanDTO = new GenericBeanDTO();
				if (maestro.getIdUnidadSupervisada().getCodigoOsinergmin() != null){
					codigoOsinergmin = maestro.getIdUnidadSupervisada().getCodigoOsinergmin(); 
				}
				genericBeanDTO.setValue(maestro.getIdUnidadSupervisada().getIdUnidadSupervisada().toString());
				genericBeanDTO.setLabel(codigoOsinergmin + " - " + maestro.getIdUnidadSupervisada().getNombreUnidad());
				lista.add(genericBeanDTO);
			}
		}
		return lista;
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public PermisoRicMasivoDTO nuevo(PermisoRicMasivoDTO permisoRicMasivoDTO, UsuarioDTO usuarioDTO) throws Exception{
		List<MdiUnidadSupervisada> listMdiUnidadSupervisada = null;
		MdiUnidadSupervisada mdiUnidadSupervisada = null;
		PghPermisoRicMasivo pghPermisoRicMasivo = null; 
		PermisoRicMasivoDTO resultado = null;
		Query query = null;
		query = crud.getEm().createNamedQuery("MdiUnidadSupervisada.findByIdUnidadSupervisada");
		query.setParameter("idUnidadSupervisada", permisoRicMasivoDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
		listMdiUnidadSupervisada = (List<MdiUnidadSupervisada>)query.getResultList();
		mdiUnidadSupervisada = listMdiUnidadSupervisada.get(0);
		pghPermisoRicMasivo = new PghPermisoRicMasivo();
		pghPermisoRicMasivo.setDatosAuditoria(usuarioDTO);
		pghPermisoRicMasivo.setIdUnidadSupervisada(mdiUnidadSupervisada);
		pghPermisoRicMasivo.setFechaInicio(GregorianCalendar.getInstance().getTime());
		pghPermisoRicMasivo.setJustificacionRegistro(permisoRicMasivoDTO.getJustificacionRegistro());
		pghPermisoRicMasivo.setEstado(Constantes.ESTADO_ACTIVO);
		pghPermisoRicMasivo = crud.create(pghPermisoRicMasivo);
		resultado = PermisoRicMasivoBuilder.toPermisoRicMasivoDto(pghPermisoRicMasivo);
		return resultado;
	}

	@SuppressWarnings("unchecked")
	@Transactional
	@Override
	public ExportarExcelPermisoEvpDTO busquedaExportarExcel(FiltroPermisoRicMasivo filtro) throws Exception {
		List<ExportarExcelPermisoEvpDTO> lista = new ArrayList<ExportarExcelPermisoEvpDTO>();
		ExportarExcelPermisoEvpDTO exportarExcelDTO = null;
		ExportarExcelPermisoEvpDTO resultado = null;
		Query query = crud.getEm().createNamedQuery("PghPermisoRicMasivo.findByUnidadSupervisadaEstado");
		query.setParameter("idUnidadSupervisada", filtro.getIdUnidadSupervisada());
		query.setParameter("estado", filtro.getEstado());
		List<PghPermisoRicMasivo> resultQuery = query.getResultList();
		if( resultQuery!=null && resultQuery.size() > 0){
			for (PghPermisoRicMasivo registro : resultQuery){
				exportarExcelDTO = new ExportarExcelPermisoEvpDTO();
				exportarExcelDTO.setFechaInicio(registro.getFechaInicio());
				exportarExcelDTO.setFechaFin(registro.getFechaFin());
				exportarExcelDTO.setJustificacionRegistro(registro.getJustificacionRegistro());
				exportarExcelDTO.setJustificacionAnulacion(registro.getJustificacionAnulacion());
				if(registro.getEstado().equals(Constantes.ESTADO_ACTIVO)){
					exportarExcelDTO.setEstado("VIGENTE");
				}else{
					exportarExcelDTO.setEstado("NO VIGENTE");
				}
		    	if(registro.getIdUnidadSupervisada() != null && registro.getIdUnidadSupervisada().getIdUnidadSupervisada()!= null){
		    		exportarExcelDTO.setRazonSocial(registro.getIdUnidadSupervisada().getNombreUnidad());
		    		exportarExcelDTO.setCodigoOsinermin(registro.getIdUnidadSupervisada().getCodigoOsinergmin());
		    	}
		    	lista.add(exportarExcelDTO);
			}
		}
		ExportarExcelPermisoEvp exportarExcelPermisoEvp = new ExportarExcelPermisoEvp(lista);
		resultado = exportarExcelPermisoEvp.generateExcel();
		return resultado;
	}
	
}
