/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dto.filter;

import java.util.Date;

import gob.osinergmin.siguoweb.domain.BasePaginatorFilter;


public class UbigeoDPDFilter extends BasePaginatorFilter{
    
	private String idDepartamento;
    private String idProvincia;
    private String idDistrito;
    
	public String getIdDepartamento() {
		return idDepartamento;
	}
	public void setIdDepartamento(String idDepartamento) {
		this.idDepartamento = idDepartamento;
	}
	
	public String getIdProvincia() {
		return idProvincia;
	}
	public void setIdProvincia(String idProvincia) {
		this.idProvincia = idProvincia;
	}
	
	public String getIdDistrito() {
		return idDistrito;
	}
	public void setIdDistrito(String idDistrito) {
		this.idDistrito = idDistrito;
	}
     
}
