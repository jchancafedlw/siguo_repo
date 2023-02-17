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
public class AlmacenaCompartiProdFilter extends BasePaginatorFilter{
    
    private Long idCompartimiento;
    private Long idUnidSupervTanque;
    private Long idAlmacenamiento;
    private Date fechaProxPruebaCompart;

	public Long getIdCompartimiento() {
		return idCompartimiento;
	}

	public void setIdCompartimiento(Long idCompartimiento) {
		this.idCompartimiento = idCompartimiento;
	}

	public Long getIdUnidSupervTanque() {
		return idUnidSupervTanque;
	}

	public void setIdUnidSupervTanque(Long idUnidSupervTanque) {
		this.idUnidSupervTanque = idUnidSupervTanque;
	}

	public Long getIdAlmacenamiento() {
		return idAlmacenamiento;
	}

	public void setIdAlmacenamiento(Long idAlmacenamiento) {
		this.idAlmacenamiento = idAlmacenamiento;
	}

	public Date getFechaProxPruebaCompart() {
		return fechaProxPruebaCompart;
	}

	public void setFechaProxPruebaCompart(Date fechaProxPruebaCompart) {
		this.fechaProxPruebaCompart = fechaProxPruebaCompart;
	}
	
	
}



