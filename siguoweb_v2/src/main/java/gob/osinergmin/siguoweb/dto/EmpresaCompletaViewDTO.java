package gob.osinergmin.siguoweb.dto;

import java.util.List;

/**
 * Clase de dominio.
 * 
 * @author Erick Ortiz
 * @version 1.0
 */
public class EmpresaCompletaViewDTO {
	private EmpresaSupViewDTO empresa;
	private List<EmpresaContactoViewDTO> listaRepresentantes;
	private List<DireccionEmpSupViewDTO> listaDirecciones;
	
	public EmpresaCompletaViewDTO() {
	}

	public EmpresaSupViewDTO getEmpresa() {
		return empresa;
	}

	public void setEmpresa(EmpresaSupViewDTO empresa) {
		this.empresa = empresa;
	}

	public List<EmpresaContactoViewDTO> getListaRepresentantes() {
		return listaRepresentantes;
	}

	public void setListaRepresentantes(
			List<EmpresaContactoViewDTO> listaRepresentantes) {
		this.listaRepresentantes = listaRepresentantes;
	}

	public List<DireccionEmpSupViewDTO> getListaDirecciones() {
		return listaDirecciones;
	}

	public void setListaDirecciones(
			List<DireccionEmpSupViewDTO> listaDirecciones) {
		this.listaDirecciones = listaDirecciones;
	}
	
}
