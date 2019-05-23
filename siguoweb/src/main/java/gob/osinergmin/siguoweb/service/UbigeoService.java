package gob.osinergmin.siguoweb.service;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.mdicommon.domain.ui.UbigeoFilter;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;

import java.util.List;

public interface UbigeoService {

	public List<DepartamentoViewDTO> obtenerDepartamentos();
	public List<ProvinciaViewDTO> obtenerProvincias(String idDepartamento);
	public List<DistritoViewDTO> obtenerDistritos(String idDepartamento,String idProvincia);
	/* OSINE_SFS-598 - RSIS 09 - Inicio */
	public List<UbigeoDTO> findByIdUbigeoPK(UbigeoFilter filtro);
	/* OSINE_SFS-598 - RSIS 09 - Fin */
	
	public List<GenericBeanDTO> listarDepartamentosBean(String estadoUbigeo) throws Exception;
    public List<GenericBeanDTO> listarProvinciasBean(String codigoDepartamentoUbigeo, String estadoUbigeo) throws Exception;
    public List<GenericBeanDTO> listarDistritosBean(String codigoProvinciaUbigeo, String estadoUbigeo) throws Exception;
}
