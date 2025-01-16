package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.NivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroNivelExistenciaCombustibleDTO;

import java.io.File;
import java.util.List;

public interface NivelExistenciaCombustibleService {
	
	public Long getCantidadNivelesExistenciaCombustibles(FiltroNivelExistenciaCombustibleDTO filtroNivelExistenciaCombustibleDTO) throws Exception;
	
	public List<GenericBeanDTO> listarEntidadesBean(String nombreEntidad, String tipoNivelExistencia, String estadoEntidad) throws Exception;
	
	public List<GenericBeanDTO> listarProductosUnidadSupervisadaBean(Long idUnidadSupervisada, boolean soloActivos) throws Exception;
	
	public List<GenericBeanDTO> listarProductosUnidadSupervisadaBean(Long idUnidadSupervisada, String nombreProducto, boolean soloActivos) throws Exception;
	
	public List<GenericBeanDTO> listarCompartimientosUnidadSupervisadaProductoBean(Long idUnidadSupervisada, Long idProducto, boolean soloActivos) throws Exception;
	
	public List<GenericBeanDTO> listarCompartimientosUnidadSupervisadaProductoBean2(Long idUnidadSupervisada, Long idProducto, Long idCompartimiento, boolean soloActivos) throws Exception;
	
    public NivelExistenciaCombustibleDTO registrarNivelExistenciaCombustible(NivelExistenciaCombustibleDTO nivelExistenciaCombustibleDTO) throws Exception;
	
	public NivelExistenciaCombustibleDTO obtenerNivelExistenciaCombustible(Long idNivelExistenciaCombustible, Boolean sinDatosAdicionales) throws Exception;
    
	public List<NivelExistenciaCombustibleDTO> listarNivelesExistenciaCombustibles(FiltroNivelExistenciaCombustibleDTO filtroNivelExistenciaCombustibleDTO) throws Exception;
	
	public MdiUnidadSupervisada obtenerUnidadSupervisadaByCodigoOsinergmin(String codigoOsinergmin) throws Exception;
	
	public File generarListadoNivelesExistenciaCombustiblesParaDescarga(FiltroNivelExistenciaCombustibleDTO filtroNivelExistenciaCombustibleDTO) throws Exception;

	public List<GenericBeanDTO> listarCompartimientosUnidadSupervisadaProductoMangueraBean(Long idUnidadSupervisada, Long idProducto) throws Exception;

	public List<GenericBeanDTO> listarCompartimientosUnidadSupervisadaProductoBean2Temp(Long idUnidadSupervisada, Long idProducto, Long idCompartimiento, boolean booleanValue) throws Exception;
	
}
