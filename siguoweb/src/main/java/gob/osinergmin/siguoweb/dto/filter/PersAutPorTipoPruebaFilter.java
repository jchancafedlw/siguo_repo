/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dto.filter;

import java.util.Date;

import gob.osinergmin.siguoweb.domain.BasePaginatorFilter;


/**
 *
 * @author jpiro
 */
public class PersAutPorTipoPruebaFilter extends BasePaginatorFilter{
	
	private Long idEmpresaAcreditada;
	private String idTipoPrueba;
	private String tipoPrueba;
	private String flagSedePersonalAutoriazado;
		
	public Long getIdEmpresaAcreditada() {
		return idEmpresaAcreditada;
	}
	public void setIdEmpresaAcreditada(Long idEmpresaAcreditada) {
		this.idEmpresaAcreditada = idEmpresaAcreditada;
	}
	public String getIdTipoPrueba() {
		return idTipoPrueba;
	}
	public void setIdTipoPrueba(String idTipoPrueba) {
		this.idTipoPrueba = idTipoPrueba;
	}
	public String getTipoPrueba() {
		return tipoPrueba;
	}
	public void setTipoPrueba(String tipoPrueba) {
		this.tipoPrueba = tipoPrueba;
	}
	public String getFlagSedePersonalAutoriazado() {
		return flagSedePersonalAutoriazado;
	}
	public void setFlagSedePersonalAutoriazado(String flagSedePersonalAutoriazado) {
		this.flagSedePersonalAutoriazado = flagSedePersonalAutoriazado;
	}
	
}
