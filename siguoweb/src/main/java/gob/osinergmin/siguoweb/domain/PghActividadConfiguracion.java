package gob.osinergmin.siguoweb.domain;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_ACTIVIDAD_CONFIGURACION")
@NamedQueries({
	@NamedQuery(name = "PghActividadConfiguracion.findAll", query = "SELECT p FROM PghActividadConfiguracion p"),
	@NamedQuery(name = "PghActividadConfiguracion.findByIdActividad", query = "SELECT p FROM PghActividadConfiguracion p where p.idActividad=:idActividad ") })
public class PghActividadConfiguracion {

    @Id
    @Basic(optional = false)
    @Column(name = "ID_ACTIVIDAD_CONFIGURACION", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_ACTIVIDAD_CONFI_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idActividadConfiguracion;
    @Basic(optional = false)
    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;
    @Basic(optional = false)
    @Column(name = "TIPO_ACTIVIDAD")
    private String tipoActividad;
    @Basic(optional = false)
    @Column(name = "HABILITAR_DIRECCION")
    private String habilitarDireccion;
    @Basic(optional = false)
    @Column(name = "HABILITAR_GUARDAR_DIRECCION")
    private String habilitarGuardarDireccion;
    @Basic(optional = false)
    @Column(name = "ETIQUETA")
    private String etiqueta;

    public Long getIdActividadConfiguracion() {
        return idActividadConfiguracion;
    }

    public void setIdActividadConfiguracion(Long idActividadConfiguracion) {
        this.idActividadConfiguracion = idActividadConfiguracion;
    }

    public Long getIdActividad() {
	return idActividad;
    }

    public void setIdActividad(Long idActividad) {
	this.idActividad = idActividad;
    }

    public String getTipoActividad() {
	return tipoActividad;
    }

    public void setTipoActividad(String tipoActividad) {
	this.tipoActividad = tipoActividad;
    }

    public String getHabilitarDireccion() {
	return habilitarDireccion;
    }

    public void setHabilitarDireccion(String habilitarDireccion) {
	this.habilitarDireccion = habilitarDireccion;
    }

    public String getHabilitarGuardarDireccion() {
	return habilitarGuardarDireccion;
    }

    public void setHabilitarGuardarDireccion(String habilitarGuardarDireccion) {
	this.habilitarGuardarDireccion = habilitarGuardarDireccion;
    }

    public String getEtiqueta() {
	return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
	this.etiqueta = etiqueta;
    }

}
