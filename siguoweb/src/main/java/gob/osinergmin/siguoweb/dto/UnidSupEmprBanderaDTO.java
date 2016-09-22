/**
* Resumen		
* Objeto			: UnidSupEmprBanderaDTO.java
* Descripción		: Clase DTO UnidSupEmprBanderaDTO
* Fecha de Creación	: 13/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 05
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 

package gob.osinergmin.siguoweb.dto;

public class UnidSupEmprBanderaDTO {
	private Long idUnidSupEmprBandera;
	private Long idUnidadSupervisada;	
	private EmpresaBanderaDTO idEmpresaBandera;
	private String estado;
	
	public Long getIdUnidSupEmprBandera() {
		return idUnidSupEmprBandera;
	}
	public void setIdUnidSupEmprBandera(Long idUnidSupEmprBandera) {
		this.idUnidSupEmprBandera = idUnidSupEmprBandera;
	}
	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}
	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	public EmpresaBanderaDTO getIdEmpresaBandera() {
		return idEmpresaBandera;
	}
	public void setIdEmpresaBandera(EmpresaBanderaDTO idEmpresaBandera) {
		this.idEmpresaBandera = idEmpresaBandera;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
}
