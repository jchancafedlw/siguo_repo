package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.ConsultaRicDTO;
import gob.osinergmin.siguoweb.dto.ExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroConsultaRicDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroExistenciaCombustibleDTO;

import java.io.File;
import java.util.List;

public interface RegistroInventarioCombustiblesService{
	
	public Long getCantidadHistorialRegistrosDiariosInventarioCombustibles(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public Long getCantidadRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public Long getCantidadRankingModificacionesRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public Long getCantidadRankingMensajesConfirmacionHoraCorteRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public Long getCantidadModificacionesCapacidadCompraScop(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public Long getCantidadExistenciasCombustible(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception;
	
	public List<ConsultaRicDTO> listarHistorialRegistrosDiariosInventarioCombustibles(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public List<ConsultaRicDTO> listarRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public List<ConsultaRicDTO> listarRankingModificacionesRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public List<ConsultaRicDTO> listarRankingMensajesConfirmacionHoraCorteRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public List<ConsultaRicDTO> listarModificacionesCapacidadCompraScop(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public List<ExistenciaCombustibleDTO> listarExistenciasCombustible(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception;
	
	public File generarListadoHistorialRegistrosDiariosInventarioCombustibles(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public File generarListadoRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public File generarListadoRankingModificacionesRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public File generarListadoRankingMensajesConfirmacionHoraCorteRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public File generarListadoModificacionesCapacidadCompraScop(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception;
	
	public File generarListadoExistenciasCombustible(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception;

}
